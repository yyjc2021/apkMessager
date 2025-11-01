package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.86y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1732386y extends AbstractC63432tz {
    public static final CallerContext A0C = CallerContext.A0B("MigXmaTextWithIconSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29V A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C1732386y() {
        super("MigXmaTextWithIcon");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0042  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int iIntValue;
        C53F c53f;
        AnonymousClass271 anonymousClass271;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A04;
        C29T c29t = this.A03;
        C29V c29v = this.A02;
        CharSequence charSequence = this.A05;
        String str = this.A07;
        boolean z = this.A09;
        boolean z2 = this.A08;
        boolean z3 = this.A0B;
        Integer num = this.A06;
        boolean z4 = this.A0A;
        int i = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(c29t, 3);
        C24750yX.A0G(c29v, 4);
        AnonymousClass271 anonymousClass2712 = null;
        if (charSequence == null && str == null) {
            return null;
        }
        if (num != null) {
            iIntValue = num.intValue();
            if (iIntValue == 0) {
                anonymousClass271 = null;
            }
            if (charSequence != null) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A1o(C28u.CENTER);
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2v(false);
                c2heA05.A2p(migColorScheme);
                c2heA05.A2o(c29t);
                c2heA05.A2n(c29v);
                c2heA05.A2g(i);
                c2heA05.A2q(charSequence);
                if (z4) {
                    C2H9 c2h9 = c2heA05.A01;
                    c2h9.A05 = 4.0f;
                    c2h9.A04 = 0.5f;
                    c2h9.A0B = migColorScheme.CsG(EnumC84673wg.A03);
                }
                anonymousClass273A01.A2P(c2heA05.A2N());
                anonymousClass2712 = anonymousClass273A01.A00;
            }
            String str2 = anonymousClass271 != null ? "show_xma_text_caption_without_profile_icon" : anonymousClass2712 == null ? "null_xma_text_caption_with_profile_icon" : "show_xma_text_caption_with_profile_icon";
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0Y(1.0f);
            anonymousClass273A012.A27(str2);
            AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
            if (z2) {
                anonymousClass273A013.A2P(anonymousClass271);
                anonymousClass273A013.A2P(anonymousClass2712);
            } else {
                anonymousClass273A013.A2P(anonymousClass2712);
                anonymousClass273A013.A2P(anonymousClass271);
            }
            anonymousClass273A012.A2O(anonymousClass273A013);
            return anonymousClass273A012.A00;
        }
        iIntValue = 16;
        if (str != null) {
            AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
            float f = iIntValue;
            anonymousClass273A014.A0a(f);
            anonymousClass273A014.A0p(f);
            anonymousClass273A014.A1s(AnonymousClass277.END, EnumC45451zD.A09.A00());
            AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
            C53E c53eA06 = C53C.A06(c41681s6);
            if (z) {
                C53G c53gA00 = C53T.A00(C53F.A0P);
                c53gA00.A05 = new PorterDuffColorFilter(z3 ? migColorScheme.BOc() : migColorScheme.BCT(), PorterDuff.Mode.SRC_IN);
                c53f = new C53F(c53gA00);
            } else {
                c53f = null;
            }
            c53eA06.A2R(c53f);
            c53eA06.A2T(A0C);
            c53eA06.A2S(C5LL.A02(str, null));
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c53eA06.A0D();
            }
            anonymousClass273A015.A2P(c53eA06.A00);
            anonymousClass273A014.A2P(anonymousClass273A015.A00);
            anonymousClass271 = anonymousClass273A014.A00;
        }
        if (charSequence != null) {
        }
        if (anonymousClass271 != null) {
        }
        AnonymousClass273 anonymousClass273A0122 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A0122.A0Y(1.0f);
        anonymousClass273A0122.A27(str2);
        AnonymousClass273 anonymousClass273A0132 = AbstractC474926y.A01(c41681s6, null);
        if (z2) {
        }
        anonymousClass273A0122.A2O(anonymousClass273A0132);
        return anonymousClass273A0122.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A08), this.A04, Boolean.valueOf(this.A09), this.A01, Boolean.valueOf(this.A0A), this.A06, Integer.valueOf(this.A00), this.A02, this.A03, this.A07, Boolean.valueOf(this.A0B), this.A05};
    }
}
