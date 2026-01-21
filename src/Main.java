import SingletonTest.*;

void main() {
    ServiceOne serviceOne = new ServiceOne();
    ServiceTwo serviceTwo = new ServiceTwo();
    ServiceThree serviceThree = new ServiceThree();
    ServiceFour serviceFour = new ServiceFour();
    ServiceFive serviceFive = new ServiceFive();

    serviceOne.useDb();
    serviceTwo.useDb();
    serviceThree.useDb();
    serviceFour.useDb();
    serviceFive.useDb();


}
