package p000X;

import android.view.Choreographer;
import com.facebook.dalvikdistract.DalvikDistract;
import com.facebook.systrace.Systrace;

/* renamed from: X.1Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28191Da implements InterfaceC16480iN {
    public static boolean A00;

    @Override // p000X.InterfaceC16480iN
    public void Car() {
        synchronized (C28191Da.class) {
            if (Systrace.A0F(262144L) && !A00) {
                String property = System.getProperty(AnonymousClass000.A00(244));
                if (property == null || C24750yX.A0W("0.", 1, property) || C24750yX.A0W("1.", 1, property)) {
                    try {
                        Class<?> cls = Class.forName(AbstractC10760Rg.A0Z(Choreographer.class.getName(), "$CallbackRecord"));
                        DalvikDistract dalvikDistract = new DalvikDistract();
                        dalvikDistract.hook(Choreographer.class.getDeclaredMethod("scheduleVsyncLocked", null), C70633Ml.class.getDeclaredMethod("hookScheduleVsyncLocked", Choreographer.class), C70633Ml.class.getDeclaredMethod("originalScheduleVsyncLocked", Choreographer.class));
                        Class cls2 = Long.TYPE;
                        Class cls3 = Integer.TYPE;
                        dalvikDistract.hook(Choreographer.class.getDeclaredMethod("doFrame", cls2, cls3), C70633Ml.class.getDeclaredMethod("hookDoFrame", Choreographer.class, cls2, cls3), C70633Ml.class.getDeclaredMethod("originalDoFrame", Choreographer.class, cls2, cls3));
                        dalvikDistract.hook(new DalvikDistract.Unsafe(cls.getDeclaredMethod("run", cls2)), C70633Ml.class.getDeclaredMethod("hookRun", Object.class, cls2), C70633Ml.class.getDeclaredMethod("originalRun", Object.class, cls2));
                        dalvikDistract.commit();
                        A00 = true;
                    } catch (ClassNotFoundException e) {
                        C18960nH.A05(C70633Ml.class, "Failed to hook", e);
                    } catch (NoSuchMethodException e2) {
                        C18960nH.A05(C70633Ml.class, "Failed to hook", e2);
                        throw AnonymousClass001.A0U(e2);
                    }
                } else {
                    C18960nH.A0H("FrameRateEventsTraceListener", "ART not supported", new IllegalStateException());
                }
            }
        }
    }

    @Override // p000X.InterfaceC16480iN
    public void Cas() {
        synchronized (C28191Da.class) {
            if (A00) {
                try {
                    Class<?> cls = Class.forName(AbstractC10760Rg.A0Z(Choreographer.class.getName(), "$CallbackRecord"));
                    DalvikDistract dalvikDistract = new DalvikDistract();
                    dalvikDistract.unhook(Choreographer.class.getDeclaredMethod("scheduleVsyncLocked", null));
                    Class cls2 = Long.TYPE;
                    dalvikDistract.unhook(Choreographer.class.getDeclaredMethod("doFrame", cls2, Integer.TYPE));
                    dalvikDistract.unhook(cls.getDeclaredMethod("run", cls2));
                    dalvikDistract.commit();
                    A00 = false;
                } catch (ClassNotFoundException e) {
                    C18960nH.A05(C70633Ml.class, "Failed to unhook", e);
                } catch (NoSuchMethodException e2) {
                    C18960nH.A05(C70633Ml.class, "Failed to unhook", e2);
                    throw AnonymousClass001.A0U(e2);
                }
            }
        }
    }
}
