package p000X;

/* renamed from: X.6Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C131946Ix extends C7c1 {
    public final int A00;
    public final int A01;

    public C131946Ix(int i, int i2) {
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // p000X.C7c1
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append(": width=");
        sbA0k.append(this.A01);
        sbA0k.append(", height=");
        sbA0k.append(this.A00);
        sbA0k.append(", unappliedRotation=");
        sbA0k.append(0);
        return C24750yX.A03(sbA0k);
    }
}
