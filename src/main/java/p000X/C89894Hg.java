package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Rect;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Hg */
/* loaded from: classes3.dex */
public class C89894Hg {
    public ContentResolver A00;
    public boolean A01;
    public AssetManager A02;
    public Resources A03;
    public final int A04;
    public final int A05;
    public final InterfaceC90384Js A06;
    public final C4KP A07;
    public final InterfaceC88864Cj A08;
    public final C4HZ A09;
    public final C44S A0A;
    public final C2EG A0B;
    public final boolean A0C;
    public final C4KU A0D;
    public final InterfaceC88864Cj A0G;
    public final C2D0 A0H;
    public final EnumC48592Cb A0I;
    public final InterfaceC75693dT A0J;
    public final InterfaceC878947p A0K;
    public final C2DU A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final C2F2 A0F = new Object() { // from class: X.2F2
        public final LinkedHashSet A00 = new LinkedHashSet(20);
    };
    public final C2F2 A0E = new Object() { // from class: X.2F2
        public final LinkedHashSet A00 = new LinkedHashSet(20);
    };

    public C89894Hg(Context context, InterfaceC90384Js interfaceC90384Js, C4KU c4ku, C4KP c4kp, InterfaceC88864Cj interfaceC88864Cj, InterfaceC88864Cj interfaceC88864Cj2, C2D0 c2d0, EnumC48592Cb enumC48592Cb, C4HZ c4hz, C44S c44s, InterfaceC75693dT interfaceC75693dT, InterfaceC878947p interfaceC878947p, C2DU c2du, C2EG c2eg, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A00 = context.getApplicationContext().getContentResolver();
        this.A03 = context.getApplicationContext().getResources();
        this.A02 = context.getApplicationContext().getAssets();
        this.A0L = c2du;
        this.A0J = interfaceC75693dT;
        this.A0K = interfaceC878947p;
        this.A0I = enumC48592Cb;
        this.A0N = z;
        this.A0M = z2;
        this.A09 = c4hz;
        this.A0B = c2eg;
        this.A08 = interfaceC88864Cj;
        this.A0G = interfaceC88864Cj2;
        this.A06 = interfaceC90384Js;
        this.A07 = c4kp;
        this.A0D = c4ku;
        this.A05 = i;
        this.A04 = i2;
        this.A01 = z3;
        this.A0H = c2d0;
        this.A0C = z4;
        this.A0A = c44s;
    }

    public C50532Km A00(InterfaceC88784By interfaceC88784By) {
        C2DU c2du = this.A0L;
        Executor executorAVE = this.A09.AVE();
        InterfaceC75693dT interfaceC75693dT = this.A0J;
        InterfaceC878947p interfaceC878947p = this.A0K;
        EnumC48592Cb enumC48592Cb = this.A0I;
        boolean z = this.A0N;
        boolean z2 = this.A0M;
        return new C50532Km(AbstractC33501c9.A00, this.A0H, enumC48592Cb, interfaceC75693dT, interfaceC878947p, c2du, interfaceC88784By, null, null, executorAVE, z, z2);
    }

    public C32Y A01() {
        Executor executorAVH = this.A09.AVH();
        C2EG c2eg = this.A0B;
        AssetManager assetManager = this.A02;
        C18P.A1J(executorAVH, assetManager);
        C32Y c32y = new C32Y(c2eg, executorAVH);
        c32y.A00 = assetManager;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32y;
    }

    public IED A02() {
        Executor executorAVH = this.A09.AVH();
        C2EG c2eg = this.A0B;
        ContentResolver contentResolver = this.A00;
        C18P.A1J(executorAVH, contentResolver);
        IED ied = new IED(c2eg, executorAVH);
        ied.A00 = contentResolver;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ied;
    }

    public IEE A03() {
        Rect rect = IEE.A01;
        Executor executorAVH = this.A09.AVH();
        C2EG c2eg = this.A0B;
        ContentResolver contentResolver = this.A00;
        IEE iee = new IEE(c2eg, executorAVH);
        iee.A00 = contentResolver;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iee;
    }

    public C32Z A04() {
        Executor executorAVH = this.A09.AVH();
        C2EG c2eg = this.A0B;
        Resources resources = this.A03;
        C18P.A1J(executorAVH, resources);
        C32Z c32z = new C32Z(c2eg, executorAVH);
        c32z.A00 = resources;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32z;
    }

    public HU2 A05(Boolean bool, Boolean bool2) {
        return new HU2(this.A00, bool, bool2, this.A09.AVD());
    }

    public K97 A06() {
        Executor executorAVH = this.A09.AVH();
        ContentResolver contentResolver = this.A00;
        K97 k97 = new K97();
        k97.A01 = executorAVH;
        k97.A00 = contentResolver;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return k97;
    }

    public C71623Qx A07(InterfaceC88784By interfaceC88784By) {
        InterfaceC90384Js interfaceC90384Js = this.A06;
        C4KP c4kp = this.A07;
        C2EG c2eg = this.A0B;
        C2DU c2du = this.A0L;
        C71623Qx c71623Qx = new C71623Qx();
        c71623Qx.A00 = interfaceC90384Js;
        c71623Qx.A01 = c4kp;
        c71623Qx.A03 = c2eg;
        c71623Qx.A02 = c2du;
        c71623Qx.A04 = interfaceC88784By;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c71623Qx;
    }

    public C126645xk A08(InterfaceC88784By interfaceC88784By) {
        InterfaceC88864Cj interfaceC88864Cj = this.A08;
        C4KP c4kp = this.A07;
        C126645xk c126645xk = new C126645xk();
        c126645xk.A01 = interfaceC88864Cj;
        c126645xk.A00 = c4kp;
        c126645xk.A02 = interfaceC88784By;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c126645xk;
    }

    public C126635xj A09(InterfaceC88784By interfaceC88784By) {
        C4KU c4ku = this.A0D;
        Executor executorAVD = this.A09.AVD();
        C126635xj c126635xj = new C126635xj();
        C0CO.A02(interfaceC88784By);
        c126635xj.A01 = interfaceC88784By;
        c126635xj.A00 = c4ku;
        C0CO.A02(executorAVD);
        c126635xj.A02 = executorAVD;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c126635xj;
    }

    public InterfaceC88784By A0A(C4GP c4gp) {
        return new C50442Kc(this.A0L, this.A0B, c4gp);
    }

    public InterfaceC88784By A0B(InterfaceC88784By interfaceC88784By) {
        return new C50472Kf(this.A07, this.A0G, interfaceC88784By);
    }

    public InterfaceC88784By A0C(InterfaceC88784By interfaceC88784By, InterfaceC90594Kq interfaceC90594Kq) {
        return new C50562Kp(interfaceC88784By, interfaceC90594Kq);
    }

    public C50502Kj A0D(InterfaceC88784By interfaceC88784By, InterfaceC872143w interfaceC872143w, boolean z) {
        return new C50502Kj(this.A0B, interfaceC88784By, interfaceC872143w, this.A09.AVD(), z);
    }
}
