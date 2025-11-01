package p000X;

/* renamed from: X.4LZ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4LZ extends C44n {
    public final String A00;
    public final String A01;
    public final String A02;

    public C4LZ(String str, String str2, String str3) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = str3;
    }

    @Override // p000X.C44n
    public String A01() {
        return AbstractC10760Rg.A0k(this.A01, this.A02, "?");
    }

    @Override // p000X.C44n
    public String[] A02() {
        return new String[]{this.A00};
    }
}
