package com.facebook.cameracore.camerasdk.camera;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.cameracore.camerasdk.fboptic.Camera1Device;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.FutureTask;
import p000X.A71;
import p000X.A9B;
import p000X.A9H;
import p000X.A9J;
import p000X.A9N;
import p000X.A9Q;
import p000X.A9S;
import p000X.ARE;
import p000X.ATP;
import p000X.ATQ;
import p000X.ATR;
import p000X.AbstractC165607oQ;
import p000X.AbstractC204429n1;
import p000X.AbstractC53608QSd;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0R8;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C174348Cb;
import p000X.C175048Fb;
import p000X.C175088Ff;
import p000X.C18N;
import p000X.C18O;
import p000X.C1E6;
import p000X.C208129uN;
import p000X.C208499vR;
import p000X.C208939wQ;
import p000X.C21158AAo;
import p000X.C21160AAq;
import p000X.C21678AWa;
import p000X.C4LW;
import p000X.C51784P2p;
import p000X.C53568QOk;
import p000X.C54057QnH;
import p000X.C8F9;
import p000X.C8FM;
import p000X.C8FO;
import p000X.C8FP;
import p000X.C8FQ;
import p000X.C8FR;
import p000X.C8FU;
import p000X.C8L2;
import p000X.C8L6;
import p000X.C90T;
import p000X.C98u;
import p000X.CallableC187768sW;
import p000X.CallableC21673AVt;
import p000X.EnumC174368Cd;
import p000X.InterfaceC21927Acl;
import p000X.InterfaceC21928Acm;
import p000X.InterfaceC22015AeD;
import p000X.InterfaceC22084AfR;
import p000X.InterfaceC22158Agm;
import p000X.InterfaceC22253AiZ;
import p000X.InterfaceC22263Aij;
import p000X.InterfaceC22295AjI;
import p000X.InterfaceC22297AjK;
import p000X.InterfaceC56158Rwx;
import p000X.PeY;
import p000X.PeZ;
import p000X.RunnableC175058Fc;

/* loaded from: classes5.dex */
public final class FbCameraPhysicalDeviceLifecycleWrapperV2 implements InterfaceC22263Aij {
    public InterfaceC22297AjK A00;
    public C8FQ A01;
    public InterfaceC21927Acl A02;
    public C208129uN A03;
    public C208499vR A04;
    public boolean A05 = false;
    public final C8FM A06;
    public final Camera1Device A07;
    public final C174348Cb A08;
    public volatile boolean A09;

    public FbCameraPhysicalDeviceLifecycleWrapperV2(C8FM c8fm, C8FQ c8fq, Camera1Device camera1Device, C174348Cb c174348Cb) {
        this.A06 = c8fm;
        this.A07 = camera1Device;
        this.A01 = c8fq;
        this.A08 = c174348Cb;
    }

    public static SettableFuture A00(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, C4LW c4lw, boolean z) {
        SettableFuture settableFutureA0f = C18N.A0f();
        if (fbCameraPhysicalDeviceLifecycleWrapperV2.A05) {
            A03(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm);
            settableFutureA0f.set("camera_switch_interrupted");
        } else {
            if (c4lw != null) {
                C1E6.A0D(c4lw, settableFutureA0f);
            }
            fbCameraPhysicalDeviceLifecycleWrapperV2.A09 = true;
            C175048Fb c175048Fb = new C175048Fb(C8FO.CLOSE_IN_PROGRESS, new A9S(0, fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, settableFutureA0f, z), fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A04);
            C8FM c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
            c8fm.A04(new RunnableC175058Fc(c175048Fb, c8fm));
            if (fbCameraPhysicalDeviceLifecycleWrapperV2 == C8FR.A02) {
                C8FR.A01(false);
                return settableFutureA0f;
            }
        }
        return settableFutureA0f;
    }

    public static void A01(Rect rect, C175088Ff c175088Ff) {
        C175088Ff.A04(c175088Ff, true);
        InterfaceC22015AeD interfaceC22015AeD = c175088Ff.A08;
        if (interfaceC22015AeD != null) {
            interfaceC22015AeD.C6Q(null, C0RG.A01);
            c175088Ff.A08.C6Q(new Point(rect.centerX(), rect.centerY()), C0RG.A00);
        }
    }

