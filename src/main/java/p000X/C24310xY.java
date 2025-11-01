package p000X;

import android.app.Application;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import java.lang.Thread;
import java.util.HashMap;

/* renamed from: X.0xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24310xY {
    public static C24310xY A03;
    public static final C24260xT A04 = new C24260xT();
    public C21070r1 A00;
    public C24320xZ A01;
    public final Application A02;

    public static final void A00(C24310xY c24310xY, Throwable th) {
        C21070r1 c21070r1 = c24310xY.A00;
        final InterfaceC12750aj interfaceC12750aj = c21070r1 != null ? c21070r1.A0g : null;
        final InterfaceC12750aj interfaceC12750aj2 = c21070r1 != null ? c21070r1.A0J : null;
        final InterfaceC12750aj interfaceC12750aj3 = c21070r1 != null ? c21070r1.A0I : null;
        final String strA04 = C17890lF.A00().A04();
        final HashMap mapA0w = AnonymousClass001.A0w();
        if (C17000jT.A01() != null) {
            final InterfaceC12750aj interfaceC12750aj4 = interfaceC12750aj;
            final InterfaceC12750aj interfaceC12750aj5 = interfaceC12750aj2;
            final InterfaceC12750aj interfaceC12750aj6 = interfaceC12750aj3;
            C17000jT.A03(new InterfaceC17040jX() { // from class: X.0py
                @Override // p000X.InterfaceC17040jX
                public void BR5(Thread thread, Throwable th2) {
                    InterfaceC12750aj interfaceC12750aj7 = interfaceC12750aj4;
                    String strA00 = interfaceC12750aj7 == null ? null : InterfaceC12750aj.A00(interfaceC12750aj7);
                    InterfaceC12750aj interfaceC12750aj8 = interfaceC12750aj5;
                    String strA002 = interfaceC12750aj8 == null ? null : InterfaceC12750aj.A00(interfaceC12750aj8);
                    InterfaceC12750aj interfaceC12750aj9 = interfaceC12750aj6;
                    DirectReports.A04(strA00, strA002, interfaceC12750aj9 != null ? InterfaceC12750aj.A01(interfaceC12750aj9) : null, strA04, th2, mapA0w);
                }
            }, 100);
        } else {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: X.0pz
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public void uncaughtException(Thread thread, Throwable th2) {
                    InterfaceC12750aj interfaceC12750aj7 = interfaceC12750aj;
                    String strA00 = interfaceC12750aj7 == null ? null : InterfaceC12750aj.A00(interfaceC12750aj7);
                    InterfaceC12750aj interfaceC12750aj8 = interfaceC12750aj2;
                    String strA002 = interfaceC12750aj8 == null ? null : InterfaceC12750aj.A00(interfaceC12750aj8);
                    InterfaceC12750aj interfaceC12750aj9 = interfaceC12750aj3;
                    DirectReports.A04(strA00, strA002, interfaceC12750aj9 != null ? InterfaceC12750aj.A01(interfaceC12750aj9) : null, strA04, th2, mapA0w);
                    defaultUncaughtExceptionHandler.uncaughtException(thread, th2);
                }
            });
        }
        C18960nH.A0I("MessengerLacrimaConfig", "Fallback error reporting", th);
        c24310xY.A00 = null;
        DirectReports.A02(interfaceC12750aj != null ? InterfaceC12750aj.A00(interfaceC12750aj) : null, interfaceC12750aj2 != null ? InterfaceC12750aj.A00(interfaceC12750aj2) : null, interfaceC12750aj3 != null ? InterfaceC12750aj.A01(interfaceC12750aj3) : null, C17890lF.A00().A04(), "Lacrima", "Use fallback error handler", th);
    }

    public C24310xY(Application application) {
        this.A02 = application;
    }
}
