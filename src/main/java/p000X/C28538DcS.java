package p000X;

import com.facebook.litho.ComponentTree;

/* renamed from: X.DcS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28538DcS implements OXH {
    public int A00;
    public ComponentTree A01;
    public C57162hE A02;
    public String A03;
    public String A04;

    @Override // p000X.OXH
    public CharSequence BIT(HTZ htz) {
        String strA01 = AbstractC22352AkD.A0y("\\D").A01(this.A04, "");
        int length = strA01.length();
        return length != 0 ? AbstractC10760Rg.A0b(C24750yX.A05(strA01, 0, length - this.A00), AbstractC93734aB.A18(strA01, length - this.A00), '.') : "";
    }

    @Override // p000X.OXH
    public void D5J(HTZ htz, CharSequence charSequence) {
    }
}
