
import java.io.*;

public class H {

    static class Train {
        String line;
        String name;
        int minuteTime;
        int index;

        Train(String ln, int idx) {
            line = ln;
            index = idx;

            String[] parts = line.split(" ");
            name = parts[0];

            String time = parts[parts.length - 1];
            String[] timeParts = time.split(":");

            minuteTime = Integer.parseInt(timeParts[0]) * 60 + Integer.parseInt(timeParts[1]);
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(br.readLine().trim());
        Train[] trains = new Train[n];

        for (int i = 0; i < n; i++) {
            trains[i] = new Train(br.readLine(), i);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                boolean swap = false;

                int cmp = trains[j].name.compareTo(
                    trains[j + 1].name
                );

                if (cmp > 0) {
                    swap = true;
                } else if (cmp == 0) {

                    if (trains[j].minuteTime < trains[j + 1].minuteTime) {
                        swap = true;
                    } else if (trains[j].minuteTime == trains[j + 1].minuteTime && trains[j].index > trains[j + 1].index) {
                        swap = true;
                    }
                }

                if (swap) {
                    Train temp = trains[j];
                    trains[j] = trains[j + 1];
                    trains[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            pw.println(trains[i].line);
        }

        pw.flush();
    }
}
