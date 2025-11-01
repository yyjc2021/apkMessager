package p000X;

import com.facebook.privacy.e2ee.KeyPairVersion;

/* renamed from: X.TMw */
/* loaded from: classes11.dex */
public final class C58542TMw {
    public long A00;

    public static final long A00(long j, long j2) {
        return AbstractC56225RyY.A0Q(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & KeyPairVersion.UINT32MAX)) + ((int) (j2 & KeyPairVersion.UINT32MAX)));
    }

    public static long A01(AbstractC58758TcA abstractC58758TcA, TUX tux, long j) {
        AbstractC58758TcA.A00(abstractC58758TcA, tux);
        return A00(j, tux.A02);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C58542TMw) && this.A00 == ((C58542TMw) obj).A00;
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        long j = this.A00;
        StringBuilder sbA10 = AbstractC56225RyY.A10();
        sbA10.append(AbstractC56224RyX.A0A(j));
        AnonymousClass001.A1G(sbA10);
        return AbstractC36440HSv.A0h(sbA10, AbstractC36437HSs.A07(j));
    }
}
