package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CvM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27453CvM {
    public final /* synthetic */ C6Q A00;

    public C27453CvM(C6Q c6q) {
        this.A00 = c6q;
    }

    @NeverInline
    public void A00(boolean z) {
        C6Q c6q = this.A00;
        c6q.A03 = z;
        C1CI c1ci = c6q.A01;
        if (c1ci == null) {
            C24750yX.A0O("threadUtil");
            throw C0RU.createAndThrow();
        }
        c1ci.A06(new RunnableC28615Ddq(c6q));
    }
}
