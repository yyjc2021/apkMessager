package p000X;

import java.util.Stack;

/* renamed from: X.N1w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48384N1w {
    public Stack A00 = new Stack();
    public int A01 = 0;

    public void A00() {
        this.A01--;
        Stack stack = this.A00;
        if (stack.empty() || ((MRX) stack.peek()).A00 != this.A01) {
            return;
        }
        stack.pop();
    }

    public void A01(boolean z) {
        if (z) {
            Stack stack = this.A00;
            int i = this.A01;
            MRX mrx = new MRX();
            mrx.A01 = AnonymousClass001.A0t();
            mrx.A00 = i;
            stack.push(mrx);
        }
        this.A01++;
    }
}
