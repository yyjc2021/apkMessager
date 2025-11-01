package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* loaded from: classes8.dex */
public final class IT0 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A01;

    public IT0() {
        super("NTTypeaheadResultsComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        List list;
        C38736IWz c38736IWz = (C38736IWz) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A00;
        C118825ig c118825ig = c38736IWz.A00;
        boolean z = c38736IWz.A02;
        boolean z2 = c38736IWz.A03;
        List list2 = c38736IWz.A01;
        L02 l02B0l = l02.B0l(57);
        if (l02B0l == null) {
            return null;
        }
        if (z) {
            L02 l02B0l2 = l02B0l.B0l(43);
            if (l02B0l2 != null) {
                return C36597Ha8.A01(c41681s6, l02B0l2, c118825ig);
            }
            return null;
        }
        List listAeZ = l02B0l.AeZ(41);
        List listAeZ2 = l02B0l.AeZ(42);
        if (!z2) {
            list = listAeZ2;
            if (!list2.isEmpty()) {
            }
        } else if (listAeZ != null) {
            ArrayList arrayListA0v = AnonymousClass001.A0v(list2);
            arrayListA0v.addAll(listAeZ);
            list = arrayListA0v;
        } else {
            list = list2;
        }
        int i = l02.getInt(54, 10);
        int size = list.size();
        List listSubList = list;
        if (size > i) {
            listSubList = list.subList(0, i);
        }
        if (listSubList.isEmpty()) {
            return null;
        }
        IIA iiaA05 = C38646ITm.A05(c41681s6);
        iiaA05.A29(Integer.toString(listSubList.hashCode()));
        C38646ITm c38646ITm = iiaA05.A01;
        c38646ITm.A01 = listSubList;
        BitSet bitSet = iiaA05.A02;
        bitSet.set(1);
        c38646ITm.A00 = c118825ig;
        bitSet.set(0);
        AbstractC88894Cm.A00(bitSet, iiaA05.A03);
        iiaA05.A0D();
        return iiaA05.A01;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38736IWz();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        String strA03;
        C38736IWz c38736IWz = (C38736IWz) abstractC64162vT;
        L02 l02 = this.A00;
        C118825ig c118825ig = this.A01;
        JO6 jo6 = (JO6) C28231Dh.A01(c41681s6.A0C, 115250);
        List listEmptyList = Collections.emptyList();
        L02 l02B0l = l02.B0l(57);
        if (l02B0l != null && (strA03 = L02.A03(l02B0l)) != null) {
            jo6.A00.put(strA03, new KEU(c41681s6));
        }
        c38736IWz.A02 = true;
        c38736IWz.A03 = false;
        c38736IWz.A01 = listEmptyList;
        c38736IWz.A00 = c118825ig;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
