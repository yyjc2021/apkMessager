package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.forker.Process;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITE extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public ITE() {
        super("FDSNTRadioButtonGroupComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -679093025) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            int iIntValue = ((C40712JPf) obj).A01.intValue();
            ITE ite = (ITE) c4aq;
            IWL iwl = (IWL) c41681s6.A0J(AbstractC165617oR.A0K(c41681s6));
            L02 l02 = ite.A01;
            C118825ig c118825ig = ite.A02;
            int i2 = iwl.A01;
            C24750yX.A0J(l02, c118825ig);
            List listA09 = L02.A09(l02);
            C24750yX.A0C(listA09);
            L02 l02B0l = AbstractC36435HSq.A15(listA09, iIntValue).B0l(40);
            J2G j2gA0X = AbstractC22363AkO.A0X(l02, c118825ig);
            Integer numValueOf = Integer.valueOf(iIntValue);
            j2gA0X.A00[1] = numValueOf;
            if (i2 < 0 || i2 >= listA09.size()) {
                C18960nH.A0O("FDSNTRadioButtonGroupComponentSpec", "Old stateSelectedIndex (%d) is out of bounds for current radio button group (%d items). Is that expected?", AnonymousClass001.A1a(Integer.valueOf(i2), listA09.size()));
            } else {
                L02 l02B0l2 = AbstractC36435HSq.A15(listA09, i2).B0l(38);
                if (l02B0l2 != null) {
                    C36597Ha8.A0A(l02B0l2, c118825ig);
                }
            }
            if (l02B0l != null) {
                C36597Ha8.A0A(l02B0l, c118825ig);
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC165627oS.A0W(numValueOf, 0), "updateState:FDSNTRadioButtonGroupComponent.updateStateSelectedIndex");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IWL iwl = (IWL) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        int i = iwl.A01;
        int i2 = iwl.A00;
        C18Q.A0W(fbUserSession, l02, c118825ig);
        C38624ISq c38624ISq = new C38624ISq();
        C38302IGd c38302IGd = new C38302IGd(c38624ISq, c41681s6, 0, 0);
        c38302IGd.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38302IGd.A02 = bitSetA1D;
        c38302IGd.A00 = c38624ISq;
        c38302IGd.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38624ISq.A01 = fbUserSession;
        bitSetA1D.set(0);
        int i3 = l02.getInt(53, -1);
        if (i3 != i2) {
            J2G j2g = (J2G) AbstractC42032JuC.A07(l02, c118825ig);
            if (j2g != null) {
                j2g.A00[1] = Integer.valueOf(i3);
            }
            if (c41681s6.A02 != null) {
                AbstractC165617oR.A1M(c41681s6, AnonymousClass001.A1Z(i3), Process.WAIT_RESULT_STOPPED);
            }
            if (c41681s6.A02 != null) {
                AbstractC22364AkP.A10(c41681s6, Integer.valueOf(i3));
            }
            i = i3;
        }
        c38302IGd.A00.A00 = i;
        c38302IGd.A00.A02 = c41681s6.A0E(ITE.class, "FDSNTRadioButtonGroupComponent", -679093025);
        List listA09 = L02.A09(l02);
        C24750yX.A0C(listA09);
        int size = listA09.size();
        if (size == 0) {
            AbstractC41934Js0.A00(c118825ig, AnonymousClass001.A0P("Need at least one radio button group item specified for this radio button group."));
            return null;
        }
        for (int i4 = 0; i4 < size; i4++) {
            L02 l02A15 = AbstractC36435HSq.A15(listA09, i4);
            String string = l02A15.getString(42);
            String strA04 = L02.A04(l02A15);
            boolean z = l02A15.getBoolean(36, false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            J4B j4b = new J4B();
            j4b.A01 = string;
            j4b.A00 = strA04;
            j4b.A02 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C38624ISq c38624ISq2 = c38302IGd.A00;
            List listA0t = c38624ISq2.A03;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c38624ISq2.A03 = listA0t;
            }
            listA0t.add(j4b);
        }
        AbstractC88894Cm.A05(c38302IGd.A02, c38302IGd.A03, 1);
        c38302IGd.A0D();
        return c38302IGd.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWL();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWL iwl = (IWL) abstractC64162vT;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        AbstractC22360AkL.A1O(l02, c118825ig);
        Object obj = AbstractC22363AkO.A0X(l02, c118825ig).A00[1];
        C24750yX.A0C(obj);
        Number number = (Number) obj;
        iwl.A01 = number.intValue();
        iwl.A00 = number.intValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
