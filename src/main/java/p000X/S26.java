package p000X;

import android.graphics.drawable.Drawable;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;

/* loaded from: classes11.dex */
public final class S26 implements InterfaceC60151UAv {
    public final List A00 = AnonymousClass001.A0u(2);

    @NeverInline
    public S26() {
    }

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).C4k(drawable, th, j);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        List list = this.A00;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                ((InterfaceC60151UAv) list.get(i2)).C5g(drawable, c4lf, i, j);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).C9r(j, th);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).C9w(c4lf, j);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).CKE(drawable, j);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).COj(j);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        List list = this.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ((InterfaceC60151UAv) list.get(i)).CXS(j, obj);
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }
}
