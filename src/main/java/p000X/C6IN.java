package p000X;

/* renamed from: X.6IN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6IN extends C7c1 {
    public final EnumC105054wK A00;
    public final C6IX A01;
    public final String A02;

    public C6IN(EnumC105054wK enumC105054wK, C6IX c6ix, String str) {
        C24750yX.A0G(c6ix, 2);
        this.A02 = str;
        this.A01 = c6ix;
        this.A00 = enumC105054wK;
    }

    @Override // p000X.C7c1
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(super.toString());
        sbA0k.append(": ");
        sbA0k.append(this.A02);
        sbA0k.append(" - ");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }
}
