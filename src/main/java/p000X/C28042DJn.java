package p000X;

import java.util.List;

/* renamed from: X.DJn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28042DJn implements InterfaceC55983Rtk {
    public final double A00;
    public final String A01;
    public final String A02;
    public final C0K4 A03;
    public final CS7[] A04;
    public final float A05;
    public final float A06;
    public final long A07;
    public final CKK A08;
    public final List A09;

    public C28042DJn(CKK ckk, String str, String str2, List list, CS7[] cs7Arr, int i, long j) {
        AbstractC22360AkL.A1N(str, ckk);
        this.A01 = str;
        this.A02 = str2;
        this.A08 = ckk;
        this.A07 = j;
        this.A04 = cs7Arr;
        this.A09 = list;
        float f = i;
        this.A05 = 0.01f * f;
        this.A06 = f;
        this.A00 = i;
        this.A03 = AnonymousClass016.A00(C0RG.A0C, new C22450Alq(this, 15));
    }

    @Override // p000X.InterfaceC55983Rtk
    public List AiS() {
        return this.A09;
    }

    @Override // p000X.InterfaceC55983Rtk
    public /* bridge */ /* synthetic */ C52819Pty Ana() {
        return (C52819Pty) this.A03.getValue();
    }

    @Override // p000X.InterfaceC55983Rtk
    public boolean ApO() {
        return false;
    }

    @Override // p000X.InterfaceC55983Rtk
    public String Aug() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55983Rtk
    public String B3c() {
        return this.A02;
    }

    @Override // p000X.InterfaceC55983Rtk
    public float B5A() {
        return this.A05;
    }

    @Override // p000X.InterfaceC55983Rtk
    public float B5B() {
        return this.A06;
    }

    @Override // p000X.InterfaceC55983Rtk
    public CKK BFV() {
        return this.A08;
    }

    @Override // p000X.InterfaceC55983Rtk
    public long BJb() {
        return this.A07;
    }
}
