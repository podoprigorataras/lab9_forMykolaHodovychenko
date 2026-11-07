package ua.opnu;

import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;

public class Task {
    public static void main(String[] args) {

    }

    public void removeShorterStrings(List<String> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(i).length() <= list.get(i + 1).length()) {
                list.remove(i);
            } else {
                list.remove(i + 1);
            }
        }
    }

    public void stutter(List<String> list) {
        for (int i = 0; i < list.size(); i += 2) {
            list.add(i, list.get(i));
        }
    }

    public void switchPairs(List<String> list) {
        for (int i = 0; i + 1 < list.size(); i += 2) {
            String s = list.remove(i);
            list.add(i + 1, s);
        }
    }

    public void removeDuplicates(List<String> list) {
        for (int i = list.size() - 1; i > 0; i--) {
            if (list.get(i).equals(list.get(i - 1))) {
                list.remove(i);
            }
        }
    }

    public void markLength4(List<String> list) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).length() == 4) {
                list.add(i, "****");
                i++;
            }
        }
    }

    public boolean isPalindrome(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            int x = queue.poll();
            stack.push(x);
            queue.add(x);
        }
        boolean result = true;
        for (int i = 0; i < size; i++) {
            int x = queue.poll();
            if (x != stack.pop()) {
                result = false;
            }
            queue.add(x);
        }
        return result;
    }

    public void reorder(Queue<Integer> queue) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            int x = queue.poll();
            if (x < 0) {
                stack.push(x);
            } else {
                queue.add(x);
            }
        }
        int count = queue.size();
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
        for (int i = 0; i < count; i++) {
            queue.add(queue.poll());
        }
    }

    public void rearrange(Queue<Integer> queue) {
        ArrayDeque<Integer> odd = new ArrayDeque<>();
        int size = queue.size();
        for (int i = 0; i < size; i++) {
            int x = queue.poll();
            if (x % 2 == 0) {
                queue.add(x);
            } else {
                odd.add(x);
            }
        }
        while (!odd.isEmpty()) {
            queue.add(odd.poll());
        }
    }

    public int maxLength(Set<String> set) {
        int max = 0;
        for (String s : set) {
            if (s.length() > max) {
                max = s.length();
            }
        }
        return max;
    }

    public void removeEvenLength(Set<String> set) {
        set.removeIf(s -> s.length() % 2 == 0);
    }

    public int numInCommon(List<Integer> list1, List<Integer> list2) {
        Set<Integer> set1 = new HashSet<>(list1);
        Set<Integer> set2 = new HashSet<>(list2);
        set1.retainAll(set2);
        return set1.size();
    }

    public boolean isUnique(Map<String, String> map) {
        Set<String> set = new HashSet<>();
        for (String v : map.values()) {
            if (!set.add(v)) {
                return false;
            }
        }
        return true;
    }

    public Map<String, Integer> intersect(Map<String, Integer> map1, Map<String, Integer> map2) {
        Map<String, Integer> result = new HashMap<>();
        for (String key : map1.keySet()) {
            if (map2.containsKey(key) && map1.get(key).equals(map2.get(key))) {
                result.put(key, map1.get(key));
            }
        }
        return result;
    }

    public Map<String, Integer> reverse(Map<Integer, String> map) {
        Map<String, Integer> result = new HashMap<>();
        for (int key : map.keySet()) {
            result.put(map.get(key), key);
        }
        return result;
    }

    public int rarest(Map<String, Integer> map) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int v : map.values()) {
            counts.put(v, counts.getOrDefault(v, 0) + 1);
        }
        int result = 0;
        int min = Integer.MAX_VALUE;
        for (int v : counts.keySet()) {
            int c = counts.get(v);
            if (c < min || (c == min && v < result)) {
                min = c;
                result = v;
            }
        }
        return result;
    }

    public int maxOccurrences(List<Integer> list) {
        Map<Integer, Integer> counts = new HashMap<>();
        int max = 0;
        for (int x : list) {
            int c = counts.getOrDefault(x, 0) + 1;
            counts.put(x, c);
            if (c > max) {
                max = c;
            }
        }
        return max;
    }
}
