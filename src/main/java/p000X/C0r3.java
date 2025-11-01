package p000X;

import android.app.Application;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0r3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0r3 {
    public int A01;
    public long A02;
    public long A05;
    public C24270xU A06;
    public InterfaceC12750aj A07;
    public InterfaceC12750aj A08;
    public InterfaceC12750aj A09;
    public InterfaceC12750aj A0A;
    public InterfaceC12750aj A0B;
    public InterfaceC12750aj A0C;
    public InterfaceC12750aj A0D;
    public InterfaceC12750aj A0E;
    public InterfaceC12750aj A0F;
    public InterfaceC12750aj A0G;
    public InterfaceC12750aj A0H;
    public InterfaceC12750aj A0I;
    public boolean A0L;
    public boolean A0M;
    public boolean A0O;
    public boolean A0R;
    public InterfaceC12750aj A0T;
    public InterfaceC12750aj A0U;
    public final Application A0V;
    public long A03 = 0;
    public boolean A0P = true;
    public long A04 = 0;
    public final List A0W = AnonymousClass001.A0t();
    public final List A0X = AnonymousClass001.A0t();
    public final List A0Y = AnonymousClass001.A0t();
    public final List A0Z = AnonymousClass001.A0t();
    public boolean A0J = false;
    public boolean A0Q = false;
    public boolean A0S = false;
    public boolean A0K = false;
    public int A00 = 3;
    public boolean A0N = false;

    @NeverInline
    public static void A00(C0r3 c0r3, int i) {
        c0r3.A02(new C18F(i));
    }

    public C21070r1 A01() {
        if (this.A0G == null) {
            this.A0G = new C17T(AbstractC19310nr.A00(), 0);
        }
        if (this.A08 == null) {
            C18960nH.A0F("lacrima", "LacrimaConfigBuilder.setDeviceId not called, using 0");
            this.A08 = new C17T(ConstantsKt.CAMERA_ID_FRONT, 0);
        }
        if (this.A0I == null) {
            C18960nH.A0F("lacrima", "LacrimaConfigBuilder.setUserId not called, using 0");
            this.A0I = new C17T(ConstantsKt.CAMERA_ID_FRONT, 0);
        }
        if (this.A0U == null) {
            C18960nH.A0F("lacrima", "LacrimaConfigBuilder.setUserIdActorId not called, using 0");
            this.A0U = new C17T(ConstantsKt.CAMERA_ID_FRONT, 0);
        }
        if (this.A0T == null) {
            C18960nH.A0F("lacrima", "LacrimaConfigBuilder.setUserIdActingAccountId not called, using 0");
            this.A0T = new C17T(ConstantsKt.CAMERA_ID_FRONT, 0);
        }
        if (this.A0C == null) {
            C18960nH.A0F("lacrima", "LacrimaConfigBuilder.setIsEmployee not called, using false");
            this.A0C = new C17T(false, 0);
        }
        if (this.A0H == null) {
            this.A0H = new C17T(new C19200nf(this, 2), 1);
        }
        if (this.A09 == null) {
            this.A09 = new C17T(new C19200nf(this, 3), 1);
        }
        Application application = this.A0V;
        int i = application.getApplicationInfo().targetSdkVersion;
        long j = this.A02;
        InterfaceC12750aj interfaceC12750aj = this.A0G;
        InterfaceC12750aj interfaceC12750aj2 = this.A08;
        InterfaceC12750aj interfaceC12750aj3 = this.A0I;
        InterfaceC12750aj interfaceC12750aj4 = this.A0U;
        InterfaceC12750aj interfaceC12750aj5 = this.A0T;
        InterfaceC12750aj interfaceC12750aj6 = this.A0C;
        List list = this.A0W;
        List list2 = this.A0X;
        List list3 = this.A0Y;
        List list4 = this.A0Z;
        InterfaceC12750aj interfaceC12750aj7 = this.A0H;
        InterfaceC12750aj interfaceC12750aj8 = this.A09;
        InterfaceC12750aj interfaceC12750aj9 = this.A0F;
        InterfaceC12750aj interfaceC12750aj10 = this.A0A;
        InterfaceC12750aj interfaceC12750aj11 = this.A0B;
        InterfaceC12750aj interfaceC12750aj12 = this.A0E;
        InterfaceC12750aj interfaceC12750aj13 = this.A07;
        InterfaceC12750aj interfaceC12750aj14 = this.A0D;
        boolean z = this.A0P;
        long j2 = this.A04;
        boolean z2 = this.A0O;
        C24270xU c24270xU = this.A06;
        boolean z3 = this.A0J;
        boolean z4 = this.A0Q;
        boolean z5 = this.A0S;
        boolean z6 = this.A0M;
        int i2 = this.A01;
        boolean z7 = this.A0R;
        boolean z8 = this.A0L;
        boolean z9 = this.A0K;
        long j3 = this.A05;
        int i3 = this.A00;
        boolean z10 = this.A0N;
        C21070r1 c21070r1 = new C21070r1();
        c21070r1.A0A = null;
        c21070r1.A08 = application;
        c21070r1.A0M = interfaceC12750aj2;
        c21070r1.A0g = interfaceC12750aj3;
        c21070r1.A0J = interfaceC12750aj4;
        c21070r1.A0I = interfaceC12750aj5;
        c21070r1.A0S = interfaceC12750aj6;
        c21070r1.A0E = list;
        c21070r1.A0F = list2;
        c21070r1.A0G = list3;
        c21070r1.A0H = list4;
        c21070r1.A0D = "256002347743983";
        c21070r1.A0e = interfaceC12750aj7;
        c21070r1.A0O = interfaceC12750aj8;
        c21070r1.A02 = 5;
        c21070r1.A0f = new C17T(c21070r1, 7);
        c21070r1.A0b = new C17T(c21070r1, 8);
        c21070r1.A0c = interfaceC12750aj9;
        c21070r1.A0Q = interfaceC12750aj11;
        c21070r1.A0R = interfaceC12750aj10;
        c21070r1.A0Z = interfaceC12750aj12;
        c21070r1.A0a = new C17S(1);
        c21070r1.A0d = interfaceC12750aj;
        c21070r1.A0K = interfaceC12750aj13;
        c21070r1.A0U = interfaceC12750aj14;
        c21070r1.A0T = null;
        c21070r1.A0q = true;
        c21070r1.A0i = z;
        c21070r1.A06 = j2;
        c21070r1.A05 = j;
        c21070r1.A04 = i;
        c21070r1.A0o = z2;
        c21070r1.A0C = c24270xU;
        c21070r1.A0j = z3;
        c21070r1.A0p = z4;
        c21070r1.A0s = z5;
        c21070r1.A0m = z6;
        c21070r1.A00 = 3;
        c21070r1.A03 = i2;
        c21070r1.A0r = z7;
        c21070r1.A0l = z8;
        C21070r1.A0t = c21070r1;
        InterfaceC22950uI interfaceC22950uIA00 = AbstractC23000uN.A00();
        interfaceC22950uIA00.Cvv(InterfaceC12750aj.A00(interfaceC12750aj));
        interfaceC22950uIA00.D3Y(j);
        c21070r1.A0k = z9;
        c21070r1.A07 = j3;
        c21070r1.A01 = i3;
        c21070r1.A0n = z10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c21070r1;
    }

    public void A02(InterfaceC20950qp interfaceC20950qp) {
        List list;
        if (interfaceC20950qp != null) {
            int iIntValue = interfaceC20950qp.BOa().intValue();
            if (iIntValue == 0) {
                list = this.A0W;
            } else if (iIntValue == 1) {
                list = this.A0X;
            } else if (iIntValue == 2) {
                list = this.A0Y;
            } else if (iIntValue != 3) {
                return;
            } else {
                list = this.A0Z;
            }
            list.add(interfaceC20950qp);
        }
    }

    public C0r3(Application application) {
        this.A0V = application;
    }
}
