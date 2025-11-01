package p000X;

import com.google.common.base.Throwables;

/* renamed from: X.1HI */
/* loaded from: classes2.dex */
public final class C1HI {
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public byte[] mBuffer;

    public void A00(Throwable th) {
        if (!AnonymousClass001.A1S(C80473oP.A0a) || this.A03) {
            this.A03 = true;
            return;
        }
        boolean z = th instanceof OutOfMemoryError;
        C80473oP c80473oPA00 = C80473oP.A00();
        boolean z2 = this.A02;
        this.A02 = true;
        int i = this.A00;
        if (i != 3) {
            if (!z) {
                if (!this.A01 || z2) {
                    c80473oPA00.A02().A06("Exception", AnonymousClass001.A0Y(Throwables.getRootCause(th)), 0);
                    return;
                }
                return;
            }
            if (!z2) {
                this.mBuffer = null;
                c80473oPA00.A02().A06("OOM", th.getMessage(), this.A00);
                return;
            } else if (i == 0) {
                return;
            }
        }
        c80473oPA00.A02().A05();
    }
}
