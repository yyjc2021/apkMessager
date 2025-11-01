package p000X;

import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.List;

/* renamed from: X.TsV */
/* loaded from: classes11.dex */
public final class C59566TsV implements Comparable {
    public static final C59566TsV A01;
    public static final C59566TsV A02;
    public static final C59566TsV A03;
    public static final C59566TsV A04;
    public static final C59566TsV A05;
    public static final C59566TsV A06;
    public static final C59566TsV A07;
    public static final C59566TsV A08;
    public static final C59566TsV A09;
    public static final C59566TsV A0A;
    public static final C59566TsV A0B;
    public static final C59566TsV A0C;
    public static final C59566TsV A0D;
    public static final C59566TsV A0E;
    public static final C59566TsV A0F;
    public static final C59566TsV A0G;
    public static final C59566TsV A0H;
    public static final C59566TsV A0I;
    public static final List A0J;
    public final int A00;

    static {
        C59566TsV c59566TsV = new C59566TsV(100);
        A0B = c59566TsV;
        C59566TsV c59566TsV2 = new C59566TsV(200);
        A0C = c59566TsV2;
        C59566TsV c59566TsV3 = new C59566TsV(MapboxConstants.ANIMATION_DURATION);
        A0D = c59566TsV3;
        C59566TsV c59566TsV4 = new C59566TsV(400);
        A0E = c59566TsV4;
        C59566TsV c59566TsV5 = new C59566TsV(500);
        A0F = c59566TsV5;
        C59566TsV c59566TsV6 = new C59566TsV(600);
        A06 = c59566TsV6;
        C59566TsV c59566TsV7 = new C59566TsV(700);
        A0G = c59566TsV7;
        C59566TsV c59566TsV8 = new C59566TsV(800);
        A0H = c59566TsV8;
        C59566TsV c59566TsV9 = new C59566TsV(900);
        A0I = c59566TsV9;
        A0A = c59566TsV;
        A09 = c59566TsV2;
        A02 = c59566TsV3;
        A04 = c59566TsV4;
        A03 = c59566TsV5;
        A05 = c59566TsV6;
        A01 = c59566TsV7;
        A08 = c59566TsV8;
        A07 = c59566TsV9;
        A0J = AbstractC16250gj.A1H(c59566TsV, c59566TsV2, c59566TsV3, c59566TsV4, c59566TsV5, c59566TsV6, c59566TsV7, c59566TsV8, c59566TsV9);
    }

    public C59566TsV(int i) {
        this.A00 = i;
        if (1 > i || i >= 1001) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0V("Font weight can be in range [1, 1000]. Current value: ", i));
        }
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return C24750yX.A00(this.A00, ((C59566TsV) obj).A00);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C59566TsV) && this.A00 == ((C59566TsV) obj).A00);
    }

    public int hashCode() {
        return this.A00;
    }

    public String toString() {
        return AbstractC36439HSu.A0r("FontWeight(weight=", this.A00);
    }
}
