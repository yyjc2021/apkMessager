package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;

/* loaded from: classes6.dex */
public final class DLF implements E9L {
    public final /* synthetic */ C27620Cyl A00;

    public DLF(C27620Cyl c27620Cyl) {
        this.A00 = c27620Cyl;
    }

    @Override // p000X.E9L
    public void D9f(BRJ brj) {
        C4CP c4cp = this.A00.A00.A02;
        if (c4cp != null) {
            c4cp.CfZ(brj, EnumC680738j.JEWEL);
        }
    }

    @Override // p000X.E9L
    public void DAg(ThreadViewParams threadViewParams) {
        this.A00.A00(threadViewParams);
    }
}
