package p000X;

import java.util.Arrays;

/* renamed from: X.1Zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32291Zb {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C32291Zb(String str, String str2, String str3, String str4, String str5) {
        boolean z = !(str.trim().isEmpty());
        if (!z) {
            C1ZW.A09(z, "ApplicationId must be set.");
            throw C0RU.createAndThrow();
        }
        this.A00 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A01 = str4;
        this.A04 = str5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C32291Zb)) {
            return false;
        }
        C32291Zb c32291Zb = (C32291Zb) obj;
        return AbstractC94814cG.A01(this.A00, c32291Zb.A00) && AbstractC94814cG.A01(this.A02, c32291Zb.A02) && AbstractC94814cG.A01(this.A03, c32291Zb.A03) && AbstractC94814cG.A01(this.A01, c32291Zb.A01) && AbstractC94814cG.A01(this.A04, c32291Zb.A04);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A00, this.A02, this.A03, null, this.A01, null, this.A04});
    }

    public String toString() {
        C7TJ c7tjA00 = AbstractC94814cG.A00(this);
        c7tjA00.A00(this.A00, "applicationId");
        c7tjA00.A00(this.A02, "apiKey");
        c7tjA00.A00(this.A03, "databaseUrl");
        c7tjA00.A00(this.A01, "gcmSenderId");
        c7tjA00.A00(null, "storageBucket");
        c7tjA00.A00(this.A04, "projectId");
        return c7tjA00.toString();
    }
}
