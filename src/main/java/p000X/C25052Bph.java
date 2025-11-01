package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bph */
/* loaded from: classes6.dex */
public final class C25052Bph extends C1H4 {
    public final FbUserSession A00;
    public final InterfaceC22548AnS A01;
    public final Integer A02;
    public final Function1 A03;
    public final boolean A04;
    public final int A05;
    public final C1GB A06;

    public C25052Bph(FbUserSession fbUserSession, C1GB c1gb, InterfaceC22548AnS interfaceC22548AnS, Integer num, Function1 function1, int i, boolean z) {
        C18Q.A0W(fbUserSession, num, interfaceC22548AnS);
        C24750yX.A0G(function1, 7);
        this.A00 = fbUserSession;
        this.A02 = num;
        this.A01 = interfaceC22548AnS;
        this.A05 = i;
        this.A06 = c1gb;
        this.A04 = z;
        this.A03 = function1;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        List<BTS> listA0p;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29580Dux.A00);
        Object objA00 = C2J4.A00(c479229a, C29675DwU.A00(this, 31), new Object[0]);
        Object objA002 = C2J4.A00(c479229a, C29578Duv.A00, new Object[0]);
        C2J4.A00(c479229a, C29577Duu.A00, new Object[0]);
        D90 d90 = (D90) C2J4.A00(c479229a, C29579Duw.A00, new Object[0]);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29576Dut.A00);
        Ca3.A00(c479229a, new C22611AoV(d90, 39));
        C2JI.A00(c479229a, new C187348rc(6, c2jgA00, c1075453gA00, objA00), AbstractC22352AkD.A1a());
        List list = (List) c2jgA00.A00();
        if (list == null) {
            list = C17700kr.A00;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!((BQK) ((BTS) obj).A00).A06) {
                arrayListA0t.add(obj);
            }
        }
        int size = arrayListA0t.size();
        int i = this.A05;
        if (size >= i - 1) {
            listA0p = AbstractC12100Xa.A0p(arrayListA0t, i - 1);
            ArrayList arrayListA1R = AnonymousClass177.A1R(listA0p);
            Iterator it = listA0p.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((BQK) ((BTS) it.next()).A00).A02);
            }
            d90.A03(arrayListA1R);
        } else {
            List list2 = (List) c2jgA00.A00();
            if (list2 != null && list2.isEmpty() && C273418w.A0C(d90.A02).isMarkerOn(755121316)) {
                C273418w.A0C(d90.A02).markerPoint(755121316, "locked_stickers_less_than_threshold");
                D90.A01(d90, (short) 4);
            }
            listA0p = C17700kr.A00;
        }
        C2JI.A00(c479229a, new C187438rn(1, listA0p, this), new Object[]{listA0p});
        if (listA0p.isEmpty()) {
            return C2H5.A00(c479229a.A06);
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        c2h4A0V.A00(this.A06);
        boolean z = !C18N.A1X(AbstractC93734aB.A0o(this.A00, 0), 72342633837962211L);
        C29Y c29y = C29X.A02;
        C22477AmH c22477AmH = new C22477AmH(47, this, objA002);
        Integer num = C0RG.A00;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, num, c22477AmH);
        C22611AoV c22611AoV = new C22611AoV(d90, 38);
        Integer num2 = C0RG.A0Y;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(c29xA0Y, num2, c22611AoV);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        for (BTS bts : listA0p) {
            C29X c29xA0Y3 = AbstractC165627oS.A0Y(AbstractC22361AkM.A0P(AbstractC22362AkN.A0a(null, AbstractC22355AkG.A0d(C0RG.A01), num, 0), new C22428AlS(20, objA002, bts, c2h4A0V2, this)), num, new C22394Aku(12, objA002, this, bts));
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C53G c53gA0Q = AbstractC165627oS.A0Q();
            c53gA0Q.A0J = true;
            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0Q);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C53E c53eA06 = C53C.A06(c41681s64);
            c53eA06.A2P((Uri) bts.A01);
            c53eA06.A2R(c53fA0G);
            boolean z2 = this.A04;
            if (!z2) {
                c53eA06.A1O(2132344837);
            }
            c53eA06.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f190004);
            AbstractC165627oS.A1E(c53eA06, c2h4A0V3);
            if (z) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s64, 0);
                AbstractC22361AkM.A1D(c49312FhA05, AbstractC165637oT.A0M(C61692qy.A01(AbstractC22362AkN.A0P(AbstractC165647oU.A0P(null, num, 0, AbstractC22358AkJ.A08()), 3.0d, 0), num2, C2GD.ABSOLUTE, 1), AbstractC22353AkE.A0m(0, z2 ? 9221401712017801216L : AbstractC480329m.A01(c2h4A0V3).A05(2132344837) | 9221401712017801216L), 0, 9221401712017801216L | AbstractC480329m.A01(c2h4A0V3).A05(C01882._name_removed__res_0x7f190004)), num, C28u.FLEX_END, 1);
                c49312FhA05.A2S(c45761zkA0O.A0B(EnumC34131dQ.A1E, EnumC45771zl.SIZE_16, this.A01.CsH(C0RG.A0R)));
                AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA05);
            }
            AbstractC22354AkF.A1J(c41681s63, c2h4A0V3, c2h4A0V2, c29xA0Y3);
        }
        InterfaceC22548AnS interfaceC22548AnS = this.A01;
        Integer num3 = this.A02;
        C24750yX.A0H(interfaceC22548AnS, 1, num3);
        C24158BbH c24158BbH = new C24158BbH();
        c24158BbH.A00 = interfaceC22548AnS;
        c24158BbH.A01 = num3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1H(c24158BbH, c41681s62, c2h4A0V2, c2h4A0V, c29xA0Y2);
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
