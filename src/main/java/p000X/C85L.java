package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import kotlin.jvm.functions.Function1;

/* renamed from: X.85L, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C85L extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C82W A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C08Q A06;

    public C85L() {
        super("StickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws Resources.NotFoundException {
        int iA00;
        C82W c82w = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(c82w, 5);
        String str = c82w.A07;
        if (str == null || AbstractC18130li.A0Q(str)) {
            C272118f.A01(98495);
            iA00 = C85V.A00(null, c82w.A06);
        } else {
            C272118f.A01(68469);
            iA00 = C210119zK.A00(str);
        }
        int dimensionPixelSize = c41681s6.A0C.getResources().getDimensionPixelSize(iA00);
        AbstractC53732aN.A05(c44301x5, i, i2, dimensionPixelSize, dimensionPixelSize);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C8Av c8Av = (C8Av) obj;
        FbUserSession fbUserSession = this.A01;
        C82W c82w = this.A02;
        int i = this.A00;
        Function1 function1 = this.A05;
        String str = this.A04;
        C08Q c08q = this.A06;
        String str2 = this.A03;
        C24750yX.A0G(c8Av, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c82w, 3);
        C174068Au c174068Au = c8Av.A00;
        if (c174068Au != null) {
            c174068Au.A00 = str2;
            c174068Au.A01 = str;
            c174068Au.A02 = c08q;
        }
        c8Av.setAlpha(c82w.A00);
        c8Av.A05(fbUserSession, c82w);
        if (i != 0) {
            c8Av.setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        } else {
            c8Av.setColorFilter(null);
        }
        C127185yz c127185yz = new C127185yz();
        c127185yz.A00(0.0f);
        C53G c53g = ((C141146iw) c8Av).A02;
        if (c53g != null) {
            ((HTF) c53g).A05 = AbstractC1282962h.A01(c127185yz, false);
            ((HTF) c53g).A04 = AbstractC1282962h.A00(c127185yz);
        }
        c8Av.A04();
        if (str == null || function1 == null) {
            return;
        }
        function1.invoke(str);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C8Av c8Av = (C8Av) obj;
        C24750yX.A0G(c8Av, 1);
        C174068Au c174068Au = c8Av.A00;
        if (c174068Au != null) {
            c174068Au.A00 = null;
            c174068Au.A01 = null;
            c174068Au.A02 = null;
        }
        C64U c64u = ((C141146iw) c8Av).A01;
        if (c64u != null) {
            c64u.A00(C5LL.A02);
            C64W.A01(c64u);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C85L c85l = (C85L) c1gb;
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c85l.A01;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                Function1 function1 = this.A05;
                Function1 function12 = c85l.A05;
                if (function1 != null) {
                    if (!function1.equals(function12)) {
                        return false;
                    }
                } else if (function12 != null) {
                    return false;
                }
                String str = this.A03;
                String str2 = c85l.A03;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                String str3 = this.A04;
                String str4 = c85l.A04;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                C82W c82w = this.A02;
                C82W c82w2 = c85l.A02;
                if (c82w != null) {
                    if (!c82w.equals(c82w2)) {
                        return false;
                    }
                } else if (c82w2 != null) {
                    return false;
                }
                C08Q c08q = this.A06;
                C08Q c08q2 = c85l.A06;
                if (c08q != null) {
                    if (!c08q.equals(c08q2)) {
                        return false;
                    }
                } else if (c08q2 != null) {
                    return false;
                }
                if (this.A00 != c85l.A00) {
                    return false;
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
        return new C8Av(context, new C174068Au());
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C85L c85l = (C85L) c1gb;
        C85L c85l2 = (C85L) c1gb2;
        C82W c82w = c85l == null ? null : c85l.A02;
        C82W c82w2 = c85l2 != null ? c85l2.A02 : null;
        return (c82w == null || c82w2 == null) ? !C24750yX.areEqual(c82w, c82w2) : (C24750yX.areEqual(c82w.A06, c82w2.A06) && C24750yX.areEqual(c82w.A04, c82w2.A04) && c82w.A0A == c82w2.A0A && c82w.A01 == c82w2.A01 && C24750yX.areEqual(c82w.A03, c82w2.A03)) ? false : true;
    }
}
