package p000X;

/* renamed from: X.Pv1, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52880Pv1 {
    public boolean A00;
    public boolean A01;
    public String[] A02;
    public String[] A03;

    public void A00(String... strArr) {
        if (!this.A01) {
            throw AnonymousClass001.A0P("no cipher suites for cleartext connections");
        }
        if (strArr.length == 0) {
            throw AnonymousClass001.A0L("At least one cipher suite is required");
        }
        this.A02 = (String[]) strArr.clone();
    }

    public void A01(String... strArr) {
        if (!this.A01) {
            throw AnonymousClass001.A0P("no TLS versions for cleartext connections");
        }
        if (strArr.length == 0) {
            throw AnonymousClass001.A0L("At least one TLS version is required");
        }
        this.A03 = (String[]) strArr.clone();
    }

    public void A02(C53887Qi2... c53887Qi2Arr) {
        if (!this.A01) {
            throw AnonymousClass001.A0P("no cipher suites for cleartext connections");
        }
        int length = c53887Qi2Arr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = c53887Qi2Arr[i].A00;
        }
        A00(strArr);
    }

    public void A03(EnumC52237Phh... enumC52237PhhArr) {
        if (!this.A01) {
            throw AnonymousClass001.A0P("no TLS versions for cleartext connections");
        }
        int length = enumC52237PhhArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = enumC52237PhhArr[i].javaName;
        }
        A01(strArr);
    }
}
