package p000X;

import android.graphics.Color;
import redex.C$StoreFenceHelper;

/* renamed from: X.QaL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53753QaL {
    public static final C53753QaL A07;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;

    static {
        int iA00 = A00(0.0f, 0.2f, 1.0f);
        int iA002 = A00(0.0f, 0.435f, 1.0f);
        int iA003 = A00(0.0f, 0.82f, 0.682f);
        int iA004 = A00(0.545f, 1.0f, 0.831f);
        int iA005 = A00(0.576f, 0.118f, 0.98f);
        int iA006 = A00(0.949f, 0.306f, 0.929f);
        int iA007 = A00(1.0f, 0.667f, 0.902f);
        C53753QaL c53753QaL = new C53753QaL();
        c53753QaL.A06 = iA00;
        c53753QaL.A00 = iA002;
        c53753QaL.A01 = iA003;
        c53753QaL.A02 = iA004;
        c53753QaL.A03 = iA005;
        c53753QaL.A04 = iA006;
        c53753QaL.A05 = iA007;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = c53753QaL;
        A00(0.0f, 0.267f, 1.0f);
        A00(0.0f, 0.467f, 1.0f);
        A00(0.0f, 0.839f, 0.698f);
        A00(0.545f, 1.0f, 0.831f);
        A00(0.608f, 0.161f, 1.0f);
        A00(0.98f, 0.353f, 0.961f);
        A00(1.0f, 0.667f, 0.902f);
        A00(0.8f, 0.2f, 0.4f);
        A00(0.9f, 0.3f, 0.5f);
        A00(1.0f, 0.8f, 0.0f);
        A00(1.0f, 0.9f, 0.4f);
        A00(1.0f, 0.4f, 0.0f);
        A00(1.0f, 0.5f, 0.2f);
        A00(1.0f, 0.6f, 0.4f);
    }

    public static final int A00(float f, float f2, float f3) {
        return Color.argb((int) (1.0f * 255.0f), (int) (f * 255.0f), (int) (f2 * 255.0f), (int) (f3 * 255.0f));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53753QaL) {
                C53753QaL c53753QaL = (C53753QaL) obj;
                if (this.A06 != c53753QaL.A06 || this.A00 != c53753QaL.A00 || this.A01 != c53753QaL.A01 || this.A02 != c53753QaL.A02 || this.A03 != c53753QaL.A03 || this.A04 != c53753QaL.A04 || this.A05 != c53753QaL.A05) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((this.A06 * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ColorPalette(background=");
        sbA0k.append(this.A06);
        sbA0k.append(", accent1a=");
        sbA0k.append(this.A00);
        sbA0k.append(", accent1b=");
        sbA0k.append(this.A01);
        sbA0k.append(", accent1c=");
        sbA0k.append(this.A02);
        sbA0k.append(", accent2a=");
        sbA0k.append(this.A03);
        sbA0k.append(", accent2b=");
        sbA0k.append(this.A04);
        sbA0k.append(", accent2c=");
        return AbstractC36440HSv.A0h(sbA0k, this.A05);
    }
}
