package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.Tf1, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58921Tf1 implements InterfaceC60151UAv {
    public InterfaceC60151UAv[] A00;

    @Override // p000X.InterfaceC60151UAv
    public void C4k(Drawable drawable, Throwable th, long j) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.C4k(drawable, th, j);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C5g(Drawable drawable, C4LF c4lf, int i, long j) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.C5g(drawable, c4lf, i, j);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9r(long j, Throwable th) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.C9r(j, th);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void C9w(C4LF c4lf, long j) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.C9w(c4lf, j);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void CKE(Drawable drawable, long j) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.CKE(drawable, j);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void COj(long j) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.COj(j);
            }
        }
    }

    @Override // p000X.InterfaceC60151UAv
    public void CXS(long j, Object obj) {
        for (InterfaceC60151UAv interfaceC60151UAv : this.A00) {
            if (interfaceC60151UAv != null) {
                interfaceC60151UAv.CXS(j, obj);
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58921Tf1) {
                InterfaceC60151UAv[] interfaceC60151UAvArr = ((C58921Tf1) obj).A00;
                InterfaceC60151UAv[] interfaceC60151UAvArr2 = this.A00;
                int length = interfaceC60151UAvArr2.length;
                if (length == interfaceC60151UAvArr.length) {
                    for (int i = 0; i < length; i++) {
                        if (C24750yX.areEqual(interfaceC60151UAvArr2[i], interfaceC60151UAvArr[i])) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        InterfaceC60151UAv[] interfaceC60151UAvArr = this.A00;
        int iA03 = AnonymousClass001.A03(interfaceC60151UAvArr[0]);
        int length = interfaceC60151UAvArr.length;
        for (int i = 1; i < length; i++) {
            iA03 = (iA03 * 31) + AnonymousClass001.A03(interfaceC60151UAvArr[i]);
        }
        return iA03;
    }
}
