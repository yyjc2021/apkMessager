package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pz */
/* loaded from: classes5.dex */
public final class C197069Pz extends AbstractC63432tz {
    public static final CallerContext A0G = CallerContext.A0B("InAppNotificationComponentSpec");
    public static final ImmutableList A0H = ImmutableList.m410of();

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Uri A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC45771zl A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A09;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    public C197069Pz() {
        super("InAppNotificationComponent");
        this.A0A = A0H;
    }

    public static C9Ih A05(C41681s6 c41681s6) {
        C197069Pz c197069Pz = new C197069Pz();
        C9Ih c9Ih = new C9Ih(c197069Pz, c41681s6, 0, 0);
        c9Ih.A03 = new String[]{"colorScheme", "fbUserSession", "titleText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9Ih.A02 = bitSetA1D;
        c9Ih.A01 = c197069Pz;
        c9Ih.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9Ih;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        switch (c89744Gn.A01) {
            case -1351902487:
                C4AQ c4aq = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C197069Pz) c4aq).A03;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 494443983:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C197069Pz) c4aq2).A04;
                break;
            case 779479901:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C197069Pz) c4aq3).A05;
                break;
            default:
                return null;
        }
        if (onClickListener != null) {
            onClickListener.onClick(view);
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x006c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C1GB c1gb;
        C1GB c1gbA2N;
        C1GB c1gbA2N2;
        AnonymousClass271 anonymousClass271;
        FbUserSession fbUserSession = this.A06;
        CharSequence charSequence = this.A0C;
        MigColorScheme migColorScheme = this.A09;
        ImmutableList immutableList = this.A0A;
        Uri uri = this.A02;
        CharSequence charSequence2 = this.A0B;
        EnumC34131dQ enumC34131dQ = this.A07;
        EnumC45771zl enumC45771zl = this.A08;
        String str = this.A0D;
        String str2 = this.A0E;
        int iB7P = this.A01;
        int i = this.A00;
        boolean z2 = this.A0F;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, immutableList);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        if ((immutableList.isEmpty() ? 1 : 0) + (AnonymousClass001.A1T(uri) ? 1 : 0) + (AnonymousClass001.A1T(enumC34131dQ) ? 1 : 0) < 2) {
            throw AnonymousClass001.A0P("Only one of actors, icon and image can be set");
        }
        if (immutableList.isEmpty() && ((charSequence2 == null || charSequence2.length() == 0) && enumC34131dQ == null && str == null && str2 == null && i == 0)) {
            z = true;
            if (z2) {
            }
        } else {
            z = false;
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA01.A1t(anonymousClass277, 12.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c26uA01.A1t(anonymousClass2772, 12.0f);
        c26uA01.A1t(AnonymousClass277.LEFT, 16.0f);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.RIGHT;
        c26uA01.A1t(anonymousClass2773, 16.0f);
        c26uA01.A0g(56.0f);
        c26uA01.A2V();
        c26uA01.A2L(charSequence);
        AbstractC165607oQ.A1N(c26uA01, c41681s6, C197069Pz.class, "InAppNotificationComponent");
        Context contextA00 = C41681s6.A00(c41681s6);
        int iBIn = migColorScheme.BIn();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(contextA00.getResources().getDimensionPixelSize(2132344901));
        gradientDrawable.setColor(iBIn);
        c26uA01.A1Q(gradientDrawable);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        C1GB c33q = null;
        if (!immutableList.isEmpty()) {
            C53292Zf c53292Zf = AbstractC53282Ze.A06;
            C24750yX.A0D(c53292Zf);
            C29Y c29y = C29X.A02;
            C29X c29xA00 = C61682qx.A00(null, C0RG.A0F, 0, AbstractC480029j.A03(new C479229a(c41681s6)));
            ImmutableList immutableListM410of = ImmutableList.m410of();
            EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
            EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
            c33q = new C33Q(fbUserSession, null, c29xA00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableList, immutableListM410of, 0, false, false);
        }
        anonymousClass273A01.A2P(c33q);
        if (uri == null) {
            c1gb = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2P(uri);
            c53eA06.A2T(A0G);
            c53eA06.A1A(C01882._name_removed__res_0x7f19001a);
            c53eA06.A1K(C01882._name_removed__res_0x7f19001a);
            c53eA06.A1z(anonymousClass2773, C01882._name_removed__res_0x7f19001b);
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            AbstractC165607oQ.A1J(c53gA0Q, AbstractC165627oS.A02(contextA00));
            AbstractC165617oR.A18(c53eA06, c53gA0Q);
            c53eA06.A0D();
            c1gb = c53eA06.A00;
        }
        anonymousClass273A01.A2P(c1gb);
        if (enumC34131dQ != null) {
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            if (enumC45771zl == null) {
                enumC45771zl = EnumC45771zl.SIZE_32;
            }
            c2ggA05.A2S(c45761zkA0O.A05(enumC34131dQ, enumC45771zl));
            if (iB7P == 0) {
                iB7P = migColorScheme.B7P();
            }
            c2ggA05.A2P(iB7P);
            c2ggA05.A1z(anonymousClass2773, 2132344837);
            if (i != 0) {
                c2ggA05.A16(i);
                c2ggA05.A1P(2132344832);
            }
            c2ggA05.A0D();
            c1gbA2N = c2ggA05.A00;
        } else if (i != 0) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2R(i);
            c49312FhA05.A1A(C01882._name_removed__res_0x7f190015);
            c49312FhA05.A1K(C01882._name_removed__res_0x7f190015);
            c49312FhA05.A1L(C01882._name_removed__res_0x7f19000e);
            c1gbA2N = c49312FhA05.A2N();
        } else {
            c1gbA2N = null;
        }
        anonymousClass273A01.A2P(c1gbA2N);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Y(1.0f);
        ((AbstractC88894Cm) c26uA012).A00.A0J().A05(0.0f);
        C29T c29t = C29T.A03;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = z ? Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_NORMAL;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA012.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, charSequence, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        anonymousClass273A01.A2P(AbstractC165607oQ.A0X(c26uA012, charSequence2 != null ? new C2H1(Layout.Alignment.ALIGN_NORMAL, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A04, migColorScheme, null, charSequence2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false) : null));
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        if (str == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            C89744Gn c89744GnA0E = c41681s6.A0E(C197069Pz.class, "InAppNotificationComponent", 494443983);
            C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
            c22765ArHA05.A0K();
            ((AbstractC88894Cm) c22765ArHA05).A00.A0J().A05(0.0f);
            c22765ArHA05.A0u(4.0f);
            c22765ArHA05.A2T(str);
            c22765ArHA05.A2R(migColorScheme);
            c22765ArHA05.A1a(c89744GnA0E);
            anonymousClass273A012.A2P(c22765ArHA05.A2N());
            C89744Gn c89744GnA0E2 = c41681s6.A0E(C197069Pz.class, "InAppNotificationComponent", 779479901);
            if (str2 == null) {
                c1gbA2N2 = null;
            } else {
                C22765ArH c22765ArHA052 = C22766ArI.A05(c41681s6);
                c22765ArHA052.A0K();
                ((AbstractC88894Cm) c22765ArHA052).A00.A0J().A05(0.0f);
                c22765ArHA052.A0u(4.0f);
                c22765ArHA052.A2T(str2);
                c22765ArHA052.A2R(migColorScheme);
                c22765ArHA052.A1a(c89744GnA0E2);
                c1gbA2N2 = c22765ArHA052.A2N();
            }
            anonymousClass273A012.A2P(c1gbA2N2);
            anonymousClass273A012.A1s(anonymousClass277, 12.0f);
            anonymousClass273A012.A1s(anonymousClass2772, 4.0f);
            anonymousClass271 = anonymousClass273A012.A00;
        }
        return AbstractC165607oQ.A0X(c26uA01, anonymousClass271);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0A, this.A09, this.A06, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A07, this.A08, this.A02, Boolean.valueOf(this.A0F), this.A03, this.A0D, this.A04, this.A0E, this.A05, this.A0B, this.A0C, C18N.A0g()};
    }
}
