package p000X;

import android.content.Context;

/* renamed from: X.Qz8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54255Qz8 implements InterfaceC55898Rs0 {
    public Context A00;
    public C6N3 A01;
    public C6KA A02;
    public boolean A03;

    private Ot0 A00(C132756Mc c132756Mc, Throwable th) {
        int iDED;
        if (c132756Mc == null || this.A03) {
            iDED = 4;
        } else {
            this.A03 = true;
            try {
                iDED = DED(c132756Mc) & 7;
            } catch (Ot0 unused) {
            } finally {
                this.A03 = false;
            }
        }
        return Ot0.A00(c132756Mc, "VideoRendererCapabilities", th, 0, iDED, 4002, false);
    }

    @Override // p000X.InterfaceC55898Rs0
    public int BKj() {
        return 2;
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DED(C132756Mc c132756Mc) throws Ot0 {
        try {
            return C6NR.A01(c132756Mc, this.A02, false);
        } catch (C52280Pjn e) {
            throw A00(c132756Mc, e);
        }
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DEI() {
        return 0;
    }

    @Override // p000X.InterfaceC55898Rs0
    public String getName() {
        return "VideoRendererCapabilities";
    }
}
