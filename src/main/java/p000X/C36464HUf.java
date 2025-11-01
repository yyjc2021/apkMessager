package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.HUf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36464HUf extends AbstractC63432tz {
    public C89744Gn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6J9 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6IC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JSA A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C36464HUf() {
        super("VideoStateListenerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0U(C41681s6 c41681s6) {
        boolean z = this.A04;
        JSA jsa = this.A03;
        C24750yX.A0G(jsa, 2);
        if (z) {
            C6IC c6ic = jsa.A01;
            if (c6ic != null) {
                c6ic.A0B(jsa.A02);
            }
            jsa.A01 = null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0a() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A01 = 1;
        c44301x5.A00 = 1;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C89744Gn c89744Gn;
        C6IC c6ic;
        C6J9 c6j9 = this.A01;
        C6IC c6ic2 = this.A02;
        JSA jsa = this.A03;
        C18Q.A0J(0, c41681s6, c6j9, c6ic2, jsa);
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null || (c89744Gn = ((C36464HUf) c1gb).A00) == null) {
            return;
        }
        if (jsa.A00 == c89744Gn && C24750yX.areEqual(jsa.A01, c6ic2)) {
            return;
        }
        C89744Gn c89744Gn2 = jsa.A00;
        if ((c89744Gn2 != null && c89744Gn2 != c89744Gn) || ((c6ic = jsa.A01) != null && !c6ic.equals(c6ic2))) {
            C6IC c6ic3 = jsa.A01;
            if (c6ic3 != null) {
                c6ic3.A0B(jsa.A02);
            }
            jsa.A01 = null;
        }
        jsa.A00 = c89744Gn;
        C39140IhC c39140IhCA00 = jsa.A02;
        if (c39140IhCA00 == null) {
            c39140IhCA00 = C39140IhC.A00(jsa, 76);
            jsa.A02 = c39140IhCA00;
        }
        jsa.A01 = c6ic2;
        c6ic2.Cm7(c39140IhCA00);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C6J9 c6j9 = this.A01;
        JSA jsa = this.A03;
        boolean z = this.A04;
        C24750yX.A0J(c6j9, jsa);
        if (z) {
            return;
        }
        C6IC c6ic = jsa.A01;
        if (c6ic != null) {
            c6ic.A0B(jsa.A02);
        }
        jsa.A01 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C36464HUf c36464HUf = (C36464HUf) c1gb;
                C6J9 c6j9 = this.A01;
                C6J9 c6j92 = c36464HUf.A01;
                if (c6j9 != null) {
                    if (c6j9.equals(c6j92)) {
                    }
                } else if (c6j92 != null) {
                    return false;
                }
                if (this.A04 == c36464HUf.A04) {
                    C6IC c6ic = this.A02;
                    C6IC c6ic2 = c36464HUf.A02;
                    if (c6ic != null) {
                        if (!c6ic.equals(c6ic2)) {
                            return false;
                        }
                    } else if (c6ic2 != null) {
                        return false;
                    }
                    JSA jsa = this.A03;
                    JSA jsa2 = c36464HUf.A03;
                    if (jsa != null) {
                        if (!jsa.equals(jsa2)) {
                            return false;
                        }
                    } else if (jsa2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C36473HUo();
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C36464HUf c36464HUf = (C36464HUf) c1gb;
        C36464HUf c36464HUf2 = (C36464HUf) c1gb2;
        C6J9 c6j9 = c36464HUf == null ? null : c36464HUf.A01;
        C6J9 c6j92 = c36464HUf2 != null ? c36464HUf2.A01 : null;
        if (c6j9 == null) {
            return true;
        }
        if (c6j92 != null) {
            return !AbstractC54002ao.A01(c6j9.A03(), c6j92.A03());
        }
        return false;
    }
}
