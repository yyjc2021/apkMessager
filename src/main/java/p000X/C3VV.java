package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3VV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3VV implements InterfaceC55812eU {
    public final Long A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;

    @NeverInline
    public C3VV(C0Js c0Js, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.A06 = str == null ? "" : str;
        c0Js.now();
        this.A04 = str2;
        this.A09 = str3;
        this.A08 = str4;
        this.A02 = str5;
        this.A01 = str6;
        this.A03 = str7;
        this.A00 = Long.valueOf(c0Js.now());
        this.A05 = str;
        this.A07 = str8;
    }

    @Override // p000X.InterfaceC55812eU
    public Long Agx() {
        return this.A00;
    }

    @Override // p000X.InterfaceC873144l
    public String Aif() {
        return "DSPNavigationData";
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajf() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajg() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55812eU
    public String Ajh() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55812eU
    public String Amv() {
        return this.A04;
    }

    @Override // p000X.InterfaceC55812eU
    public String An0() {
        return this.A05;
    }

    @Override // p000X.InterfaceC873144l
    public String Aug() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55812eU
    public String Axo() {
        return this.A07;
    }

    @Override // p000X.InterfaceC55812eU
    public String BEu() {
        return this.A08;
    }

    @Override // p000X.InterfaceC55812eU
    public String BEv() {
        return this.A09;
    }
}
