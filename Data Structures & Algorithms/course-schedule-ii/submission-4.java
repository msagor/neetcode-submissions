
//similar implementation style of Course Schedule 1
//badically keep a se[arate set Orger and everytime a course passes dependency check, add to the set.
class Solution {

    //first declare the prereq map
    Map<Integer, List<Integer>> prereqmap = new HashMap<>();

    //maintain the course completion order
    Set<Integer> order = new LinkedHashSet<>();

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        //second, populate the map
        for(int[] prereq: prerequisites){
            int key = prereq[0];
            int value = prereq[1];
            prereqmap.computeIfAbsent(
                key,
                k -> new ArrayList<>()).add(value);
        }

        //third, run dfs from all courses
        boolean result = true;
        for(int course=0; course<numCourses; course++){
            result = result && dfs(course, new HashSet<>());
        }

        //cycle detected
        if(!result){
            return new int[]{};
        }

        //return courses in completion order
        return order.stream().mapToInt(Integer::intValue).toArray();
    }

    public boolean dfs(int course, Set<Integer> taken){

        //add course in taken
        if(taken.contains(course)){
            //cycle
            return false;
        }else{
            //add new
            taken.add(course);
        }

        //get the list of prereq for course
        List<Integer> prereqList = 
            prereqmap.getOrDefault(course, new ArrayList<>());

        //no prereq for this course
        if(prereqList.size()==0){
            taken.remove(course);
            order.add(course);
            return true;
        }

        //run dfs over prereqList
        boolean result = true;
        for(int prereq: prereqList){
            result = result && dfs(prereq, taken);
        }

        taken.remove(course);

        if(result){
            prereqmap.put(course, new ArrayList<>());
            order.add(course);
        }

        return result;
    }
}
