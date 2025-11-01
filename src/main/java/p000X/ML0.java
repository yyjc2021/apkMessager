package p000X;

/* loaded from: classes9.dex */
public enum ML0 implements InterfaceC50449OTe {
    INIT("init"),
    CLICK("click"),
    FAIL("fail"),
    SUCCESS("success");

    public String mString;

    ML0(String str) {
        this.mString = str;
    }

    @Override // p000X.InterfaceC50449OTe
    public /* bridge */ /* synthetic */ Object getValue() {
        return this.mString;
    }
}
