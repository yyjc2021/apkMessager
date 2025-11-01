package p000X;

/* renamed from: X.6JN */
/* loaded from: classes4.dex */
public final class C6JN {
    public C115635cD A00;
    public final C6JM A01;
    public final InterfaceC162877jX A02;
    public final boolean A03;

    public C6JN(InterfaceC162877jX interfaceC162877jX) {
        this.A02 = interfaceC162877jX;
        this.A01 = null;
        this.A03 = true;
    }

    public C115635cD A00() {
        C115635cD c115635cD = this.A00;
        if (c115635cD != null) {
            return c115635cD;
        }
        C115635cD c115635cDAW8 = this.A02.AW8();
        this.A00 = c115635cDAW8;
        return c115635cDAW8;
    }

    public C6JN(InterfaceC162877jX interfaceC162877jX, boolean z) {
        this.A02 = interfaceC162877jX;
        this.A01 = null;
        this.A03 = false;
    }

    public C6JN(C6JM c6jm, InterfaceC162877jX interfaceC162877jX) {
        this.A02 = interfaceC162877jX;
        this.A01 = c6jm;
        this.A03 = true;
    }
}
