package p000X;

import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.8BV */
/* loaded from: classes5.dex */
public final class C8BV {
    public static SparseArray A02;
    public static final C8BW A03 = new C8BW();
    public final C273418w A01 = C273318u.A00(131336);
    public final C273418w A00 = C273318u.A00(67836);

    public static final boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        VideoChatLink videoChatLink = ((C40611px) C1C7.A02(null, fbUserSession, 66479)).A01;
        return videoChatLink != null ? videoChatLink.A0W : ((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A0N;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(FbUserSession fbUserSession, Integer num) {
        Boolean bool;
        boolean z;
        long j;
        C24750yX.A0G(num, 0);
        C24750yX.A0G(fbUserSession, 1);
        C8BW c8bw = A03;
        synchronized (c8bw) {
            SparseArray sparseArray = A02;
            bool = sparseArray != null ? (Boolean) sparseArray.get(num.intValue()) : null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        if (A00(fbUserSession)) {
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            switch (num.intValue()) {
                case 0:
                    this.A01.A00.get();
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36314743057687313L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                        if (((C125315v5) this.A00.A00.get()).A01(fbUserSession, ((C40531pn) ((C49W) C1C7.A02(null, fbUserSession, 65713))).A05) && num.intValue() != 5) {
                            z = false;
                            break;
                        } else {
                            z = true;
                            break;
                        }
                    }
                    break;
                case 1:
                    j = 36313901246783411L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 2:
                    this.A01.A00.get();
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36314743058014995L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 3:
                    j = 36313544761875763L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 4:
                    j = 36313149624425276L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 6:
                    interfaceC90164IoA08 = C273418w.A09(this.A01);
                    j = 36314743057949458L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 11:
                    interfaceC90164IoA08 = C273418w.A09(this.A01);
                    j = 2342157752271053582L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
                case 12:
                    this.A01.A00.get();
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36314743057621776L;
                    if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(j)) {
                    }
                    break;
            }
        }
        synchronized (c8bw) {
            SparseArray sparseArray2 = A02;
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                A02 = sparseArray2;
            }
            sparseArray2.put(num.intValue(), Boolean.valueOf(z));
        }
        return z;
    }
}
