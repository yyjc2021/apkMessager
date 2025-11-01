package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.05z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C064105z implements Comparable {
    public List A00;
    public List A01;
    public List A02;
    public List A03;
    public List A04;
    public List A05;
    public final int A06;
    public final int A07;
    public final int A08;

    public static boolean A00(List list, List list2) {
        if (list == null && list2 == null) {
            return true;
        }
        return list != null && list2 != null && list.size() == list2.size() && list.containsAll(list2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C064105z c064105z = (C064105z) obj;
                if (this.A07 != c064105z.A07 || this.A06 != c064105z.A06 || !A00(this.A04, c064105z.A04) || !A00(this.A05, c064105z.A05) || !A00(this.A00, c064105z.A00) || !A00(this.A01, c064105z.A01) || !A00(this.A03, c064105z.A03) || !A00(this.A02, c064105z.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public void A01() {
        int i = this.A08;
        if (i != -1) {
            List list = this.A04;
            int size = i - (list == null ? 0 : list.size());
            List list2 = this.A00;
            int size2 = size - (list2 == null ? 0 : list2.size());
            List list3 = this.A03;
            A02("qpl_internal__lost_annotation_count", size2 - (list3 != null ? list3.size() : 0));
        }
    }

    public void A02(String str, int i) {
        List arrayList = this.A00;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A00 = arrayList;
        }
        if (this.A01 == null) {
            this.A01 = new ArrayList();
        }
        arrayList.add(str);
        this.A01.add(Integer.valueOf(i));
    }

    @NeverInline
    public void A03(String str, long j) {
        List listA0t = this.A03;
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
            this.A03 = listA0t;
        }
        if (this.A02 == null) {
            this.A02 = AnonymousClass001.A0t();
        }
        listA0t.add(str);
        this.A02.add(Long.valueOf(j));
    }

    public void A04(String str, String str2) {
        List arrayList = this.A04;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.A04 = arrayList;
        }
        if (this.A05 == null) {
            this.A05 = new ArrayList();
        }
        arrayList.add(str);
        this.A05.add(str2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C064105z c064105z = (C064105z) obj;
        int i = this.A07;
        int i2 = c064105z.A07;
        if (i == i2 && (i = this.A06) == (i2 = c064105z.A06)) {
            return 0;
        }
        return i < i2 ? -1 : 1;
    }

    public int hashCode() {
        int iHashCode = ((217 + this.A07) * 31) + this.A06;
        List list = this.A04;
        if (list != null) {
            iHashCode = (iHashCode * 31) + list.hashCode();
        }
        List list2 = this.A05;
        if (list2 != null) {
            iHashCode = (iHashCode * 31) + list2.hashCode();
        }
        List list3 = this.A00;
        if (list3 != null) {
            iHashCode = (iHashCode * 31) + list3.hashCode();
        }
        List list4 = this.A01;
        if (list4 != null) {
            iHashCode = (iHashCode * 31) + list4.hashCode();
        }
        List list5 = this.A03;
        if (list5 != null) {
            iHashCode = (iHashCode * 31) + list5.hashCode();
        }
        List list6 = this.A02;
        return list6 != null ? (iHashCode * 31) + list6.hashCode() : iHashCode;
    }

    public C064105z(int i, int i2, int i3) {
        this.A07 = i;
        this.A06 = i2;
        this.A08 = i3;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MarkerRecord{markerId=");
        sbA0k.append(this.A07);
        sbA0k.append(", instanceKey=");
        sbA0k.append(this.A06);
        sbA0k.append(", strAnnotationKeys=");
        sbA0k.append(this.A04);
        sbA0k.append(", strAnnotationValues=");
        sbA0k.append(this.A05);
        sbA0k.append(", intAnnotationKeys=");
        sbA0k.append(this.A00);
        sbA0k.append(", intAnnotationValues=");
        sbA0k.append(this.A01);
        sbA0k.append(", pointNames=");
        sbA0k.append(this.A03);
        sbA0k.append(", pointDurations=");
        sbA0k.append(this.A02);
        return AnonymousClass001.A0f(sbA0k);
    }
}
