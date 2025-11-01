package p000X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import java.util.Arrays;

/* renamed from: X.9Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C194769Gq extends AbstractC36457HTv {
    public int A00;
    public int A01;
    public InterfaceC90034Hy A02;

    @Override // p000X.AbstractC36457HTv
    public void A02(Bitmap bitmap) {
        NativeBlurFilter.iterativeBoxBlur(bitmap, this.A01, this.A00);
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        InterfaceC90034Hy interfaceC90034Hy = this.A02;
        if (interfaceC90034Hy != null) {
            return interfaceC90034Hy;
        }
        L7M l7m = new L7M(C18N.A0x(null, "i%dr%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(this.A01), this.A00), 2)));
        this.A02 = l7m;
        return l7m;
    }
}
