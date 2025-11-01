package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.webrtc.common.RtcUserCapabilitiesField;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.8Rk */
/* loaded from: classes5.dex */
public final class C177198Rk {
    public final C273418w A01 = C273518x.A00(131091);
    public final C273418w A00 = C273318u.A00(67101);

    public static final InterfaceC90164Io A00(C177198Rk c177198Rk) {
        return (InterfaceC90164Io) c177198Rk.A01.A00.get();
    }

    public static InterfaceC90164Io A01(C0M4 c0m4) {
        return A00((C177198Rk) c0m4.get());
    }

    public final boolean A02(FbUserSession fbUserSession, String str) {
        boolean z = false;
        if (!AbstractC165637oT.A1a(fbUserSession) || C18N.A1X((InterfaceC88924Cq) ((C205379ol) C273418w.A0D(this.A00)).A00.get(), 36316577007807717L)) {
            z = true;
            if (str == null || str.length() == 0) {
                if (C18N.A1V(C1DO.A0A, A00(this), 36315236977878607L)) {
                    ImmutableList immutableListB9T = ((C4FH) C1C7.A05(fbUserSession, 65714)).B9T();
                    if (!(immutableListB9T instanceof Collection) || !immutableListB9T.isEmpty()) {
                        Iterator<E> it = immutableListB9T.iterator();
                        while (it.hasNext()) {
                            RtcUserCapabilitiesField rtcUserCapabilitiesField = (RtcUserCapabilitiesField) ((C8MC) it.next()).A04.get(EnumC177128Rd.MULTIPEER_EFFECT);
                            if (rtcUserCapabilitiesField != null && C18O.A1Y(rtcUserCapabilitiesField.A00, true)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            }
        }
        return z;
    }
}
