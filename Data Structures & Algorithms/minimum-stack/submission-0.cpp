
#include <stack>
using namespace std;

class MinStack {
    stack<int> mainSt;
    stack<int> minSt;

public:
    MinStack() {
    }

    void push(int val) {
        mainSt.push(val);

        if (minSt.empty() || val <= minSt.top()) {
            minSt.push(val);
        }
    }

    void pop() {
        if (mainSt.top() == minSt.top()) {
            minSt.pop();
        }
        mainSt.pop();
    }

    int top() {
        return mainSt.top();
    }

    int getMin() {
        return minSt.top();
    }
};
