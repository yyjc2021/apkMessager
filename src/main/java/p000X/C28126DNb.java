package p000X;

import com.facebook.messaging.threadview.params.ThreadViewParams;

/* renamed from: X.DNb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28126DNb implements InterfaceC36374HPz {
    public final /* synthetic */ C27620Cyl A00;

    public C28126DNb(C27620Cyl c27620Cyl) {
        this.A00 = c27620Cyl;
    }

    @Override // p000X.InterfaceC36374HPz
    public void DAA() {
        C4CP c4cp = this.A00.A00.A02;
        if (c4cp != null) {
            c4cp.AGT();
        }
    }

    @Override // p000X.InterfaceC36374HPz
    public void DAW(String str) {
        this.A00.A01(str);
    }

    @Override // p000X.InterfaceC36374HPz
    public void DAh(ThreadViewParams threadViewParams) {
        this.A00.A00(threadViewParams);
    }
}
