package p000X;

/* renamed from: X.7bX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158257bX implements InterfaceC164057lV {
    public float A00;
    public int A01;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C158257bX c158257bX = (C158257bX) obj;
                if (this.A00 != c158257bX.A00 || this.A01 != c158257bX.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(Float.valueOf(this.A00), 527) + this.A01;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("smta: captureFrameRate=");
        sbA0k.append(this.A00);
        sbA0k.append(", svcTemporalLayerCount=");
        return AbstractC93734aB.A1A(sbA0k, this.A01);
    }
}
