package p000X;

import android.view.View;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R7L implements InterfaceC55976Rtc {
    public final InterfaceC55976Rtc A00;

    public R7L(InterfaceC55976Rtc interfaceC55976Rtc) {
        this.A00 = interfaceC55976Rtc;
        Q6E q6e = InterfaceC56158Rwx.A00;
        if (interfaceC55976Rtc.BVy(q6e)) {
            ((InterfaceC56158Rwx) this.A00.AfK(q6e)).Cx8(3);
        }
    }

    public static L6K A00(R7L r7l) {
        return (L6K) A02(r7l, L6K.A00);
    }

    public static InterfaceC56160Rwz A01(R7L r7l, P3F p3f) {
        InterfaceC56160Rwz interfaceC56160RwzAfJ = r7l.A00.AfJ(p3f);
        C24750yX.A0C(interfaceC56160RwzAfJ);
        return interfaceC56160RwzAfJ;
    }

    public static InterfaceC56160Rwz A02(R7L r7l, P3F p3f) {
        return r7l.A00.AfJ(p3f);
    }

    public static InterfaceC56160Rwz A03(C52834PuD c52834PuD, P3F p3f) {
        C24750yX.A0D(p3f);
        InterfaceC56160Rwz interfaceC56160RwzAfJ = c52834PuD.A00().A00.AfJ(p3f);
        C24750yX.A0C(interfaceC56160RwzAfJ);
        return interfaceC56160RwzAfJ;
    }

    public View A04() {
        return ((InterfaceC56151Rwq) A02(this, InterfaceC56151Rwq.A00)).AgC();
    }

    public void A05() {
        AAM("LiteCameraController must be initialized when stop recording.");
        ((InterfaceC56147Rwm) A02(this, InterfaceC56147Rwm.A00)).DDT();
    }

    public void A06() {
        A00(this).DER();
    }

    public void A07(int i) {
        C51678OxX c51678OxX = (C51678OxX) A00(this);
        if (!c51678OxX.A0T) {
            throw AnonymousClass001.A0P("Initial camera facing must be set before initializing the camera.");
        }
        ((AbstractC51679OxY) c51678OxX).A00 = i;
    }

    public void A08(int i) {
        C51678OxX c51678OxX = (C51678OxX) A00(this);
        if (!c51678OxX.A0T) {
            throw AnonymousClass001.A0P("Preview resolution level must be set before initializing the camera.");
        }
        c51678OxX.A02 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(int i) {
        List listA13;
        AbstractC51679OxY abstractC51679OxY = (AbstractC51679OxY) A00(this);
        InterfaceC56033Ruf interfaceC56033Ruf = ((C51678OxX) abstractC51679OxY).A0i;
        if (interfaceC56033Ruf == null || !interfaceC56033Ruf.isConnected()) {
            return;
        }
        int i2 = i * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        QYE qyeA0B = abstractC51679OxY.A0B();
        if (qyeA0B == null || (listA13 = AbstractC50863Ofy.A13(QYE.A14, qyeA0B)) == null || listA13.isEmpty()) {
            return;
        }
        int[] iArr = (int[]) listA13.get(0);
        int i3 = iArr[0];
        int i4 = iArr[1];
        for (int i5 = 1; i5 < listA13.size(); i5++) {
            int[] iArr2 = (int[]) listA13.get(i5);
            int i6 = iArr2[0];
            int i7 = iArr2[1];
            if (i4 <= i2) {
                if (i7 <= i2 && (i7 > i4 || (i7 == i4 && i6 < i3))) {
                    iArr = iArr2;
                    i3 = i6;
                    i4 = i7;
                }
            } else if (i7 <= i2 || i7 < i4 || (i7 == i4 && i6 < i3)) {
            }
        }
        C53735QZy c53735QZy = new C53735QZy();
        c53735QZy.A02(AbstractC53883Qhv.A0o, iArr);
        interfaceC56033Ruf.BkU(new P3R(1), c53735QZy.A01());
    }

    public void A0A(InterfaceC55901Rs3 interfaceC55901Rs3) {
        AbstractC51679OxY abstractC51679OxY = (AbstractC51679OxY) A00(this);
        if (interfaceC55901Rs3 != null) {
            abstractC51679OxY.A01.A01(interfaceC55901Rs3);
        }
    }

    public void A0B(InterfaceC55901Rs3 interfaceC55901Rs3) {
        AbstractC51679OxY abstractC51679OxY = (AbstractC51679OxY) A00(this);
        if (interfaceC55901Rs3 != null) {
            abstractC51679OxY.A01.A02(interfaceC55901Rs3);
        }
    }

    public void A0C(JU6 ju6, InterfaceC55791Rph interfaceC55791Rph, InterfaceC55792Rpi interfaceC55792Rpi) {
        AAM("LiteCameraController must be initialized before taking photo.");
        ((L6J) A02(this, L6J.A01)).DEc(ju6, interfaceC55791Rph, interfaceC55792Rpi);
    }

    public void A0D(boolean z) {
        C51678OxX c51678OxX = (C51678OxX) A00(this);
        C52637Pqj c52637Pqj = c51678OxX.A07;
        if (c52637Pqj == null) {
            InterfaceC56033Ruf interfaceC56033Ruf = c51678OxX.A0i;
            c52637Pqj = new C52637Pqj();
            c52637Pqj.A04 = true;
            c52637Pqj.A03 = interfaceC56033Ruf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51678OxX.A07 = c52637Pqj;
        }
        c52637Pqj.A04 = z;
    }

    public boolean A0E() {
        return ((C51671OxO) ((InterfaceC56147Rwm) A02(this, InterfaceC56147Rwm.A00))).A05 == C0RG.A01;
    }

    @Override // p000X.InterfaceC55976Rtc
    public void AAM(String str) {
        this.A00.AAM(str);
    }

    @Override // p000X.InterfaceC55976Rtc
    public InterfaceC56160Rwz AfJ(P3F p3f) {
        return A02(this, p3f);
    }

    @Override // p000X.InterfaceC55976Rtc
    public InterfaceC55689Rmq AfK(Q6E q6e) {
        return this.A00.AfK(q6e);
    }

    @Override // p000X.InterfaceC55976Rtc
    public boolean BVx(P3F p3f) {
        return this.A00.BVx(p3f);
    }

    @Override // p000X.InterfaceC55976Rtc
    public boolean BVy(Q6E q6e) {
        return this.A00.BVy(q6e);
    }

    @Override // p000X.InterfaceC55976Rtc
    public void destroy() {
        this.A00.destroy();
    }

    @Override // p000X.InterfaceC55976Rtc
    public void pause() {
        this.A00.pause();
    }

    @Override // p000X.InterfaceC55976Rtc
    public void resume() {
        this.A00.resume();
    }
}
