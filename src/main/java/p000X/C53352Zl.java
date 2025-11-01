package p000X;

import android.content.Context;
import android.graphics.Path;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.user.model.UserKey;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

@Deprecated
/* renamed from: X.2Zl */
/* loaded from: classes2.dex */
public final class C53352Zl extends AbstractC63432tz {
    public static final CallerContext A0J = CallerContext.A0B("MigProfileImageSpec");
    public static final C53292Zf A0K = AbstractC53282Ze.A0A;
    public static final EnumC53302Zg A0L;
    public static final EnumC53302Zg A0M;
    public static final EnumC53342Zk A0N;
    public static final EnumC53342Zk A0O;
    public static final ImmutableList A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C45441zC A02;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC75843di A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C53292Zf A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53302Zg A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC53342Zk A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PicSquare A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC76023eN A0C;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0D;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;

    static {
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        A0N = enumC53342Zk;
        A0O = enumC53342Zk;
        A0P = ImmutableList.m410of();
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        A0M = enumC53302Zg;
        A0L = enumC53302Zg;
    }

    public C53352Zl() {
        super("MigProfileImage");
        this.A08 = A0N;
        this.A0D = A0P;
        this.A05 = A0K;
        this.A06 = A0L;
        this.A00 = 0;
        this.A09 = A0O;
        this.A07 = A0M;
    }

