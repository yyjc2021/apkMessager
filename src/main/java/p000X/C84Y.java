package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.84Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84Y extends AbstractC63432tz {
    public static final CallerContext A0E = CallerContext.A0B("MigXmaImageMediaSpec");

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C4ZN A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Float A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Function1 A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    public C84Y() {
        super("MigXmaImageMedia");
        this.A00 = 0.0f;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass271 anonymousClass271;
        AnonymousClass271 anonymousClass271A00;
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A06;
        float f = this.A00;
        Uri uri = this.A01;
        Uri uri2 = this.A02;
        String str = this.A09;
        EnumC34131dQ enumC34131dQ = this.A04;
        C4ZN c4zn = this.A05;
        boolean z = this.A0D;
        Map map = this.A0A;
        Float f2 = this.A07;
        Function1 function1 = this.A0B;
        String str2 = this.A08;
        boolean z2 = this.A0C;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        C272118f.A01(67539);
        boolean zA01 = AnonymousClass831.A01(fbUserSession);
        C4ZN c131706Hy = new C131706Hy(null, new C1726584m(), f2 != null ? f2.floatValue() : 0.0f, migColorScheme.CsG(new C2O6(251658240, 251658240)));
        if (enumC34131dQ != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A27("icon_branding_overlay_on_media");
            anonymousClass273A01.A0R();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            C18O.A13(anonymousClass273A01, enumC45451zD, anonymousClass277);
            AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
            c2ggA05.A2P(migColorScheme.BOc());
            c2ggA05.A0p(32.0f);
            c2ggA05.A0a(32.0f);
            c2ggA05.A0D();
            anonymousClass273A01.A2P(c2ggA05.A00);
            anonymousClass271 = anonymousClass273A01.A00;
        } else {
            anonymousClass271 = null;
        }
        if (uri2 != null) {
            if (!zA01 || f2 == null) {
                c131706Hy = c4zn;
            }
            anonymousClass271A00 = AbstractC1726684n.A00(uri2, new AbstractC36459HTy() { // from class: X.9Cw
                @Override // p000X.AbstractC36459HTy, p000X.InterfaceC60151UAv
                public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
                    C6F9 c6f9;
                    if (!(drawable instanceof C6F9) || (c6f9 = (C6F9) drawable) == null) {
                        return;
                    }
                    c6f9.start();
                }
            }, c131706Hy, anonymousClass271, c41681s6, str2, map, function1, f, z, z2);
        } else if (uri != null) {
            if (!zA01 || f2 == null) {
                c131706Hy = c4zn;
            }
            anonymousClass271A00 = AbstractC1726684n.A00(uri, null, c131706Hy, anonymousClass271, c41681s6, str2, map, function1, f, z, z2);
        } else {
            if (str == null) {
                return null;
            }
            Uri uri3 = str.length() > 0 ? Uri.parse(str) : null;
            if (!zA01 || f2 == null) {
                c131706Hy = c4zn;
            }
            anonymousClass271A00 = AbstractC1726684n.A00(uri3, null, c131706Hy, anonymousClass271, c41681s6, str2, map, function1, f, z, z2);
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A15(migColorScheme.Az7());
        anonymousClass273A012.A0Y(1.0f);
        anonymousClass273A012.A2P(anonymousClass271A00);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A25(C2GD.ABSOLUTE);
        anonymousClass273A013.A0b(100.0f);
        anonymousClass273A013.A0q(100.0f);
        anonymousClass273A013.A15(migColorScheme.CsG(new C2O6(83886080, 352321535)));
        anonymousClass273A012.A2P(anonymousClass273A013.A00);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A06, this.A03, this.A05, null, this.A01, this.A0A, Float.valueOf(this.A00), this.A04, this.A08, this.A0B, this.A02, this.A09, Boolean.valueOf(this.A0C), Boolean.valueOf(this.A0D)};
    }
}
