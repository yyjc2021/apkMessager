package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TFL {
    public int A00;
    public Handler A01;
    public HandlerThread A02;
    public FbUserSession A03;
    public C1BC A04;
    public C115545c3 A05;
    public SeY A06;
    public U8P A07;
    public U8Q A08;
    public C40798JSx A09;
    public C59245Tko A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static final void A00(TFL tfl) {
        if (tfl.A0E) {
            tfl.A01();
        }
        if (tfl.A09 != null) {
            if (!tfl.A0C && tfl.A07 != null) {
                tfl.A00 = 0;
            }
            tfl.A0C = false;
            if (!tfl.A0E) {
                HandlerThread handlerThreadA02 = tfl.A04.A02("background_video_subtitle_thread", EnumC275419y.A02.androidThreadPriority);
                tfl.A02 = handlerThreadA02;
                if (handlerThreadA02 != null) {
                    handlerThreadA02.start();
                    Looper looper = handlerThreadA02.getLooper();
                    C24750yX.A0C(looper);
                    S2v s2v = new S2v(looper);
                    s2v.A00 = AbstractC93734aB.A1C(tfl);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tfl.A01 = s2v;
                    tfl.A0E = true;
                }
            }
            Handler handler = tfl.A01;
            C24750yX.A0F(handler);
            Message messageObtainMessage = handler.obtainMessage(322420958);
            C24750yX.A0C(messageObtainMessage);
            Handler handler2 = tfl.A01;
            C24750yX.A0F(handler2);
            handler2.sendMessageDelayed(messageObtainMessage, 0L);
        }
    }

    public void A01() {
        if (this.A0E) {
            HandlerThread handlerThread = this.A02;
            C24750yX.A0F(handlerThread);
            handlerThread.quit();
            this.A0E = false;
        }
        this.A00 = 0;
        this.A0D = false;
    }
}
