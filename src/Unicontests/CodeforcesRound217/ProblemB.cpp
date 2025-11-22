#include <bits/stdc++.h>
using namespace std;
using ll = long long;

vector<ll> calcDisCAndR(ll r1, ll c1, ll r2, ll c2){
    vector<ll> DisCR;
    ll disC= c1-c2;
    ll disR = r1-r2;
    if(disC<0){
        disC=disC*-1;
    }
    if(disR<0){
        disR= disR*-1;
    }
    DisCR.push_back(disC);
    DisCR.push_back(disR);
    return DisCR;
}
ll rook(ll r1,ll c1, ll r2, ll c2){
    //identisch
    if(c1==c2&&r1==r2){
        return 0;
    }
    //entweder richtig vertikal oder richtig horizontal
    if(c1==c2||r1==r2){
        return 1;
    }
    //sonst braucht man nur 2 Schritte, da man erst hor, dann ver auf die richtige stelle moved.
    return 2;
}

ll bishop(ll r1,ll c1, ll r2, ll c2){
    vector<ll> disRC = calcDisCAndR(r1,c1,r2,c2);
    //haben nicht selber diagonale
    if((r1%2!=r2%2&&c1%2==c2%2)||(r1%2==r2%2&&c1%2!=c2%2)){
        return 0;
    }
    //wenn Diagonal bewegt man sich,
    // gleichermaßen nach rechts wie nach oben,
    // links wie nach unten,deswegen Diff identisch
    else if(disRC[0]==disRC[1]){
        return 1;
    }
    else {
        return 2;
    }
    return 0;
}
ll king(ll r1,ll c1, ll r2, ll c2){
    vector<ll> disRC = calcDisCAndR(r1,c1,r2,c2);
    //wenn Row größer ist, sind es die unmittelbaren Schritte, ist es niedriger,
    // muss man noch mal Schritte in eine andere Richtung einbauen
    if(disRC[0]<disRC[1]){
        return disRC[1];
    }
    return disRC[0];
}
int main() {
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);
    int r1, c1, r2, c2;
    cin >> r1 >> c1 >> r2 >> c2;
    cout << rook(r1,c1,r2,c2) << " " << bishop(r1,c1,r2,c2) << " " << king(r1,c1,r2,c2) << endl;
    return 0;
}
