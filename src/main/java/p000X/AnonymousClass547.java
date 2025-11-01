package p000X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.Deprecated;

@Deprecated(message = "ControllerListenerWrapper is only supposed to be used for DraweeMigration.")
/* renamed from: X.547 */
/* loaded from: classes4.dex */
public final class AnonymousClass547 implements InterfaceC60151UAv {
    public final InterfaceC44586Kz6 A00;

    public AnonymousClass547(InterfaceC44586Kz6 interfaceC44586Kz6) {
        this.A00 = interfaceC44586Kz6;
    }

    public static final String A00(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append('v');
        sb.append(j);
        return sb.toString();
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        this.A00.C4d(A00(j), th);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        InterfaceC44586Kz6 interfaceC44586Kz6 = this.A00;
        String strA00 = A00(j);
        boolean z = drawable instanceof Animatable;
        Object obj = drawable;
        if (!z) {
            obj = null;
        }
        interfaceC44586Kz6.C5i((Animatable) obj, c4lf, strA00);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
        this.A00.C9t(A00(j), th);
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        this.A00.C9v(A00(j), c4lf);
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
        this.A00.COm(A00(j));
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        this.A00.CXT(A00(j), obj);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.fresco.vito.draweesupport.ControllerListenerWrapper");
                if (!C24750yX.areEqual(this.A00, ((AnonymousClass547) obj).A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
