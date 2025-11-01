package p000X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* renamed from: X.4K7 */
/* loaded from: classes3.dex */
public abstract class C4K7 {
    public final C44371xF A01 = new C44371xF();
    public boolean A00 = false;

    public final void A07() {
        this.A01.A00();
    }

    @NeverInline
    public final void A08(int i) {
        this.A01.A04(i, 1, null);
    }

    public final void A09(int i) {
        this.A01.A03(i, 1);
    }

    @NeverInline
    public final void A0A(int i, int i2) {
        this.A01.A04(i, i2, null);
    }

    public final void A0B(int i, int i2, Object obj) {
        this.A01.A04(i, i2, obj);
    }

    public final void A0C(int i, Object obj) {
        this.A01.A04(i, 1, obj);
    }

    public void A0D(boolean z) {
        if (this.A01.A05()) {
            throw AnonymousClass001.A0P("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }
        this.A00 = z;
    }

    public void A0E(C44C c44c) {
    }

    public void A0F(C44C c44c) {
    }

    public boolean A0G(C44C c44c) {
        return false;
    }

    public void A0H(C44C c44c) {
    }

    public void A0I(C44C c44c, List list, int i) {
        Bro(c44c, i);
    }

    public void Bpl(RecyclerView recyclerView) {
    }

    public abstract void Bro(C44C c44c, int i);

    public abstract C44C Byn(ViewGroup viewGroup, int i);

    public void C0G(RecyclerView recyclerView) {
    }

    public void Cm8(AbstractC872343z abstractC872343z) {
        this.A01.registerObserver(abstractC872343z);
    }

    public void DGo(AbstractC872343z abstractC872343z) {
        this.A01.unregisterObserver(abstractC872343z);
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1L;
    }

    public int getItemViewType(int i) {
        return 0;
    }
}
