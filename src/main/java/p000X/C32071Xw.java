package p000X;

import android.net.Uri;

/* renamed from: X.1Xw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C32071Xw implements InterfaceC76523fT {
    public final String A00;
    public final String[] A01;

    public C32071Xw(String[] strArr) {
        this.A00 = strArr[0];
        this.A01 = strArr;
    }

    public static Uri.Builder A00(C32071Xw c32071Xw, String str) {
        return C0C4.A04(AbstractC10760Rg.A0Z(str, c32071Xw.A00)).buildUpon();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AZK() {
        return C0C4.A04(AbstractC10760Rg.A0Z("https://api.", this.A00)).buildUpon();
    }

    @Override // p000X.InterfaceC76523fT
    public String AZL() {
        return null;
    }

    @Override // p000X.InterfaceC76523fT
    public String[] AkH() {
        return this.A01;
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AqX() {
        return C0C4.A04(AbstractC10760Rg.A0Z("https://graph.", this.A00)).buildUpon();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AqY() {
        return A00(this, "https://graph-video.");
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder Aqn() {
        return A00(this, "http://h.");
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder B0i() {
        return A00(this, "https://m.");
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder BCX() {
        return A00(this, "https://graph.secure.");
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder BCY() {
        return A00(this, "https://secure.");
    }
}
