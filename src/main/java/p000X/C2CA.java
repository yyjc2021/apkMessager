package p000X;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* renamed from: X.2CA, reason: invalid class name */
/* loaded from: classes2.dex */
public class C2CA {
    public Bitmap.Config A02;
    public Bitmap.Config A03;
    public ColorSpace A04;
    public C5K8 A05;
    public InterfaceC75693dT A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public int A01 = 100;
    public int A00 = Integer.MAX_VALUE;

    public C2CA() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.A03 = config;
        this.A02 = config;
    }

    public void A00(Bitmap.Config config) {
        if (config == Bitmap.Config.RGB_565 && C2C8.A0D) {
            return;
        }
        this.A03 = config;
    }

    public void A01(C2C8 c2c8) {
        this.A01 = c2c8.A01;
        this.A00 = c2c8.A00;
        this.A08 = c2c8.A08;
        this.A0C = c2c8.A0B;
        this.A07 = c2c8.A07;
        this.A0A = c2c8.A09;
        this.A03 = c2c8.A03;
        this.A02 = c2c8.A02;
        this.A06 = c2c8.A06;
        this.A05 = c2c8.A05;
        this.A04 = c2c8.A04;
    }
}
