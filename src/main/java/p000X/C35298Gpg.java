package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Gpg */
/* loaded from: classes7.dex */
public final class C35298Gpg implements HPL {
    public final /* synthetic */ G65 A00;
    public final /* synthetic */ C35322Gq4 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C35298Gpg(G65 g65, C35322Gq4 c35322Gq4, String str, String str2) {
        this.A01 = c35322Gq4;
        this.A02 = str;
        this.A00 = g65;
        this.A03 = str2;
    }

    @Override // p000X.HPL
    public void CSD(FO9 fo9) {
        C35322Gq4 c35322Gq4 = this.A01;
        ((C5TV) C1C7.A02(c35322Gq4.A00, c35322Gq4.A01, 49281)).A09(fo9, this.A03, null);
    }

    @Override // p000X.HPL
    public void DJG(C31757Es4 c31757Es4) {
        ImmutableList immutableListM410of;
        Integer num;
        EMV emv;
        int iOrdinal = c31757Es4.A00.ordinal();
        if (iOrdinal == 3) {
            immutableListM410of = ImmutableList.m410of();
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    emv = EMV.A03;
                    C35322Gq4 c35322Gq4 = this.A01;
                    c35322Gq4.A03.BzG(emv, c35322Gq4, this.A00, this.A02);
                }
                immutableListM410of = ImmutableList.m411of((Object) C35322Gq4.A00(c31757Es4));
                num = C0RG.A0j;
                emv = new EMV(immutableListM410of, num);
                C35322Gq4 c35322Gq42 = this.A01;
                c35322Gq42.A03.BzG(emv, c35322Gq42, this.A00, this.A02);
            }
            immutableListM410of = ImmutableList.m411of((Object) C35322Gq4.A00(c31757Es4));
        }
        num = C0RG.A01;
        emv = new EMV(immutableListM410of, num);
        C35322Gq4 c35322Gq422 = this.A01;
        c35322Gq422.A03.BzG(emv, c35322Gq422, this.A00, this.A02);
    }
}
