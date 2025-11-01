package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Akf */
/* loaded from: classes6.dex */
public final class C22379Akf extends C0JW {
    public BTS A00;
    public C22685Apl A01;
    public BTR A02;
    public BTL A03;
    public C23958BSv A04;
    public BSY A05;
    public Integer A06;
    public Integer A07;
    public String A08;
    public boolean A09;
    public boolean A0A;

    public static int A00(Integer num) {
        String str;
        int iIntValue = num.intValue();
        switch (iIntValue) {
            case 1:
                str = "ENTER_PROMPT";
                break;
            case 2:
                str = "GENERATING";
                break;
            case 3:
                str = "GENERATED_IMAGE_SELECTION";
                break;
            default:
                str = "MASK_SELECTION";
                break;
        }
        return AbstractC22353AkE.A04(str, iIntValue);
    }

    public static /* synthetic */ C22379Akf A01(BTS bts, C22685Apl c22685Apl, BTL btl, C23958BSv c23958BSv, C22379Akf c22379Akf, BSY bsy, Integer num, Integer num2, String str, int i, boolean z, boolean z2) {
        if ((i & 1) != 0) {
            num = c22379Akf.A06;
        }
        if ((i & 2) != 0) {
            num2 = c22379Akf.A07;
        }
        BTR btr = c22379Akf.A02;
        if ((i & 8) != 0) {
            bts = c22379Akf.A00;
        }
        if ((i & 16) != 0) {
            bsy = c22379Akf.A05;
        }
        if ((i & 32) != 0) {
            c23958BSv = c22379Akf.A04;
        }
        if ((i & 64) != 0) {
            btl = c22379Akf.A03;
        }
        if ((i & 128) != 0) {
            c22685Apl = c22379Akf.A01;
        }
        if ((i & 256) != 0) {
            z = c22379Akf.A0A;
        }
        if ((i & 512) != 0) {
            str = c22379Akf.A08;
        }
        if ((i & 1024) != 0) {
            z2 = c22379Akf.A09;
        }
        AbstractC22361AkM.A0y(0, num, bsy, c23958BSv);
        C22379Akf c22379Akf2 = new C22379Akf();
        c22379Akf2.A06 = num;
        c22379Akf2.A07 = num2;
        c22379Akf2.A02 = btr;
        c22379Akf2.A00 = bts;
        c22379Akf2.A05 = bsy;
        c22379Akf2.A04 = c23958BSv;
        c22379Akf2.A03 = btl;
        c22379Akf2.A01 = c22685Apl;
        c22379Akf2.A0A = z;
        c22379Akf2.A08 = str;
        c22379Akf2.A09 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c22379Akf2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22379Akf) {
                C22379Akf c22379Akf = (C22379Akf) obj;
                if (this.A06 != c22379Akf.A06 || this.A07 != c22379Akf.A07 || !C24750yX.areEqual(this.A02, c22379Akf.A02) || !C24750yX.areEqual(this.A00, c22379Akf.A00) || !C24750yX.areEqual(this.A05, c22379Akf.A05) || !C24750yX.areEqual(this.A04, c22379Akf.A04) || !C24750yX.areEqual(this.A03, c22379Akf.A03) || !C24750yX.areEqual(this.A01, c22379Akf.A01) || this.A0A != c22379Akf.A0A || !C24750yX.areEqual(this.A08, c22379Akf.A08) || this.A09 != c22379Akf.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = A00(this.A06) * 31;
        Integer num = this.A07;
        return AbstractC93734aB.A00((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A04, AnonymousClass002.A03(this.A05, (((((iA00 + (num == null ? 0 : A00(num))) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A00)) * 31)) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31, this.A0A) + AbstractC93734aB.A04(this.A08)) * 31, this.A09);
    }
}