    public static void A02(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        try {
            C175048Fb c175048Fb = new C175048Fb(C8FO.PREVIEW_IN_PROGRESS, new A9S(1, fbCameraPhysicalDeviceLifecycleWrapperV2, c53568QOk, interfaceC22158Agm, z), fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A04);
            C8FM c8fm = fbCameraPhysicalDeviceLifecycleWrapperV2.A06;
            c8fm.A04(new RunnableC175058Fc(c175048Fb, c8fm));
        } catch (Exception e) {
            A07(fbCameraPhysicalDeviceLifecycleWrapperV2, "lifecyclewrapper::startPreview", e, true);
            throw C0RU.createAndThrow();
        }
    }

    public static void A03(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm) {
        A08(new ARE(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm));
    }

    public static void A04(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, Throwable th) {
        A08(new ATR(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, th));
    }

    public static void A05(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, Throwable th) {
        C8FQ.A00(fbCameraPhysicalDeviceLifecycleWrapperV2.A01).BfI(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, th), "camera_error", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "high", "logCameraError", null, AbstractC165607oQ.A06(fbCameraPhysicalDeviceLifecycleWrapperV2));
        C8FM.A00(fbCameraPhysicalDeviceLifecycleWrapperV2.A07.A0C.A03(fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A02) ? C8FO.OPENED : C8FO.CLOSED, fbCameraPhysicalDeviceLifecycleWrapperV2.A06, fbCameraPhysicalDeviceLifecycleWrapperV2);
        A04(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, th);
    }

    public static void A06(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        if (interfaceC22158Agm instanceof InterfaceC22297AjK) {
            fbCameraPhysicalDeviceLifecycleWrapperV2.A06.A04(new ATP(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, z));
        } else {
            A08(new ATQ(fbCameraPhysicalDeviceLifecycleWrapperV2, interfaceC22158Agm, z));
        }
    }

    public static void A07(FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2, String str, Throwable th, boolean z) {
        C8FQ.A00(fbCameraPhysicalDeviceLifecycleWrapperV2.A01).BfI(new C51784P2p(str, th), "camera_error", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "high", "logCameraError", null, AbstractC165607oQ.A06(fbCameraPhysicalDeviceLifecycleWrapperV2));
        if (z) {
            Throwables.propagate(th);
            throw C0RU.createAndThrow();
        }
    }

    public static void A08(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            AbstractC204429n1.A00.post(runnable);
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void A61(InterfaceC21928Acm interfaceC21928Acm) {
        try {
            C8F9 c8f9 = this.A07.A0A.A00;
            if (c8f9.A00.contains(interfaceC21928Acm)) {
                return;
            }
            c8f9.A01(interfaceC21928Acm);
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::addFrameCallback", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public SettableFuture AGH(InterfaceC22158Agm interfaceC22158Agm, C4LW c4lw, boolean z) {
        if (z) {
            C8FQ.A00(this.A01).BfL("camera_update_requested", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "SWITCH", null, AbstractC165607oQ.A06(this));
        }
        return A00(this, interfaceC22158Agm, c4lw, z);
    }

    @Override // p000X.InterfaceC22263Aij
    public Integer AdU() {
        try {
            return C0RG.A00;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::getCameraApiLevel", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public InterfaceC22253AiZ AdV() {
        try {
            return this.A07.A0C.A03;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::getCameraCharacteristics", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public EnumC174368Cd Adb() {
        return this.A01.A02;
    }

    @Override // p000X.InterfaceC22263Aij
    public C208939wQ Ahs() {
        int i;
        try {
            C8FU c8fu = this.A07.A0C;
            C208939wQ c208939wQ = c8fu.A00;
            if (c208939wQ == null) {
                c208939wQ = new C208939wQ();
                c8fu.A00 = c208939wQ;
            }
            C54057QnH c54057QnH = C175088Ff.A0N.A07;
            if (c54057QnH != null) {
                synchronized (c54057QnH) {
                    String str = c54057QnH.A01;
                    i = 0;
                    if (str != null) {
                        String str2 = c54057QnH.A00.get(str);
                        if (TextUtils.isDigitsOnly(str2)) {
                            i = Integer.parseInt(str2);
                        }
                    }
                }
                c208939wQ = c8fu.A00;
                if (c208939wQ.A00 != i) {
                    c208939wQ.A00 = i;
                    return c208939wQ;
                }
            }
            return c208939wQ;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::getCurrentPreviewSensorExposureSetting", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public int AiB() {
        try {
            try {
                return C175088Ff.A0N.A05();
            } catch (RuntimeException e) {
                Log.w("com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "Failed to get zoom level", e);
                return 0;
            }
        } catch (Exception e2) {
            A07(this, "lifecyclewrapper::getCurrentZoomLevel", e2, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public int Ajs() {
        try {
            return this.A07.A00;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::getDeviceRotation", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public int B9c() {
        return 0;
    }

    @Override // p000X.InterfaceC22263Aij
    public int BD3() {
        try {
            C8L2 c8l2 = this.A01.A02 == EnumC174368Cd.FRONT ? C8L2.FRONT : C8L2.BACK;
            C8L2.A00(c8l2);
            Camera.CameraInfo cameraInfo = c8l2.mCameraInfo;
            if (cameraInfo == null) {
                cameraInfo = C8L2.A00;
            }
            return cameraInfo.orientation;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::getSensorOrientation", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean BVr() {
        boolean z;
        try {
            C175088Ff c175088Ff = C175088Ff.A0N;
            if (c175088Ff.A0C) {
                return true;
            }
            C54057QnH c54057QnH = c175088Ff.A07;
            synchronized (c54057QnH) {
                z = c54057QnH.A03;
            }
            return z;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::isCameraFocusLocked", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean BaF() {
        try {
            if (isOpen()) {
                C175088Ff c175088Ff = C175088Ff.A0N;
                if (c175088Ff.A0J != null) {
                    if (c175088Ff.A0K) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::isPreviewShowing", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean Bab() {
        return false;
    }

    @Override // p000X.InterfaceC22263Aij
    public void Bel(InterfaceC22084AfR interfaceC22084AfR, C208939wQ c208939wQ) {
        int i;
        ArrayList arrayListA06;
        try {
            Camera1Device camera1Device = this.A07;
            EnumC174368Cd enumC174368Cd = this.A01.A02;
            C8FU c8fu = camera1Device.A0C;
            if (c8fu.A03(enumC174368Cd)) {
                A9H a9h = new A9H(interfaceC22084AfR, camera1Device, 1);
                C175088Ff c175088Ff = C175088Ff.A0N;
                C54057QnH c54057QnH = c175088Ff.A07;
                if (c54057QnH != null) {
                    if (c208939wQ != null && (i = c208939wQ.A00) > 0) {
                        synchronized (c54057QnH) {
                            C54057QnH.A01(c54057QnH);
                            if (c54057QnH.A01 != null && (arrayListA06 = c54057QnH.A06()) != null && !arrayListA06.isEmpty()) {
                                Iterator it = arrayListA06.iterator();
                                int i2 = Integer.MAX_VALUE;
                                int i3 = 0;
                                while (it.hasNext()) {
                                    int iIntValue = ((Integer) it.next()).intValue();
                                    int iAbs = Math.abs(iIntValue - i);
                                    if (iAbs < i2) {
                                        i3 = iIntValue;
                                        i2 = iAbs;
                                    }
                                }
                                try {
                                    c54057QnH.A00.set(c54057QnH.A01, (String) AbstractC93744aC.A0h(c54057QnH.A02, i3));
                                    C54057QnH.A03(c54057QnH);
                                } catch (Exception e) {
                                    Log.e("CameraFeatures", "Unable to apply iso setting.", e);
                                }
                            }
                        }
                    }
                    C8L6.A02(new C21160AAq(a9h, c8fu, 1), new FutureTask(new CallableC187768sW(c175088Ff, 0)));
                }
            }
        } catch (Exception e2) {
            A07(this, "lifecyclewrapper::lockCameraExposureAndFocus", e2, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void Bem(InterfaceC22084AfR interfaceC22084AfR) {
        try {
            Camera1Device camera1Device = this.A07;
            EnumC174368Cd enumC174368Cd = this.A01.A02;
            C8FU c8fu = camera1Device.A0C;
            if (!c8fu.A03(enumC174368Cd)) {
                throw AnonymousClass001.A0P("Unable to lock camera focus when camera is not open.");
            }
            A9H a9h = new A9H(interfaceC22084AfR, camera1Device, 0);
            C175088Ff c175088Ff = C175088Ff.A0N;
            A71 a71 = new A71(a9h, c8fu, 0);
            if (!c175088Ff.A07()) {
                throw new C21678AWa(c175088Ff, "Failed to lock auto focus.");
            }
            c175088Ff.A0J.autoFocus(new A71(a71, c175088Ff, 1));
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::lockCameraFocus", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void BkQ(C53568QOk c53568QOk) {
        C8FM c8fm = this.A06;
        if (c8fm.A05(c8fm.A01)) {
            return;
        }
        try {
            Camera1Device camera1Device = this.A07;
            C8FQ c8fq = this.A01;
            EnumC174368Cd enumC174368Cd = c8fq.A02;
            C8FU c8fu = camera1Device.A0C;
            if (!c8fu.A03(enumC174368Cd)) {
                Log.w("com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "Cannot call modifyCaptureSettings when the camera is closed.");
                return;
            }
            PeY peY = c53568QOk.A03;
            if (peY != null) {
                camera1Device.A06 = C18O.A1W(peY, PeY.A05);
            }
            C54057QnH c54057QnH = C175088Ff.A0N.A07;
            if (c54057QnH != null) {
                PeZ peZ = c53568QOk.A04;
                if (peZ != null) {
                    C8FU.A00(c8fu, peZ, c54057QnH);
                }
                if (peY != null) {
                    AbstractC53608QSd.A00(peY, c54057QnH);
                }
                Float f = c53568QOk.A08;
                if (f != null) {
                    AbstractC53608QSd.A01(c54057QnH, f.floatValue());
                }
                try {
                    c54057QnH.A0D(true);
                } catch (RuntimeException e) {
                    StringBuffer stringBuffer = new StringBuffer("modifyCaptureSettings failure ");
                    stringBuffer.append(c53568QOk.toString());
                    C8FQ.A00(c8fq).BfI(new C51784P2p(e.getMessage() != null ? e.getMessage() : "modifyCaptureSettings failure", e), "camera_error", "FbOpticDeviceController", "high", stringBuffer.toString(), null, AbstractC165607oQ.A06(c8fu));
                }
            }
        } catch (Exception e2) {
            A07(this, "lifecyclewrapper::modifyCaptureSettings", e2, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void CfF(InterfaceC22158Agm interfaceC22158Agm) {
        if (C8FR.A02 != null) {
            C8FR.A00();
            synchronized (C8FR.class) {
                if (C8FR.A02 != this) {
                    C8FR.A02 = this;
                }
            }
        }
        try {
            if (this.A05) {
                A03(this, interfaceC22158Agm);
                return;
            }
            C175048Fb c175048Fb = new C175048Fb(C8FO.OPEN_IN_PROGRESS, new C90T(this, interfaceC22158Agm, 0), this.A01.A04);
            C8FM c8fm = this.A06;
            c8fm.A04(new RunnableC175058Fc(c175048Fb, c8fm));
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::open", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void CfK(C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, C208129uN c208129uN) {
        C53568QOk c53568QOk2 = c53568QOk;
        this.A03 = c208129uN;
        if (c53568QOk == null) {
            c53568QOk2 = new C53568QOk(null, null, null, null, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false);
        }
        CfF(new A9B(this, c53568QOk2, interfaceC22158Agm, false));
    }

    @Override // p000X.InterfaceC22263Aij
    public void Coj(InterfaceC21928Acm interfaceC21928Acm) {
        try {
            this.A07.A0A.A00.A02(interfaceC21928Acm);
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::removeFrameCallback", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void CwZ(InterfaceC22297AjK interfaceC22297AjK) {
        this.A00 = interfaceC22297AjK;
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cx7(C208129uN c208129uN) {
        try {
            Camera1Device camera1Device = this.A07;
            camera1Device.A03 = c208129uN;
            camera1Device.A0C.A01 = c208129uN;
            camera1Device.A00 = c208129uN.A05;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::setCameraSettings", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cyq(InterfaceC21927Acl interfaceC21927Acl) {
        this.A02 = interfaceC21927Acl;
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cz9(int i, int i2, float f, float f2) {
        String focusMode;
        try {
            Camera1Device camera1Device = this.A07;
            C8FQ c8fq = this.A01;
            EnumC174368Cd enumC174368Cd = c8fq.A02;
            C8FU c8fu = camera1Device.A0C;
            if (!c8fu.A03(enumC174368Cd)) {
                throw AnonymousClass001.A0P("Camera is not open");
            }
            if (camera1Device.A03 == null) {
                throw AnonymousClass001.A0P("Camera settings are not set");
            }
            float f3 = f / i;
            float f4 = f2 / i2;
            C175088Ff c175088Ff = C175088Ff.A0N;
            int iA00 = C175088Ff.A00(c175088Ff.A05, c175088Ff.A00);
            Matrix matrix = new Matrix();
            matrix.setRectToRect(new RectF(0.0f, 0.0f, 1.0f, 1.0f), new RectF(-1000.0f, -1000.0f, 1000.0f, 1000.0f), Matrix.ScaleToFit.FILL);
            matrix.postRotate(-iA00);
            matrix.postScale(enumC174368Cd == EnumC174368Cd.FRONT ? -1.0f : 1.0f, 1.0f);
            float[] fArr = {f3, f4};
            matrix.mapPoints(fArr);
            Point point = new Point(Math.max(-1000, Math.min(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, (int) fArr[0])), Math.max(-1000, Math.min(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, (int) fArr[1])));
            int i3 = point.x;
            int i4 = point.y;
            Rect rect = new Rect(i3, i4, i3, i4);
            rect.inset(-30, -30);
            if (!c8fu.A03(enumC174368Cd)) {
                throw AnonymousClass001.A0P("Camera is not open");
            }
            if (camera1Device.A03 == null) {
                throw AnonymousClass001.A0P("Camera settings are not set");
            }
            InterfaceC56158Rwx interfaceC56158RwxA00 = C8FQ.A00(c8fq);
            try {
                C54057QnH c54057QnH = c175088Ff.A07;
                if (c54057QnH != null && c54057QnH.A0G()) {
                    c175088Ff.A08 = camera1Device.A0D;
                    camera1Device.A07 = true;
                    if (c175088Ff.A07()) {
                        Rect rect2 = new Rect(rect);
                        rect2.intersect(-1000, -1000, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t.add(new Camera.Area(rect2, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                        C54057QnH c54057QnH2 = c175088Ff.A07;
                        c54057QnH2.A0B(arrayListA0t);
                        if (!c175088Ff.A0B) {
                            synchronized (c54057QnH2) {
                                focusMode = c54057QnH2.A00.getFocusMode();
                            }
                            c175088Ff.A0A = focusMode;
                        }
                        c54057QnH2.A0A("auto");
                        A01(rect, c175088Ff);
                        C175088Ff.A03(c175088Ff, c54057QnH2, rect.centerX(), rect.centerY());
                    }
                }
            } catch (RuntimeException e) {
                Log.w("com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "Failed to set focus point", e);
                interfaceC56158RwxA00.BfI(new C51784P2p("setFocusAndMeteringRect: Failed to set focus point", e), "camera_error", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "low", "setFocusAndMeteringRect", null, AbstractC165607oQ.A06(camera1Device));
            }
            try {
                C54057QnH c54057QnH3 = c175088Ff.A07;
                if (c54057QnH3 == null || !c54057QnH3.A0H()) {
                    return;
                }
                c175088Ff.A08 = camera1Device.A0D;
                camera1Device.A07 = true;
                if (c175088Ff.A07()) {
                    Rect rect3 = new Rect(rect);
                    rect3.intersect(-1000, -1000, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    arrayListA0t2.add(new Camera.Area(rect3, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
                    C54057QnH c54057QnH4 = c175088Ff.A07;
                    c54057QnH4.A0C(arrayListA0t2);
                    A01(rect, c175088Ff);
                    C175088Ff.A03(c175088Ff, c54057QnH4, rect.centerX(), rect.centerY());
                }
            } catch (RuntimeException e2) {
                Log.w("com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "Failed to set metering point", e2);
                interfaceC56158RwxA00.BfI(new C51784P2p("setFocusAndMeteringRect: Failed to set metering point", e2), "camera_error", "com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "low", "setFocusAndMeteringRect", null, AbstractC165607oQ.A06(camera1Device));
            }
        } catch (Exception e3) {
            A07(this, "lifecyclewrapper::setFocusAndMeteringPoint", e3, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void D3M(C208499vR c208499vR) {
        this.A04 = c208499vR;
    }

    @Override // p000X.InterfaceC22263Aij
    public void D4D(InterfaceC22084AfR interfaceC22084AfR, int i) {
        try {
            Camera1Device camera1Device = this.A07;
            if (camera1Device.A00 == i) {
                interfaceC22084AfR.CYM();
                return;
            }
            camera1Device.A00 = i;
            C8FU c8fu = camera1Device.A0C;
            int i2 = (360 - (i * 90)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
            C175088Ff c175088Ff = C175088Ff.A0N;
            c175088Ff.A01 = i2;
            C8L6.A02(new C21160AAq(new A9H(interfaceC22084AfR, camera1Device, 3), c8fu, 0), new FutureTask(new CallableC21673AVt(c175088Ff, i)));
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::setRotation", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void D6z(int i) {
        boolean zIsSmoothZoomSupported;
        try {
            try {
                C175088Ff c175088Ff = C175088Ff.A0N;
                if (i != c175088Ff.A05()) {
                    if (!c175088Ff.A07()) {
                        throw new C21678AWa(c175088Ff, "Failed to set zoom level");
                    }
                    C175088Ff c175088Ff2 = c175088Ff.A06.A01;
                    if (!c175088Ff2.A07()) {
                        throw new C21678AWa(c175088Ff2, "Zoom controller failed to set the zoom level.");
                    }
                    C54057QnH c54057QnH = c175088Ff2.A07;
                    synchronized (c54057QnH) {
                        try {
                            zIsSmoothZoomSupported = c54057QnH.A00.isSmoothZoomSupported();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (zIsSmoothZoomSupported) {
                        c175088Ff2.A0J.startSmoothZoom(i);
                        return;
                    }
                    synchronized (c54057QnH) {
                        try {
                            c54057QnH.A00.setZoom(i);
                            c54057QnH.A0D(true);
                        } catch (Throwable th2) {
                        }
                    }
                }
            } catch (RuntimeException e) {
                Log.w("com.facebook.cameracore.camerasdk.fboptic.Camera1Device", "Failed to set zoom level", e);
            }
        } catch (Exception e2) {
            A07(this, "lifecyclewrapper::setZoomLevel", e2, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DCZ(C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        InterfaceC56158Rwx interfaceC56158RwxA00 = C8FQ.A00(this.A01);
        if (z) {
            A02(this, c53568QOk, new A9N(this, interfaceC22158Agm, interfaceC56158RwxA00), true);
        } else {
            A02(this, c53568QOk, interfaceC22158Agm, false);
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DDK() {
        try {
            C175088Ff c175088Ff = C175088Ff.A0N;
            if (c175088Ff.A0J != null) {
                synchronized (c175088Ff.A0F) {
                    if (c175088Ff.A0L) {
                        C0R8.A02(c175088Ff.A0J);
                        c175088Ff.A0L = false;
                    }
                }
            }
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::stopPreview", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DEP(InterfaceC22158Agm interfaceC22158Agm) {
        InterfaceC56158Rwx interfaceC56158RwxA00 = C8FQ.A00(this.A01);
        interfaceC56158RwxA00.BfL("camera_update_requested", "com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2", "SWITCH", null, AbstractC165607oQ.A06(this));
        A00(this, new A9Q(this, interfaceC22158Agm, interfaceC56158RwxA00, this.A07.A00), null, true);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DEb(C53568QOk c53568QOk, InterfaceC22295AjI interfaceC22295AjI) {
        try {
            Camera1Device camera1Device = this.A07;
            C8FQ c8fq = this.A01;
            if (interfaceC22295AjI == null) {
                throw AnonymousClass001.A0L("Taking photo without a callback");
            }
            if (!camera1Device.A0C.A03(c8fq.A02)) {
                throw AnonymousClass001.A0P("Camera is not open");
            }
            if (camera1Device.A03 == null) {
                throw AnonymousClass001.A0P("Camera settings are not set");
            }
            C175088Ff c175088Ff = C175088Ff.A0N;
            if (c175088Ff.A0J == null || !c175088Ff.A0K) {
                throw AnonymousClass001.A0P("Preview is not yet shown");
            }
            if (camera1Device.A07) {
                camera1Device.A07 = false;
            }
            PeY peY = c53568QOk.A03;
            if (peY != null) {
                camera1Device.A06 = C18O.A1W(peY, PeY.A05);
            }
            C8FP c8fp = c8fq.A01;
            if (!camera1Device.A06 || c8fp == null) {
                Camera1Device.A00(c8fq, c53568QOk, interfaceC22295AjI, camera1Device);
            } else {
                c8fp.A00 = c53568QOk.A01;
                c8fp.A03(new A9J(c8fq, c53568QOk, interfaceC22295AjI, camera1Device), 2000);
            }
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::Failed to take photo.", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DGd(InterfaceC22084AfR interfaceC22084AfR) {
        try {
            Camera1Device camera1Device = this.A07;
            EnumC174368Cd enumC174368Cd = this.A01.A02;
            C8FU c8fu = camera1Device.A0C;
            if (!c8fu.A03(enumC174368Cd)) {
                throw AnonymousClass001.A0P("Unable to unlock camera exposure and focus when camera is not open.");
            }
            A9H a9h = new A9H(interfaceC22084AfR, camera1Device, 2);
            C175088Ff c175088Ff = C175088Ff.A0N;
            C54057QnH c54057QnH = c175088Ff.A07;
            if (c54057QnH != null) {
                c54057QnH.A08();
                C8L6.A02(new C21158AAo(a9h, c8fu, c54057QnH), new FutureTask(new CallableC187768sW(c175088Ff, 1)));
            }
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::unlockCameraExposureAndFocus", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DGe(InterfaceC22084AfR interfaceC22084AfR) {
        try {
            Camera1Device camera1Device = this.A07;
            if (!camera1Device.A0C.A03(this.A01.A02)) {
                throw AnonymousClass001.A0P("Unable to unlock camera focus when camera is not open.");
            }
            C175088Ff c175088Ff = C175088Ff.A0N;
            if (!c175088Ff.A07()) {
                throw new C21678AWa(c175088Ff, "Failed to unlock auto focus.");
            }
            C175088Ff.A02(c175088Ff);
            c175088Ff.A07.A07();
            c175088Ff.A0C = false;
            interfaceC22084AfR.CYM();
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::unlockCameraFocus", e, true);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void close() {
        A00(this, C98u.A00, null, false);
    }

    @Override // p000X.InterfaceC22263Aij
    public void destroy() {
        A00(this, C98u.A00, null, false);
        this.A05 = true;
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean isOpen() {
        String str;
        try {
            C8FM c8fm = this.A06;
            String str2 = this.A01.A04;
            int iOrdinal = c8fm.A00.ordinal();
            if ((iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5) && (str = c8fm.A01) != null && str.equals(str2) && !C8FM.A03(C8FO.CLOSE_IN_PROGRESS, c8fm, str2)) {
                Camera1Device camera1Device = this.A07;
                EnumC174368Cd enumC174368Cd = this.A01.A02;
                C8FU c8fu = camera1Device.A0C;
                if (c8fu.A03(enumC174368Cd)) {
                    if (c8fu.A03 != null) {
                        return true;
                    }
                    A07(this, "lifecyclewrapper::isOpen::null_camera_characteristics", AnonymousClass001.A0R("Camera characteristics is null."), false);
                    return false;
                }
            }
            return false;
        } catch (Exception e) {
            A07(this, "lifecyclewrapper::isOpen", e, true);
            throw C0RU.createAndThrow();
        }
    }
}
