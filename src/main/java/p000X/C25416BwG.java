package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25416BwG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    public C25416BwG() {
        super("ProfileUnitsContainerComponent");
    }

    public static boolean A05(C58462jc c58462jc) {
        HT4 ht4A0J;
        ImmutableList immutableListA0a;
        ImmutableList immutableListA1J;
        HT4 ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1432671459);
        if (ht4 == null) {
            return true;
        }
        C58462jc c58462jcA0K = C18N.A0K(ht4, 419596123, -1270174586);
        if (c58462jcA0K != null && (immutableListA1J = c58462jcA0K.A1J(1207439779)) != null && !immutableListA1J.isEmpty()) {
            return false;
        }
        C23851BOe c23851BOe = (C23851BOe) ht4.A0K(-1352178632, C23851BOe.class, 985722815);
        if (c23851BOe != null && c23851BOe.A0w() != null) {
            C24750yX.A0C(c23851BOe.A0w().A0a(457319684, BIS.class));
            if (!AbstractC22353AkE.A0p(c23851BOe.A0w(), BIS.class, 457319684).isEmpty()) {
                return false;
            }
        }
        HT4 ht4A0J2 = C18N.A0J(ht4, C58462jc.class, 1597983065, -489953237);
        return ht4A0J2 == null || (ht4A0J = C18N.A0J(ht4A0J2, C58462jc.class, 347943346, 1431385736)) == null || (immutableListA0a = ht4A0J.A0a(-1649811745, C58462jc.class)) == null || immutableListA0a.isEmpty();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 1352337962) {
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        String str = (String) AbstractC22354AkF.A0v(c89744Gn);
        C25416BwG c25416BwG = (C25416BwG) c4aq;
        c25416BwG.A02.Bvf(null, c25416BwG.A05, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4;
        FbUserSession fbUserSession = this.A00;
        C58462jc c58462jc = this.A01;
        MigColorScheme migColorScheme = this.A03;
        EBN ebn = this.A02;
        int iA04 = AbstractC165627oS.A04(c41681s6.A0C);
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        c26uA0X.A0y(A05(c58462jc) ? 0.0f : 16.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        int i = iA04;
        if (A05(c58462jc)) {
            i = 0;
        }
        c26uA0X.A20(anonymousClass277, i);
        c26uA0X.A1Q(AbstractC50172Iv.A05(iA04, migColorScheme.AeB()));
        Bu1 bu1 = new Bu1();
        C24016BXp c24016BXp = new C24016BXp(bu1, c41681s6, 0, 0);
        c24016BXp.A03 = new String[]{"colorScheme", "fbUserSession", "model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24016BXp.A02 = bitSetA1D;
        c24016BXp.A01 = bu1;
        c24016BXp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bu1.A00 = fbUserSession;
        bitSetA1D.set(1);
        bu1.A01 = c58462jc;
        bitSetA1D.set(2);
        bu1.A02 = migColorScheme;
        bitSetA1D.set(0);
        c26uA0X.A2O(c24016BXp);
        C25322Buk c25322Buk = new C25322Buk();
        C24015BXo c24015BXo = new C24015BXo(c25322Buk, c41681s6, 0, 0);
        c24015BXo.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "displayName", "fbUserSession", "model"};
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
        c24015BXo.A02 = bitSetA1D2;
        c24015BXo.A01 = c25322Buk;
        c24015BXo.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25322Buk.A00 = fbUserSession;
        bitSetA1D2.set(3);
        String strA0t = (c58462jc == null || (ht4 = (HT4) c58462jc.A0V(C58462jc.class, -1432671459)) == null) ? null : ht4.A0t(1565793390);
        C25322Buk c25322Buk2 = c24015BXo.A01;
        c25322Buk2.A04 = strA0t;
        BitSet bitSet = c24015BXo.A02;
        bitSet.set(2);
        c25322Buk2.A02 = ebn;
        bitSet.set(1);
        c25322Buk2.A01 = c58462jc;
        bitSet.set(4);
        c25322Buk2.A03 = migColorScheme;
        bitSet.set(0);
        c26uA0X.A2O(c24015BXo);
        Bu7 bu7 = new Bu7();
        C24017BXq c24017BXq = new C24017BXq(bu7, c41681s6, 0, 0);
        c24017BXq.A03 = new String[]{"colorScheme", "fbUserSession", "model"};
        BitSet bitSetA1D3 = AbstractC93734aB.A1D(3);
        c24017BXq.A02 = bitSetA1D3;
        c24017BXq.A01 = bu7;
        c24017BXq.A00 = c41681s6;
        bitSetA1D3.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bu7.A00 = fbUserSession;
        bitSetA1D3.set(1);
        bu7.A01 = c58462jc;
        bitSetA1D3.set(2);
        bu7.A03 = migColorScheme;
        bitSetA1D3.set(0);
        c24017BXq.A01.A02 = c41681s6.A0G(C25416BwG.class, "ProfileUnitsContainerComponent", new Object[]{"featured_photo"}, 1352337962);
        c26uA0X.A2O(c24017BXq);
        return c26uA0X.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A02, this.A00, this.A05, this.A01, this.A04};
    }
}
