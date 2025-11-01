package p000X;

import android.graphics.Rect;
import redex.C$StoreFenceHelper;

/* renamed from: X.QZa, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53719QZa {
    public static final C52378PmG A04;
    public static final C52378PmG A05;
    public static final C52378PmG A06;
    public static final C52378PmG A07;
    public static final C52378PmG A08;
    public static final C52378PmG A09;
    public Rect A00;
    public boolean A02;
    public boolean A01 = false;
    public boolean A03 = true;

    static {
        C52378PmG c52378PmG = new C52378PmG();
        c52378PmG.A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A08 = c52378PmG;
        C52378PmG c52378PmG2 = new C52378PmG();
        c52378PmG2.A00 = 2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = c52378PmG2;
        C52378PmG c52378PmG3 = new C52378PmG();
        c52378PmG3.A00 = 3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A07 = c52378PmG3;
        C52378PmG c52378PmG4 = new C52378PmG();
        c52378PmG4.A00 = 4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06 = c52378PmG4;
        C52378PmG c52378PmG5 = new C52378PmG();
        c52378PmG5.A00 = 5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A05 = c52378PmG5;
        C52378PmG c52378PmG6 = new C52378PmG();
        c52378PmG6.A00 = 6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A09 = c52378PmG6;
    }

    public Object A00(C52378PmG c52378PmG) {
        boolean z;
        switch (c52378PmG.A00) {
            case 0:
                return null;
            case 1:
                return this.A00;
            case 2:
                z = this.A01;
                break;
            case 3:
                z = this.A03;
                break;
            case 4:
                z = this.A02;
                break;
            default:
                z = false;
                break;
        }
        return Boolean.valueOf(z);
    }

    public void A01(C52378PmG c52378PmG, Object obj) {
        switch (c52378PmG.A00) {
            case 1:
                this.A00 = (Rect) obj;
                break;
            case 2:
                this.A01 = AnonymousClass001.A1U(obj);
                break;
            case 3:
                this.A03 = AnonymousClass001.A1U(obj);
                break;
            default:
                this.A02 = AnonymousClass001.A1U(obj);
                break;
        }
    }
}
