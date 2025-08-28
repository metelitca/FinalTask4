import java.util.Scanner;

public class Main {

    private static final int MAX_TRY_COUNT = 3;
    private static final int MAX_CLUE_COUNT = 1;
    private static final int CLUE_AVAILABLE_ROUNDS = 1;
    private static final String CORRECT_ANSWER_WORD1 = "ЗААРХИВИРОВАННЫЙ";
    private static final String CORRECT_ANSWER_WORD2 = "ВИРУС";
    private static final String CLUE_WORD = "ПОДСКАЗКА";

    public static void main(String[] args) {

        Scanner inputStream = new Scanner(System.in);
        System.out.println("Отгадай загадку: Сидит дед, во сто шуб одет, кто его раздевает, тот слезы проливает.");
        System.out.println("У тебя есть " + MAX_TRY_COUNT + " попытки и " + MAX_CLUE_COUNT + " подсказка.");
        System.out.println("Чтобы получить подсказку напечатай: Подсказка.");

        int tryCounter = 1;
        boolean isAnswerCorrect = false;
        boolean isClueUsed = false;

        while (tryCounter <= MAX_TRY_COUNT){

            System.out.println("Введите ваш ответ:");
            String currentAnswer = inputStream.nextLine().toUpperCase();

            if(currentAnswer.contains(CORRECT_ANSWER_WORD1) && currentAnswer.contains(CORRECT_ANSWER_WORD2)) {
                isAnswerCorrect = true;
                break;
            }

            if(currentAnswer.contains(CLUE_WORD)){
                if(tryCounter <= CLUE_AVAILABLE_ROUNDS){
                    isClueUsed = true;
                    System.out.println("Это заархивированный вирус.");
                    tryCounter++;
                }
                else {
                    System.out.println("Подсказка уже не доступна.");
                }
                continue;
            }

            if(isClueUsed &&  tryCounter > CLUE_AVAILABLE_ROUNDS){
                break;
            }

            if(tryCounter < MAX_TRY_COUNT) {
                System.out.println("Попробуй еще раз.");
            }

            tryCounter++;
        }

        if(isAnswerCorrect)
            System.out.println("Верно!.");
        else
            System.out.println("Обидно, приходи в другой раз.");

    }
}