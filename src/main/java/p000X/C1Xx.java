package p000X;

import android.net.Uri;

/* renamed from: X.1Xx, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Xx implements InterfaceC76523fT {
    public final InterfaceC76523fT A00;
    public final C1GO A01;
    public final String A02;
    public final String A03;

    public C1Xx(C1GO c1go, InterfaceC76523fT interfaceC76523fT, String str) {
        this.A00 = interfaceC76523fT;
        this.A01 = c1go;
        this.A02 = str;
        this.A03 = AbstractC10760Rg.A0Z(str, " FBBK/1");
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AZK() {
        return this.A00.AZK();
    }

    @Override // p000X.InterfaceC76523fT
    public String AZL() {
        return this.A01.A0I() ? this.A03 : this.A02;
    }

    @Override // p000X.InterfaceC76523fT
    public String[] AkH() {
        return this.A00.AkH();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AqX() {
        return this.A00.AqX();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder AqY() {
        return this.A00.AqY();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder Aqn() {
        return this.A00.Aqn();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder B0i() {
        return this.A00.B0i();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder BCX() {
        return this.A00.BCX();
    }

    @Override // p000X.InterfaceC76523fT
    public Uri.Builder BCY() {
        return this.A00.BCY();
    }
}
