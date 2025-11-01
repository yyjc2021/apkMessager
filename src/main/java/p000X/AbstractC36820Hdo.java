package p000X;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* renamed from: X.Hdo */
/* loaded from: classes8.dex */
public abstract class AbstractC36820Hdo extends C4K7 {
    public int A00;
    public int A01;
    public RecyclerView A02;
    public List A03 = AnonymousClass001.A0t();
    public final C36826Hdv A04;

    public AbstractC36820Hdo(C36826Hdv c36826Hdv) {
        this.A04 = c36826Hdv;
        A0D(true);
    }

    @Override // p000X.C4K7
    public void Bpl(RecyclerView recyclerView) {
        this.A02 = recyclerView;
    }

    @Override // p000X.C4K7
    public void C0G(RecyclerView recyclerView) {
        this.A02 = null;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A03.size();
    }

    @Override // p000X.C4K7
    public long getItemId(int i) {
        return ((C36825Hdu) this.A03.get(i)).A01.A04;
    }
}
