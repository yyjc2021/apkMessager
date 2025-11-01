package com.facebook.cameracore.camerasdk.fboptic;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.FutureTask;
import p000X.A9K;
import p000X.A9R;
import p000X.AbstractC165607oQ;
import p000X.AbstractC204429n1;
import p000X.C174348Cb;
import p000X.C175088Ff;
import p000X.C206719rE;
import p000X.C208129uN;
import p000X.C21157AAn;
import p000X.C51784P2p;
import p000X.C53568QOk;
import p000X.C54057QnH;
import p000X.C8FQ;
import p000X.C8FT;
import p000X.C8FU;
import p000X.C8FW;
import p000X.C8FX;
import p000X.C8L6;
import p000X.C9C3;
import p000X.CallableC187768sW;
import p000X.CallableC21675AVw;
import p000X.EnumC174368Cd;
import p000X.InterfaceC22015AeD;
import p000X.InterfaceC22158Agm;
import p000X.InterfaceC22295AjI;
import p000X.InterfaceC55692Rmt;
import p000X.InterfaceC56158Rwx;
import p000X.RunnableC21652AUy;

/* loaded from: classes5.dex */
public final class Camera1Device {
    public int A00;
    public C53568QOk A01;
    public InterfaceC22158Agm A02;
    public C208129uN A03;
    public C174348Cb A04;
    public InterfaceC55692Rmt A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final C8FX A09;
    public final C8FT A0A;
    public final C8FW A0B;
    public final C8FU A0C;
    public final InterfaceC22015AeD A0D;
    public final Map A0E;
    public final Context A0F;

    public Camera1Device(Context context) {
        C8FT c8ft = new C8FT();
        this.A0A = c8ft;
        this.A0C = new C8FU();
        this.A07 = false;
        this.A06 = false;
        this.A0E = new HashMap();
        this.A0D = new InterfaceC22015AeD() { // from class: X.8FV
            @Override // p000X.InterfaceC22015AeD
            public void C6Q(Point point, Integer num) {
                if (num == C0RG.A01 || num == C0RG.A0Y || num == C0RG.A0C) {
                    this.A00.A07 = false;
                }
            }
        };
        this.A0B = new C8FW(this);
        this.A09 = new C8FX(c8ft);
        this.A0F = context.getApplicationContext();
    }

    public static void A00(C8FQ c8fq, C53568QOk c53568QOk, InterfaceC22295AjI interfaceC22295AjI, Camera1Device camera1Device) {
        C8FU c8fu = camera1Device.A0C;
        if (c8fu.A02(c8fq, c53568QOk)) {
            camera1Device.A07 = false;
        }
        boolean z = c53568QOk.A0E;
        A9K a9k = new A9K(c8fq, interfaceC22295AjI, camera1Device);
        final C175088Ff c175088Ff = C175088Ff.A0N;
        C206719rE c206719rE = new C206719rE(a9k, c8fu);
        if (c175088Ff.A07()) {
            c175088Ff.A0K = false;
            C8L6.A02(null, new FutureTask(new CallableC21675AVw(c206719rE, c175088Ff, z)));
        } else {
            c206719rE.A00.BtW(new C51784P2p("Failed to take photo.", new Exception() { // from class: X.9a2
                {
                    super("Busy taking photo.");
                }
            }));
        }
    }

    public static void A01(C8FQ c8fq, InterfaceC22158Agm interfaceC22158Agm, Camera1Device camera1Device, Throwable th, boolean z) {
        if (!camera1Device.A0C.A03(c8fq.A02)) {
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.onSuccess();
            }
        } else if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            A02(c8fq, interfaceC22158Agm, camera1Device, th, z);
        } else {
            AbstractC204429n1.A00.post(new RunnableC21652AUy(c8fq, interfaceC22158Agm, camera1Device, th, z));
        }
    }

    public static void A02(C8FQ c8fq, InterfaceC22158Agm interfaceC22158Agm, Camera1Device camera1Device, Throwable th, boolean z) {
        EnumC174368Cd enumC174368Cd = c8fq.A02;
        C8FU c8fu = camera1Device.A0C;
        if (!c8fu.A03(enumC174368Cd)) {
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.onSuccess();
                return;
            }
            return;
        }
        InterfaceC56158Rwx interfaceC56158Rwx = c8fq.A03;
        if (!z) {
            interfaceC56158Rwx.BfJ("camera_disconnect_requested", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", null, AbstractC165607oQ.A06(camera1Device));
        }
        A03(camera1Device, enumC174368Cd, interfaceC56158Rwx, c8fq.A04);
        C175088Ff.A0N.A06(new C9C3(new A9R(interfaceC22158Agm, camera1Device, interfaceC56158Rwx, th, z), c8fu, interfaceC56158Rwx, th));
        camera1Device.A0E.clear();
    }

    public static void A03(Camera1Device camera1Device, EnumC174368Cd enumC174368Cd, InterfaceC56158Rwx interfaceC56158Rwx, String str) {
        boolean z;
        C8FU c8fu = camera1Device.A0C;
        try {
            C175088Ff c175088Ff = C175088Ff.A0N;
            C54057QnH c54057QnH = c175088Ff.A07;
            if (c8fu.A03(enumC174368Cd) && c54057QnH != null) {
                synchronized (c54057QnH) {
                    z = c54057QnH.A03;
                }
                if (z) {
                    c54057QnH.A08();
                    C8L6.A02(new C21157AAn(c8fu), new FutureTask(new CallableC187768sW(c175088Ff, 1)));
                }
            }
            c8fu.A01();
        } catch (RuntimeException e) {
            interfaceC56158Rwx.BfI(new C51784P2p(e.getMessage() != null ? e.getMessage() : "Error when releasing camera", e), "camera_error", "FbOpticDeviceController", "high", "", null, AbstractC165607oQ.A06(c8fu));
        }
        camera1Device.A02 = null;
        camera1Device.A03 = null;
        c8fu.A01 = null;
        try {
            c8fu.A01();
        } catch (Exception unused) {
        }
        camera1Device.A05 = null;
        Map map = camera1Device.A0E;
        Object objRemove = map.remove(str);
        if (objRemove != null) {
            C175088Ff.A0N.A0G.remove(objRemove);
        }
        map.clear();
    }
}
