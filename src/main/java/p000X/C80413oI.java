package p000X;

/* renamed from: X.3oI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C80413oI {
    public final C0NX A00;

    public C80413oI(C0NX c0nx) {
        this.A00 = c0nx;
    }

    public void A00(String str, Throwable th, String... strArr) {
        InterfaceC09250Jq interfaceC09250JqACl = this.A00.ACl(str, 21373413);
        interfaceC09250JqACl.CxF(th);
        int i = 0;
        while (true) {
            int length = strArr.length;
            if (i >= length || i == length - 1) {
                break;
            }
            interfaceC09250JqACl.A8c(strArr[i], strArr[i + 1]);
            i += 2;
        }
        interfaceC09250JqACl.report();
    }

    public void A01(String str, String... strArr) {
        InterfaceC09250Jq interfaceC09250JqACl = this.A00.ACl(str, 21373413);
        int i = 0;
        while (true) {
            int length = strArr.length;
            if (i >= length || i == length - 1) {
                break;
            }
            interfaceC09250JqACl.A8c(strArr[i], strArr[i + 1]);
            i += 2;
        }
        interfaceC09250JqACl.report();
    }
}
