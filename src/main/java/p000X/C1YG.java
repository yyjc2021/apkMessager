package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1YG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YG {
    public final C1YH A00;

    public C1YG(C1YH c1yh) {
        this.A00 = c1yh;
    }

    public static C1YG A00(Context context, FbUserSession fbUserSession) {
        return new C1YG((C1YH) C1Y5.A00("com_facebook_presence_plugins_interfaces_perflogging_PresencePerfLoggingInterfaceSpec", "All", new Object[]{context, fbUserSession}));
    }

    public void A01() {
        C1YI c1yi = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markCreateRSDGWObjectEnd");
        try {
            if (C1YI.A00(c1yi)) {
                try {
                    C18N.A1G(c1ye, "markCreateRSDGWObjectEnd", atomicIntegerA15);
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "create_rs_dgw_object_end", "create_rs_dgw_object_end");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A02() {
        C1YI c1yi = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markCreateRSDGWObjectStart");
        try {
            if (C1YI.A00(c1yi)) {
                try {
                    C18N.A1G(c1ye, "markCreateRSDGWObjectStart", atomicIntegerA15);
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "create_rs_dgw_object_start", "create_rs_dgw_object_start");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A03() {
        C1YI c1yi = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markCreateRSMQTTObjectEnd");
        try {
            if (C1YI.A00(c1yi)) {
                try {
                    C18N.A1G(c1ye, "markCreateRSMQTTObjectEnd", atomicIntegerA15);
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "create_rs_mqtt_object_end", "create_rs_mqtt_object_end");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A04() {
        C1YI c1yi = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markCreateRSMQTTObjectStart");
        try {
            if (C1YI.A00(c1yi)) {
                try {
                    C18N.A1G(c1ye, "markCreateRSMQTTObjectStart", atomicIntegerA15);
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "create_rs_mqtt_object_start", "create_rs_mqtt_object_start");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }

    public void A05() {
        C1YI c1yi = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1yi.A02;
        c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markRSTransportInitEnd");
        try {
            if (C1YI.A00(c1yi)) {
                try {
                    C18N.A1G(c1ye, "markRSTransportInitEnd", atomicIntegerA15);
                    try {
                        C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                        synchronized (c31941XhA03) {
                            C31941Xh.A01(c31941XhA03, "rs_transport_init_end", "rs_transport_init_end");
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
