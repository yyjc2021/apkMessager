package p000X;

import java.util.List;

/* renamed from: X.AnL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22541AnL {
    public FO0 A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public List A07;
    public final EEv A09;
    public int A00 = -1;
    public int A01 = -1;
    public boolean A08 = true;

    public C22541AnL(EEv eEv) {
        this.A09 = eEv;
    }

    public final EFU A00() {
        EEv eEv = this.A09;
        int i = this.A00;
        int i2 = this.A01;
        return new EFU(this.A02, eEv, this.A05, this.A03, this.A04, this.A06, this.A07, i, i2, this.A08);
    }
}
