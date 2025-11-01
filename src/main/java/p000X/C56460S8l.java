package p000X;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* renamed from: X.S8l */
/* loaded from: classes11.dex */
public class C56460S8l extends AbstractC59561TsQ {
    public int A01;
    public ArrayList A02 = AnonymousClass001.A0t();
    public boolean A03 = true;
    public boolean A04 = false;
    public int A00 = 0;

    @Override // p000X.AbstractC59561TsQ
    /* renamed from: A0C */
    public AbstractC59561TsQ clone() {
        C56460S8l c56460S8l = (C56460S8l) super.clone();
        c56460S8l.A02 = AnonymousClass001.A0t();
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ abstractC59561TsQClone = AbstractC59561TsQ.A05(this, i).clone();
            c56460S8l.A02.add(abstractC59561TsQClone);
            abstractC59561TsQClone.A0B = c56460S8l;
        }
        return c56460S8l;
    }

    @Override // p000X.AbstractC59561TsQ
    public String A0G(String str) {
        String strA0G = super.A0G(str);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i >= arrayList.size()) {
                return strA0G;
            }
            strA0G = AbstractC10760Rg.A0k(strA0G, "\n", ((AbstractC59561TsQ) arrayList.get(i)).A0G(AbstractC10760Rg.A0Z(str, "  ")));
            i++;
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0H() {
        super.A0H();
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0H();
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0J() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i >= arrayList.size()) {
                super.A0J();
                return;
            } else {
                ((AbstractC59561TsQ) arrayList.get(i)).A0J();
                i++;
            }
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public /* bridge */ /* synthetic */ void A0S(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i >= arrayList.size()) {
                super.A0S(view);
                return;
            } else {
                ((AbstractC59561TsQ) arrayList.get(i)).A0S(view);
                i++;
            }
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0T(View view) {
        super.A0T(view);
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0T(view);
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public /* bridge */ /* synthetic */ void A0U(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i >= arrayList.size()) {
                super.A0U(view);
                return;
            } else {
                ((AbstractC59561TsQ) arrayList.get(i)).A0U(view);
                i++;
            }
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0V(View view) {
        super.A0V(view);
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0V(view);
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0W(ViewGroup viewGroup) {
        super.A0W(viewGroup);
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0W(viewGroup);
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0a(THt tHt) {
        super.A0a(tHt);
        this.A00 |= 4;
        if (this.A02 == null) {
            return;
        }
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i >= arrayList.size()) {
                return;
            }
            ((AbstractC59561TsQ) arrayList.get(i)).A0a(tHt);
            i++;
        }
    }

    @Override // p000X.AbstractC59561TsQ
    public /* bridge */ /* synthetic */ void A0c(UAk uAk) {
        super.A0c(uAk);
    }

    @Override // p000X.AbstractC59561TsQ
    public /* bridge */ /* synthetic */ void A0d(UAk uAk) {
        super.A0d(uAk);
    }

    @Override // p000X.AbstractC59561TsQ
    public void A0g(TN1 tn1) {
        super.A0g(tn1);
        int size = this.A02.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0g(tn1);
        }
    }

    @Override // p000X.AbstractC59561TsQ
    /* renamed from: A0m */
    public void A0O(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.A02;
            if (i2 >= arrayList.size()) {
                super.A0O(i);
                return;
            } else {
                ((AbstractC59561TsQ) arrayList.get(i2)).A0O(i);
                i2++;
            }
        }
    }

    public void A0n(long j) {
        ArrayList arrayList;
        super.A01 = j;
        if (j < 0 || (arrayList = this.A02) == null) {
            return;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC59561TsQ.A05(this, i).A0P(j);
        }
    }

    public void A0o(AbstractC59561TsQ abstractC59561TsQ) {
        this.A02.add(abstractC59561TsQ);
        abstractC59561TsQ.A0B = this;
        long j = super.A01;
        if (j >= 0) {
            abstractC59561TsQ.A0P(j);
        }
        if ((this.A00 & 1) != 0) {
            abstractC59561TsQ.A0R(this.A05);
        }
        if ((this.A00 & 2) != 0) {
            abstractC59561TsQ.A0e(this.A0A);
        }
        if ((this.A00 & 4) != 0) {
            abstractC59561TsQ.A0a(this.A06);
        }
        if ((this.A00 & 8) != 0) {
            abstractC59561TsQ.A0b(this.A07);
        }
    }
}
