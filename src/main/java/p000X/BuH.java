package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BuH extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C26914Cld A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String[] A05;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String[] A06;

    public BuH() {
        super("MSGRSupportInboxRequestAnotherReviewReasonListComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A02;
        String str = this.A03;
        String[] strArr = this.A05;
        String[] strArr2 = this.A06;
        String str2 = this.A04;
        C26914Cld c26914Cld = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0J(1, fbUserSession, migColorScheme, str, strArr);
        C18O.A1P(strArr2, 5, c26914Cld);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1t(AnonymousClass277.START, 16.0f);
        c26uA01.A1t(AnonymousClass277.END, 16.0f);
        c26uA01.A2E(true);
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, str, 0);
        c2heA0f.A2U();
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A0y(16.0f);
        c2heA0f.A0x(8.0f);
        c2heA0f.A2Y();
        c2heA0f.A2D(true);
        c26uA01.A2O(c2heA0f);
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            C25326Buo c25326Buo = new C25326Buo();
            BXW bxw = new BXW(c25326Buo, c41681s6, 0, 0);
            bxw.A03 = new String[]{"colorScheme", "desc", "fbUserSession", "isChecked", "listener", "value"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(6);
            bxw.A02 = bitSetA1D;
            bxw.A01 = c25326Buo;
            bxw.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25326Buo.A00 = fbUserSession;
            bitSetA1D.set(2);
            c25326Buo.A02 = migColorScheme;
            bitSetA1D.set(0);
            c25326Buo.A03 = strArr[i];
            bitSetA1D.set(1);
            String str3 = strArr2[i];
            c25326Buo.A04 = str3;
            bitSetA1D.set(5);
            c25326Buo.A01 = c26914Cld;
            bitSetA1D.set(4);
            bxw.A01.A05 = C24750yX.areEqual(str3, str2);
            bxw.A02.set(3);
            bxw.A0y(8.0f);
            bxw.A0x(8.0f);
            AbstractC88894Cm.A05(bxw.A02, bxw.A03, 6);
            bxw.A0D();
            c26uA01.A2P(bxw.A01);
            if (i < length - 1) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A0a(1.0f);
                anonymousClass273A01.A15(migColorScheme.Aw9());
                AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
            }
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A05, this.A06, this.A03, this.A04};
    }
}
