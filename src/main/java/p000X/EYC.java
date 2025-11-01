package p000X;

import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.user.model.User;

@Deprecated
/* loaded from: classes7.dex */
public final class EYC extends AbstractC34804Gfb {
    public boolean A00;
    public boolean A01;
    public boolean A02;
    public final InterfaceC36268HLu A03;
    public final SingleTapActionConfig A04;
    public final InterfaceC36422HSc A05;
    public final User A06;
    public final Integer A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;

    public EYC(GJC gjc) {
        this.A06 = gjc.A03;
        this.A07 = gjc.A04;
        this.A09 = gjc.A07;
        this.A0A = gjc.A08;
        this.A08 = gjc.A06;
        this.A0B = gjc.A05;
        this.A03 = gjc.A00;
        this.A05 = gjc.A02;
        this.A01 = gjc.A0B;
        super.A01 = gjc.A09;
        this.A00 = gjc.A0A;
        this.A02 = true;
        this.A04 = gjc.A01;
    }

    @Override // p000X.HMP
    public Object A3e(InterfaceC36399HQz interfaceC36399HQz, Object obj) {
        return interfaceC36399HQz.DKg(this, obj);
    }

    @Override // p000X.AbstractC34804Gfb
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return ((EYC) obj).A06.A17.equals(this.A06.A17);
    }

    @Override // p000X.AbstractC34804Gfb
    public int hashCode() {
        return this.A06.A17.hashCode();
    }

    public String toString() {
        return this.A06.A0a.displayName;
    }
}
