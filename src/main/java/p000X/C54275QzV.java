package p000X;

import android.os.Handler;

/* renamed from: X.QzV */
/* loaded from: classes10.dex */
public final class C54275QzV implements InterfaceC55602RlP {
    public final /* synthetic */ C6NR A00;

    public C54275QzV(InterfaceC56015RuL interfaceC56015RuL, C6NR c6nr) {
        this.A00 = c6nr;
        interfaceC56015RuL.D22(new Handler(), this);
    }

    @Override // p000X.InterfaceC55602RlP
    public void C71(long j) {
        C6NR c6nr = this.A00;
        if (this == c6nr.A0G) {
            c6nr.A14();
        }
    }
}
