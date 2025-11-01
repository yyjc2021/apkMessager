package p000X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S6i extends THC implements UA7 {
    public final Drawable A00;
    public final MutableState A01;
    public final MutableState A02;
    public final C0K4 A03;

    public S6i(Drawable drawable) {
        this.A00 = drawable;
        C58616TZp c58616TZp = C58616TZp.A00;
        this.A01 = AbstractC58634Ta7.A02(c58616TZp, 0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        C0K4 c0k4 = TK9.A00;
        long jA0Q = (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC56226RyZ.A0Q(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        TMv tMv = new TMv();
        tMv.A00 = jA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = AbstractC58634Ta7.A02(c58616TZp, tMv, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutationPolicy<T of androidx.compose.runtime.SnapshotStateKt__SnapshotMutationPolicyKt.structuralEqualityPolicy>");
        this.A03 = AnonymousClass016.A01(C59819TyB.A00(this, 35));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054 A[Catch: all -> 0x0072, TRY_LEAVE, TryCatch #0 {all -> 0x0072, blocks: (B:20:0x0013, B:22:0x001c, B:24:0x0022, B:25:0x004c, B:26:0x0054), top: B:32:0x0013 }] */
    @Override // p000X.THC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(InterfaceC60177UCh interfaceC60177UCh) {
        Drawable drawable;
        C24750yX.A0G(interfaceC60177UCh, 0);
        UB7 ub7A00 = C58450TGl.A00(interfaceC60177UCh);
        ((Number) this.A01.getValue()).intValue();
        try {
            ub7A00.CtZ();
            if (Build.VERSION.SDK_INT < 31) {
                drawable = this.A00;
                if (drawable instanceof AnimatedImageDrawable) {
                    ub7A00.Ctn(AbstractC36439HSu.A01(interfaceC60177UCh.BEG()) / AbstractC36439HSu.A01(A01()), AbstractC56224RyX.A04(interfaceC60177UCh.BEG(), KeyPairVersion.UINT32MAX) / AbstractC56224RyX.A04(A01(), KeyPairVersion.UINT32MAX));
                } else {
                    drawable = this.A00;
                    long jBEG = interfaceC60177UCh.BEG();
                    drawable.setBounds(0, 0, C09670Ly.A01(AbstractC36440HSv.A00(jBEG)), C09670Ly.A01(AbstractC56224RyX.A03(jBEG)));
                }
            }
            drawable.draw(AbstractC58481TIl.A00(ub7A00));
        } finally {
            ub7A00.CsS();
        }
    }

    @Override // p000X.UA7
    public void onAbandoned() {
        onForgotten();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UA7
    public void onForgotten() {
        Drawable drawable = this.A00;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UA7
    public void onRemembered() {
        Drawable drawable = this.A00;
        drawable.setCallback((Drawable.Callback) this.A03.getValue());
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }
}
