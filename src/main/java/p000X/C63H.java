package p000X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.nativecode.NativeRoundingFilter;
import redex.C$StoreFenceHelper;

/* renamed from: X.63H, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C63H extends AbstractC36457HTv {
    public boolean A00 = true;
    public InterfaceC90034Hy A01;

    public C63H() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractC36457HTv
    public void A02(Bitmap bitmap) {
        NativeRoundingFilter.toCircleFast(bitmap, this.A00);
    }

    @Override // p000X.AbstractC36457HTv, p000X.C4ZN
    public InterfaceC90034Hy B6l() {
        InterfaceC90034Hy interfaceC90034Hy = this.A01;
        if (interfaceC90034Hy != null) {
            return interfaceC90034Hy;
        }
        L7M l7m = new L7M(this.A00 ? "RoundAsCirclePostprocessor#AntiAliased" : "RoundAsCirclePostprocessor");
        this.A01 = l7m;
        return l7m;
    }
}
