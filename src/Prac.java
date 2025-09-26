import java.io.*;
import java.sql.SQLOutput;
import java.util.*;
import java.util.stream.Collectors;


public class Prac {

    /*

We have a catalog of song titles (and their lengths) that we play at a local radio station.  We have been asked to play two of those songs in a row, and they must add up to exactly seven minutes long.

Given a list of songs and their durations, write a function that returns the names of any two distinct songs that add up to exactly seven minutes.  If there is no such pair, return an empty collection.

Example:
song_times_1 = [
    ("Stairway to Heaven", "8:05"), ("Immigrant Song", "2:27"),
    ("Rock and Roll", "3:41"), ("Communication Breakdown", "2:29"),
    ("Good Times Bad Times", "2:48"), ("Hot Dog", "3:19"),
    ("The Crunge", "3:18"), ("Achilles Last Stand", "10:26"),
    ("Black Dog", "4:55")
]
find_pair(song_times_1) => ["Rock and Roll", "Hot Dog"] (3:41 + 3:19 = 7:00)

Additional Input:
song_times_2 = [
    ("Stairway to Heaven", "8:05"), ("Immigrant Song", "2:27"),
    ("Rock and Roll", "3:41"), ("Communication Breakdown", "2:29"),
    ("Good Times Bad Times", "2:48"), ("Black Dog", "4:55"),
    ("The Crunge", "3:18"), ("Achilles Last Stand", "10:26"),
    ("The Ocean", "4:31"), ("Hot Dog", "3:19"),
]
song_times_3 = [
    ("Stairway to Heaven", "8:05"), ("Immigrant Song", "2:27"),
    ("Rock and Roll", "3:41"), ("Communication Breakdown", "2:29"),
    ("Hey Hey What Can I Do", "4:00"), ("Poor Tom", "3:00"),
    ("Black Dog", "4:55")
]
song_times_4 = [
    ("Hey Hey What Can I Do", "4:00"), ("Rock and Roll", "3:41"),
    ("Communication Breakdown", "2:29"), ("Going to California", "3:30"),
    ("Black Mountain Side", "2:00"), ("Black Dog", "4:55")
]
song_times_5 = [("Celebration Day", "3:30"), ("Going to California", "3:30")]
song_times_6 = [
  ("Rock and Roll", "3:41"), ("If I lived here", "3:59"),
  ("Day and night", "5:03"), ("Tempo song", "1:57")
]


Complexity Variable:
n = number of song/time pairs

All Test Cases - snake_case:
find_pair(song_times_1) => ["Rock and Roll", "Hot Dog"]
find_pair(song_times_2) => ["Rock and Roll", "Hot Dog"] or ["Communication Breakdown", "The Ocean"]
find_pair(song_times_3) => ["Hey Hey What Can I Do", "Poor Tom"]
find_pair(song_times_4) => []
find_pair(song_times_5) => ["Celebration Day", "Going to California"]
find_pair(song_times_6) => ["Day and night", "Tempo song"]

All Test Cases - camelCase:
findPair(songTimes1) => ["Rock and Roll", "Hot Dog"]
findPair(songTimes2) => ["Rock and Roll", "Hot Dog"] or ["Communication Breakdown", "The Ocean"]
findPair(songTimes3) => ["Hey Hey What Can I Do", "Poor Tom"]
findPair(songTimes4) => []
findPair(songTimes5) => ["Celebration Day", "Going to California"]
findPair(songTimes6) => ["Day and night", "Tempo song"]

*/




        public String[] getSongs(String[][] songTimes, Double target){
            String[] songPair= new String[2];

            //Store all songs in map
            Map<String, Double> songMap = new HashMap<>();
            for(String[] song: songTimes){
                //System.out.print(song[0]);
                songMap.put(song[0], Double.valueOf(song[1]));
            }

            List<Double> list = new ArrayList<>();
            list.addAll(songMap.values());
//            for(String s: list){
//                System.out.println(s);
//            }
            Double a =0.0, b=0.0;


            for(int i =0;i<list.size();i++){
                System.out.println(list.get(i)<target);
                System.out.println(list.get(i));
                System.out.println("Diff:"+(target-list.get(i)));
                System.out.println(list.contains(target-list.get(i)));
                if((list.get(i)<target) && list.contains(Math.abs(target-list.get(i)))){
                    a = list.get(i);
                    System.out.println("a:"+a);
                    b = (target - list.get(i));
                }
            }

            songPair[0] = getSongName(a, songMap);
            songPair[1] = getSongName(b, songMap);

            System.out.println(songPair[0]);
            System.out.println(songPair[1]);

            return songPair;


        }

        public String getSongName(Double time, Map<String, Double> songMap){
            for(Map.Entry<String, Double> entry : songMap.entrySet()){
                if(entry.getValue().equals(time)){
                    return entry.getKey();
                }
            }
            return null;
        }

        public static void main(String[] argv) {
            //TrieNode trieNode = new TrieNode();
            String[][] songTimes1 = {
                    {"Stairway to Heaven", "8.05"}, {"Immigrant Song", "2.27"},
                    {"Rock and Roll", "3.41"}, {"Communication Breakdown", "2.29"},
                    {"Good Times Bad Times", "2.48"}, {"Hot Dog", "3.19"},
                    {"The Crunge", "4.71"}, {"Achilles Last Stand", "10.26"},
                    {"Black Dog", "4.73"}
            };
            String[][] songTimes2 = {
                    {"Stairway to Heaven", "8.05"}, {"Immigrant Song", "2.27"},
                    {"Rock and Roll", "3.41"}, {"Communication Breakdown", "2.29"},
                    {"Good Times Bad Times", "2.48"}, {"Black Dog", "4.55"},
                    {"The Crunge", "3.18"}, {"Achilles Last Stand", "10.26"},
                    {"The Ocean", "4.31"}, {"Hot Dog", "3.19"}
            };
            String[][] songTimes3 = {
                    {"Stairway to Heaven", "8:05"}, {"Immigrant Song", "2:27"},
                    {"Rock and Roll", "3:41"}, {"Communication Breakdown", "2:29"},
                    {"Hey Hey What Can I Do", "4:00"}, {"Poor Tom", "3:00"},
                    {"Black Dog", "4:55"}
            };
            String[][] songTimes4 = {
                    {"Hey Hey What Can I Do", "4:00"}, {"Rock and Roll", "3:41"},
                    {"Communication Breakdown", "2:29"}, {"Going to California", "3:30"},
                    {"Black Mountain Side", "2:00"}, {"Black Dog", "4:55"}
            };
            String[][] songTimes5 = {
                    {"Celebration Day", "3:30"}, {"Going to California", "3:30"}
            };
            String[][] songTimes6 = {
                    {"Rock and Roll", "3:41"}, {"If I lived here", "3:59"},
                    {"Day and night", "5:03"}, {"Tempo song", "1:57"}
            };

            Prac pr = new Prac();
            pr.getSongs(songTimes2, 7.0);
            List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
            list.stream().filter(e->e%2==0).collect(Collectors.toList());

        }


}
