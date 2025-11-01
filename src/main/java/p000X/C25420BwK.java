package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwK, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25420BwK extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E84 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C25420BwK() {
        super("RoomParticipants");
        this.A07 = true;
    }

    public static C24021BXu A05(C41681s6 c41681s6) {
        C25420BwK c25420BwK = new C25420BwK();
        C24021BXu c24021BXu = new C24021BXu(c25420BwK, c41681s6, 0, 0);
        c24021BXu.A03 = new String[]{"activeParticipantCount", "activeParticipants", "colorScheme", "fbUserSession", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24021BXu.A02 = bitSetA1D;
        c24021BXu.A01 = c25420BwK;
        c24021BXu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24021BXu;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -518674771) {
            E84 e84 = ((C25420BwK) c89744Gn.A00.A01).A02;
            C24750yX.A0G(e84, 2);
            e84.CR1();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        String strA0r;
        HT1 ht1;
        int i;
        Object[] objArrA1a;
        ImmutableList immutableList = this.A04;
        int i2 = this.A00;
        MigColorScheme migColorScheme = this.A03;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, immutableList);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(fbUserSession, 4);
        C271918d c271918dA00 = C271918d.A00(82425);
        if (i2 <= 0) {
            return null;
        }
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        if (z) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(C18N.A0Z(it).A0n);
            }
            c1gbA2N = null;
            if (!arrayListA1R.isEmpty()) {
                C56842ge c56842geA05 = C56832gd.A05(c41681s6);
                c56842geA05.A2T(fbUserSession);
                AbstractC22356AkH.A1M(c56842geA05, null, arrayListA1R);
                int size = immutableList.size();
                if (size < i2) {
                    size = i2;
                }
                c56842geA05.A01.A00 = size;
                c56842geA05.A2S(3);
                c56842geA05.A2R(40.0f);
                c56842geA05.A2W(zA0Q);
                c56842geA05.A2U(migColorScheme);
                c56842geA05.A1B(4);
                c1gbA2N = c56842geA05.A2N();
            }
        } else {
            c1gbA2N = null;
        }
        c26uA0Q.A2P(c1gbA2N);
        CUC cuc = (CUC) c271918dA00.get();
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        List listA0p = AbstractC12100Xa.A0p(immutableList, 3);
        ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA0p);
        Iterator it2 = listA0p.iterator();
        while (it2.hasNext()) {
            arrayListA1R2.add(cuc.A03.A01(C18N.A0Z(it2)));
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : arrayListA1R2) {
            String str = (String) obj;
            if (str != null && !AbstractC18130li.A0Q(str)) {
                arrayListA0t.add(obj);
            }
        }
        int size2 = 3;
        if ((arrayListA0t.size() != 3 || i2 != 3) && (size2 = arrayListA0t.size()) > 2) {
            size2 = 2;
        }
        int i3 = i2 >= arrayListA0t.size() ? i2 - size2 : 0;
        if (size2 != 0) {
            if (size2 != zA0Q) {
                if (size2 != 3) {
                    ht1 = cuc.A02;
                    if (i3 == 0) {
                        strA0r = AbstractC165617oR.A0t(ht1, arrayListA0t.get(0), arrayListA0t.get(zA0Q ? 1 : 0), 2132017917);
                        C24750yX.A0F(strA0r);
                    } else {
                        i = R.plurals._name_removed__res_0x7f120008;
                        objArrA1a = C18O.A1a(arrayListA0t.get(0), arrayListA0t.get(zA0Q ? 1 : 0), i3);
                        strA0r = ht1.getQuantityString(i, i3, objArrA1a);
                        C24750yX.A0F(strA0r);
                    }
                } else {
                    strA0r = cuc.A02.getString(2132017916, arrayListA0t.get(0), arrayListA0t.get(zA0Q ? 1 : 0), arrayListA0t.get(2));
                }
            } else if (i3 == 0) {
                strA0r = AbstractC93744aC.A0l(cuc.A02, arrayListA0t.get(0), 2132017915);
                C24750yX.A0F(strA0r);
            } else {
                ht1 = cuc.A02;
                i = R.plurals._name_removed__res_0x7f120007;
                objArrA1a = AnonymousClass001.A1a(arrayListA0t.get(0), i3);
                strA0r = ht1.getQuantityString(i, i3, objArrA1a);
                C24750yX.A0F(strA0r);
            }
            c2heA0o.A2q(strA0r);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A2Q();
            c2heA0o.A2Z();
            c2heA0o.A2U();
            AbstractC165607oQ.A1L(c26uA0Q, c2heA0o);
            return c26uA0Q.A00;
        }
        strA0r = AbstractC22360AkL.A0r(cuc.A02, i3, R.plurals._name_removed__res_0x7f120006);
        C24750yX.A0C(strA0r);
        c2heA0o.A2q(strA0r);
        c2heA0o.A2p(migColorScheme);
        c2heA0o.A2Q();
        c2heA0o.A2Z();
        c2heA0o.A2U();
        AbstractC165607oQ.A1L(c26uA0Q, c2heA0o);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A04, this.A03, this.A05, this.A01, Boolean.valueOf(this.A06), this.A02, Boolean.valueOf(this.A07), C18N.A0g()};
    }
}
