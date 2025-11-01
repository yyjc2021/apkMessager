package p000X;

import com.google.common.base.MoreObjects;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119105jB {
    public InterfaceC76453fL A00;
    public boolean A01;
    public final String A02;
    public final InterfaceC58382jU A03;

    @NeverInline
    public C119105jB(InterfaceC58382jU interfaceC58382jU) {
        this.A03 = interfaceC58382jU;
        this.A02 = interfaceC58382jU.AuD();
    }

    public final synchronized InterfaceC58382jU A00() {
        return !this.A01 ? null : this.A03;
    }

    public final synchronized boolean A01(C0NH c0nh, InterfaceC76453fL interfaceC76453fL, String str) {
        C24750yX.A0G(c0nh, 2);
        this.A00 = interfaceC76453fL;
        try {
            InterfaceC58382jU interfaceC58382jU = this.A03;
            interfaceC76453fL.Cie(interfaceC58382jU, str);
            interfaceC58382jU.Cz2(interfaceC76453fL.AG8());
            this.A01 = true;
        } catch (RuntimeException e) {
            c0nh.softReport(AbstractC10760Rg.A0Z(C119105jB.class.getSimpleName(), "_prepareController"), e);
            return false;
        }
        return true;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("isInited", this.A01);
        stringHelper.add("InterstitialId", this.A03.AuD());
        InterfaceC76453fL interfaceC76453fL = this.A00;
        stringHelper.add("FQLFetchInterstitialResult", interfaceC76453fL);
        stringHelper.add("maxViews", interfaceC76453fL != null ? interfaceC76453fL.Ay6() : 0);
        return C24750yX.A03(stringHelper);
    }
}
