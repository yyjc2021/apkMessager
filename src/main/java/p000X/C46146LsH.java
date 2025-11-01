package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.credentials.PasswordCredentials;
import com.facebook.auth.protocol.AuthCredentialCheckResult;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueSmartlock;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.LsH, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46146LsH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AuthCredentialCheckResult A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47734MnJ A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;
    public static final int A06 = EnumC45451zD.A06.A00();
    public static final int A04 = AbstractC22353AkE.A02();
    public static final int A05 = AbstractC22353AkE.A00();

    public C46146LsH() {
        super("AccountLoginSmartlockComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A01;
        AuthCredentialCheckResult authCredentialCheckResult = this.A00;
        MigColorScheme migColorScheme = this.A03;
        AbstractC272018e.A05(132700);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        String str = authCredentialCheckResult.A02;
        Preconditions.checkNotNull(str);
        String str2 = authCredentialCheckResult.A01;
        Preconditions.checkNotNull(str2);
        String str3 = authCredentialCheckResult.A00;
        Preconditions.checkNotNull(str3);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.TOP;
        float f = A04;
        c26uA012.A1s(anonymousClass2773, f);
        c26uA012.A0K();
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18N.A0a(str2));
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C53292Zf c53292Zf = AbstractC53282Ze.A01;
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C89744Gn c89744GnA0E = c41681s6.A0E(C46146LsH.class, "AccountLoginSmartlockComponent", -1047175806);
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        C79893nP c79893nP = new C79893nP();
        c79893nP.A00(c28u);
        Context context = c41681s6.A0C;
        c79893nP.A01(anonymousClass2773, AbstractC22358AkJ.A04(context) == 2 ? 0.0f : 100.0f);
        c79893nP.A01(anonymousClass277, AbstractC22353AkE.A02());
        c79893nP.A00(c28u);
        c26uA012.A2P(new C33Q(fbUserSession, c89744GnA0E, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListM411of, immutableListM410of, 0, false, false));
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2q(AbstractC165617oR.A0u(c41681s6, str, 2132018865));
        c2heA05.A2o(C29T.A06);
        c2heA05.A2D(true);
        c2heA05.A2U();
        int iA04 = AbstractC22358AkJ.A04(context);
        float f2 = f;
        if (iA04 == 2) {
            f2 = 0.0f;
        }
        c2heA05.A1s(anonymousClass2773, f2);
        c2heA05.A1s(anonymousClass277, f);
        c2heA05.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA05);
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        AbstractC22358AkJ.A1R(c2heA0d, c41681s6.A0K(2132029549));
        int iA042 = AbstractC22358AkJ.A04(context);
        float f3 = f;
        if (iA042 == 2) {
            f3 = 30.0f;
        }
        c2heA0d.A1s(anonymousClass2773, f3);
        c2heA0d.A1s(anonymousClass277, f);
        c2heA0d.A2Q();
        AbstractC22355AkG.A1C(c26uA012, c26uA0h, c2heA0d.A2N());
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        C25456Bwu c25456Bwu = bzlA0I.A01;
        c25456Bwu.A00 = 2132017861;
        c25456Bwu.A05 = str3;
        float f4 = A06;
        bzlA0I.A1s(anonymousClass2773, f4);
        float f5 = A05;
        bzlA0I.A1s(anonymousClass277, f5);
        bzlA0I.A1s(anonymousClass2772, f5);
        AbstractC44812L6r.A1P(c26uA013, c41681s6.A0E(C46146LsH.class, "AccountLoginSmartlockComponent", -1047175806), bzlA0I);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132024902);
        bzlA0J.A1s(anonymousClass2773, f);
        bzlA0J.A1s(anonymousClass277, 125.0f);
        AbstractC44812L6r.A1P(c26uA013, c41681s6.A0E(C46146LsH.class, "AccountLoginSmartlockComponent", 2037761066), bzlA0J);
        c26uA013.A1s(anonymousClass2773, f4);
        AbstractC22355AkG.A1C(c26uA0h, c26uA01, c26uA013.A00);
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -1047175806) {
            C46183Lst c46183Lst = ((C46146LsH) c89744Gn.A00.A01).A02.A00;
            AbstractC44810L6p.A0J(c46183Lst.A01).A0C(EnumC46611MHt.A2C);
            AccountLoginSegueSmartlock accountLoginSegueSmartlock = (AccountLoginSegueSmartlock) ((AbstractC44967LEr) c46183Lst).A02;
            AuthCredentialCheckResult authCredentialCheckResult = accountLoginSegueSmartlock.A01;
            if (authCredentialCheckResult.A05) {
                c46183Lst.A0A.A06(new PasswordCredentials(accountLoginSegueSmartlock.A04, accountLoginSegueSmartlock.A07, C0RG.A01, "messenger_smart_lock_one_click_login"), "action_auth_with_credentials", 2132017811);
                return null;
            }
            if (!authCredentialCheckResult.A04) {
                throw AnonymousClass001.A0P("No valid credential offered, AccountLoginSmartlockFragment shouldn't be launched");
            }
            FragmentActivity activity = c46183Lst.getActivity();
            if (activity != null) {
                HTL htl = (HTL) c46183Lst.A04.get();
                FbUserSession fbUserSession = c46183Lst.A00;
                AnonymousClass066.A00(fbUserSession);
                NNZ nnzA0F = htl.A0F(activity, fbUserSession, c46183Lst.A07, C0RG.A0j, C0RG.A00, ((AccountLoginSegueSmartlock) ((AbstractC44967LEr) c46183Lst).A02).A04, "", "");
                AnonymousClass066.A00(fbUserSession);
                nnzA0F.A06(fbUserSession, true, true);
                return null;
            }
        } else if (i == 2037761066) {
            C46183Lst c46183Lst2 = ((C46146LsH) c89744Gn.A00.A01).A02.A00;
            AbstractC44810L6p.A0J(c46183Lst2.A01).A0C(EnumC46611MHt.A2E);
            c46183Lst2.A1b(EnumC46585MGs.A07);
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
