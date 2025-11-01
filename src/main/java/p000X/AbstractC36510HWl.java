package p000X;

/* renamed from: X.HWl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36510HWl {
    public HXB A00;

    public void A01() {
        HXB hxb = this.A00;
        if (hxb != null) {
            HUU huu = hxb.A00;
            if (huu.A01) {
                return;
            }
            huu.A01 = true;
            huu.A04.post(huu.A0A);
        }
    }

    public void A02() {
        HXB hxb = this.A00;
        if (hxb != null) {
            hxb.A00.A01();
        }
    }
}
