package p000X;

import android.graphics.RectF;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.audio.waveforms.VoiceVisualizer;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8tL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tL {
    public static final int[] A05 = new int[2];
    public boolean A00;
    public int A01;
    public final VoiceVisualizer A02;
    public final FbUserSession A03;
    public final C8tM A04;

    public C8tL(FbUserSession fbUserSession, InterfaceC22258Aie interfaceC22258Aie, VoiceVisualizer voiceVisualizer) {
        C8tM c8tM;
        C18P.A1I(fbUserSession, voiceVisualizer);
        this.A03 = fbUserSession;
        this.A02 = voiceVisualizer;
        if (interfaceC22258Aie != null) {
            Looper mainLooper = Looper.getMainLooper();
            C24750yX.A0C(mainLooper);
            c8tM = new C8tM(mainLooper, interfaceC22258Aie);
        } else {
            c8tM = null;
        }
        this.A04 = c8tM;
    }

    public static final void A00(C54003QlR c54003QlR, ThreadKey threadKey, C8tL c8tL, float f, boolean z) {
        C8tM c8tM = c8tL.A04;
        if (c8tM != null) {
            c8tM.removeMessages(1);
        }
        int iA03 = (int) (c54003QlR.A03() * AbstractC18590mV.A00(f, 0.0f, 1.0f));
        if (c54003QlR.A0D()) {
            InterfaceC56007RuB interfaceC56007RuB = c54003QlR.A02;
            C24750yX.A0F(interfaceC56007RuB);
            interfaceC56007RuB.seekTo(iA03);
        }
        C54003QlR.A02(c54003QlR, C0RG.A0Y);
        C54003QlR.A02(c54003QlR, C0RG.A03);
        if (c8tM != null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c8tM.A01 = timeUnit.toSeconds((long) (c54003QlR.A03() * f));
            c8tM.A00 = timeUnit.toSeconds(c54003QlR.A03());
            c8tM.A03 = AbstractC77253iK.A00(threadKey);
        }
        if (z) {
            if (c8tM != null) {
                c8tM.sendEmptyMessageDelayed(1, 1000L);
            }
        } else if (c8tM != null) {
            c8tM.sendEmptyMessage(1);
        }
    }

    public final boolean A01(MotionEvent motionEvent) {
        RectF rectFA00 = AbstractC204269ml.A00(this.A02);
        return rectFA00.left < motionEvent.getRawX() && motionEvent.getRawX() < rectFA00.right;
    }

    public final boolean A02(MotionEvent motionEvent, ViewParent viewParent, C54003QlR c54003QlR, ThreadKey threadKey) {
        if (c54003QlR != null) {
            int i = this.A01;
            if (i <= 10 || viewParent == null) {
                this.A01 = i + 1;
            } else {
                viewParent.requestDisallowInterceptTouchEvent(true);
            }
            RectF rectFA00 = AbstractC204269ml.A00(this.A02);
            float rawX = (motionEvent.getRawX() - rectFA00.left) / rectFA00.width();
            if (c54003QlR.A0D()) {
                this.A00 = true;
                A00(c54003QlR, threadKey, this, rawX, true);
            }
        }
        return false;
    }

    public final boolean A03(C54003QlR c54003QlR) {
        C8tM c8tM = this.A04;
        if (c8tM != null) {
            c8tM.A02 = -1L;
            c8tM.A01 = -1L;
            c8tM.A00 = -1L;
        }
        if (c54003QlR != null && c54003QlR.A0D() && !c54003QlR.A0E() && c8tM != null) {
            long seconds = TimeUnit.MILLISECONDS.toSeconds(c54003QlR.A04());
            if (c8tM.A02 == -1) {
                c8tM.A02 = seconds;
            }
        }
        this.A01 = 0;
        this.A00 = false;
        return false;
    }
}
