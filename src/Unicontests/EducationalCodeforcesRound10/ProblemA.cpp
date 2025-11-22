#include <iostream>
#include <cmath>
using namespace std;
typedef long long ll;
int main() {
    ll h1,h2,a,b,days;
    cin>>h1>>h2>>a>>b;

    /* Zeitframe:
     * Fall 1: Erster Tag: 14 - 22 -> sind 8 Stunden ab Gabriel Entdeckung
     * Fall 2: Bagger steigt nicht - stagniert oder sinkt.
     * Fall 3: Alles andere:
     */
    days=0;
    //Fall 1: Erster Tag -> h1 mit Wachstum bis Feierabend >=h2 <- = notwendig Edgecase
    if(h2<=h1+((22-14)*a)){
        days=0;
    }

        //Fall 2: Stagnation oder Fall
    else if(h1==h2||a-b<=0||a<b){
        days=-1;
    }

        //Fall 3: alles andere
        /*
         * Bsp: 1 Steigt bis 10pm auf 26 - dh der muss um 16 steigen, das ist identisch zum ersten Case(8*a)
         * Wir betrachten wie Gabriel von 2 bis 10pm guckt
         * Dann sinkt es um 10am auf 14 (12 Differenz -> also 12*b)
         * -> Zu ineffizient  - Time limit exceed
         *
         * Formel benötigt:
         * oberer Ansatz zu langsam, mathematische Berechnung von Nöten
         * Gabriels Betrachtungszeitraum ist aber nicht der Beginn eines vollen Tages. Also 8a -> 14 bis Feierabend(22) abziehen,
         * und prüfen die den Netgrowth über einen ganzen Tag 12h der aktiven Arbeitszeit und der inaktiven Zeit.
         */

    else{
        /*
        ll result = h1;
        while (h1<h2){
            result=result+(8*a);
            if(result>=h2){
                break;
            }
            result= result-(12*b);
            days++;
        }
             **/
                days = (h2 - h1 -(8*a) + (12*a)-(12*b)-1) /((12*a)-(12*b)) ; //-1 wegen Ganzzahl


    }
    cout<<days;
    return 0;
}
