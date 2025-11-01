package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.S9r */
/* loaded from: classes11.dex */
public final class C56479S9r extends AbstractC58418TEj {
    public int A00;
    public List A01;

    public C56479S9r(List list, int i) {
        super(list, null);
        this.A00 = i;
        this.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public int A00(C1EN c1en) {
        List list = this.A01;
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = ((C58455TGw) list.get(i)).A00(c1en);
        }
        c1en.A0D(4, size, 4);
        for (int i2 = size - 1; i2 >= 0; i2--) {
            c1en.A06(iArr[i2]);
        }
        int iA03 = c1en.A03();
        Map map = super.A01;
        int size2 = map.size();
        int[] iArr2 = new int[size2];
        Iterator itA12 = AnonymousClass001.A12(map);
        for (int i3 = 0; i3 < size2; i3++) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            int iA04 = c1en.A04(AnonymousClass001.A0j(entryA13));
            int iA042 = c1en.A04(AnonymousClass001.A0i(entryA13));
            c1en.A08(2);
            c1en.A0A(0, iA04);
            c1en.A0A(1, iA042);
            iArr2[i3] = c1en.A02();
        }
        c1en.A0D(4, size2, 4);
        for (int i4 = size2 - 1; i4 >= 0; i4--) {
            c1en.A06(iArr2[i4]);
        }
        int iA032 = c1en.A03();
        c1en.A08(4);
        c1en.A0C(0, this.A00, 0);
        c1en.A0A(2, iA03);
        c1en.A0A(3, iA032);
        return c1en.A02();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C56479S9r) {
                C56479S9r c56479S9r = (C56479S9r) obj;
                if (this.A00 != c56479S9r.A00 || !this.A01.equals(c56479S9r.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.A00) * 31) + this.A01.hashCode();
    }
}
