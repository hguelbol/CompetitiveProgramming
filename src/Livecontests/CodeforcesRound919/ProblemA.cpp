#include <bits/stdc++.h>

using namespace std;
using ll = long long;

int main() {
    ios_base::sync_with_stdio(0);
    cin.tie(0);
    cout.tie(0);
    ll t;
    cin >> t;
    vector<ll> res;
    for(ll i = 0; i < t; i++) {
        ll n;
        cin >> n;
        vector<pair<ll, ll>> consts;
        for(ll j = 0; j < n; j++) {
            ll a, x;
            cin >> a >> x;
            consts.push_back({a, x});
        }
        ll maximum = LONG_LONG_MIN;
        ll minimum = LONG_LONG_MAX;
        set<ll> not_equal;
        for(auto& [a, x] : consts) {
            if(a == 1) {
                //find m
                maximum = max(maximum, x);
            } else if(a == 2) {
                minimum = min(minimum, x);
            } else {
                not_equal.insert(x);
            }
        }
        if(maximum > minimum) {
            res.push_back(0);
        } else {
            ll count = 0;
            for (auto x : not_equal) {
                if (x >= maximum && x <= minimum) {
                    count++;
                }
            }
            res.push_back(minimum - maximum + 1 - count);
        }
    }
    for(ll i = 0; i < t; i++) {
        cout << res[i] << endl;
    }
    return 0;
}
