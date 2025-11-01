package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public abstract class J81 {
    public View A00;

    public void A00() {
        View view;
        if (this instanceof C38783IZd) {
            C38783IZd c38783IZd = (C38783IZd) this;
            C113475Ty c113475Ty = c38783IZd.A02;
            if (c113475Ty.A01 != 0.0d) {
                c113475Ty.A07(0.0d);
                return;
            } else {
                c113475Ty.A06(0.0d);
                c113475Ty.A02();
                view = ((J81) c38783IZd).A00;
            }
        } else {
            view = this.A00;
        }
        view.setVisibility(8);
    }

    public void A01() {
        View view;
        if (this instanceof C38783IZd) {
            C38783IZd c38783IZd = (C38783IZd) this;
            C113475Ty c113475Ty = c38783IZd.A02;
            if (c113475Ty.A01 != 1.0d) {
                c113475Ty.A07(1.0d);
            } else if (c38783IZd.A01) {
                c113475Ty.A06(1.0d);
                c113475Ty.A02();
            }
            if (c113475Ty.A09.A00 != 1.0d) {
                return;
            } else {
                view = ((J81) c38783IZd).A00;
            }
        } else {
            view = this.A00;
        }
        view.setVisibility(0);
    }
}
