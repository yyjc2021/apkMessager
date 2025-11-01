package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes5.dex */
public final class A24 {
    public boolean A00;
    public final C273418w A02 = AbstractC165607oQ.A0L();
    public boolean A01 = true;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "finish_reason";
            case 1:
                return "e2ee";
            case 2:
                return "first_load";
            default:
                return "is_artifacto";
        }
    }

    public final void A01(AbstractC199679cD abstractC199679cD) {
        QuickPerformanceLogger quickPerformanceLoggerA0W;
        short s;
        if (this.A00) {
            C0M4 c0m4 = this.A02.A00;
            C18N.A0W(c0m4).markerAnnotate(744830395, A00(C0RG.A00), abstractC199679cD.A00);
            if (abstractC199679cD.equals(C9WX.A00)) {
                quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                s = 2;
            } else {
                if (!abstractC199679cD.equals(C9WY.A00)) {
                    throw C18N.A16();
                }
                quickPerformanceLoggerA0W = C18N.A0W(c0m4);
                s = 4;
            }
            quickPerformanceLoggerA0W.markerEnd(744830395, s);
            this.A00 = false;
        }
    }

    public final void A02(boolean z, boolean z2) {
        if (this.A00) {
            return;
        }
        C0M4 c0m4 = this.A02.A00;
        C18N.A0W(c0m4).markerStart(744830395, true);
        C18N.A0W(c0m4).markerAnnotate(744830395, A00(C0RG.A01), z);
        C18N.A0W(c0m4).markerAnnotate(744830395, A00(C0RG.A0C), this.A01);
        C18N.A0W(c0m4).markerAnnotate(744830395, A00(C0RG.A0N), z2);
        this.A01 = false;
        this.A00 = true;
    }
}
