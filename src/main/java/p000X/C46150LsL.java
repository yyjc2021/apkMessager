package p000X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.LsL, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46150LsL extends AbstractC63432tz {
    public static final CallerContext A0A = CallerContext.A0B("AccountRecSmartAuthPinRootComponentSpec");

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44205Ksn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47731MnG A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47739MnO A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    public C46150LsL() {
        super("AccountRecSmartAuthPinRootComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A06;
        AbstractC48665NFq abstractC48665NFq = this.A05;
        C47739MnO c47739MnO = this.A04;
        ImmutableList immutableList = this.A07;
        String str = this.A08;
        String str2 = this.A09;
        int i3 = this.A00;
        InterfaceC44205Ksn interfaceC44205Ksn = this.A01;
        C45761zk c45761zk = (C45761zk) C272118f.A01(16710);
        int size = View.MeasureSpec.getSize(i2);
        C22826AsK c22826AsKA0O = AbstractC44814L6t.A0O(interfaceC44205Ksn, c41681s6);
        int iA02 = AbstractC22353AkE.A02();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        AnonymousClass277 anonymousClass277A0V = AbstractC44815L6u.A0V(c26uA01, EnumC45451zD.A06, anonymousClass277, size);
        AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        anonymousClass273A05.A0H();
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2S(c45761zk.A0A(EnumC34131dQ.A2J, -16777216));
        AbstractC22354AkF.A1H(c49312FhA05, c41681s6, C46150LsL.class, "AccountRecSmartAuthPinRootComponent", -2032778179);
        c49312FhA05.A17(2132020105);
        c49312FhA05.A0L();
        anonymousClass273A05.A2P(c49312FhA05.A2N());
        c26uA01.A2O(anonymousClass273A05);
        AnonymousClass273 anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
        C28u c28u = C28u.CENTER;
        anonymousClass273A052.A1o(c28u);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2V();
        c26uA012.A0a(75.0f);
        c26uA012.A0p(75.0f);
        C186158pX c186158pXA05 = C186148pW.A05(c41681s6);
        c186158pXA05.A2P(A0A);
        c186158pXA05.A2Q(str2);
        C186148pW c186148pW = c186158pXA05.A00;
        C41731sB c41731sB = ((AbstractC88894Cm) c186158pXA05).A02;
        c186148pW.A05 = c41731sB.A01(75.0f);
        c186158pXA05.A00.A03 = c41731sB.A01(75.0f);
        c186158pXA05.A00.A02 = c41731sB.A01(0.5f);
        c186158pXA05.A0L();
        AbstractC44814L6t.A1F(c26uA012, c186158pXA05.A2N(), anonymousClass273A052);
        c26uA01.A2O(anonymousClass273A052);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2Q(new Object[]{str}, 2132017843);
        c26uA01.A2P(c46134LroA07.A2N());
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2Q();
        c2heA0c.A2w(AnonymousClass001.A1Z(i3), 2132017842);
        c2heA0c.A2c();
        c2heA0c.A2V();
        AbstractC165607oQ.A1L(c26uA013, c2heA0c);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            sbA0k.append("\n");
            sbA0k.append(strA0h);
        }
        C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c2.A2q(sbA0k.toString());
        c2heA0c2.A2Z();
        c2heA0c2.A2U();
        c2heA0c2.A2Q();
        AbstractC22355AkG.A1C(c26uA013, c26uA01, c2heA0c2.A2N());
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A03);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        C38384IJh c38384IJhA05 = IV2.A05(c41681s6);
        c38384IJhA05.A2P(fbUserSession);
        c38384IJhA05.A2A("pin_filed");
        c38384IJhA05.A01.A04 = c47739MnO.A00;
        C89744Gn c89744GnA0E = c41681s6.A0E(C46150LsL.class, "AccountRecSmartAuthPinRootComponent", 677066169);
        IV2 iv2 = c38384IJhA05.A01;
        iv2.A02 = c89744GnA0E;
        iv2.A00 = i3;
        c38384IJhA05.A2Q(migColorScheme);
        c26uA014.A2P(c38384IJhA05.A2N());
        c26uA014.A2R(c28u);
        c26uA014.A1s(anonymousClass277, fA02);
        c26uA014.A1s(anonymousClass277A0V, iA02);
        AbstractC44815L6u.A1H(c26uA01, c26uA014.A00, c41681s6);
        return AbstractC44814L6t.A0P(c26uA01, c22826AsKA0O);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -2032778179) {
            C47731MnG c47731MnG = ((C46150LsL) c89744Gn.A00.A01).A03;
            if (c47731MnG != null) {
                C19p c19pA0C = C18O.A0C();
                C46207LtH c46207LtH = c47731MnG.A00;
                c19pA0C.A05(c46207LtH);
                ((C48669NFw) c46207LtH.A05.get()).A01(C0RG.A1G);
                FbFragmentActivity fbFragmentActivity = c46207LtH.A01;
                if (fbFragmentActivity != null) {
                    fbFragmentActivity.Co8(c46207LtH.A03);
                }
                FragmentActivity activity = c46207LtH.getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                    return null;
                }
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 677066169) {
                C4AQ c4aq = c89744Gn.A00.A01;
                String str = ((C47745MnU) obj).A00;
                C46150LsL c46150LsL = (C46150LsL) c4aq;
                C47739MnO c47739MnO = c46150LsL.A04;
                C47731MnG c47731MnG2 = c46150LsL.A03;
                c47739MnO.A00 = str;
                if (c47731MnG2 != null) {
                    C46207LtH c46207LtH2 = c47731MnG2.A00;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46207LtH2).A02).A05 = str;
                    C46207LtH.A03(c46207LtH2);
                }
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
        return new Object[]{this.A06, this.A07, this.A02, this.A03, this.A05, this.A08, this.A01, Integer.valueOf(this.A00), this.A09, this.A04};
    }
}
