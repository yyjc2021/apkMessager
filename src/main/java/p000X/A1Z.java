package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.audio.voicetranscription.event.OnRequestVoiceTranscriptionText;
import com.facebook.xapp.messaging.audio.voicetranscription.event.VoiceTranscriptionMessageActionLoggingEvent;
import com.facebook.xapp.messaging.audio.voicetranscription.nux.VoiceTranscriptionNuxFragment;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1Z {
    public static final A1Z A00 = new A1Z();

    public final void A00(FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5, InterfaceC875945w interfaceC875945w, InterfaceC21908AcS interfaceC21908AcS, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC90084Ig, 0);
        C18Q.A0W(fbUserSession, threadKey, interfaceC875945w);
        InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 5);
        C24750yX.A0K(interfaceC164647mXA0f, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.audio.AudioMessage");
        C6BT c6bt = (C6BT) interfaceC164647mXA0f;
        C139236fY c139236fY = (C139236fY) AbstractC272018e.A05(69095);
        C273418w c273418wA00 = C273518x.A00(67598);
        if (C18N.A1X(C1CO.A03(), 72341122009143839L)) {
            C0M4 c0m4 = c273418wA00.A00;
            C21074A1k c21074A1k = (C21074A1k) c0m4.get();
            String str = c6bt.A08;
            if (str != null) {
                Map map = c21074A1k.A01;
                Object objValueOf = map.get(str);
                if (objValueOf == null) {
                    objValueOf = Integer.valueOf(AbstractC17160jp.A00());
                    map.put(str, objValueOf);
                }
                Number number = (Number) objValueOf;
                if (number != null) {
                    C273418w.A0C(c21074A1k.A00).markerStart(689574854, number.intValue());
                }
            }
            C21074A1k c21074A1k2 = (C21074A1k) c0m4.get();
            Integer numA00 = C21074A1k.A00(c21074A1k2, str);
            if (numA00 != null) {
                C273418w.A0C(c21074A1k2.A00).markerPoint(689574854, numA00.intValue(), "transcribe_tap");
            }
            ((C21074A1k) c0m4.get()).A01(str, "thread_type", threadKey.A12() ? "armadillo_one_to_one" : threadKey.A11() ? "armadillo_group" : ThreadKey.A0q(threadKey) ? "1v1" : threadKey.A1L() ? "group" : "");
        }
        if (C18N.A1X(C1CO.A03(), 72341122009143839L) && c4h5 != null) {
            AbstractC165607oQ.A1U(C9ZB.A0u, c4h5, interfaceC164647mXA0f);
        }
        C207239sW c207239sW = (C207239sW) C1C7.A02(null, fbUserSession, 69255);
        if (C273418w.A0B(c207239sW.A01).Ac7(C207239sW.A02, false)) {
            C24750yX.A0G(c6bt, 1);
            OnRequestVoiceTranscriptionText onRequestVoiceTranscriptionText = new OnRequestVoiceTranscriptionText();
            onRequestVoiceTranscriptionText.A00 = c6bt;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC875945w.Cjl(onRequestVoiceTranscriptionText);
            return;
        }
        C0X0 c0x0BjJ = interfaceC90084Ig.BjJ();
        if (c0x0BjJ != null) {
            C209169wv c209169wv = new C209169wv(fbUserSession, c273418wA00, c207239sW, c139236fY, c4h5, interfaceC875945w, c6bt);
            C21074A1k c21074A1k3 = (C21074A1k) C273418w.A0D(c273418wA00);
            Integer numA002 = C21074A1k.A00(c21074A1k3, c6bt.A08);
            if (numA002 != null) {
                C273418w.A0C(c21074A1k3.A00).markerPoint(689574854, numA002.intValue(), AbstractC22351AkC.A00(666));
            }
            CHG chg = MigBottomSheetDialogFragment.A00;
            boolean zA1X = C18N.A1X(C1CO.A03(), 72341122009209376L);
            VoiceTranscriptionNuxFragment voiceTranscriptionNuxFragment = new VoiceTranscriptionNuxFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putBoolean("is_learn_more_enabled", zA1X);
            voiceTranscriptionNuxFragment.setArguments(bundleA0G);
            voiceTranscriptionNuxFragment.A00 = c209169wv;
            voiceTranscriptionNuxFragment.A0x(c0x0BjJ, "VoiceTranscriptionNuxFragment");
            if (!C18N.A1X(C1CO.A03(), 72341122009143839L) || c4h5 == null) {
                return;
            }
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            VoiceTranscriptionMessageActionLoggingEvent voiceTranscriptionMessageActionLoggingEvent = new VoiceTranscriptionMessageActionLoggingEvent();
            voiceTranscriptionMessageActionLoggingEvent.A00 = num;
            voiceTranscriptionMessageActionLoggingEvent.A01 = null;
            voiceTranscriptionMessageActionLoggingEvent.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4h5.ARf(voiceTranscriptionMessageActionLoggingEvent);
        }
    }
}
