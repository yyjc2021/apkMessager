package com.facebook.xapp.messaging.audio.voicetranscription.nux;

import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.audio.voicetranscription.event.OnRequestVoiceTranscriptionText;
import com.facebook.xapp.messaging.audio.voicetranscription.event.VoiceTranscriptionMessageActionLoggingEvent;
import p000X.A87;
import p000X.A8B;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC272018e;
import p000X.AbstractC474926y;
import p000X.AbstractC88894Cm;
import p000X.AnonymousClass273;
import p000X.AnonymousClass277;
import p000X.BT7;
import p000X.BW5;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C139236fY;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C207239sW;
import p000X.C209169wv;
import p000X.C21074A1k;
import p000X.C22611AoV;
import p000X.C24750yX;
import p000X.C25014Bp5;
import p000X.C26D;
import p000X.C26u;
import p000X.C273418w;
import p000X.C28u;
import p000X.C29X;
import p000X.C29Y;
import p000X.C41681s6;
import p000X.C45441zC;
import p000X.C49332Fj;
import p000X.C4H5;
import p000X.C61692qy;
import p000X.C6BT;
import p000X.C9NO;
import p000X.C9YR;
import p000X.CAX;
import p000X.CJ9;
import p000X.CO9;
import p000X.EnumC45451zD;
import p000X.EnumC49622Gn;
import p000X.InterfaceC875945w;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class VoiceTranscriptionNuxFragment extends MigBottomSheetDialogFragment {
    public C209169wv A00;
    public boolean A01;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        C4H5 c4h5;
        super.A0z();
        boolean z = this.A01;
        C209169wv c209169wv = this.A00;
        if (z) {
            if (c209169wv != null) {
                if (C18N.A1X(C1CO.A03(), 72341122009143839L) && (c4h5 = c209169wv.A04) != null) {
                    Integer num = C0RG.A01;
                    C24750yX.A0G(num, 0);
                    VoiceTranscriptionMessageActionLoggingEvent voiceTranscriptionMessageActionLoggingEvent = new VoiceTranscriptionMessageActionLoggingEvent();
                    voiceTranscriptionMessageActionLoggingEvent.A00 = num;
                    voiceTranscriptionMessageActionLoggingEvent.A01 = null;
                    voiceTranscriptionMessageActionLoggingEvent.A02 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h5.ARf(voiceTranscriptionMessageActionLoggingEvent);
                }
                C21074A1k c21074A1k = (C21074A1k) C273418w.A0D(c209169wv.A01);
                C6BT c6bt = c209169wv.A06;
                Integer numA00 = C21074A1k.A00(c21074A1k, c6bt.A08);
                if (numA00 != null) {
                    C273418w.A0C(c21074A1k.A00).markerPoint(689574854, numA00.intValue(), "nux_continue");
                }
                C18N.A1I(C273418w.A0A(c209169wv.A02.A01), C207239sW.A02, true);
                InterfaceC875945w interfaceC875945w = c209169wv.A05;
                OnRequestVoiceTranscriptionText onRequestVoiceTranscriptionText = new OnRequestVoiceTranscriptionText();
                onRequestVoiceTranscriptionText.A00 = c6bt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC875945w.Cjl(onRequestVoiceTranscriptionText);
                return;
            }
        } else if (c209169wv != null) {
            c209169wv.A00();
            return;
        }
        C24750yX.A0O("callback");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public void A1X() {
        C209169wv c209169wv = this.A00;
        if (c209169wv == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
        c209169wv.A00();
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        BT7 bt7;
        C24750yX.A0G(c41681s6, 0);
        boolean z = requireArguments().getBoolean("is_learn_more_enabled");
        A1Z(true);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
        anonymousClass273A01.A0a(44.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.END;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C18O.A13(anonymousClass273A01, enumC45451zD, anonymousClass277);
        AbstractC165617oR.A1D(anonymousClass273A01, enumC45451zD);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A0R();
        ((AbstractC88894Cm) anonymousClass273A01).A00.A0I().put(4, new C45441zC(Float.valueOf(2.0f)));
        MigColorScheme migColorSchemeA1U = A1U();
        C9YR c9yr = C9YR.A03;
        C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22611AoV(this, 22));
        C29Y c29y = C29X.A02;
        anonymousClass273A01.A2P(new C9NO(c49332FjA0b, C61692qy.A01(null, C0RG.A00, C28u.CENTER, 1), c9yr, migColorSchemeA1U, "", true));
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        MigColorScheme migColorSchemeA1U2 = A1U();
        if (z) {
            String string = getString(2132035357);
            C24750yX.A0C(string);
            bt7 = new BT7(A8B.A00(this, 72), A87.A00, string, getString(2132035358));
        } else {
            String string2 = getString(2132035357);
            C24750yX.A0C(string2);
            bt7 = new BT7(A8B.A00(this, 73), null, string2, null);
        }
        boolean zA00 = ((C139236fY) AbstractC272018e.A05(69095)).A00();
        return AbstractC165607oQ.A0X(c26uA01, new C25014Bp5(null, CJ9.A03, new BW5(bt7, new CAX(CO9.A0F, 1.6f, true), getString(zA00 ? 2132035365 : 2132035359), null, getString(zA00 ? 2132035366 : 2132035360), null, true, true), null, migColorSchemeA1U2, false));
    }
}
