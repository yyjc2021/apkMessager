package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;

/* loaded from: classes6.dex */
public final class BTE extends C0JW {

    /* renamed from: $t */
    public final int f1107$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;
    public final boolean A04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTE(int i) {
        this(null, null, C17700kr.A00);
        this.f1107$t = i;
        this.f1107$t = 2;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f1107$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTE)) {
                    return false;
                }
                BTE bte = (BTE) obj;
                if (bte.f1107$t != 0 || !C24750yX.areEqual(this.A03, bte.A03) || !C24750yX.areEqual(this.A02, bte.A02) || this.A04 != bte.A04 || !C24750yX.areEqual(this.A00, bte.A00)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = bte.A01;
                break;
                break;
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTE)) {
                    return false;
                }
                BTE bte2 = (BTE) obj;
                if (bte2.f1107$t != 2 || !C24750yX.areEqual(this.A02, bte2.A02) || !C24750yX.areEqual(this.A00, bte2.A00) || !C24750yX.areEqual(this.A01, bte2.A01) || this.A04 != bte2.A04) {
                    return false;
                }
                obj2 = this.A03;
                obj3 = bte2.A03;
                break;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BTE)) {
                    return false;
                }
                BTE bte3 = (BTE) obj;
                if (bte3.f1107$t != 3 || !C24750yX.areEqual(this.A03, bte3.A03) || !C24750yX.areEqual(this.A01, bte3.A01) || this.A04 != bte3.A04) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = bte3.A00;
                break;
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA01;
        int iA00;
        switch (this.f1107$t) {
            case 0:
                iA00 = (AbstractC56782gY.A01(((C18P.A05(this.A03) * 31) + C18P.A05(this.A02)) * 31, this.A04) + AnonymousClass001.A00(this.A00)) * 31;
                iA01 = AbstractC93734aB.A02(this.A01);
                break;
            case 1:
            default:
                return super.hashCode();
            case 2:
                iA00 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, ((C18P.A05(this.A02) * 31) + AnonymousClass001.A00(this.A00)) * 31), this.A04);
                iA01 = AbstractC93734aB.A04(this.A03);
                break;
            case 3:
                iA01 = AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A03)), this.A04);
                iA00 = AnonymousClass001.A00(this.A00);
                break;
        }
        return iA00 + iA01;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTE(String str, boolean z) {
        this((BT6) null, str, (String) null, (List) null, z);
        this.f1107$t = 0;
    }

    public BTE(BSQ bsq, String str, List list) {
        this.f1107$t = 2;
        this.A02 = str;
        this.A00 = bsq;
        this.A01 = list;
        this.A04 = false;
        this.A03 = null;
    }

    public BTE(ThreadSummary threadSummary, String str, List list, boolean z) {
        this.f1107$t = 3;
        C24750yX.A0G(list, 2);
        this.A03 = str;
        this.A01 = list;
        this.A04 = z;
        this.A00 = threadSummary;
        this.A02 = C18O.A0j(", ", list, null);
    }

    public BTE(C27089Cog c27089Cog, CharSequence charSequence, String str, String str2, boolean z) {
        this.f1107$t = 1;
        this.A01 = c27089Cog;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = charSequence;
        this.A04 = z;
    }

    public BTE(BT6 bt6, String str, String str2, List list, boolean z) {
        this.f1107$t = 0;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = z;
        this.A00 = bt6;
        this.A01 = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BTE(ThreadSummary threadSummary, String str, List list, int i) {
        this((i & 8) != 0 ? null : threadSummary, str, list, false);
        this.f1107$t = 3;
    }
}
