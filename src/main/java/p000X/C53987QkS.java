package p000X;

import com.facebook.inspiration.model.CameraState;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.QkS */
/* loaded from: classes10.dex */
public final class C53987QkS {
    public float A00;
    public int A01;
    public Integer A02;
    public Integer A03;
    public Integer A04;
    public String A05;
    public Set A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;

    public C53987QkS(InterfaceC56083RvY interfaceC56083RvY) {
        this.A06 = AnonymousClass001.A0x();
        C2N6.A06(interfaceC56083RvY);
        if (interfaceC56083RvY instanceof CameraState) {
            CameraState cameraState = (CameraState) interfaceC56083RvY;
            this.A02 = cameraState.A02;
            this.A03 = cameraState.A03;
            A00(this, cameraState);
            this.A04 = cameraState.A04;
            this.A00 = cameraState.A00;
            this.A06 = C18N.A0y(cameraState.A06);
            return;
        }
        Integer numAe9 = interfaceC56083RvY.Ae9();
        this.A02 = numAe9;
        C2N6.A07(numAe9, "captureReason");
        A01(this, "captureReason");
        A02(interfaceC56083RvY.AeA());
        CameraState cameraState2 = (CameraState) interfaceC56083RvY;
        A00(this, cameraState2);
        A03(interfaceC56083RvY.BDb());
        this.A00 = cameraState2.A00;
    }

    public static void A00(C53987QkS c53987QkS, CameraState cameraState) {
        c53987QkS.A07 = cameraState.A07;
        c53987QkS.A05 = cameraState.A05;
        c53987QkS.A08 = cameraState.A08;
        c53987QkS.A09 = cameraState.A09;
        c53987QkS.A0A = cameraState.A0A;
        c53987QkS.A0B = cameraState.A0B;
        c53987QkS.A0C = cameraState.A0C;
        c53987QkS.A0D = cameraState.A0D;
        c53987QkS.A01 = cameraState.A01;
    }

    public static void A01(C53987QkS c53987QkS, String str) {
        if (c53987QkS.A06.contains(str)) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(c53987QkS.A06);
        c53987QkS.A06 = hashSetA0y;
        hashSetA0y.add(str);
    }

    public void A02(Integer num) {
        this.A03 = num;
        C2N6.A07(num, "captureState");
        A01(this, "captureState");
    }

    public void A03(Integer num) {
        this.A04 = num;
        C2N6.A07(num, "shootingMode");
        A01(this, "shootingMode");
    }

    public C53987QkS() {
        this.A06 = AnonymousClass001.A0x();
        this.A0D = true;
        this.A00 = 1.0f;
    }
}
