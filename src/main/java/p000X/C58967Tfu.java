package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import java.util.List;

/* renamed from: X.Tfu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58967Tfu implements EAY {
    public final /* synthetic */ C57198SiY A00;

    public C58967Tfu(C57198SiY c57198SiY) {
        this.A00 = c57198SiY;
    }

    @Override // p000X.EAY
    public boolean Bzh(int i) {
        TSA tsa = this.A00.A06.A00.A06;
        if (tsa == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        List list = tsa.A0C;
        if (i < 0 || i >= list.size() - 1) {
            return true;
        }
        list.remove(i);
        tsa.A03();
        return true;
    }

    @Override // p000X.EAY
    public void C6S(int i, boolean z) {
        if (z) {
            return;
        }
        TSA tsa = this.A00.A06.A00.A06;
        if (tsa == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        List list = tsa.A0C;
        if (i < 0 || i >= list.size() - 1) {
            return;
        }
        String str = ((PollingDraftOption) list.get(i)).A05;
        C24750yX.A0C(str);
        String strA0r = AbstractC93744aC.A0r(str);
        if (strA0r == null || strA0r.length() == 0) {
            List list2 = tsa.A0C;
            if (i < list2.size() - 1) {
                list2.remove(i);
                tsa.A03();
            }
        }
    }

    @Override // p000X.EAY
    public void C92() {
        RecyclerView recyclerViewA02 = this.A00.A02.A02();
        if (recyclerViewA02 != null) {
            recyclerViewA02.scrollBy(0, 18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006b  */
    @Override // p000X.EAY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZF(int i, String str) {
        boolean z;
        boolean z2;
        TSA tsa = this.A00.A06.A00.A06;
        if (tsa == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        List list = tsa.A0C;
        if (i < 0 || i >= list.size()) {
            return;
        }
        String str2 = ((PollingDraftOption) list.get(i)).A05;
        C24750yX.A0C(str2);
        AbstractC56226RyZ.A1B(str, list, i);
        if (tsa.A0E || i != list.size() - 1) {
            z = false;
        } else {
            AbstractC56225RyY.A1M(tsa.A0C);
            z = true;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length) {
            int i3 = length;
            if (!z3) {
                i3 = i2;
            }
            boolean zA1J = AbstractC93764aE.A1J(str, i3);
            if (z3) {
                if (!zA1J) {
                    break;
                } else {
                    length--;
                }
            } else if (zA1J) {
                i2++;
            } else {
                z3 = true;
            }
        }
        String strA0o = AbstractC93754aD.A0o(length, i2, str);
        if (strA0o != null) {
            z2 = strA0o.length() == 0;
        }
        int length2 = str2.length() - 1;
        int i4 = 0;
        boolean z4 = false;
        while (i4 <= length2) {
            int i5 = length2;
            if (!z4) {
                i5 = i4;
            }
            boolean zA1J2 = AbstractC93764aE.A1J(str2, i5);
            if (z4) {
                if (!zA1J2) {
                    break;
                } else {
                    length2--;
                }
            } else if (zA1J2) {
                i4++;
            } else {
                z4 = true;
            }
        }
        String strA0o2 = AbstractC93754aD.A0o(length2, i4, str2);
        if (z2 != (strA0o2 == null || strA0o2.length() == 0) || z) {
            tsa.A03();
        }
    }
}
