package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.Hro, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37493Hro extends C4K7 {
    public View A00;

    @Override // p000X.C4K7
    public void Bro(C44C c44c, int i) {
    }

    @Override // p000X.C4K7
    public C44C Byn(ViewGroup viewGroup, int i) {
        View view = this.A00;
        AbstractC36440HSv.A0y(view, -1, viewGroup.getHeight());
        return new C37572Ht6(view);
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return 1;
    }
}
