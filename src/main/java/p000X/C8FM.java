package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.cameracore.camerasdk.camera.FbCameraPhysicalDeviceLifecycleWrapperV2;
import com.facebook.cameracore.camerasdk.common.ThreadingWrapper;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.8FM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8FM {
    public C8FO A00;
    public String A01;
    public final ThreadingWrapper A02;
    public final List A03;

    public C8FM() {
        ThreadingWrapper threadingWrapper = new ThreadingWrapper();
        this.A03 = new LinkedList();
        this.A00 = C8FO.CLOSED;
        this.A02 = threadingWrapper;
        if (threadingWrapper.A00 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraTransactionManager", -1);
            AbstractC11190Tg.A00(handlerThread);
            threadingWrapper.A01 = handlerThread;
            handlerThread.start();
            threadingWrapper.A00 = new Handler(threadingWrapper.A01.getLooper());
        }
    }

    public static void A00(C8FO c8fo, C8FM c8fm, FbCameraPhysicalDeviceLifecycleWrapperV2 fbCameraPhysicalDeviceLifecycleWrapperV2) {
        c8fm.A04(new RunnableC175058Fc(new C175048Fb(c8fo, fbCameraPhysicalDeviceLifecycleWrapperV2.A01.A04), c8fm));
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0147 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C175048Fb c175048Fb, C8FM c8fm) {
        String str;
        C8FO c8fo;
        ArrayList arrayListA0u;
        int iOrdinal;
        String str2;
        C8FO c8fo2;
        ArrayList arrayListA0u2;
        List list;
        try {
            C8FO c8fo3 = c175048Fb.A00;
            switch (c8fo3.ordinal()) {
                case 2:
                    Object obj = c8fm.A01;
                    if (obj != null && ((iOrdinal = c8fm.A00.ordinal()) == 2 || iOrdinal == 3 || iOrdinal == 4 || iOrdinal == 5)) {
                        str2 = c175048Fb.A02;
                        if (str2.equals(obj)) {
                            c175048Fb.A01.C9y();
                            c8fo2 = C8FO.CLOSE_IN_PROGRESS;
                            arrayListA0u2 = AnonymousClass001.A0u(1);
                            arrayListA0u2.add(c8fo2);
                            c8fm.A02(str2, arrayListA0u2);
                            return;
                        }
                    }
                    int iOrdinal2 = c8fm.A00.ordinal();
                    if (iOrdinal2 != 2 && iOrdinal2 != 4 && iOrdinal2 != 6) {
                        c8fm.A00 = c8fo3;
                        c8fm.A01 = c175048Fb.A02;
                        c175048Fb.A01.onSuccess();
                        return;
                    }
                    str = c175048Fb.A02;
                    c8fo = C8FO.OPEN_IN_PROGRESS;
                    arrayListA0u = AnonymousClass001.A0u(1);
                    arrayListA0u.add(c8fo);
                    c8fm.A02(str, arrayListA0u);
                    list = c8fm.A03;
                    synchronized (list) {
                        list.add(c175048Fb);
                    }
                    return;
                case 3:
                case 5:
                default:
                    String str3 = c8fm.A01;
                    if (str3 != null && !c175048Fb.A02.equals(str3)) {
                        c175048Fb.A01.C9y();
                        return;
                    }
                    c8fm.A00 = c8fo3;
                    if (c8fo3 == C8FO.CLOSED) {
                        c8fm.A01 = null;
                    }
                    c175048Fb.A01.onSuccess();
                    return;
                case 4:
                    String str4 = c8fm.A01;
                    if (str4 == null || c175048Fb.A02.equals(str4)) {
                        C8FO c8fo4 = c8fm.A00;
                        int iOrdinal3 = c8fo4.ordinal();
                        if (iOrdinal3 != 4 && iOrdinal3 != 5) {
                            if (iOrdinal3 != 2) {
                            }
                            list = c8fm.A03;
                            synchronized (list) {
                            }
                        } else if (c8fo4 != C8FO.PREVIEW) {
                        }
                        if (iOrdinal3 != 4 && iOrdinal3 != 6) {
                            if (iOrdinal3 == 3 || iOrdinal3 == 5) {
                                c8fm.A00 = c8fo3;
                                c8fm.A01 = c175048Fb.A02;
                                c175048Fb.A01.onSuccess();
                                return;
                            } else {
                                if (iOrdinal3 == 7) {
                                    c175048Fb.A01.onError(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Unable to start preview when the camera is closed"));
                                    return;
                                }
                                return;
                            }
                        }
                        list = c8fm.A03;
                        synchronized (list) {
                        }
                    }
                    c175048Fb.A01.C9y();
                    return;
                case 6:
                    Object obj2 = c8fm.A01;
                    if (obj2 != null) {
                        str2 = c175048Fb.A02;
                        if (!str2.equals(obj2)) {
                            c175048Fb.A01.C9y();
                        }
                        arrayListA0u2 = AnonymousClass001.A0u(3);
                        arrayListA0u2.add(C8FO.WARM_UP_IN_PROGRESS);
                        arrayListA0u2.add(C8FO.OPEN_IN_PROGRESS);
                        c8fo2 = C8FO.PREVIEW_IN_PROGRESS;
                        arrayListA0u2.add(c8fo2);
                        c8fm.A02(str2, arrayListA0u2);
                        return;
                    }
                    int iOrdinal4 = c8fm.A00.ordinal();
                    if (iOrdinal4 == 6 || iOrdinal4 == 7) {
                        c175048Fb.A01.C9y();
                        str2 = c175048Fb.A02;
                        arrayListA0u2 = AnonymousClass001.A0u(3);
                        arrayListA0u2.add(C8FO.WARM_UP_IN_PROGRESS);
                        arrayListA0u2.add(C8FO.OPEN_IN_PROGRESS);
                        c8fo2 = C8FO.PREVIEW_IN_PROGRESS;
                        arrayListA0u2.add(c8fo2);
                        c8fm.A02(str2, arrayListA0u2);
                        return;
                    }
                    if (iOrdinal4 != 2 && iOrdinal4 != 4) {
                        c8fm.A00 = c8fo3;
                        c8fm.A01 = c175048Fb.A02;
                        c175048Fb.A01.onSuccess();
                        return;
                    }
                    str = c175048Fb.A02;
                    ArrayList arrayListA0u3 = AnonymousClass001.A0u(3);
                    arrayListA0u3.add(C8FO.WARM_UP_IN_PROGRESS);
                    arrayListA0u3.add(C8FO.OPEN_IN_PROGRESS);
                    arrayListA0u3.add(C8FO.PREVIEW_IN_PROGRESS);
                    c8fm.A02(str, arrayListA0u3);
                    c8fo = C8FO.CLOSE_IN_PROGRESS;
                    arrayListA0u = AnonymousClass001.A0u(1);
                    arrayListA0u.add(c8fo);
                    c8fm.A02(str, arrayListA0u);
                    list = c8fm.A03;
                    synchronized (list) {
                    }
                    break;
            }
        } catch (Exception e) {
            c175048Fb.A01.onError(e);
        }
    }

    private void A02(String str, List list) {
        List list2 = this.A03;
        synchronized (list2) {
            Iterator it = list2.iterator();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            while (it.hasNext()) {
                C175048Fb c175048Fb = (C175048Fb) it.next();
                if (c175048Fb.A02.equals(str) && list.contains(c175048Fb.A00)) {
                    it.remove();
                    arrayListA0t.add(c175048Fb);
                }
            }
            Iterator it2 = arrayListA0t.iterator();
            while (it2.hasNext()) {
                ((C175048Fb) it2.next()).A01.C9y();
            }
        }
    }

    public static boolean A03(C8FO c8fo, C8FM c8fm, String str) {
        List<C175048Fb> list = c8fm.A03;
        synchronized (list) {
            for (C175048Fb c175048Fb : list) {
                if (c8fo == c175048Fb.A00 && c175048Fb.A02.equals(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void A04(Runnable runnable) {
        ThreadingWrapper threadingWrapper = this.A02;
        HandlerThread handlerThread = threadingWrapper.A01;
        if (handlerThread == null) {
            throw AnonymousClass001.A0P("Background thread was not started");
        }
        if (handlerThread == Thread.currentThread()) {
            runnable.run();
            return;
        }
        Handler handler = threadingWrapper.A00;
        if (handler == null) {
            throw AnonymousClass001.A0P("Background thread was not started");
        }
        handler.post(runnable);
    }

    public boolean A05(String str) {
        String str2;
        int iOrdinal = this.A00.ordinal();
        return ((iOrdinal == 6 || iOrdinal == 7) && ((str2 = this.A01) == null || str2.equals(str))) || A03(C8FO.CLOSE_IN_PROGRESS, this, str);
    }

    public void finalize() {
        HandlerThread handlerThread;
        int iA03 = C0DX.A03(980987609);
        ThreadingWrapper threadingWrapper = this.A02;
        if (threadingWrapper.A00 != null && (handlerThread = threadingWrapper.A01) != null) {
            handlerThread.quitSafely();
            try {
                try {
                    threadingWrapper.A01.join(500L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            } finally {
                threadingWrapper.A01 = null;
                threadingWrapper.A00 = null;
            }
        }
        C0DX.A09(1711694507, iA03);
    }
}
