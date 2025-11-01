package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.protocol.AuthIdentifyUserResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: X.Exn */
/* loaded from: classes7.dex */
public final class C32027Exn extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AuthIdentifyUserResult A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33705FuC A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;
    public static final int A06 = EnumC45451zD.A06.A00();
    public static final int A04 = AbstractC22353AkE.A02();
    public static final int A05 = AbstractC22353AkE.A00();

    public C32027Exn() {
        super("SwitchOneClickComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        List listA0t;
        FbUserSession fbUserSession = this.A01;
        AuthIdentifyUserResult authIdentifyUserResult = this.A00;
        MigColorScheme migColorScheme = this.A03;
        AbstractC93764aE.A0k(0, c41681s6, fbUserSession, authIdentifyUserResult);
        C24750yX.A0G(migColorScheme, 5);
        AbstractC272018e.A05(132700);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        String str = authIdentifyUserResult.A02;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str2 = authIdentifyUserResult.A03;
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str3 = authIdentifyUserResult.A01;
        if (str3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Y(1.0f);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
        int i3 = A04;
        float f = i3;
        c26uA013.A1s(anonymousClass2773, f);
        c26uA013.A0Y(1.0f);
        C28u c28u = C28u.CENTER;
        c26uA013.A2R(c28u);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(C18N.A0a(str2));
        ImmutableList immutableListA0c = C18N.A0c();
        C53292Zf c53292Zf = AbstractC53282Ze.A00;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C89744Gn c89744GnA0E = c41681s6.A0E(C32027Exn.class, "SwitchOneClickComponent", -1047175806);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C79893nP c79893nP = new C79893nP();
        c79893nP.A00(c28u);
        Context context = c41681s6.A0C;
        c79893nP.A01(anonymousClass2773, AbstractC22358AkJ.A04(context) == 2 ? 0 : 100);
        c79893nP.A01(anonymousClass277, AbstractC22353AkE.A02());
        c79893nP.A00(c28u);
        c26uA013.A2P(new C33Q(fbUserSession, c89744GnA0E, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListA0y, immutableListA0c, 0, false, false));
        String strA0u = AbstractC165617oR.A0u(c41681s6, str, 2132018865);
        C29T c29t = C29T.A06;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        C29Y c29y = C29X.A02;
        int iA04 = AbstractC22358AkJ.A04(context);
        float f2 = f;
        if (iA04 == 2) {
            f2 = 0.0f;
        }
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(f2);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i3);
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(null, num, 0, jDoubleToRawLongBits);
        Integer num2 = C0RG.A0D;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, jDoubleToRawLongBits2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA013.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, c29xA002, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, strA0u, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, true, false));
        String strA0u2 = AbstractC165617oR.A0u(c41681s6, str3, 2132033837);
        C29T c29t2 = C29T.A09;
        C29V c29v2 = C29V.A0B;
        int i4 = A06;
        long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(i4);
        int iA042 = AbstractC22358AkJ.A04(context);
        float f3 = f;
        if (iA042 == 2) {
            f3 = 30.0f;
        }
        AbstractC22355AkG.A1C(c26uA013, c26uA012, new C2H1(alignment, truncateAt, interfaceC90634Ku, null, C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, jDoubleToRawLongBits3), num, 0, Double.doubleToRawLongBits(f3)), num2, 0, jDoubleToRawLongBits2), null, enumC49722Gy, c29v2, null, c29t2, migColorScheme, null, strA0u2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        if (AbstractC18130li.A0V(str, " ", false)) {
            List listA0x = AbstractC93744aC.A0x(str, " ", 0);
            if (listA0x.isEmpty()) {
                listA0t = C17700kr.A00;
                str = C18N.A1b(listA0t, 0)[0];
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0x, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                str = C18N.A1b(listA0t, 0)[0];
            }
        }
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(EnumC46575MGc.PRIMARY);
        C25456Bwu c25456Bwu = bzlA05.A01;
        c25456Bwu.A00 = 2132017861;
        c25456Bwu.A05 = str;
        float f4 = i4;
        bzlA05.A1s(anonymousClass2773, f4);
        float f5 = A05;
        bzlA05.A1s(anonymousClass277, f5);
        bzlA05.A1s(anonymousClass2772, f5);
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C32027Exn.class, "SwitchOneClickComponent", -1047175806);
        bzlA05.A28("android.widget.Button");
        C25456Bwu c25456BwuA2N = bzlA05.A2N();
        C24750yX.A0C(c25456BwuA2N);
        c26uA014.A2P(c25456BwuA2N);
        BZL bzlA052 = C25456Bwu.A05(c41681s6);
        bzlA052.A2Q(fbUserSession);
        bzlA052.A2R(EnumC46575MGc.FLAT);
        bzlA052.A2P(2132033836);
        bzlA052.A1s(anonymousClass2773, f);
        bzlA052.A1s(anonymousClass277, 125.0f);
        AbstractC22354AkF.A1H(bzlA052, c41681s6, C32027Exn.class, "SwitchOneClickComponent", 2037761066);
        bzlA052.A28("android.widget.Button");
        C25456Bwu c25456BwuA2N2 = bzlA052.A2N();
        C24750yX.A0C(c25456BwuA2N2);
        c26uA014.A2P(c25456BwuA2N2);
        c26uA014.A1s(anonymousClass2773, f4);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c26uA014.A00);
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        F4N f4n;
        FragmentActivity activity;
        Intent intentA03;
        String str;
        String str2;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -1047175806) {
            C33705FuC c33705FuC = ((C32027Exn) c89744Gn.A00.A01).A02;
            C24750yX.A0G(c33705FuC, 1);
            f4n = c33705FuC.A00;
            C37931kS c37931kS = (C37931kS) C273418w.A0D(f4n.A04);
            if (f4n.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            c37931kS.A06(f4n.A00, EnumC46611MHt.A3s);
            activity = f4n.getActivity();
            if (activity != null) {
                intentA03 = AbstractC76803hP.A03();
                str = "account_switch_add_account_selection";
                str2 = "account_switch_add_account_selection_continue_click_extra_value";
                intentA03.putExtra(str, str2);
                activity.setResult(-1, intentA03);
                f4n.A1b();
            }
        } else if (i == 2037761066) {
            C33705FuC c33705FuC2 = ((C32027Exn) c89744Gn.A00.A01).A02;
            C24750yX.A0G(c33705FuC2, 1);
            f4n = c33705FuC2.A00;
            C37931kS c37931kS2 = (C37931kS) C273418w.A0D(f4n.A04);
            if (f4n.A01 == null) {
                throw AnonymousClass001.A0O();
            }
            c37931kS2.A06(f4n.A00, EnumC46611MHt.A3t);
            activity = f4n.getActivity();
            if (activity != null) {
                intentA03 = AbstractC76803hP.A03();
                str = "account_switch_add_account_selection";
                str2 = "account_switch_add_account_selection_cancel_click_extra_value";
                intentA03.putExtra(str, str2);
                activity.setResult(-1, intentA03);
                f4n.A1b();
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02, this.A03};
    }
}
