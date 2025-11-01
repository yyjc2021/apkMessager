package p000X;

import android.window.BackEvent;

/* renamed from: X.0RH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0RH {
    public final float A00;
    public final float A01;
    public final float A02;
    public final int A03;

    public C0RH(BackEvent backEvent) {
        float fA01 = C0RF.A01(backEvent);
        float fA02 = C0RF.A02(backEvent);
        float fA00 = C0RF.A00(backEvent);
        int iA03 = C0RF.A03(backEvent);
        this.A01 = fA01;
        this.A02 = fA02;
        this.A00 = fA00;
        this.A03 = iA03;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackEventCompat{touchX=");
        sbA0k.append(this.A01);
        sbA0k.append(", touchY=");
        sbA0k.append(this.A02);
        sbA0k.append(", progress=");
        sbA0k.append(this.A00);
        sbA0k.append(", swipeEdge=");
        sbA0k.append(this.A03);
        return AnonymousClass001.A0f(sbA0k);
    }
}
