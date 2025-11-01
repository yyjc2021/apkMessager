package p000X;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* loaded from: classes8.dex */
public final class K3F implements InterfaceC55616Rld {
    public final /* synthetic */ int A00;

    public K3F(int i) {
        this.A00 = i;
    }

    @Override // p000X.InterfaceC55616Rld
    public /* bridge */ /* synthetic */ Object BMd() {
        return new PorterDuffColorFilter(this.A00, PorterDuff.Mode.SRC_ATOP);
    }
}
