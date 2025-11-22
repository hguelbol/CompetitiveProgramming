#include <bits/stdc++.h>


using namespace std;
using ll = long long;

vector<ll> viewingAngleIfXaYaIdentical(ll xa, ll ya, ll xb, ll yb, ll xf, ll yf) {
    vector<ll> viewingAngle;
    if(xb>yb){
        viewingAngle.push_back(xb);
        viewingAngle.push_back(yb);
    }
    else{
        viewingAngle.push_back(yb);
        viewingAngle.push_back(xb);
    }
    return viewingAngle;
}

vector<ll> viewingAngleIfXbYbIdentical(ll xa, ll ya, ll xb, ll yb, ll xf, ll yf) {
    vector<ll> viewingAngle;
    if(xa>ya){

        viewingAngle.push_back(xa);
        viewingAngle.push_back(ya);
    }
    else{
        viewingAngle.push_back(ya);
        viewingAngle.push_back(xa);
    }
    return viewingAngle;
}


ll calcAandBDistance(ll xa,ll xb, ll ya, ll yb){
    ll aCoordDis = xa-ya;
    ll bCoordDis = xb-yb;
    if(aCoordDis<0){
        aCoordDis*=-1;
    }
    if(bCoordDis<0){
        bCoordDis*=-1;
    }
    return aCoordDis+bCoordDis;
}

int main() {
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);
    ll t, xa, xb, ya, yb, xf, yf;
    cin >>t;
    for (int i = 0; i < t; i++) {
        cin >> xa >> xb >> ya >> yb >> xf >> yf;
        ll valABDis = calcAandBDistance(xa, xb, ya, yb);
        vector<ll> moveChecker;

        if(xa==ya){
            if(xa==xf) {
                moveChecker = viewingAngleIfXaYaIdentical(xa, ya, xb, yb, xf, yf);
                if (yf < moveChecker.at(0) && yf > moveChecker.at(1)) {
                    valABDis = valABDis+ 2;
                }
            }
        }

        if(xb==yb){
            if(xb==yf) {
                moveChecker = viewingAngleIfXbYbIdentical(xa, ya, xb, yb, xf, yf);
                if (xf < moveChecker.at(0) && xf > moveChecker.at(1)) {
                    valABDis += 2;
                }
            }
        }

        std::cout << valABDis<< std::endl;
    }
    return 0;
}

