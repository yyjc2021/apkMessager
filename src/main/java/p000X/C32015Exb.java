package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exb */
/* loaded from: classes7.dex */
public final class C32015Exb extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31647EqA A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C32015Exb() {
        super("MSGRSupportInboxDetailActionComponent");
    }

    public static C31878Euv A05(C41681s6 c41681s6) {
        C32015Exb c32015Exb = new C32015Exb();
        C31878Euv c31878Euv = new C31878Euv(c32015Exb, c41681s6, 0, 0);
        c31878Euv.A03 = new String[]{"actionClickListener", "colorScheme", "enabled", "fbUserSession", "iconName", "model"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c31878Euv.A02 = bitSetA1D;
        c31878Euv.A01 = c32015Exb;
        c31878Euv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31878Euv;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        HT4 ht4A0N;
        String strA0k;
        C5DG c5dgA01;
        String strA0k2;
        MigColorScheme migColorScheme = this.A04;
        C31647EqA c31647EqA = this.A02;
        F4D f4d = this.A03;
        EnumC34131dQ enumC34131dQ = this.A01;
        boolean z = this.A05;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(2, migColorScheme, c31647EqA, f4d);
        C24750yX.A0G(enumC34131dQ, 5);
        C273418w c273418wA0M = AbstractC165607oQ.A0M();
        C31675Eqc c31675EqcA0w = c31647EqA.A0w().A0w();
        if (c31675EqcA0w.A0L(1296560853, C31042Eg7.class, -1035222970) == null || z || (strA0k2 = ECI.A0I(c31675EqcA0w, C31042Eg7.class, 1296560853, -1035222970).A0k()) == null || strA0k2.length() == 0) {
            ht4A0N = ECF.A0N(c31675EqcA0w, C31046EgB.class, 645437387);
            if (ht4A0N == null) {
                strA0k = null;
            }
            c5dgA01 = AbstractC113435Tt.A01(strA0k, 2);
            if (c5dgA01 != null || c31675EqcA0w.A0v(GraphQLStringDefUtil.A00(), "GraphQLSupportInboxItemActionNameID", -193759674) == null) {
                return new C479929i();
            }
            DAl dAl = new DAl();
            dAl.A0A = z;
            dAl.A07 = migColorScheme;
            Context contextA00 = C41681s6.A00(c41681s6);
            int iA04 = AbstractC165617oR.A0D(c273418wA0M).A04(enumC34131dQ);
            int iB7P = z ? migColorScheme.B7P() : migColorScheme.Ask();
            Drawable drawable = contextA00.getDrawable(iA04);
            C24750yX.A0F(drawable);
            dAl.A03 = C158027b5.A00(drawable, "", iB7P, iA04);
            dAl.A04 = new Gv2(f4d, c31647EqA, 17);
            dAl.A01 = c5dgA01;
            C58H c58hA05 = C58G.A05(c41681s6);
            c58hA05.A2P(dAl.A05());
            return c58hA05.A2N();
        }
        ht4A0N = ECI.A0I(c31675EqcA0w, C31042Eg7.class, 1296560853, -1035222970);
        strA0k = ht4A0N.A0k();
        c5dgA01 = AbstractC113435Tt.A01(strA0k, 2);
        if (c5dgA01 != null) {
        }
        return new C479929i();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A04, Boolean.valueOf(this.A05), this.A00, this.A01, this.A02};
    }
}
