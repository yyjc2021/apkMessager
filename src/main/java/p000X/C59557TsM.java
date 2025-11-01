package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.TsM */
/* loaded from: classes11.dex */
public final class C59557TsM implements CharSequence {
    public static final U9A A04 = AbstractC58515TKk.A00;
    public final String A00;
    public final List A01;
    public final List A02;
    public final List A03;

    public C59557TsM(List list, String str) {
        ArrayList arrayListA0t;
        List listA0s;
        this.A01 = list;
        this.A00 = str;
        ArrayList arrayListA0t2 = null;
        if (list != null) {
            int size = list.size();
            arrayListA0t = null;
            for (int i = 0; i < size; i++) {
                TSL tslA0a = AbstractC56225RyY.A0a(list, i);
                if (tslA0a.A02 instanceof C58741Tbs) {
                    arrayListA0t2 = arrayListA0t2 == null ? AnonymousClass001.A0t() : arrayListA0t2;
                    arrayListA0t2.add(tslA0a);
                } else if (tslA0a.A02 instanceof C58740Tbr) {
                    arrayListA0t = arrayListA0t == null ? AnonymousClass001.A0t() : arrayListA0t;
                    arrayListA0t.add(tslA0a);
                }
            }
        } else {
            arrayListA0t = null;
        }
        this.A03 = arrayListA0t2;
        this.A02 = arrayListA0t;
        if (arrayListA0t == null || (listA0s = AbstractC12100Xa.A0s(arrayListA0t, new C56262RzE(4))) == null || listA0s.isEmpty()) {
            return;
        }
        int i2 = ((TSL) AbstractC12100Xa.A0U(listA0s)).A00;
        AbstractC57332SlW abstractC57332SlW = AbstractC57732SuG.A00;
        C56372S3r c56372S3r = new C56372S3r();
        c56372S3r.A01 = new int[1];
        c56372S3r.A02(i2);
        int size2 = listA0s.size();
        for (int i3 = 1; i3 < size2; i3++) {
            TSL tslA0a2 = AbstractC56225RyY.A0a(listA0s, i3);
            while (true) {
                int i4 = c56372S3r.A00;
                if (i4 == 0) {
                    break;
                }
                int i5 = c56372S3r.A01[i4 - 1];
                if (tslA0a2.A01 >= i5) {
                    c56372S3r.A03(i4 - 1);
                } else {
                    int i6 = tslA0a2.A00;
                    if (i6 > i5) {
                        throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(i6, i5, "Paragraph overlap not allowed, end ", " should be less than or equal to "));
                    }
                }
            }
            c56372S3r.A02(tslA0a2.A00);
        }
    }

    @Override // java.lang.CharSequence
    /* renamed from: A00 */
    public C59557TsM subSequence(int i, int i2) {
        if (i > i2) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0g("start (", ") should be less or equal to end (", ')', i, i2));
        }
        if (i == 0 && i2 == this.A00.length()) {
            return this;
        }
        String strSubstring = this.A00.substring(i, i2);
        C24750yX.A0C(strSubstring);
        List list = this.A01;
        C59557TsM c59557TsM = TIw.A00;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayListA0r = C18O.A0r(list);
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Object obj = list.get(i3);
                if (TSL.A01((TSL) obj, i, i2)) {
                    TSL tsl = (TSL) obj;
                    arrayListA0r.add(new TSL(tsl.A02, tsl.A03, Math.max(i, tsl.A01) - i, Math.min(i2, tsl.A00) - i));
                }
            }
            if (!arrayListA0r.isEmpty()) {
                arrayList = arrayListA0r;
            }
        }
        return new C59557TsM(arrayList, strSubstring);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public final List A01(int i) {
        ?? A0r;
        List list = this.A01;
        if (list != null) {
            A0r = C18O.A0r(list);
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Object obj = list.get(i2);
                TSL tsl = (TSL) obj;
                if ((tsl.A02 instanceof AbstractC58737Tbo) && TSL.A01(tsl, 0, i)) {
                    A0r.add(obj);
                }
            }
        } else {
            A0r = C17700kr.A00;
        }
        C24750yX.A0K(A0r, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return A0r;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return this.A00.charAt(i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C59557TsM) {
                C59557TsM c59557TsM = (C59557TsM) obj;
                if (!C24750yX.areEqual(this.A00, c59557TsM.A00) || !C24750yX.areEqual(this.A01, c59557TsM.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + AnonymousClass001.A03(this.A01);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.A00.length();
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.A00;
    }

    public C59557TsM(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
