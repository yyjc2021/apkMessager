package p000X;

import com.facebook.litho.annotations.Comparable;

/* renamed from: X.Eyl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32087Eyl extends AbstractC64162vT {

    @Comparable(type = 13)
    public C34085G3y A00;

    @Comparable(type = 3)
    public boolean A01;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        C34335GIr c34335GIr;
        C1287464t c1287464t2;
        Boolean bool;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            c1287464t = new C1287464t();
            C34085G3y c34085G3y = this.A00;
            c1287464t.A00 = c34085G3y;
            long jA07 = AnonymousClass001.A07(objArr[0]);
            if (c34085G3y != null) {
                c34335GIr = new C34335GIr(c34085G3y);
                c34335GIr.A00 = jA07;
                c1287464t.A00 = new C34085G3y(c34335GIr);
            }
        } else if (i == 1) {
            c1287464t = new C1287464t();
            c1287464t.A00 = this.A00;
            String str = (String) objArr[0];
            C24750yX.A0G(str, 1);
            C34085G3y c34085G3y2 = (C34085G3y) c1287464t.A00;
            if (c34085G3y2 != null) {
                c34335GIr = new C34335GIr(c34085G3y2);
                c34335GIr.A04 = str;
                c1287464t.A00 = new C34085G3y(c34335GIr);
            }
        } else {
            if (i != 2) {
                if (i == 3) {
                    c1287464t2 = new C1287464t();
                    c1287464t2.A00 = Boolean.valueOf(this.A01);
                    bool = true;
                } else {
                    if (i != 4) {
                        return;
                    }
                    c1287464t2 = new C1287464t();
                    c1287464t2.A00 = Boolean.valueOf(this.A01);
                    bool = false;
                }
                c1287464t2.A00 = bool;
                this.A01 = bool.booleanValue();
                return;
            }
            c1287464t = new C1287464t();
            c1287464t.A00 = this.A00;
            String str2 = (String) objArr[0];
            C24750yX.A0G(str2, 1);
            C34085G3y c34085G3y3 = (C34085G3y) c1287464t.A00;
            if (c34085G3y3 != null) {
                c34335GIr = new C34335GIr(c34085G3y3);
                c34335GIr.A02 = str2;
                c1287464t.A00 = new C34085G3y(c34335GIr);
            }
        }
        this.A00 = (C34085G3y) c1287464t.A00;
    }
}
