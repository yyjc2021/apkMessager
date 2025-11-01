package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2b7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54082b7 {
    public final C53032Yd A00 = new C53032Yd();

    @NeverInline
    public void A00() {
        if (!this.A00.A0A()) {
            throw AnonymousClass001.A0P("Cannot cancel a completed task.");
        }
    }

    @NeverInline
    public void A01(Exception exc) {
        boolean z;
        C53032Yd c53032Yd = this.A00;
        Object obj = c53032Yd.A05;
        synchronized (obj) {
            z = false;
            if (!c53032Yd.A01) {
                z = true;
                c53032Yd.A01 = true;
                c53032Yd.A00 = exc;
                obj.notifyAll();
                C53032Yd.A04(c53032Yd);
            }
        }
        if (!z) {
            throw AnonymousClass001.A0P("Cannot set the error on a completed task.");
        }
    }

    public void A02(Object obj) {
        if (!this.A00.A0B(obj)) {
            throw AnonymousClass001.A0P("Cannot set the result of a completed task.");
        }
    }
}
