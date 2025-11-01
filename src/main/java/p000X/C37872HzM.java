package p000X;

import android.os.Handler;

/* renamed from: X.HzM */
/* loaded from: classes8.dex */
public final class C37872HzM extends HWN {
    public static final Handler A03 = AnonymousClass001.A09();
    public Runnable A00;
    public boolean A01;
    public boolean A02;

    @Override // p000X.HWN
    public void A05(InterfaceC44505Kxn interfaceC44505Kxn) {
        if (this.A01) {
            A03.removeCallbacks(this.A00);
            this.A01 = false;
        }
        if (this.A02 && super.A01 == interfaceC44505Kxn && A06()) {
            this.A05.A00(HXC.ON_SAME_CONTROLLER_SKIPPED);
        } else {
            super.A05(interfaceC44505Kxn);
        }
    }

    @Override // p000X.HWN
    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, super.toString(), "draweeHolder");
        c82733sbA00.A01("skipSameController", this.A02);
        return c82733sbA00.toString();
    }
}
