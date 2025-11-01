package p000X;

/* renamed from: X.Jmv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41750Jmv {
    public final InterfaceC60216UDy A00;
    public final InterfaceC60216UDy A01;
    public final boolean A02;

    public C41750Jmv(InterfaceC60216UDy interfaceC60216UDy, InterfaceC60216UDy interfaceC60216UDy2, boolean z) {
        this.A02 = z;
        this.A00 = interfaceC60216UDy;
        this.A01 = interfaceC60216UDy2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41750Jmv) {
                C41750Jmv c41750Jmv = (C41750Jmv) obj;
                if (this.A02 != c41750Jmv.A02 || !C24750yX.areEqual(this.A00, c41750Jmv.A00) || !C24750yX.areEqual(this.A01, c41750Jmv.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, AnonymousClass002.A03(this.A00, AbstractC93734aB.A06(this.A02)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MEmuUpdateProfileResponse(createdMEmuProfile=");
        sbA0k.append(this.A02);
        sbA0k.append(", extendedCaptureImages=");
        sbA0k.append(this.A00);
        sbA0k.append(", verificationResults=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C41750Jmv() {
        U5H u5h = U5H.A01;
        this(u5h, u5h, false);
    }
}
