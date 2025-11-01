package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.94o */
/* loaded from: classes5.dex */
public final class C1922994o extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C178178Zh A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C181488gO A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C82W A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C1922994o() {
        super("StickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws Resources.NotFoundException {
        int iA00;
        C181488gO c181488gO = this.A03;
        C82W c82w = this.A04;
        C18O.A1M(c41681s6, 0, c44301x5);
        AbstractC93754aD.A1M(c181488gO, c82w);
        String str = c181488gO.A03.A1y;
        if (str == null || str.length() == 0) {
            C272118f.A01(98495);
            iA00 = C85V.A00(null, c82w.A06);
        } else {
            C272118f.A01(68469);
            iA00 = C210119zK.A00(str);
        }
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(iA00);
        AbstractC53732aN.A05(c44301x5, i, i2, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AnonymousClass950 anonymousClass950 = (AnonymousClass950) obj;
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A03;
        C82W c82w = this.A04;
        C178178Zh c178178Zh = this.A02;
        boolean z = this.A05;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, anonymousClass950, fbUserSession, c181488gO, c82w);
        C24750yX.A0G(c178178Zh, 5);
        C21305AGl c21305AGl = anonymousClass950.A00;
        if (c21305AGl != null) {
            c21305AGl.A01 = c181488gO;
            c21305AGl.A00 = c178178Zh;
        }
        anonymousClass950.setAlpha(c82w.A00);
        anonymousClass950.A05(fbUserSession, c82w);
        if (i != 0) {
            anonymousClass950.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        } else {
            anonymousClass950.setColorFilter(null);
        }
        int iA04 = z ? AbstractC165627oS.A04(c41681s6.A0C) : 0;
        C127185yz c127185yz = new C127185yz();
        c127185yz.A00(iA04);
        C53G c53g = ((C141146iw) anonymousClass950).A02;
        if (c53g != null) {
            ((HTF) c53g).A05 = AbstractC1282962h.A01(c127185yz, false);
            ((HTF) c53g).A04 = AbstractC1282962h.A00(c127185yz);
        }
        anonymousClass950.A04();
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AnonymousClass950 anonymousClass950 = (AnonymousClass950) obj;
        C24750yX.A0G(anonymousClass950, 1);
        C21305AGl c21305AGl = anonymousClass950.A00;
        if (c21305AGl != null) {
            c21305AGl.A01 = null;
            c21305AGl.A00 = null;
        }
        C64U c64u = ((C141146iw) anonymousClass950).A01;
        if (c64u != null) {
            C64W.A01(c64u);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C1922994o c1922994o = (C1922994o) c1gb;
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c1922994o.A01;
                if (fbUserSession != null) {
                    if (fbUserSession.equals(fbUserSession2)) {
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A05 == c1922994o.A05) {
                    C181488gO c181488gO = this.A03;
                    C181488gO c181488gO2 = c1922994o.A03;
                    if (c181488gO != null) {
                        if (!c181488gO.equals(c181488gO2)) {
                            return false;
                        }
                    } else if (c181488gO2 != null) {
                        return false;
                    }
                    C178178Zh c178178Zh = this.A02;
                    C178178Zh c178178Zh2 = c1922994o.A02;
                    if (c178178Zh != null) {
                        if (!c178178Zh.equals(c178178Zh2)) {
                            return false;
                        }
                    } else if (c178178Zh2 != null) {
                        return false;
                    }
                    C82W c82w = this.A04;
                    C82W c82w2 = c1922994o.A04;
                    if (c82w != null) {
                        if (!c82w.equals(c82w2)) {
                            return false;
                        }
                    } else if (c82w2 != null) {
                        return false;
                    }
                    if (this.A00 != c1922994o.A00) {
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
        C24750yX.A0G(context, 0);
        InterfaceC84623wX interfaceC84623wX = C141146iw.A0F;
        return new AnonymousClass950(context, new C21305AGl());
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C1922994o c1922994o = (C1922994o) c1gb;
        C1922994o c1922994o2 = (C1922994o) c1gb2;
        Boolean boolValueOf = c1922994o == null ? null : Boolean.valueOf(c1922994o.A05);
        Boolean boolValueOf2 = c1922994o2 == null ? null : Boolean.valueOf(c1922994o2.A05);
        C82W c82w = c1922994o == null ? null : c1922994o.A04;
        C82W c82w2 = c1922994o2 == null ? null : c1922994o2.A04;
        if (C24750yX.areEqual(c1922994o == null ? null : Integer.valueOf(c1922994o.A00), c1922994o2 != null ? Integer.valueOf(c1922994o2.A00) : null) && boolValueOf == boolValueOf2) {
            return (c82w == null || c82w2 == null) ? !C24750yX.areEqual(c82w, c82w2) : (C24750yX.areEqual(c82w.A06, c82w2.A06) && C24750yX.areEqual(c82w.A04, c82w2.A04) && c82w.A0A == c82w2.A0A && c82w.A01 == c82w2.A01) ? false : true;
        }
        return true;
    }
}
