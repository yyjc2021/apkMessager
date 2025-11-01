package p000X;

import android.view.View;

/* renamed from: X.KIc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42708KIc implements InterfaceC44362KvQ {
    public final /* synthetic */ AbstractC41920Jrl A00;

    public C42708KIc(AbstractC41920Jrl abstractC41920Jrl) {
        this.A00 = abstractC41920Jrl;
    }

    @Override // p000X.InterfaceC44362KvQ
    public void C0z(View view) {
        if (view.getParent() != null) {
            view.setVisibility(8);
        }
        this.A00.A07(0);
    }
}
