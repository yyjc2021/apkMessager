package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Bz3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25589Bz3 extends AbstractC64162vT implements InterfaceC1079254u {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 3)
    public boolean A01;

    @Comparable(type = 3)
    public boolean A02;

    @Comparable(type = 3)
    public boolean A03;

    @Comparable(type = 13)
    public final Boolean A04;

    @Comparable(type = 13)
    public final Boolean A05;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        if (A9F(c52122Sr) != null) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // p000X.InterfaceC1079254u
    public AbstractC51872Rq A9F(C52122Sr c52122Sr) {
        int i;
        Object[] objArr = c52122Sr.A01;
        int i2 = c52122Sr.A00;
        if (i2 == Integer.MIN_VALUE) {
            this.A01 = AbstractC165617oR.A1b(objArr, 0);
            return null;
        }
        if (i2 == -2147483647) {
            i = objArr[0];
        } else {
            if (i2 == 0) {
                this.A03 = AbstractC165617oR.A1b(objArr, 0);
                return null;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    this.A02 = false;
                    return null;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        return null;
                    }
                    C51932Rw c51932RwA02 = AbstractC51872Rq.A02("game_icon_transition_key");
                    AbstractC22352AkD.A1L(c51932RwA02);
                    c51932RwA02.A02 = new C51912Ru(300.0d, 35.0d);
                    this.A02 = false;
                    return c51932RwA02;
                }
                EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
                C51912Ru c51912Ru = new C51912Ru(300.0d, 35.0d);
                C51932Rw c51932RwA022 = AbstractC51872Rq.A02("continue_transition_key");
                AnonymousClass488 anonymousClass488 = C2IU.A07;
                c51932RwA022.A03(anonymousClass488);
                c51932RwA022.A02 = c51912Ru;
                c51932RwA022.A01(150.0f);
                c51932RwA022.A02(150.0f);
                C51932Rw c51932RwA023 = AbstractC51872Rq.A02("quit_transition_key");
                c51932RwA023.A03(anonymousClass488);
                c51932RwA023.A02 = c51912Ru;
                c51932RwA023.A01(850.0f);
                c51932RwA023.A02(850.0f);
                C123295rH c123295rHA0K = AbstractC22357AkI.A0K(c51932RwA022, c51932RwA023);
                this.A02 = true;
                this.A01 = true;
                this.A00 = 0;
                return c123295rHA0K;
            }
            i = 0;
            this.A02 = true;
            this.A01 = true;
        }
        this.A00 = AnonymousClass001.A01(i);
        return null;
    }
}
