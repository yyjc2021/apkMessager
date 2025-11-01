package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import org.webrtc.legacy.videoengine.VideoCaptureDeviceInfoAndroid;

/* renamed from: X.8CC */
/* loaded from: classes5.dex */
public final class C8CC {
    public C174858Ef A00;
    public boolean A01;
    public boolean A02;
    public final FbUserSession A03;
    public final C8CB A04;
    public final Context A05;

    public C8CC(Context context, FbUserSession fbUserSession, C8CB c8cb) {
        C24750yX.A0G(context, 2);
        this.A03 = fbUserSession;
        this.A05 = context;
        this.A04 = c8cb;
    }

    @NeverInline
    public final void A00() {
        if (this.A00 != null || this.A02) {
            return;
        }
        C4C8 c4c8 = (C4C8) AbstractC272018e.A05(16425);
        final Handler handler = (Handler) AbstractC272018e.A05(16396);
        c4c8.Chn(new Runnable() { // from class: X.8CR
            public static final String __redex_internal_original_name = "RtcCameraState$initCameraIds$1";

            @Override // java.lang.Runnable
            public final void run() {
                VideoCaptureDeviceInfoAndroid.initDevice();
                int i = VideoCaptureDeviceInfoAndroid.mFrontCameraId;
                int i2 = VideoCaptureDeviceInfoAndroid.mBackCameraId;
                if (i < 0) {
                    i = i2;
                }
                if (i2 < 0) {
                    i2 = i;
                }
                final C174858Ef c174858Ef = new C174858Ef(i, i2);
                Handler handler2 = handler;
                final C8CC c8cc = this;
                handler2.post(new Runnable() { // from class: X.8Eg
                    public static final String __redex_internal_original_name = "RtcCameraState$initCameraIds$1$1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C8CC c8cc2 = c8cc;
                        c8cc2.A02 = false;
                        c8cc2.A00 = c174858Ef;
                        C4GG it = ((C40591pv) ((C273418w) c8cc2.A04.A00.A0Y).A00.get()).A00().iterator();
                        C24750yX.A0C(it);
                        while (it.hasNext()) {
                            Object next = it.next();
                            C24750yX.A0C(next);
                            ((C4I1) next).A01();
                        }
                    }
                });
            }
        });
        this.A02 = true;
    }

    public final boolean A01() {
        C174858Ef c174858Ef;
        int i;
        int i2;
        A00();
        return ((C40531pn) ((C49W) AbstractC29061Hl.A06(this.A03, 65713))).A0W && (c174858Ef = this.A00) != null && (i = c174858Ef.A01) >= 0 && (i2 = c174858Ef.A00) >= 0 && i != i2;
    }
}
