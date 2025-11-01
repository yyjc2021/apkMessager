package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.rsys.call.gen.CallParticipant;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bn5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24890Bn5 extends C1H4 {
    public FbUserSession A00;
    public C5A6 A01;

    private final AnonymousClass574 A05(BTS bts, InterfaceC881248q interfaceC881248q, C36571hz c36571hz, Function2 function2, boolean z) {
        String strA08;
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        MigColorScheme migColorScheme = this.A01.A02;
        c1083656wA0c.A05(migColorScheme);
        CallParticipant callParticipant = (CallParticipant) bts.A01;
        String str = callParticipant.userId;
        C24750yX.A0B(str);
        c1083656wA0c.A00 = Long.parseLong(str);
        if (z) {
            strA08 = AbstractC480029j.A08(interfaceC881248q, 2132032340);
        } else {
            strA08 = callParticipant.userProfile.name;
            if (strA08 == null) {
                strA08 = "";
            }
        }
        c1083656wA0c.A08(strA08);
        c1083656wA0c.A08 = c36571hz.A0K(C18N.A0a(callParticipant.userId));
        if (!z) {
            List list = (List) bts.A00;
            if (!list.isEmpty()) {
                String str2 = callParticipant.userId;
                C24750yX.A0B(str2);
                String str3 = callParticipant.userProfile.name;
                if (str3 == null) {
                    str3 = "";
                }
                String strA09 = AbstractC480029j.A09(interfaceC881248q, str3, 2132023849);
                C24750yX.A0G(migColorScheme, 3);
                AbstractC22355AkG.A1S(c1083656wA0c, DAC.A01(EnumC34141dR.A1K, C2JK.SIZE_32, new DS5(migColorScheme, str2, list, function2), migColorScheme, strA09));
            }
        }
        InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
        C24750yX.A0K(interfaceC163557keA00, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
        return (AnonymousClass574) interfaceC163557keA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0042, code lost:
    
        r5.A03(null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0kr] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        ?? A0t;
        boolean z;
        int iMin;
        Object obj;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29455Dsu.A00);
        Object objA00 = c2jgA00.A00();
        C03R c03r = (C03R) c2jgA00.A00();
        if (c03r != null && (obj = c03r.first) != null) {
            Iterator it = this.A01.A03.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (C24750yX.areEqual(((CallParticipant) ((BTS) next).A01).userId, obj)) {
                    if (next == null) {
                        break;
                    }
                }
            }
        }
        C2JI.A00(c479229a, new C90W(17, c2jgA00, objA00), new Object[]{objA00});
        C22595AoE c22595AoEA00 = C22595AoE.A00(c2jgA00, 43);
        C5A6 c5a6 = this.A01;
        BTS bts = c5a6.A01;
        if (bts == null) {
            A0t = C17700kr.A00;
        } else {
            A0t = AnonymousClass001.A0t();
            AbstractC272018e.A05(82137);
            FbUserSession fbUserSession = this.A00;
            C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
            List list = c5a6.A03;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj2 : list) {
                if (((CallParticipant) ((BTS) obj2).A01).userProfile.name != null) {
                    arrayListA0t.add(obj2);
                }
            }
            ArrayList arrayListA0v = AnonymousClass001.A0v(arrayListA0t);
            if (arrayListA0v.size() > 2) {
                z = true;
                iMin = 1;
            } else {
                z = false;
                iMin = Math.min(2, arrayListA0v.size());
            }
            C41681s6 c41681s6 = c479229a.A06;
            A0t.add(C1087858z.A00(fbUserSession, c41681s6, A05(bts, c479229a, c36571hz, c22595AoEA00, true)));
            for (int i = 0; i < iMin; i++) {
                BTS bts2 = (BTS) arrayListA0v.remove(0);
                C24750yX.A0F(bts2);
                A0t.add(C1087858z.A00(fbUserSession, c41681s6, A05(bts2, c479229a, c36571hz, c22595AoEA00, false)));
            }
            if (z) {
                ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0v);
                Iterator it2 = arrayListA0v.iterator();
                while (it2.hasNext()) {
                    arrayListA1S.add(((BTS) it2.next()).A01);
                }
                String str = ((CallParticipant) AbstractC12100Xa.A0U(arrayListA1S)).userProfile.firstName;
                int size = arrayListA1S.size();
                if (str != null) {
                    size--;
                }
                String strA0r = AbstractC22360AkL.A0r(AbstractC165607oQ.A09(c41681s6), size, R.plurals._name_removed__res_0x7f120052);
                C24750yX.A0C(strA0r);
                if (str != null) {
                    strA0r = AbstractC22356AkH.A0t(c479229a, str, strA0r, 2132023852);
                }
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(arrayListA1S);
                Iterator it3 = arrayListA1S.iterator();
                while (it3.hasNext()) {
                    arrayListA1S2.add(C18N.A0a(((CallParticipant) it3.next()).userId));
                }
                C51332Ox c51332OxA0O = c36571hz.A0O(ImmutableList.copyOf((Collection) arrayListA1S2), false);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                c1083656wA0c.A05(this.A01.A02);
                c1083656wA0c.A00 = strA0r.hashCode();
                c1083656wA0c.A08(strA0r);
                c1083656wA0c.A08 = c51332OxA0O;
                MigColorScheme migColorScheme = this.A01.A02;
                EGH egh = new EGH(this, 37);
                C24750yX.A0G(migColorScheme, 1);
                C5C3 c5c3 = new C5C3();
                c5c3.A00 = migColorScheme;
                c5c3.A01 = egh;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22355AkG.A1S(c1083656wA0c, c5c3);
                InterfaceC163557ke interfaceC163557keA00 = c1083656wA0c.A00();
                C24750yX.A0K(interfaceC163557keA00, "null cannot be cast to non-null type com.facebook.mig.listitem.medium.MigMediumListItem");
                A0t.add(C1087858z.A00(fbUserSession, c41681s6, (AnonymousClass574) interfaceC163557keA00));
            }
        }
        if (A0t.isEmpty()) {
            c2jgA00.A03(null);
            return null;
        }
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        Iterator it4 = A0t.iterator();
        while (it4.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it4);
        }
        return C2H5.A03(c41681s62, c2h4A0V);
    }
}
