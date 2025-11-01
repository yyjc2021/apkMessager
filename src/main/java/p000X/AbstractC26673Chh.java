package p000X;

import android.graphics.Color;
import redex.C$StoreFenceHelper;

/* renamed from: X.Chh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26673Chh {
    public static final CZF A00;

    static {
        int iArgb = Color.argb(255, 21, 37, 65);
        int iArgb2 = Color.argb(255, 39, 31, 62);
        int iArgb3 = Color.argb(255, 41, 29, 50);
        int iArgb4 = Color.argb(255, 236, 245, 255);
        int iArgb5 = Color.argb(255, 247, 242, 255);
        int iArgb6 = Color.argb(255, 255, 240, 250);
        CZF czf = new CZF();
        czf.A04 = iArgb;
        czf.A02 = iArgb2;
        czf.A00 = iArgb3;
        czf.A05 = iArgb4;
        czf.A03 = iArgb5;
        czf.A01 = iArgb6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = czf;
    }
}
