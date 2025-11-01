package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.audio.event.RequestPreviewRecording;
import com.facebook.xapp.messaging.composer.audio.event.RequestStartRecording;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.userflow.event.ComposeMessageUserFlowEvent;
import com.google.common.collect.RegularImmutableMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6vd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC148206vd {
    public static final long A00;
    public static final InterfaceC90164Io A01 = C1CO.A08();
    public static final C139046fF A04 = (C139046fF) C272118f.A01(66259);
    public static final String A03 = AbstractC147366u7.A00(C0RG.A0C);
    public static final C137926d9 A02 = new C137926d9(false);

    static {
        A00 = ((int) ((MobileConfigUnsafeContext) r2).AxI(36594530112244006L)) * 1000;
    }

    public static final void A00(FbUserSession fbUserSession, ActivateAudio activateAudio, C137926d9 c137926d9, C70K c70k, C77v c77v, InterfaceC164877mu interfaceC164877mu, C139016fC c139016fC, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs) {
        ComposerEvent composerEventA00;
        C24750yX.A0G(c137236bs, 0);
        AbstractC93764aE.A0k(2, c139016fC, interfaceC164877mu, fbUserSession);
        AbstractC93764aE.A14(c137926d9, activateAudio, c70k);
        C24750yX.A0G(c77v, 8);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66124);
        boolean z = interfaceC164877mu instanceof C146406sW;
        if (!z || c70k.A01.isEmpty()) {
            C273418w c273418wA00 = C27791Ba.A00(c137236bs.A00, 49494);
            if (c70k.A05) {
                if (z) {
                    return;
                }
                A01(fbUserSession, c70k, interfaceC164877mu, c139016fC, interfaceC1518978u);
                c139016fC.A00 = null;
                return;
            }
            AnonymousClass463 anonymousClass463 = (AnonymousClass463) C273418w.A0D(c273418wA02);
            C133746Pz c133746Pz = (C133746Pz) C273418w.A0D(c273418wA00);
            if (anonymousClass463.A0M(fbUserSession)) {
                c133746Pz.A02(new C152387Av(2132035675));
                return;
            }
            C80L c80l = C80L.A03;
            Integer num = C0RG.A00;
            AbstractC167517se.A02(c137236bs, new ComposeMessageUserFlowEvent(c80l, num, num));
            c139016fC.A00 = c77v;
            if (c137926d9.A09) {
                num = C0RG.A01;
            }
            C24750yX.A0G(num, 0);
            c139016fC.A01 = num;
            AbstractC167517se.A02(c137236bs, AbstractC26589CgE.A00(COJ.A02, InterfaceC165087nJ.A00, RegularImmutableMap.A03));
            C157867al c157867al = new C157867al(c70k);
            c157867al.A05 = true;
            c157867al.A06 = activateAudio.A01;
            interfaceC1518978u.Cvj(new C70K(c157867al));
            EnumC139026fD enumC139026fD = activateAudio.A00;
            EnumC139026fD enumC139026fD2 = EnumC139026fD.A05;
            if (enumC139026fD == enumC139026fD2) {
                RequestPreviewRecording requestPreviewRecording = new RequestPreviewRecording();
                requestPreviewRecording.A00 = enumC139026fD2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, requestPreviewRecording);
            }
            if (!z) {
                return;
            } else {
                composerEventA00 = RequestStartRecording.A03;
            }
        } else {
            composerEventA00 = C7VO.A00(C70K.class);
        }
        AbstractC167517se.A02(c137236bs, composerEventA00);
    }

    public static final void A01(FbUserSession fbUserSession, C70K c70k, InterfaceC164877mu interfaceC164877mu, C139016fC c139016fC, InterfaceC1518978u interfaceC1518978u) {
        c139016fC.A07(fbUserSession);
        interfaceC164877mu.AAb(C0RG.A0N);
        C157867al c157867al = new C157867al(c70k);
        c157867al.A05 = false;
        c157867al.A06 = false;
        interfaceC1518978u.Cvj(new C70K(c157867al));
        C139046fF c139046fF = A04;
        if (c139046fF != null) {
            ((C209609xw) C273418w.A0D(c139046fF.A0B)).A02(false);
        }
    }
}
