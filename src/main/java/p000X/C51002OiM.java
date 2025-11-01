package p000X;

/* renamed from: X.OiM, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51002OiM {
    public final EnumC50999OiJ A00;
    public final Integer A01;
    public final String A02;

    public C51002OiM(EnumC50999OiJ enumC50999OiJ, Integer num, String str) {
        this.A00 = enumC50999OiJ;
        this.A02 = str;
        this.A01 = num;
    }

    public String A00() {
        return AbstractC10760Rg.A12(this.A00.value, ".", this.A02, ".", AbstractC53222Q7v.A00(this.A01));
    }
}
