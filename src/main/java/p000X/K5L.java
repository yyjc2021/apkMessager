package p000X;

import android.graphics.drawable.Drawable;

/* loaded from: classes8.dex */
public final class K5L implements InterfaceC111635Lg {
    public final /* synthetic */ int A00;
    public final /* synthetic */ HTi A01;

    public K5L(HTi hTi, int i) {
        this.A01 = hTi;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC111635Lg
    public Drawable AkZ() {
        return this.A01.A02(this.A00);
    }

    @Override // p000X.InterfaceC111635Lg
    public Drawable CyY(Drawable drawable) {
        return this.A01.A03(drawable, this.A00);
    }
}
