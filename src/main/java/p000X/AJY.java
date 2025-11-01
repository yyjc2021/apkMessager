package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class AJY implements InterfaceC22041Aed {
    public final /* synthetic */ int A00;
    public final /* synthetic */ MigColorScheme A01;

    public AJY(MigColorScheme migColorScheme, int i) {
        this.A00 = i;
        this.A01 = migColorScheme;
    }

    @Override // p000X.InterfaceC22041Aed
    public final Drawable AVy() {
        return AbstractC50172Iv.A03(this.A00, 0, this.A01.B7V());
    }
}