    public static int A05(C53292Zf c53292Zf, MigColorScheme migColorScheme) {
        int i;
        boolean zEquals = c53292Zf.equals(AbstractC53282Ze.A06);
        C33291be c33291be = new C33291be();
        if (zEquals) {
            c33291be.A00 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_24_dark);
            i = C01892.msgr_ic_placeholder_woman_24;
        } else {
            c33291be.A00 = Integer.valueOf(C01892.msgr_ic_placeholder_woman_38_dark);
            i = C01892.msgr_ic_placeholder_woman_38;
        }
        c33291be.A01 = Integer.valueOf(i);
        return ((Number) migColorScheme.CsK(c33291be.A00())).intValue();
    }

    public static C53362Zm A06(C41681s6 c41681s6) {
        return new C53362Zm(c41681s6, new C53352Zl());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5GI c5giA2N;
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A0E;
        MigColorScheme migColorScheme = this.A0A;
        ImmutableList immutableList2 = this.A0D;
        C53292Zf c53292Zf = this.A05;
        EnumC53342Zk enumC53342Zk = this.A08;
        int i = this.A00;
        InterfaceC75843di interfaceC75843di = this.A04;
        String str = this.A0G;
        InterfaceC76023eN interfaceC76023eN = this.A0C;
        PicSquare picSquare = this.A0B;
        C89744Gn c89744Gn = this.A03;
        C45441zC c45441zC = this.A02;
        EnumC53302Zg enumC53302Zg = this.A07;
        EnumC53302Zg enumC53302Zg2 = this.A06;
        EnumC53342Zk enumC53342Zk2 = this.A09;
        CharSequence charSequence = this.A0F;
        boolean z = this.A0I;
        boolean z2 = this.A0H;
        C53372Zn c53372Zn = (C53372Zn) AbstractC272018e.A05(67736);
        int size = immutableList.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
            c53402ZqA05.A2P(fbUserSession);
            c53402ZqA05.A2S((UserKey) immutableList.get(0));
            String str2 = (String) AbstractC53412Zr.A08(immutableList2, 0);
            C53382Zo c53382Zo = c53402ZqA05.A01;
            c53382Zo.A0G = str2;
            c53402ZqA05.A2Q(c53292Zf);
            c53382Zo.A07 = enumC53342Zk;
            c53382Zo.A02 = c45441zC;
            c53382Zo.A00 = i;
            c53402ZqA05.A2R(migColorScheme);
            c53382Zo.A04 = interfaceC75843di;
            c53382Zo.A0F = str;
            c53382Zo.A08 = enumC53342Zk2;
            c53382Zo.A0D = interfaceC76023eN;
            c53382Zo.A06 = enumC53302Zg2;
            c53382Zo.A03 = c89744Gn;
            c53382Zo.A0C = picSquare;
            c53382Zo.A0E = charSequence;
            c53382Zo.A0I = z;
            c53382Zo.A0H = z2;
            return c53402ZqA05.A2N();
        }
        UserKey userKey = (UserKey) immutableList.get(0);
        String str3 = (String) AbstractC53412Zr.A08(immutableList2, 0);
        UserKey userKey2 = (UserKey) immutableList.get(1);
        String str4 = (String) AbstractC53412Zr.A08(immutableList2, 1);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        int i2 = c53292Zf.A06;
        float f = i2;
        c26uA01.A0p(f);
        c26uA01.A0a(f);
        C53482Zy c53482ZyA05 = C53462Zw.A05(c41681s6, 0);
        c53482ZyA05.A2P(AbstractC53492Zz.A00(userKey2, null, interfaceC76023eN, str4, A05(c53292Zf, migColorScheme)));
        Context context = c41681s6.A0C;
        Path pathA00 = AbstractC53432Zt.A00(context, c53292Zf, enumC53302Zg);
        C53462Zw c53462Zw = c53482ZyA05.A01;
        c53462Zw.A07 = pathA00;
        c53462Zw.A0E = str;
        float f2 = c53292Zf.A09;
        c53462Zw.A05 = C0CS.A00(context, f2);
        EnumC53562a6 enumC53562a6 = EnumC53562a6.TWO_LETTER;
        c53462Zw.A0D = enumC53562a6;
        c53462Zw.A06 = migColorScheme.BCT();
        float f3 = c53292Zf.A07;
        c53462Zw.A01 = C0CS.A00(context, f3);
        C2I4 c2i4 = C2I4.A02;
        c53462Zw.A08 = c2i4.A00(context);
        C2GD c2gd = C2GD.ABSOLUTE;
        c53482ZyA05.A25(c2gd);
        c53482ZyA05.A1v(AnonymousClass277.END, 0.0f);
        c53482ZyA05.A1v(AnonymousClass277.TOP, 0.0f);
        CallerContext callerContext = A0J;
        c53462Zw.A0A = callerContext;
        c53482ZyA05.A28("android.view.View");
        c26uA01.A2P(c53482ZyA05.A2N());
        C53482Zy c53482ZyA052 = C53462Zw.A05(c41681s6, 0);
        c53482ZyA052.A2P(AbstractC53492Zz.A00(userKey, null, interfaceC76023eN, str3, A05(c53292Zf, migColorScheme)));
        C53462Zw c53462Zw2 = c53482ZyA052.A01;
        c53462Zw2.A0E = str;
        c53462Zw2.A0F = true;
        c53462Zw2.A05 = C0CS.A00(context, f2);
        c53462Zw2.A0D = enumC53562a6;
        c53462Zw2.A06 = migColorScheme.BCT();
        c53462Zw2.A01 = C0CS.A00(context, f3);
        c53462Zw2.A08 = c2i4.A00(context);
        c53482ZyA052.A25(c2gd);
        c53482ZyA052.A1v(AnonymousClass277.START, 0.0f);
        c53482ZyA052.A1v(AnonymousClass277.BOTTOM, 0.0f);
        c53462Zw2.A0A = callerContext;
        c53482ZyA052.A28("android.view.View");
        c26uA01.A2P(c53482ZyA052.A2N());
        if (enumC53342Zk == EnumC53342Zk.A0G) {
            c5giA2N = null;
        } else {
            C5GJ c5gjA05 = C5GI.A05(c41681s6);
            c5gjA05.A2S(fbUserSession);
            c5gjA05.A2R(i2);
            c5gjA05.A2Q(c53292Zf.A05);
            c5gjA05.A2P(c53292Zf.A00);
            c5gjA05.A2T(enumC53342Zk);
            c5gjA05.A2U(migColorScheme);
            c5gjA05.A01.A07 = c53372Zn.A00(fbUserSession, immutableList);
            c5giA2N = c5gjA05.A2N();
        }
        c26uA01.A2P(c5giA2N);
        c26uA01.A1a(c89744Gn);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (str3 != null && str3.length() != 0) {
            builder.add((Object) str3);
            builder.add((Object) str4);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        String strA00 = AbstractC53572a7.A00(context, enumC53342Zk, immutableListBuild, charSequence, z, z2);
        if (!strA00.isEmpty()) {
            c26uA01.A2L(strA00);
        }
        c26uA01.A28(c89744Gn != null ? "android.widget.ImageView" : "android.view.View");
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A08, this.A0G, this.A0A, this.A0F, this.A04, this.A0D, Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), this.A01, this.A0B, this.A05, this.A03, this.A06, this.A0C, Integer.valueOf(this.A00), this.A09, this.A07, this.A0E};
    }
}
