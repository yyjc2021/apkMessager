package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotPauseProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotResumeProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotStartProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.event.AiBotStopProactiveNudgingEvent;
import com.facebook.messaging.aibot.proactivenudging.repository.AiBotProactiveNudgingRepository;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.text.event.TextChangedEventInternal;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.DYr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28380DYr implements InterfaceC164527mK {
    public FbUserSession A00;
    public C146906tL A01;
    public HashSet A02;
    public boolean A03;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A02;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{SendMessageEvent.class, TextChangedEventInternal.class, AiBotStartProactiveNudgingEvent.class, AiBotStopProactiveNudgingEvent.class, AiBotPauseProactiveNudgingEvent.class, UpdateSoftInput.class, AiBotResumeProactiveNudgingEvent.class});
        this.A02 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotProactiveNudgingPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C27370Ctc c27370Ctc;
        boolean z;
        Object obj;
        C27370Ctc c27370Ctc2;
        Object obj2;
        if (composerEvent instanceof AiBotStartProactiveNudgingEvent) {
            c27370Ctc2 = (C27370Ctc) this.A01.A00;
            C24750yX.A0G(c27370Ctc2, 0);
            obj2 = c27370Ctc2.A08;
            synchronized (obj2) {
                if (c27370Ctc2.A07 == null) {
                    c27370Ctc2.A07 = AnonymousClass001.A0K();
                }
            }
        }
        if (!(composerEvent instanceof AiBotStopProactiveNudgingEvent)) {
            if (!(composerEvent instanceof AiBotPauseProactiveNudgingEvent)) {
                if (composerEvent instanceof AiBotResumeProactiveNudgingEvent) {
                    c27370Ctc2 = (C27370Ctc) this.A01.A00;
                    C24750yX.A0G(c27370Ctc2, 0);
                    obj2 = c27370Ctc2.A08;
                    synchronized (obj2) {
                        c27370Ctc2.A0B = false;
                    }
                } else {
                    if (composerEvent instanceof UpdateSoftInput) {
                        UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
                        C27370Ctc c27370Ctc3 = (C27370Ctc) this.A01.A00;
                        C24750yX.A0I(updateSoftInput, c27370Ctc3);
                        if (updateSoftInput.A01) {
                            return;
                        }
                        obj = c27370Ctc3.A08;
                        synchronized (obj) {
                            c27370Ctc3.A0B = false;
                            C27370Ctc.A00(c27370Ctc3);
                            return;
                        }
                    }
                    if (!(composerEvent instanceof TextChangedEventInternal)) {
                        if (!(composerEvent instanceof SendMessageEvent)) {
                            return;
                        }
                        c27370Ctc = (C27370Ctc) this.A01.A00;
                        z = false;
                        C24750yX.A0G(c27370Ctc, 0);
                    }
                }
            }
            C27370Ctc c27370Ctc4 = (C27370Ctc) this.A01.A00;
            C24750yX.A0G(c27370Ctc4, 0);
            synchronized (c27370Ctc4.A08) {
                c27370Ctc4.A0B = true;
                InterfaceC880948m interfaceC880948m = c27370Ctc4.A0A;
                if (interfaceC880948m != null) {
                    interfaceC880948m.ADv(null);
                }
                c27370Ctc4.A0A = null;
            }
            return;
        }
        c27370Ctc = (C27370Ctc) this.A01.A00;
        AiBotStopProactiveNudgingEvent aiBotStopProactiveNudgingEvent = (AiBotStopProactiveNudgingEvent) composerEvent;
        C24750yX.A0I(c27370Ctc, aiBotStopProactiveNudgingEvent);
        z = aiBotStopProactiveNudgingEvent.A00;
        obj = c27370Ctc.A08;
        synchronized (obj) {
            c27370Ctc.A07 = z ? null : false;
            InterfaceC880948m interfaceC880948m2 = c27370Ctc.A0A;
            if (interfaceC880948m2 != null) {
                interfaceC880948m2.ADv(null);
            }
            c27370Ctc.A0A = null;
            return;
        }
        C27370Ctc.A00(c27370Ctc2);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A03) {
            return;
        }
        FbUserSession fbUserSession = this.A00;
        C146906tL c146906tL = this.A01;
        AbstractC93764aE.A13(c137236bs, fbUserSession, c146906tL);
        C43081up c43081upA10 = AbstractC93754aD.A10();
        Context context = c137236bs.A00;
        C27370Ctc c27370Ctc = new C27370Ctc();
        c27370Ctc.A09 = c43081upA10;
        c27370Ctc.A02 = fbUserSession;
        c27370Ctc.A01 = context;
        C273418w c273418wA0G = AbstractC22354AkF.A0G();
        c27370Ctc.A03 = c273418wA0G;
        c27370Ctc.A04 = AbstractC22354AkF.A0H();
        c27370Ctc.A05 = AbstractC93734aB.A0d();
        AiBotProactiveNudgingRepository aiBotProactiveNudgingRepository = new AiBotProactiveNudgingRepository();
        aiBotProactiveNudgingRepository.A00 = context;
        aiBotProactiveNudgingRepository.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c27370Ctc.A06 = aiBotProactiveNudgingRepository;
        c27370Ctc.A08 = new Object();
        c27370Ctc.A00 = AbstractC22355AkG.A04(C18N.A08(C273418w.A09(c273418wA0G), 36606324091461547L));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146906tL.A00 = c27370Ctc;
        this.A03 = true;
    }
}
