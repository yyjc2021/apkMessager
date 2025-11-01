package p000X;

import android.text.Layout;

/* renamed from: X.QOf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53563QOf {
    public CharSequence A0A;
    public long A09 = 0;
    public long A08 = 0;
    public int A06 = 2;
    public float A00 = -3.4028235E38f;
    public int A04 = 1;
    public int A03 = 0;
    public float A01 = -3.4028235E38f;
    public int A05 = Integer.MIN_VALUE;
    public float A02 = 1.0f;
    public int A07 = Integer.MIN_VALUE;

    /* JADX WARN: Removed duplicated region for block: B:35:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C53902QiI A00() {
        Layout.Alignment alignment;
        float f = this.A01;
        if (f == -3.4028235E38f) {
            int i = this.A06;
            if (i != 4) {
                f = 1.0f;
                if (i != 5) {
                    f = 0.5f;
                }
            } else {
                f = 0.0f;
            }
        }
        int i2 = this.A05;
        if (i2 == Integer.MIN_VALUE) {
            int i3 = this.A06;
            i2 = 1;
            if (i3 == 1) {
                i2 = 0;
            } else if (i3 == 3) {
                i2 = 2;
            } else if (i3 != 4) {
                if (i3 == 5) {
                }
            }
        }
        C53902QiI c53902QiI = new C53902QiI();
        int i4 = this.A06;
        if (i4 == 1) {
            alignment = Layout.Alignment.ALIGN_NORMAL;
        } else if (i4 == 2) {
            alignment = Layout.Alignment.ALIGN_CENTER;
        } else if (i4 == 3 || i4 != 4) {
            alignment = Layout.Alignment.ALIGN_OPPOSITE;
        }
        c53902QiI.A0F = alignment;
        float f2 = this.A00;
        int i5 = this.A04;
        if (f2 == -3.4028235E38f || i5 != 0 || (f2 >= 0.0f && f2 <= 1.0f)) {
            if (f2 == -3.4028235E38f) {
                f2 = -3.4028235E38f;
                if (i5 == 0) {
                    f2 = 1.0f;
                }
            }
        }
        c53902QiI.A01 = f2;
        c53902QiI.A07 = i5;
        c53902QiI.A06 = this.A03;
        c53902QiI.A02 = f;
        c53902QiI.A08 = i2;
        float f3 = this.A02;
        if (i2 == 0) {
            f = 1.0f - f;
        } else if (i2 == 1) {
            f = f <= 0.5f ? f * 2.0f : (1.0f - f) * 2.0f;
        } else if (i2 != 2) {
            throw AnonymousClass001.A0P(String.valueOf(i2));
        }
        c53902QiI.A04 = Math.min(f3, f);
        c53902QiI.A0A = this.A07;
        CharSequence charSequence = this.A0A;
        if (charSequence != null) {
            c53902QiI.A0G = charSequence;
            c53902QiI.A0D = null;
        }
        return c53902QiI;
    }
}
