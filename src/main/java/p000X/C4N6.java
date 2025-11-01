package p000X;

import com.facebook.common.dextricks.StringTreeSet;

/* renamed from: X.4N6 */
/* loaded from: classes3.dex */
public abstract class C4N6 extends C4N7 {
    public int A00;
    public AnonymousClass447 A01;
    public boolean A02;
    public boolean A03;
    public int[] A04;
    public final C38561ld A05;
    public static final int[] A07 = C38511lY.A07;
    public static final C39351nL A06 = C4MK.A02;

    public C4N6(AbstractC91914Qt abstractC91914Qt, C39321nI c39321nI, int i) {
        super(abstractC91914Qt, c39321nI, i);
        this.A04 = A07;
        this.A01 = C38441lR.A03;
        this.A05 = c39321nI.A0B;
        if (EnumC38481lV.ESCAPE_NON_ASCII.A00(i)) {
            this.A00 = StringTreeSet.OFFSET_BASE_ENCODING;
        }
        this.A03 = EnumC38481lV.WRITE_HEX_UPPER_CASE.A00(i);
        this.A02 = !EnumC38481lV.QUOTE_FIELD_NAMES.A00(i);
    }

    @Override // p000X.C4N7, p000X.C4MK
    public void A0T(EnumC38481lV enumC38481lV) {
        super.A0T(enumC38481lV);
    }

    @Override // p000X.C4N7
    public void A1L(int i, int i2) {
        super.A1L(i, i2);
        this.A02 = !EnumC38481lV.QUOTE_FIELD_NAMES.A00(i);
        this.A03 = EnumC38481lV.WRITE_HEX_UPPER_CASE.A00(i);
    }

    public void A1P(String str) throws C91924Qw {
        A0a(String.format("Can not %s, expecting field name (context: %s)", str, super.A02.A04()));
        throw C0RU.createAndThrow();
    }

    public void A1Q(String str, int i) throws C91924Qw {
        if (i == 0) {
            int i2 = ((C47o) super.A02).A02;
            if (i2 == 1) {
                ((C4MK) this).A00.AB8(this);
                return;
            } else {
                if (i2 == 2) {
                    ((C4MK) this).A00.ABE(this);
                    return;
                }
                return;
            }
        }
        if (i == 1) {
            ((C4MK) this).A00.DMA(this);
            return;
        }
        if (i == 2) {
            ((C4MK) this).A00.DMU(this);
        } else if (i == 3) {
            ((C4MK) this).A00.DMX(this);
        } else {
            if (i != 5) {
                throw AnonymousClass001.A0T("Internal error: this code path should never get executed");
            }
            A1P(str);
            throw C0RU.createAndThrow();
        }
    }
}
