import java.util.*;

class Main {
    public static void main(String[] args) {
        String failed = "PREDAJA";
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();
        String[] names = new String[count];
        Map<String, Integer> map = new HashMap<>();

        for(int i = 0; i < names.length; i++){
            names[i] = scanner.next();
            String firstName = names[i].substring(0, 1);
            map.put(firstName, map.getOrDefault(firstName, 0) + 1);
        }
        List<String> list = new ArrayList<>();

        for(String mapKey : map.keySet()){
            int result = map.get(mapKey);
            if(result >= 5) {
                list.add(mapKey);
            }
        }
        list.sort(String::compareTo);

        String answer = "";
        for(String str : list) {
            answer += str;
        }
        String xx = list.isEmpty() ? failed : answer;

        System.out.println(xx);
    }
}