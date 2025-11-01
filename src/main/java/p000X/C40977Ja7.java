package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Ja7 */
/* loaded from: classes8.dex */
public final class C40977Ja7 {
    public final String A00;
    public final List A01;
    public final List A02;
    public final List A03;
    public final List A04;

    public C40977Ja7(String str, List list, List list2, List list3) {
        C24750yX.A0G(list, 2);
        this.A00 = str;
        this.A03 = list;
        this.A02 = list2;
        this.A04 = list3;
        this.A01 = AbstractC12100Xa.A0e(list2 == null ? C17700kr.A00 : list2, list);
    }

    public final boolean A00() {
        List list = this.A01;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (C41901JrM.A00(it).Ar2()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40977Ja7) {
                C40977Ja7 c40977Ja7 = (C40977Ja7) obj;
                if (!C24750yX.areEqual(this.A00, c40977Ja7.A00) || !C24750yX.areEqual(this.A03, c40977Ja7.A03) || !C24750yX.areEqual(this.A02, c40977Ja7.A02) || !C24750yX.areEqual(this.A04, c40977Ja7.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass002.A03(this.A03, C18P.A05(this.A00) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RichResponseDataModel(responseId=");
        sbA0k.append(this.A00);
        sbA0k.append(", richResponseSections=");
        sbA0k.append(this.A03);
        sbA0k.append(", richResponseFooterSections=");
        sbA0k.append(this.A02);
        sbA0k.append(", nestedRichResponseDataModels=");
        return AnonymousClass001.A0a(this.A04, sbA0k);
    }
}
