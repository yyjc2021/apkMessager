package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRegSoftMatch;
import com.facebook.messaging.phoneconfirmation.protocol.RecoveredAccount;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import java.util.Locale;

/* renamed from: X.LsJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46148LsJ extends AbstractC63432tz {
    public static final CallerContext A06 = CallerContext.A0B("AccountRegSoftmatchComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47732MnH A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public RecoveredAccount A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public C46148LsJ() {
        super("AccountRegSoftmatchComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        RecoveredAccount recoveredAccount = this.A04;
        AbstractC48665NFq abstractC48665NFq = this.A03;
        MigColorScheme migColorScheme = this.A05;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A00;
        Locale locale = (Locale) AbstractC272018e.A05(98392);
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, enumC45451zD, anonymousClass277, size);
        C28u c28u = C28u.CENTER;
        c26uA01.A2R(c28u);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2R(c28u);
        c26uA012.A2Q(c28u);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        C18O.A13(c26uA012, enumC45451zD2, anonymousClass277A0V);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2Q(new Object[]{recoveredAccount.A03}, 2132029757);
        c26uA012.A2P(c46134LroA07.A2N());
        float fA02 = AbstractC165607oQ.A02(enumC45451zD);
        float fA022 = AbstractC165607oQ.A02(enumC45451zD2);
        C53E c53eA06 = C53C.A06(c41681s6);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        Context context = c41681s6.A0C;
        c53gA0E.A07(new ColorDrawable(context.getColor(C01872._name_removed__res_0x7f1802b5)));
        ((HTF) c53gA0E).A05 = C53U.A00(AbstractC36438HSt.A05(context) * 156.0f);
        c53eA06.A2R(new C53F(c53gA0E));
        c53eA06.A2O(1.0f);
        c53eA06.A0Z(1.0f);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(recoveredAccount.A06);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        c53eA06.A2P(uriA04);
        c53eA06.A2T(A06);
        c53eA06.A1s(anonymousClass277, fA02);
        c53eA06.A0v(fA022);
        c53eA06.A0a(156.0f);
        c53eA06.A0D();
        c26uA012.A2P(c53eA06.A00);
        float fA023 = AbstractC165607oQ.A02(enumC45451zD);
        float fA024 = AbstractC165607oQ.A02(enumC45451zD);
        String strA0u = AbstractC165617oR.A0u(c41681s6, recoveredAccount.A03, recoveredAccount.A00 == 1 ? 2132029755 : 2132029754);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2Q();
        c2heA05.A2p(migColorScheme);
        c2heA05.A1s(anonymousClass277, fA023);
        c2heA05.A1s(anonymousClass277A0V, fA024);
        c2heA05.A2c();
        c2heA05.A2V();
        c2heA05.A2q(strA0u);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, c2heA05.A2N());
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0Y(1.0f);
        AbstractC22352AkD.A1G(c26uA013, c26uA01);
        String strA0f = C18O.A0f(context, recoveredAccount.A03.toUpperCase(locale), 2132029762);
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A0i(100.0f);
        bzlA05.A2R(EnumC46575MGc.PRIMARY);
        bzlA05.A2A("continue_button_test_key");
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C46148LsJ.class, "AccountRegSoftmatchComponent", -1047175806);
        bzlA05.A01.A04 = strA0f;
        c26uA01.A2P(bzlA05.A2N());
        float fA00 = AbstractC22353AkE.A00();
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A1s(anonymousClass277, fA00);
        bzlA0J.A1s(anonymousClass277A0V, 0.0f);
        bzlA0J.A2A("skip_button_test_key");
        AbstractC22354AkF.A1H(bzlA0J, c41681s6, C46148LsJ.class, "AccountRegSoftmatchComponent", 2037761066);
        bzlA0J.A2P(2132029756);
        c26uA01.A2P(bzlA0J.A2N());
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C46189Lsz c46189Lsz;
        EnumC46585MGs enumC46585MGs;
        C47732MnH c47732MnH;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -1047175806) {
            C47732MnH c47732MnH2 = ((C46148LsJ) c89744Gn.A00.A01).A02;
            if (c47732MnH2 != null) {
                c46189Lsz = c47732MnH2.A00;
                if (((AccountLoginSegueRegSoftMatch) ((AbstractC44967LEr) c46189Lsz).A02).A09() != null) {
                    enumC46585MGs = EnumC46585MGs.A0O;
                    c46189Lsz.A1b(enumC46585MGs);
                }
            }
        } else if (i == 2037761066 && (c47732MnH = ((C46148LsJ) c89744Gn.A00.A01).A02) != null) {
            c46189Lsz = c47732MnH.A00;
            enumC46585MGs = EnumC46585MGs.A0N;
            c46189Lsz.A1b(enumC46585MGs);
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, this.A02, this.A03, this.A00, this.A04};
    }
}
