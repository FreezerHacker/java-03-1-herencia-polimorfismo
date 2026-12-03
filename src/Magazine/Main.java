package Magazine;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int option;
        EditorsList editorsList = new EditorsList();

        do {
            System.out.println("--------------MAGAZINE PROGRAM---------------");
            System.out.println("1.Introduce a Writer");
            System.out.println("2.Delete a Writer");
            System.out.println("3.Introduce a New in a Writer");
            System.out.println("4.Delete a New");
            System.out.println("5.Listing all the news from a Writer");
            System.out.println("6.Calculate the new's scoring");
            System.out.println("7.Calculate the new's pricing");
            System.out.println("0.Exit");

            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1: {
                    System.out.print("Introduce the editor name: ");
                    String name = scanner.nextLine();
                    System.out.print("Introduce the editor DNI: ");
                    String dni = scanner.nextLine();
                    Editor editor = new Editor(name, dni);
                    editorsList.addEditor(editor);
                    System.out.println("Editor added successfully");
                    break;
                }
                case 2: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor removed = editorsList.removeEditor(thedni);
                    if (removed == null) {
                        System.out.println("You can't remove this editor");
                    } else {
                        System.out.println("Editor removed successfully");
                    }
                    break;
                }
                case 3: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor find = editorsList.findEditor(thedni);

                    if (find == null) {
                        System.out.println("Not found an editor with this DNI");
                    } else {
                        System.out.println("Editor: " + find.name);

                        System.out.println("--------------SELECT THE NEWS TYPE---------------");
                        System.out.println("1.Football New");
                        System.out.println("2.Basketball New");
                        System.out.println("3.Tennis New");
                        System.out.println("4.F1 New");
                        System.out.println("5.Motorcycle New");

                        int optiontype = scanner.nextInt();
                        scanner.nextLine();

                        switch (optiontype) {
                            case 1: {
                                System.out.print("Introduce the title of New: ");
                                String title = scanner.nextLine();
                                System.out.print("Introduce the competition Name: ");
                                String competitionName = scanner.nextLine();
                                System.out.print("Introduce the Team: ");
                                String team = scanner.nextLine();
                                System.out.print("Introduce the Player: ");
                                String player = scanner.nextLine();
                                News news = new FootballNews(title, competitionName, team, player);
                                find.addNews(news);
                                System.out.println("Football new added to: " + find.name);
                                break;
                            }
                            case 2: {
                                System.out.print("Introduce the title of New: ");
                                String title = scanner.nextLine();
                                System.out.print("Introduce the competition Name: ");
                                String competitionName = scanner.nextLine();
                                System.out.print("Introduce the Team: ");
                                String team = scanner.nextLine();
                                News news = new BasketballNews(title, competitionName, team);
                                find.addNews(news);
                                System.out.println("Basketball new added to: " + find.name);
                                break;
                            }
                            case 3: {
                                System.out.print("Introduce the title of New: ");
                                String title = scanner.nextLine();
                                System.out.print("Introduce the competition Name: ");
                                String competitionName = scanner.nextLine();
                                System.out.print("Introduce the Tennist: ");
                                String tennist = scanner.nextLine();
                                News news = new TennisNews(title, competitionName, tennist);
                                find.addNews(news);
                                System.out.println("Tennis new added to: " + find.name);
                                break;
                            }
                            case 4: {
                                System.out.print("Introduce the title of New: ");
                                String title = scanner.nextLine();
                                System.out.print("Introduce the Racing Team: ");
                                String racingTeam = scanner.nextLine();
                                News news = new F1News(title, racingTeam);
                                find.addNews(news);
                                System.out.println("F1 new added to: " + find.name);
                                break;
                            }
                            case 5: {
                                System.out.print("Introduce the title of New: ");
                                String title = scanner.nextLine();
                                System.out.print("Introduce the Team: ");
                                String team = scanner.nextLine();
                                News news = new MotorcycleNews(title, team);
                                find.addNews(news);
                                System.out.println("Motorcycle new added to: " + find.name);
                                break;
                            }
                            default: {
                                System.out.println("Invalid news type");
                            }
                        }
                    }
                    break;
                }
                case 4: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor find = editorsList.findEditor(thedni);

                    if (find == null) {
                        System.out.println("Not found an editor with this DNI");
                    } else {
                        System.out.print("Introduce the title of the news: ");
                        String thetitle = scanner.nextLine();
                        News removed = find.removeNews(thetitle);

                        if (removed == null) {
                            System.out.println("Can't remove this news");
                        } else {
                            System.out.println("News removed from " + find.name);
                        }
                    }
                    break;
                }
                case 5: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor find = editorsList.findEditor(thedni);

                    if (find == null) {
                        System.out.println("Not found an editor with this DNI");
                    } else {
                        find.seeAllNews();
                    }
                    break;
                }
                case 6: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor find = editorsList.findEditor(thedni);

                    if (find == null) {
                        System.out.println("Not found an editor with this DNI");
                    } else {
                        System.out.print("Introduce the title of the news: ");
                        String thetitle = scanner.nextLine();
                        News listed = find.findNews(thetitle);

                        if (listed == null) {
                            System.out.println("Not found a news with this title");
                        } else {
                            int score = listed.ScoringNewCalculate();
                            System.out.println("The score of the news is: " + score);
                        }
                    }
                    break;
                }
                case 7: {
                    System.out.print("Introduce the editor DNI: ");
                    String thedni = scanner.nextLine();
                    Editor find = editorsList.findEditor(thedni);

                    if (find == null) {
                        System.out.println("Not found an editor with this DNI");
                    } else {
                        System.out.print("Introduce the title of the news: ");
                        String thetitle = scanner.nextLine();
                        News listed = find.findNews(thetitle);

                        if (listed == null) {
                            System.out.println("Not found a news with this title");
                        } else {
                            int price = listed.PriceNewCalculate();
                            System.out.println("The price of the news is: " + price + "€");
                        }
                    }
                    break;
                }
                case 0: {
                    System.out.println("Adeu");
                    break;
                }
                default: {
                    System.out.println("Invalid option");
                }
            }

        } while (option != 0);

        scanner.close();
    }
}