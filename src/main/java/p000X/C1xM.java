package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1xM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1xM {
    public int A00;
    public int A01;
    public boolean A02;
    public int A03;
    public int A04;
    public int A05;
    public final AnonymousClass476 A07;
    public final List A08 = new ArrayList(2);
    public final C44451xO A06 = new AbstractC89334Eq() { // from class: X.1xO
        @Override // p000X.AbstractC89334Eq
        public void A07(RecyclerView recyclerView, int i, int i2) {
            this.A00.A00(0);
        }
    };

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1xO] */
    public C1xM(AnonymousClass476 anonymousClass476, int i, int i2) {
        this.A00 = i;
        this.A01 = i2;
        this.A07 = anonymousClass476;
        this.A03 = anonymousClass476.AUJ();
        this.A04 = anonymousClass476.AUO();
        this.A05 = anonymousClass476.getItemCount();
    }

    public final void A00(int i) {
        AnonymousClass476 anonymousClass476 = this.A07;
        int iAUL = anonymousClass476.AUL();
        int iAUP = anonymousClass476.AUP();
        int iAUJ = anonymousClass476.AUJ();
        int iAUO = anonymousClass476.AUO();
        int itemCount = anonymousClass476.getItemCount();
        if (iAUL < 0 || iAUP < 0) {
            return;
        }
        if (iAUL == this.A00 && iAUP == this.A01 && iAUJ == this.A03 && iAUO == this.A04 && itemCount == this.A05 && i != 1) {
            return;
        }
        this.A00 = iAUL;
        this.A01 = iAUP;
        this.A03 = iAUJ;
        this.A04 = iAUO;
        this.A05 = itemCount;
        this.A02 = false;
        synchronized (this) {
            List list = this.A08;
            if (list.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList(list);
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((C44Y) arrayList.get(i2)).DKS(iAUL, iAUP, iAUJ, iAUO, i);
            }
        }
    }

    public final void A01(C44Y c44y) {
        if (c44y != null) {
            synchronized (this) {
                this.A08.add(c44y);
            }
        }
    }

    public final void A02(C44Y c44y) {
        if (c44y != null) {
            synchronized (this) {
                List list = this.A08;
                if (!list.isEmpty()) {
                    list.remove(c44y);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A03(boolean z) {
        boolean z2;
        if (!this.A02) {
            z2 = z;
        }
        this.A02 = z2;
    }

    public final boolean A04() {
        return this.A00 < 0 || this.A01 < 0 || this.A02;
    }

    public final boolean A05(int i, int i2) {
        return A04() || i2 == -1 || i <= Math.max((this.A00 + i2) - 1, this.A01);
    }
}
