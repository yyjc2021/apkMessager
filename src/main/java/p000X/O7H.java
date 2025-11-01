package p000X;

import java.util.Stack;

/* loaded from: classes9.dex */
public final class O7H implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteFragment$2";
    public final /* synthetic */ LLK A00;

    public O7H(LLK llk) {
        this.A00 = llk;
    }

    @Override // java.lang.Runnable
    public void run() {
        Stack stack = this.A00.A1Q;
        if (stack.isEmpty()) {
            return;
        }
        ((AbstractC46992MZn) stack.peek()).A08();
    }
}
