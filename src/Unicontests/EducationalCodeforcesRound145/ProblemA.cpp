#include <iostream>
#include <unordered_map>
#include <algorithm>
#include <set>
using namespace std;
typedef long long ll;


int main() {
    int t;
    cin >> t;
    string s[t];

    for (int i = 0; i < t; i++) {
        cin >> s[i];
    }

        for (int j = 0; j < t; j++) {
            set<char> occur(s[j].begin(), s[j].end());
            unordered_map<char, int> freq;
            int maxOccur=0;
            for (char c: s[j]) {
                freq[c]++;
                //cout<<"freq[c]:"<<freq[c]<<endl;
                maxOccur=max(maxOccur,freq[c]);
            }
           //cout<<maxOccur<<endl;
            //cout<<occur.size()<<endl;
            if (occur.size() == 1) {
                cout << -1 << endl;
            }
                /*
                 * Bsp: Licht 1 und 3 unterscheiden sich - Nutze den zum Testen als Edgecase <- zu positionsgebunden
                 * Lösung anhand Anzahl des häufigsten Buchstaben lösen
                 *
                 */
            else if (occur.size()==2&&maxOccur==3) {
                cout << 6 << endl;
            } else {
                cout << 4 << endl;
            }
        }
        return 0;
    }
