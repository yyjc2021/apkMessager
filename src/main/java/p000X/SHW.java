package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SHW extends C0JW {
    public float A00;
    public float A01;
    public EnumC41571rt A02;
    public EnumC41571rt A03;
    public EnumC41571rt A04;

    public SHW() {
        EnumC41571rt enumC41571rt = EnumC41571rt.A04;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A0z;
        this.A03 = enumC41571rt;
        this.A04 = enumC41571rt;
        this.A01 = 2.0f;
        this.A02 = enumC41571rt2;
        this.A00 = 5.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SHW) {
                SHW shw = (SHW) obj;
                if (this.A03 != shw.A03 || this.A04 != shw.A04 || Float.compare(this.A01, shw.A01) != 0 || this.A02 != shw.A02 || Float.compare(this.A00, shw.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(AnonymousClass002.A03(this.A02, C18N.A01(AnonymousClass002.A03(this.A04, C18N.A06(this.A03)), this.A01)), this.A00);
    }
}
