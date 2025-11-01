package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.2HS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2HS {
    public final int A00;
    public final int A01;
    public final Object A02;

    public C2HS(Object obj, long j) {
        this(C2HK.A00(j), (int) (j & KeyPairVersion.UINT32MAX), obj);
    }

    public C2HS(int i, int i2, Object obj) {
        this.A01 = i;
        this.A00 = i2;
        this.A02 = obj;
        if (i >= 0) {
            if (i2 >= 0) {
                return;
            } else {
                throw AbstractC10760Rg.A03("height must be >= 0, but was: ", i2);
            }
        }
        throw AbstractC10760Rg.A03("width must be >= 0, but was: ", i);
    }
}
