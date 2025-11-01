package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JkX */
/* loaded from: classes8.dex */
public final class C41617JkX {
    public int A00 = 8;
    public boolean A01;
    public final Function1 A02;
    public final View A03;

    public C41617JkX(View view, Function1 function1) {
        this.A03 = view;
        this.A02 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C41617JkX c41617JkX) {
        boolean z;
        if (c41617JkX.A00 == 0) {
            z = c41617JkX.A03.isShown();
        }
        if (c41617JkX.A01 != z) {
            c41617JkX.A01 = z;
            AbstractC165617oR.A1Z(c41617JkX.A02, z);
        }
    }
}
