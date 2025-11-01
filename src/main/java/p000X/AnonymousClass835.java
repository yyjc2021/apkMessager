package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.DarkColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;

/* renamed from: X.835 */
/* loaded from: classes5.dex */
public final class AnonymousClass835 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C186418px A05;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A06;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A07;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A08;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A09;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0A;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29V A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29V A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29T A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C83K A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AnonymousClass834 A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C183098jX A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C83N A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Float A0Q;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0R;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0T;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0U;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Map A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;
    public static final AnonymousClass836 A0i = new AnonymousClass836();
    public static final C29T A0h = C29T.A03;
    public static final C29V A0f = C29V.A09;
    public static final C29V A0g = C29V.A0B;
    public static final C273418w A0e = C273518x.A00(67539);

    public AnonymousClass835() {
        super("MigXmaTemplate");
        this.A0Y = true;
        this.A01 = Integer.MAX_VALUE;
        this.A0C = A0g;
        this.A03 = Integer.MAX_VALUE;
        this.A0D = A0f;
        this.A04 = Integer.MAX_VALUE;
        this.A0E = A0h;
    }

    public static AnonymousClass837 A05(C41681s6 c41681s6) {
        return new AnonymousClass837(c41681s6, new AnonymousClass835());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:205:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x044b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C26T c26t;
        C1GB c1gbA2N;
        C26T c26tA00;
        CharSequence string;
        AnonymousClass271 anonymousClass271;
        C26T c26t2;
        C1GB c1gbA2N2;
        EnumC34131dQ enumC34131dQ;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C83D c83d = (C83D) anonymousClass260A0I.A00();
        MigColorScheme migColorScheme = this.A0G;
        Integer num = this.A0R;
        CharSequence charSequence = this.A0P;
        CharSequence charSequence2 = this.A0L;
        int i3 = this.A00;
        CharSequence charSequence3 = this.A0O;
        String str = this.A0S;
        C83K c83k = this.A0F;
        AnonymousClass834 anonymousClass834 = this.A0H;
        List<AnonymousClass834> listBuild = this.A0V;
        boolean z = this.A0Y;
        C1GB c1gb = this.A0B;
        C1GB c1gb2 = this.A09;
        C1GB c1gb3 = this.A0A;
        C1GB c1gb4 = this.A07;
        C1GB c1gb5 = this.A08;
        C1GB c1gb6 = this.A06;
        C186418px c186418px = this.A05;
        int i4 = this.A04;
        int i5 = this.A01;
        int i6 = this.A03;
        boolean z2 = this.A0X;
        C29T c29t = this.A0E;
        C29V c29v = this.A0D;
        C29V c29v2 = this.A0C;
        CharSequence charSequence4 = this.A0M;
        CharSequence charSequence5 = this.A0N;
        Map map = this.A0W;
        boolean z3 = this.A0a;
        boolean z4 = this.A0c;
        boolean z5 = this.A0d;
        boolean z6 = this.A0b;
        int iAz7 = this.A02;
        String str2 = this.A0T;
        String str3 = this.A0U;
        Float f = this.A0Q;
        boolean z7 = this.A0Z;
        CharSequence charSequence6 = this.A0K;
        C83N c83n = this.A0J;
        Map map2 = c83d.A00;
        C24750yX.A0G(migColorScheme, 3);
        if (c29t == null) {
            c29t = A0h;
        }
        if (c29v2 == null) {
            c29v2 = A0g;
        }
        if (c29v == null) {
            c29v = A0f;
        }
        AnonymousClass836 anonymousClass836 = A0i;
        Object obj = anonymousClass834;
        if (map2 != null) {
            Long lValueOf = Long.valueOf(anonymousClass834 != null ? anonymousClass834.A00 : 0L);
            obj = anonymousClass834;
            if (map2.containsKey(lValueOf)) {
                obj = map2.get(lValueOf);
            }
        }
        if (map2 != null && listBuild != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            for (AnonymousClass834 anonymousClass8342 : listBuild) {
                if (anonymousClass8342 != null) {
                    Object obj2 = map2.get(Long.valueOf(anonymousClass8342.A00));
                    if (obj2 != null) {
                        builder.add(obj2);
                    } else {
                        builder.add((Object) anonymousClass8342);
                    }
                }
            }
            listBuild = builder.build();
        }
        C83E c83e = new InterfaceC22121Ag3() { // from class: X.83E
            public C83E() {
            }

            @Override // p000X.InterfaceC22121Ag3
            public void AFH() {
                C41681s6 c41681s62 = c41681s6;
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(new C52122Sr(C18N.A1Z(), 1), "updateState:MigXmaTemplate.onClearAllCtaOverrides");
                }
            }

            @Override // p000X.InterfaceC22121Ag3
            public void CgK(AnonymousClass834 anonymousClass8343) {
                C41681s6 c41681s62 = c41681s6;
                long j = anonymousClass8343.A00;
                CharSequence charSequence7 = anonymousClass8343.A05;
                Object obj3 = anonymousClass8343.A06;
                InterfaceC22008Ae5 interfaceC22008Ae5 = anonymousClass8343.A04;
                AnonymousClass834 anonymousClass8344 = new AnonymousClass834(anonymousClass8343.A01, anonymousClass8343.A02, anonymousClass8343.A03, interfaceC22008Ae5, charSequence7, Long.valueOf(j), obj3, false);
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(new C52122Sr(new Object[]{anonymousClass8343, anonymousClass8344}, 0), "updateState:MigXmaTemplate.onOverrideCta");
                }
            }
        };
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Y(1.0f);
        int iAz72 = iAz7 != 0 ? iAz7 : migColorScheme.Az7();
        int iAbE = migColorScheme.AbE();
        if (iAz7 == 0) {
            iAz7 = migColorScheme.Az7();
        }
        c26uA01.A1Q(AbstractC50172Iv.A04(0.0f, iAz72, iAbE, iAz7));
        c26uA01.A2P(c1gb);
        C1GB c1gb7 = c1gb2;
        if ((c1gb3 != null && z4) || z5) {
            c1gb7 = null;
        }
        c26uA01.A2P(c1gb7);
        if (c1gb3 != null) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A15(0);
            anonymousClass273A01.A0n(0.9f);
            anonymousClass273A01.A0o(1.0f);
            anonymousClass273A01.A1l(new C49332Fj(new C186618qK(c41681s6, 45)));
            anonymousClass273A01.A1f(new C49332Fj(new C186618qK(c41681s6, 46)));
            anonymousClass273A01.A2P(c1gb3);
            AnonymousClass271 anonymousClass2712 = anonymousClass273A01.A00;
            C1GB c1gb8 = null;
            if (anonymousClass2712 != null) {
                if (z4) {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    if (str3 != null) {
                        switch (str3.hashCode()) {
                            case -1523187131:
                                if (str3.equals("MESSENGER_ICON")) {
                                    enumC34131dQ = EnumC34131dQ.A0R;
                                    C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A012.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A012.A0q(100.0f);
                                    anonymousClass273A012.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A012.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A012.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A012.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA05 = C2GF.A05(c41681s6);
                                    c2ggA05.A2S(c45761zk.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA05.A2P(migColorScheme.BOc());
                                    c2ggA05.A0p(32.0f);
                                    c2ggA05.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                        c2ggA05.A0D();
                                    }
                                    anonymousClass273A012.A2P(c2ggA05.A00);
                                    anonymousClass271 = anonymousClass273A012.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            case -1146318996:
                                if (str3.equals("MULTI_PHOTO")) {
                                    enumC34131dQ = EnumC34131dQ.A5f;
                                    C45761zk c45761zk2 = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A0122 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A0122.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A0122.A0q(100.0f);
                                    anonymousClass273A0122.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A0122.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A0122.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A0122.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA052 = C2GF.A05(c41681s6);
                                    c2ggA052.A2S(c45761zk2.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA052.A2P(migColorScheme.BOc());
                                    c2ggA052.A0p(32.0f);
                                    c2ggA052.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    anonymousClass273A0122.A2P(c2ggA052.A00);
                                    anonymousClass271 = anonymousClass273A0122.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            case -792346362:
                                if (str3.equals("INSTAGRAM_ICON")) {
                                    enumC34131dQ = EnumC34131dQ.A0N;
                                    C45761zk c45761zk22 = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A01222 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A01222.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A01222.A0q(100.0f);
                                    anonymousClass273A01222.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A01222.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A01222.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A01222.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA0522 = C2GF.A05(c41681s6);
                                    c2ggA0522.A2S(c45761zk22.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA0522.A2P(migColorScheme.BOc());
                                    c2ggA0522.A0p(32.0f);
                                    c2ggA0522.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    anonymousClass273A01222.A2P(c2ggA0522.A00);
                                    anonymousClass271 = anonymousClass273A01222.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            case 2337004:
                                if (str3.equals("LIVE")) {
                                    enumC34131dQ = EnumC34131dQ.A4l;
                                    C45761zk c45761zk222 = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A012222 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A012222.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A012222.A0q(100.0f);
                                    anonymousClass273A012222.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A012222.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A012222.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A012222.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA05222 = C2GF.A05(c41681s6);
                                    c2ggA05222.A2S(c45761zk222.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA05222.A2P(migColorScheme.BOc());
                                    c2ggA05222.A0p(32.0f);
                                    c2ggA05222.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    anonymousClass273A012222.A2P(c2ggA05222.A00);
                                    anonymousClass271 = anonymousClass273A012222.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            case 81665115:
                                if (str3.equals("VIDEO")) {
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                    if (mobileConfigUnsafeContext.AxI(36602630421027188L) == 1) {
                                        enumC34131dQ = EnumC34131dQ.A7r;
                                    } else if (mobileConfigUnsafeContext.AxI(36602630421027188L) != 2) {
                                        enumC34131dQ = EnumC34131dQ.A7p;
                                    }
                                    C45761zk c45761zk2222 = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A0122222 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A0122222.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A0122222.A0q(100.0f);
                                    anonymousClass273A0122222.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A0122222.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A0122222.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A0122222.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA052222 = C2GF.A05(c41681s6);
                                    c2ggA052222.A2S(c45761zk2222.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA052222.A2P(migColorScheme.BOc());
                                    c2ggA052222.A0p(32.0f);
                                    c2ggA052222.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    anonymousClass273A0122222.A2P(c2ggA052222.A00);
                                    anonymousClass271 = anonymousClass273A0122222.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            case 2097282943:
                                if (str3.equals("REELS_ICON")) {
                                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                    if (mobileConfigUnsafeContext2.AxI(36602630421027188L) != 1) {
                                        if (mobileConfigUnsafeContext2.AxI(36602630421027188L) != 2) {
                                            enumC34131dQ = EnumC34131dQ.A0P;
                                        }
                                    }
                                    C45761zk c45761zk22222 = (C45761zk) C272118f.A01(16710);
                                    AnonymousClass273 anonymousClass273A01222222 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A01222222.A27("icon_branding_overlay_on_media_in_mig_xma_template");
                                    anonymousClass273A01222222.A0q(100.0f);
                                    anonymousClass273A01222222.A2S(EnumC49622Gn.FLEX_END);
                                    anonymousClass273A01222222.A25(C2GD.ABSOLUTE);
                                    anonymousClass273A01222222.A1t(AnonymousClass277.END, 6.0f);
                                    anonymousClass273A01222222.A1s(AnonymousClass277.TOP, 8.0f);
                                    C2GG c2ggA0522222 = C2GF.A05(c41681s6);
                                    c2ggA0522222.A2S(c45761zk22222.A05(enumC34131dQ, EnumC45771zl.SIZE_32));
                                    c2ggA0522222.A2P(migColorScheme.BOc());
                                    c2ggA0522222.A0p(32.0f);
                                    c2ggA0522222.A0a(32.0f);
                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                    }
                                    anonymousClass273A01222222.A2P(c2ggA0522222.A00);
                                    anonymousClass271 = anonymousClass273A01222222.A00;
                                    break;
                                }
                                anonymousClass271 = null;
                                break;
                            default:
                                anonymousClass271 = null;
                                break;
                        }
                        C62O c62o = new C62O(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.argb(100, 0, 0, 0), Color.argb(0, 0, 0, 0)});
                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                        c26uA012.A0q(100.0f);
                        c26uA012.A0Y(1.0f);
                        c26uA012.A1Q(c62o);
                        c26uA012.A25(C2GD.ABSOLUTE);
                        c26uA012.A1o(C28u.FLEX_START);
                        c26uA012.A2P(c1gb2);
                        c26t2 = c26uA012.A00;
                    }
                } else {
                    anonymousClass271 = null;
                    c26t2 = null;
                }
                if (z6) {
                    C62O c62o2 = new C62O(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.argb(100, 0, 0, 0), Color.argb(0, 0, 0, 0)});
                    DarkColorScheme darkColorScheme = DarkColorScheme.A00;
                    if (darkColorScheme == null) {
                        darkColorScheme = new DarkColorScheme();
                        DarkColorScheme.A00 = darkColorScheme;
                    }
                    if (str != null && str.length() != 0) {
                        c1gbA2N2 = new C83F(fbUserSessionA06, migColorScheme, str, map, AbstractC81593qX.A02(32.0f), z3, z7);
                    } else if (c83k != null) {
                        C140516hm c140516hmA05 = C140506hl.A05(c41681s6);
                        c140516hmA05.A2P(fbUserSessionA06);
                        c140516hmA05.A2R(migColorScheme);
                        c140516hmA05.A2Q(c83k);
                        c1gbA2N2 = c140516hmA05.A2N();
                    } else {
                        c1gbA2N2 = null;
                    }
                    C26T c26tA002 = AnonymousClass836.A00(fbUserSessionA06, c186418px, c1gb2, c1gbA2N2, c1gb4, c1gb5, c1gb6, c41681s6, c29v, c29v, c29v, c29t, darkColorScheme, c83e, c83n, anonymousClass836, charSequence, charSequence2, charSequence3, null, null, num, str2, listBuild, i3, i4, i5, i6, true, z5, false);
                    C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                    c26uA013.A0q(100.0f);
                    c26uA013.A0Y(1.0f);
                    c26uA013.A1Q((num == null || num.intValue() != 0) ? c62o2 : null);
                    c26uA013.A25(C2GD.ABSOLUTE);
                    c26uA013.A1o(C28u.FLEX_END);
                    c26uA013.A2P(c26tA002);
                    c1gb8 = c26uA013.A00;
                }
                C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                C26u c26uA015 = C26D.A01(c41681s6, null, 0);
                c26uA015.A2P(anonymousClass2712);
                c26uA015.A2P(c26t2);
                c26uA015.A2P(anonymousClass271);
                c26uA015.A2S(EnumC49622Gn.FLEX_START);
                c26uA014.A2O(c26uA015);
                c26uA014.A2P(c1gb8);
                c26uA014.A2S(EnumC49622Gn.FLEX_END);
                c26t = c26uA014.A00;
            } else {
                c26t = null;
            }
        }
        c26uA01.A2P(c26t);
        if (c1gb3 == null || !z6) {
            if (str != null && str.length() != 0) {
                c1gbA2N = new C83F(fbUserSessionA06, migColorScheme, str, map, AbstractC81593qX.A02(32.0f), z3, z7);
            } else if (c83k != null) {
                C140516hm c140516hmA052 = C140506hl.A05(c41681s6);
                c140516hmA052.A2P(fbUserSessionA06);
                c140516hmA052.A2R(migColorScheme);
                c140516hmA052.A2Q(c83k);
                c1gbA2N = c140516hmA052.A2N();
            } else {
                c1gbA2N = null;
            }
            A0e.A00.get();
            c26tA00 = AnonymousClass836.A00(fbUserSessionA06, c186418px, c1gb2, c1gbA2N, c1gb4, c1gb5, c1gb6, c41681s6, c29v, c29v2, AnonymousClass831.A00(fbUserSessionA06) ? c29v2 : C29V.A0B, c29t, migColorScheme, c83e, c83n, anonymousClass836, charSequence, charSequence2, charSequence3, charSequence6, f, num, null, listBuild, i3, i4, i5, i6, z6, z5, z2);
        } else {
            c26tA00 = null;
        }
        c26uA01.A2P(c26tA00);
        c26uA01.A2E(obj != null);
        if (charSequence4 == null || charSequence4.length() == 0) {
            StringBuilder sb = new StringBuilder();
            AbstractC49542Gf.A08(charSequence, sb, false);
            AbstractC49542Gf.A08(charSequence3, sb, true);
            string = sb.toString();
            C24750yX.A0C(string);
        } else {
            string = charSequence4;
        }
        c26uA01.A2L(string);
        if (obj != null) {
            c26uA01.A1a(c41681s6.A06(C1GE.A03, AnonymousClass835.class, "MigXmaTemplate", new Object[]{obj, c83e}, z ? -1248872529 : 1927954519));
            c26uA01.A28("android.widget.Button");
            if (charSequence5 != null && charSequence5.length() != 0) {
                c26uA01.A1h(c41681s6.A08(AnonymousClass835.class, "MigXmaTemplate"));
            }
        }
        return c26uA01.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        CountDownTimer countDownTimer;
        switch (c89744Gn.A01) {
            case -1248872529:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                View view = ((C4b5) obj).A00;
                Object[] objArr = c89744Gn.A03;
                AnonymousClass834 anonymousClass834 = (AnonymousClass834) objArr[0];
                InterfaceC22121Ag3 interfaceC22121Ag3 = (InterfaceC22121Ag3) objArr[1];
                C24750yX.A0G(c41681s6, 0);
                AbstractC93764aE.A0j(1, view, anonymousClass834, interfaceC22121Ag3);
                Object tag = view.getTag(R.id._name_removed__res_0x7f0b0609);
                if (tag != null) {
                    if (tag instanceof CountDownTimer) {
                        ((CountDownTimer) tag).cancel();
                        countDownTimer = null;
                    }
                    return null;
                }
                final C207709tR c207709tR = new C207709tR(view, c41681s6, interfaceC22121Ag3, anonymousClass834);
                final long doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                countDownTimer = new CountDownTimer(doubleTapTimeout) { // from class: X.99W
                    {
                        super(doubleTapTimeout, doubleTapTimeout);
                    }

                    @Override // android.os.CountDownTimer
                    public void onFinish() {
                        C207709tR c207709tR2 = this.A00;
                        View view2 = c207709tR2.A00;
                        view2.setTag(R.id._name_removed__res_0x7f0b0609, null);
                        AnonymousClass834 anonymousClass8342 = c207709tR2.A03;
                        anonymousClass8342.A04.Bus(view2, c207709tR2.A01, c207709tR2.A02, anonymousClass8342);
                    }

                    @Override // android.os.CountDownTimer
                    public void onTick(long j) {
                    }
                };
                countDownTimer.start();
                view.setTag(R.id._name_removed__res_0x7f0b0609, countDownTimer);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C4AQ c4aq = c89744Gn.A00.A01;
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                CharSequence charSequence = ((AnonymousClass835) c4aq).A0N;
                AbstractC93764aE.A0k(2, view2, accessibilityNodeInfoCompat, c0u5);
                if (charSequence != null && charSequence.length() != 0) {
                    c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                    AbstractC165627oS.A1D(accessibilityNodeInfoCompat, charSequence);
                    return null;
                }
                return null;
            case 1927954519:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view3 = ((C4b5) obj).A00;
                Object[] objArr2 = c89744Gn.A03;
                AnonymousClass834 anonymousClass8342 = (AnonymousClass834) objArr2[0];
                InterfaceC22121Ag3 interfaceC22121Ag32 = (InterfaceC22121Ag3) objArr2[1];
                C24750yX.A0G(c41681s62, 0);
                AbstractC93764aE.A0j(1, view3, anonymousClass8342, interfaceC22121Ag32);
                anonymousClass8342.A04.Bus(view3, c41681s62, interfaceC22121Ag32, anonymousClass8342);
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C83D();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[41];
        System.arraycopy(new Object[]{Boolean.valueOf(this.A0a), Boolean.valueOf(this.A0b), Boolean.valueOf(this.A0c), Boolean.valueOf(this.A0d), this.A0O, this.A0C, Integer.valueOf(this.A03), this.A0P, this.A0D, Integer.valueOf(this.A04), this.A0Q, this.A0E, this.A0I, this.A0J}, C18O.A1X(new Object[]{Boolean.valueOf(this.A0X), this.A05, this.A0K, this.A06, this.A07, Boolean.valueOf(this.A0Y), this.A0L, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A0G, this.A0M, this.A0V, this.A0H, this.A0N, this.A0S, this.A08, this.A0F, this.A09, this.A0W, this.A0R, this.A0A, AbstractC93734aB.A10(), Integer.valueOf(this.A02), this.A0B, this.A0T, this.A0U, Boolean.valueOf(this.A0Z)}, objArr) ? 1 : 0, objArr, 27, 14);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        AnonymousClass835 anonymousClass835 = (AnonymousClass835) super.makeShallowCopy();
        C1GB c1gb = anonymousClass835.A06;
        anonymousClass835.A06 = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = anonymousClass835.A07;
        anonymousClass835.A07 = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = anonymousClass835.A08;
        anonymousClass835.A08 = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        C1GB c1gb4 = anonymousClass835.A09;
        anonymousClass835.A09 = c1gb4 != null ? c1gb4.makeShallowCopy() : null;
        C1GB c1gb5 = anonymousClass835.A0A;
        anonymousClass835.A0A = c1gb5 != null ? c1gb5.makeShallowCopy() : null;
        C1GB c1gb6 = anonymousClass835.A0B;
        anonymousClass835.A0B = c1gb6 != null ? c1gb6.makeShallowCopy() : null;
        return anonymousClass835;
    }
}
