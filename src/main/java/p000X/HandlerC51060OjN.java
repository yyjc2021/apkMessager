package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.plugins.AutoplayIntentSignalMonitor;
import java.lang.ref.WeakReference;

/* renamed from: X.OjN */
/* loaded from: classes10.dex */
public final class HandlerC51060OjN extends Handler {
    public long A00;
    public boolean A01;
    public final C0Js A02;
    public final FbUserSession A03;
    public final AutoplayIntentSignalMonitor A04;
    public final C6G0 A05;
    public final WeakReference A06;
    public final boolean A07;
    public volatile Integer A08;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC51060OjN(Looper looper, FbUserSession fbUserSession, C0Js c0Js, C51056OjJ c51056OjJ, AutoplayIntentSignalMonitor autoplayIntentSignalMonitor, C6G0 c6g0, boolean z) {
        super(looper);
        AbstractC22360AkL.A1O(c6g0, c0Js);
        AbstractC22360AkL.A1P(autoplayIntentSignalMonitor, looper);
        this.A06 = AbstractC93734aB.A1C(c51056OjJ);
        this.A05 = c6g0;
        this.A02 = c0Js;
        this.A08 = C0RG.A0C;
        this.A07 = z;
        this.A04 = autoplayIntentSignalMonitor;
        this.A03 = fbUserSession;
    }

    public static final void A00(HandlerC51060OjN handlerC51060OjN) {
        Integer num = handlerC51060OjN.A08;
        Integer num2 = C0RG.A0C;
        if (num == num2) {
            C18960nH.A0F("PlaybackControllerImpl", "PlayedForNSeconds status shouldn't be unknown when attempting to send event");
            return;
        }
        Integer num3 = handlerC51060OjN.A08;
        Integer num4 = C0RG.A01;
        if (num3 != num4) {
            C51056OjJ c51056OjJ = (C51056OjJ) handlerC51060OjN.A06.get();
            if (c51056OjJ == null) {
                C18960nH.A0F("PlaybackControllerImpl", "Trying to send event for a PBC that's been destroyed/GC'ed");
                handlerC51060OjN.A08 = num2;
                return;
            }
            long jNow = handlerC51060OjN.A02.now();
            long jAhp = c51056OjJ.Ahp();
            int iAva = c51056OjJ.A09.Ava();
            if (handlerC51060OjN.A07 && jNow - handlerC51060OjN.A00 < 2500) {
                if (handlerC51060OjN.A01 || jAhp - iAva <= 6000) {
                    return;
                }
                handlerC51060OjN.A01 = true;
                C6G0 c6g0 = handlerC51060OjN.A05;
                String str = c51056OjJ.A0K;
                c6g0.A00.DBJ("playback", "Played event for 3 seconds fired before 3 physical seconds have passed", HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                C6G0.A01(c6g0, "playback", "Played event for 3 seconds fired before 3 physical seconds have passed", str);
                return;
            }
            C02M.A05("PlaybackControllerImpl.playForThreeSeconds", 437052231);
            if (jAhp - iAva > 3000) {
                try {
                    VideoPlayerParams videoPlayerParamsAi8 = c51056OjJ.A09.Ai8();
                    C115545c3 c115545c3 = c51056OjJ.A0A;
                    FbUserSession fbUserSession = handlerC51060OjN.A03;
                    C77173i9 c77173i9 = videoPlayerParamsAi8 != null ? videoPlayerParamsAi8.A0d : null;
                    C6I3 c6i3B6N = c51056OjJ.B6N();
                    InterfaceC56173RxD interfaceC56173RxD = c51056OjJ.A09;
                    C188798v6 c188798v6B05 = interfaceC56173RxD.B05();
                    String str2 = c188798v6B05 != null ? c188798v6B05.A08 : null;
                    int i = (int) jAhp;
                    String str3 = c51056OjJ.A0K;
                    PlayerOrigin playerOriginB6J = c51056OjJ.B6J();
                    EnumC105054wK enumC105054wK = c51056OjJ.A08;
                    c115545c3.A0i(fbUserSession, c6i3B6N, playerOriginB6J, videoPlayerParamsAi8, c77173i9, str2, str3, enumC105054wK != null ? enumC105054wK.value : null, interfaceC56173RxD.AZF(), i, iAva);
                    EnumC105054wK enumC105054wK2 = EnumC105054wK.A05;
                    C6IC c6ic = c51056OjJ.A0H;
                    if (c6ic != null) {
                        c6ic.A0A(new C133606Pl());
                    }
                    handlerC51060OjN.A08 = num4;
                } catch (Throwable th) {
                    C02M.A00(2094840415);
                    throw th;
                }
            }
            C02M.A00(9556629);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C24750yX.A0G(message, 0);
        if (message.what == 2) {
            A00(this);
            if (this.A08 == C0RG.A00) {
                AbstractC50865Og0.A1L(this);
            }
        }
    }
}
