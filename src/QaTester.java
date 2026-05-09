public class QaTester implements TestScenariebi, ApiTestireba, CrossSystemTestireba {

    @Override
    public void testScenarebi() {
        System.out.println("QA წერს ტესტ სცენარებს!");
    }

    @Override
    public void apisTesting() {
        System.out.println("QA ამოწმებს API-ს!");
    }

    @Override
    public void crossSystemisTesting() {
        System.out.println("QA ამოწმებს Cross-System ინტეგრაციას!");
    }

}