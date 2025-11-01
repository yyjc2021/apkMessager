package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import java.util.List;

/* renamed from: X.Tft */
/* loaded from: classes11.dex */
public final class C58966Tft implements EAY {
    public final /* synthetic */ C27329Csm A00;

    public C58966Tft(C27329Csm c27329Csm) {
        this.A00 = c27329Csm;
    }

    @Override // p000X.EAY
    public boolean Bzh(int i) {
        TG3 tg3 = this.A00.A03.A00.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        tg3.A02(i);
        return true;
    }

    @Override // p000X.EAY
    public void C6S(int i, boolean z) {
        if (z) {
            return;
        }
        TG3 tg3 = this.A00.A03.A00.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        if (i < 0 || i >= tg3.A07.size() - 1) {
            return;
        }
        String str = ((PollingDraftOption) tg3.A07.get(i)).A05;
        C24750yX.A0C(str);
        String strA0r = AbstractC93744aC.A0r(str);
        if (strA0r == null || strA0r.length() == 0) {
            tg3.A02(i);
        }
    }

    @Override // p000X.EAY
    public void C92() {
        RecyclerView recyclerViewA02 = this.A00.A01.A02();
        if (recyclerViewA02 != null) {
            recyclerViewA02.scrollBy(0, 18);
        }
    }

    @Override // p000X.EAY
    public void CZF(int i, String str) {
        boolean z;
        TG3 tg3 = this.A00.A03.A00.A03;
        if (tg3 == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        if (i < 0 || i >= tg3.A07.size()) {
            return;
        }
        List list = tg3.A07;
        AbstractC56226RyZ.A1B(str, list, i);
        boolean zA00 = TG3.A00(tg3);
        if (tg3.A09 != zA00) {
            tg3.A09 = zA00;
            z = true;
        } else {
            z = false;
        }
        if (i == list.size() - 1) {
            AbstractC56225RyY.A1M(tg3.A07);
        } else if (!z) {
            return;
        }
        tg3.A01();
    }
}
