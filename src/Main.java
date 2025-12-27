
void main() {
   /* try (BufferedReader reader = new BufferedReader(new FileReader("output.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println(line);
        }
    } catch (IOException e) {
        System.out.println(e.getMessage());
    }*/

    try (BufferedReader reader = new BufferedReader(new FileReader("source.txt"));
         BufferedWriter writer = new BufferedWriter(new FileWriter("result.txt")))
    {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.length() > 10) {
                writer.write(line);
                writer.newLine();
            }
        }
        System.out.println("OK");
    } catch (IOException e) {
        System.err.println("Error" + e.getMessage());
    }
}


