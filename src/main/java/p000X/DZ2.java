package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.OnSaveInstanceStateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEndCallClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryImpressionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerMicrophoneIconTappedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveEnableQuickRepliesEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadActiveTextModeEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadScrollStateChangedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveThreadViewAttachedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.UgcImmersiveUpdateBotDataEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyImpressionLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplySendEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTapLoggingEvent;
import com.facebook.xapp.messaging.composer.quickreply.event.QuickReplyTappedFromPreviewEvent;
import com.facebook.xapp.messaging.composer.softinput.event.UpdateSoftInput;
import com.facebook.xapp.messaging.composer.text.event.SendEmptyTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DZ2 implements InterfaceC164527mK {
    public long A00;
    public C2ON A01;
    public ThreadKey A02;
    public InterfaceC30163EAx A03;
    public InterfaceC144396ol A04;
    public InterfaceC30152EAm A05;
    public C146906tL A06;
    public C146906tL A07;
    public C146906tL A08;
    public EBO A09;
    public HashSet A0A;
    public boolean A0B;

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A0A;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{UgcImmersiveEnableQuickRepliesEvent.class, AiVoiceComposerEntryClickEvent.class, UgcImmersiveThreadScrollStateChangedEvent.class, UgcImmersiveThreadActiveTextModeEvent.class, AJX.class, AiVoiceComposerEndCallClickEvent.class, AiVoiceComposerMicrophoneIconTappedEvent.class, AiVoiceSessionStatusUpdateEvent.class, UgcImmersiveUpdateBotDataEvent.class, OnSaveInstanceStateEvent.class, UpdateSoftInput.class, UgcImmersiveThreadViewAttachedEvent.class, AiVoiceUpdateMicIconEvent.class, TextInputTouchedEvent.class, C74n.class, QuickReplyTappedFromPreviewEvent.class, QuickReplyImpressionLoggingEvent.class, AiVoiceComposerEntryImpressionEvent.class, QuickReplyTapLoggingEvent.class});
        this.A0A = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "UgcAiBotVoiceModePlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01af  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C146906tL c146906tL;
        Boolean bool;
        InterfaceC144396ol interfaceC144396ol;
        C72C c72c;
        boolean z;
        boolean z2;
        boolean z3;
        boolean zA0V;
        boolean z4;
        String str;
        boolean z5;
        AnonymousClass722 anonymousClass722;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean zA1a;
        String str2;
        Integer num;
        Integer num2;
        C74E c74e;
        int i;
        C74E c74eBJJ;
        InterfaceC21900AcK c72c2;
        if (!(composerEvent instanceof AiVoiceComposerEntryClickEvent)) {
            if (composerEvent instanceof AiVoiceSessionStatusUpdateEvent) {
                AiVoiceSessionStatusUpdateEvent aiVoiceSessionStatusUpdateEvent = (AiVoiceSessionStatusUpdateEvent) composerEvent;
                c72c = (C72C) InterfaceC1518978u.A00(interfaceC1518978u, C72C.class);
                zA0V = C24750yX.A0V(aiVoiceSessionStatusUpdateEvent, c72c);
                z2 = aiVoiceSessionStatusUpdateEvent.A00;
                z5 = aiVoiceSessionStatusUpdateEvent.A01;
                z3 = c72c.A04;
                z4 = c72c.A07;
                z = c72c.A02;
                str = c72c.A00;
            } else {
                if (composerEvent instanceof AiVoiceComposerEntryImpressionEvent) {
                    ThreadKey threadKey = this.A02;
                    C2ON c2on = this.A01;
                    InterfaceC144396ol interfaceC144396ol2 = this.A04;
                    C24750yX.A0G(threadKey, 0);
                    if (interfaceC144396ol2 == null || (c74eBJJ = interfaceC144396ol2.BJJ()) == null) {
                        i = 24;
                    } else {
                        i = 56;
                        if (!c74eBJJ.A01()) {
                        }
                    }
                    AbstractC165627oS.A10().A0b(c2on, threadKey, null, null, 1, i, false);
                    return;
                }
                if (composerEvent instanceof OnSaveInstanceStateEvent) {
                    OnSaveInstanceStateEvent onSaveInstanceStateEvent = (OnSaveInstanceStateEvent) composerEvent;
                    InterfaceC144396ol interfaceC144396ol3 = this.A04;
                    C24750yX.A0G(onSaveInstanceStateEvent, 0);
                    onSaveInstanceStateEvent.A00.putSerializable("ai_bot_thread_view_state", interfaceC144396ol3 != null ? interfaceC144396ol3.BJJ() : null);
                    return;
                }
                if (!(composerEvent instanceof AiVoiceComposerEndCallClickEvent)) {
                    if (composerEvent instanceof QuickReplyTappedFromPreviewEvent) {
                        InterfaceC144396ol interfaceC144396ol4 = this.A04;
                        C146906tL c146906tL2 = this.A08;
                        QuickReplyTappedFromPreviewEvent quickReplyTappedFromPreviewEvent = (QuickReplyTappedFromPreviewEvent) composerEvent;
                        C18P.A1I(c146906tL2, quickReplyTappedFromPreviewEvent);
                        if (interfaceC144396ol4 != null) {
                            interfaceC144396ol4.DET(C74E.A02);
                        }
                        c146906tL2.A00 = quickReplyTappedFromPreviewEvent.A00;
                        return;
                    }
                    if (!(composerEvent instanceof UgcImmersiveThreadViewAttachedEvent)) {
                        if (composerEvent instanceof UgcImmersiveUpdateBotDataEvent) {
                            anonymousClass722 = (AnonymousClass722) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass722.class);
                            UgcImmersiveUpdateBotDataEvent ugcImmersiveUpdateBotDataEvent = (UgcImmersiveUpdateBotDataEvent) composerEvent;
                            C24750yX.A0I(anonymousClass722, ugcImmersiveUpdateBotDataEvent);
                            num = ugcImmersiveUpdateBotDataEvent.A00;
                            num2 = ugcImmersiveUpdateBotDataEvent.A01;
                            str2 = ugcImmersiveUpdateBotDataEvent.A02;
                            z7 = ugcImmersiveUpdateBotDataEvent.A03;
                            z8 = anonymousClass722.A04;
                            zA1a = anonymousClass722.A03;
                            z6 = anonymousClass722.A05;
                        } else {
                            if (composerEvent instanceof UgcImmersiveEnableQuickRepliesEvent) {
                                anonymousClass722 = (AnonymousClass722) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass722.class);
                                ThreadKey threadKey2 = this.A02;
                                UgcImmersiveEnableQuickRepliesEvent ugcImmersiveEnableQuickRepliesEvent = (UgcImmersiveEnableQuickRepliesEvent) composerEvent;
                                zA1a = AbstractC22361AkM.A1a(anonymousClass722, threadKey2, ugcImmersiveEnableQuickRepliesEvent);
                                if (!threadKey2.equals(ugcImmersiveEnableQuickRepliesEvent.A00)) {
                                    return;
                                }
                                z7 = anonymousClass722.A07;
                                z8 = anonymousClass722.A04;
                            } else {
                                if (composerEvent instanceof UgcImmersiveThreadActiveTextModeEvent) {
                                    UgcImmersiveThreadActiveTextModeEvent ugcImmersiveThreadActiveTextModeEvent = (UgcImmersiveThreadActiveTextModeEvent) composerEvent;
                                    anonymousClass722 = (AnonymousClass722) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass722.class);
                                    C24750yX.A0I(ugcImmersiveThreadActiveTextModeEvent, anonymousClass722);
                                    z7 = false;
                                    z8 = ugcImmersiveThreadActiveTextModeEvent.A00;
                                    if (!anonymousClass722.A03) {
                                        zA1a = false;
                                        if (z8) {
                                            zA1a = true;
                                        }
                                    }
                                    interfaceC1518978u.Cvj(c72c2);
                                    return;
                                }
                                if (composerEvent instanceof UgcImmersiveThreadScrollStateChangedEvent) {
                                    UgcImmersiveThreadScrollStateChangedEvent ugcImmersiveThreadScrollStateChangedEvent = (UgcImmersiveThreadScrollStateChangedEvent) composerEvent;
                                    anonymousClass722 = (AnonymousClass722) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass722.class);
                                    C24750yX.A0I(ugcImmersiveThreadScrollStateChangedEvent, anonymousClass722);
                                    z6 = ugcImmersiveThreadScrollStateChangedEvent.A00;
                                    z7 = anonymousClass722.A07;
                                    z8 = anonymousClass722.A04;
                                    zA1a = anonymousClass722.A03;
                                    str2 = anonymousClass722.A02;
                                    num = anonymousClass722.A00;
                                    num2 = anonymousClass722.A01;
                                } else {
                                    if (composerEvent instanceof AiVoiceComposerMicrophoneIconTappedEvent) {
                                        AiVoiceComposerMicrophoneIconTappedEvent aiVoiceComposerMicrophoneIconTappedEvent = (AiVoiceComposerMicrophoneIconTappedEvent) composerEvent;
                                        InterfaceC144396ol interfaceC144396ol5 = this.A04;
                                        C24750yX.A0G(aiVoiceComposerMicrophoneIconTappedEvent, 0);
                                        if (interfaceC144396ol5 != null) {
                                            interfaceC144396ol5.CFW(aiVoiceComposerMicrophoneIconTappedEvent.A00);
                                            return;
                                        }
                                        return;
                                    }
                                    if (composerEvent instanceof AiVoiceUpdateMicIconEvent) {
                                        AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent = (AiVoiceUpdateMicIconEvent) composerEvent;
                                        c72c = (C72C) InterfaceC1518978u.A00(interfaceC1518978u, C72C.class);
                                        C24750yX.A0I(aiVoiceUpdateMicIconEvent, c72c);
                                        z = aiVoiceUpdateMicIconEvent.A00;
                                        z2 = c72c.A01;
                                        z3 = c72c.A04;
                                        zA0V = c72c.A05;
                                        z4 = c72c.A07;
                                        str = c72c.A00;
                                        z5 = c72c.A06;
                                    } else {
                                        if (composerEvent instanceof UpdateSoftInput) {
                                            UpdateSoftInput updateSoftInput = (UpdateSoftInput) composerEvent;
                                            InterfaceC144396ol interfaceC144396ol6 = this.A04;
                                            C24750yX.A0G(updateSoftInput, 0);
                                            if (interfaceC144396ol6 != null) {
                                                interfaceC144396ol6.CcR(updateSoftInput.A01);
                                                return;
                                            }
                                            return;
                                        }
                                        if (composerEvent instanceof QuickReplyImpressionLoggingEvent) {
                                            InterfaceC30163EAx interfaceC30163EAx = this.A03;
                                            if (interfaceC30163EAx != null) {
                                                interfaceC30163EAx.Bfv();
                                                return;
                                            }
                                            return;
                                        }
                                        if (composerEvent instanceof QuickReplyTapLoggingEvent) {
                                            QuickReplyTapLoggingEvent quickReplyTapLoggingEvent = (QuickReplyTapLoggingEvent) composerEvent;
                                            InterfaceC30163EAx interfaceC30163EAx2 = this.A03;
                                            C24750yX.A0G(quickReplyTapLoggingEvent, 0);
                                            if (interfaceC30163EAx2 != null) {
                                                interfaceC30163EAx2.Bfu(quickReplyTapLoggingEvent.A02);
                                                return;
                                            }
                                            return;
                                        }
                                        if (composerEvent instanceof TextInputTouchedEvent) {
                                            interfaceC144396ol = this.A04;
                                            C72C c72c3 = (C72C) InterfaceC1518978u.A00(interfaceC1518978u, C72C.class);
                                            C24750yX.A0G(c72c3, 2);
                                            if (c72c3.A03) {
                                                return;
                                            }
                                        } else {
                                            if (composerEvent instanceof C74n) {
                                                InterfaceC30152EAm interfaceC30152EAm = this.A05;
                                                if (interfaceC30152EAm != null) {
                                                    interfaceC30152EAm.CTQ();
                                                    return;
                                                }
                                                return;
                                            }
                                            if (!(composerEvent instanceof AJX)) {
                                                return;
                                            }
                                            EBO ebo = this.A09;
                                            AnonymousClass705 anonymousClass705 = (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class);
                                            interfaceC1518978u.AWb(C1509470n.class);
                                            C146906tL c146906tL3 = this.A07;
                                            c146906tL = this.A06;
                                            InterfaceC144396ol interfaceC144396ol7 = this.A04;
                                            C24750yX.A0G(c137236bs, 0);
                                            AbstractC93764aE.A0k(1, composerEvent, ebo, anonymousClass705);
                                            AbstractC165617oR.A1W(c146906tL3, 11, c146906tL);
                                            CharSequence charSequenceA03 = AbstractC29281Ij.A03(ebo.getText(), true);
                                            C24750yX.A0F(charSequenceA03);
                                            if (charSequenceA03.length() == 0) {
                                                AbstractC167517se.A02(c137236bs, SendEmptyTextEvent.A03);
                                                return;
                                            }
                                            if (interfaceC144396ol7 != null) {
                                                interfaceC144396ol7.Cvc(charSequenceA03.toString());
                                            }
                                            bool = true;
                                            c146906tL3.A00 = bool;
                                            C18960nH.A0F("UgcAiBotVoiceModePluginSpec", AbstractC10760Rg.A0k("SendTextToRTCEvent for localDataId: ", AbstractC93744aC.A0j(), ", sendType: Text"));
                                            AbstractC167517se.A02(c137236bs, AnonymousClass814.A00(C80L.A08));
                                            ebo.D5M("");
                                            ebo.D4U(0, 0);
                                            CharSequence charSequenceA00 = anonymousClass705.A00();
                                            C24750yX.A0C(charSequenceA00);
                                            if (charSequenceA00.length() > 0) {
                                                C1510871g c1510871g = new C1510871g(anonymousClass705);
                                                c1510871g.A00("");
                                                interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
                                            }
                                        }
                                    }
                                }
                            }
                            str2 = anonymousClass722.A02;
                            z6 = anonymousClass722.A05;
                            num = anonymousClass722.A00;
                            num2 = anonymousClass722.A01;
                        }
                        boolean z9 = anonymousClass722.A06;
                        AnonymousClass722 anonymousClass7222 = new AnonymousClass722();
                        anonymousClass7222.A07 = z7;
                        anonymousClass7222.A04 = z8;
                        anonymousClass7222.A03 = zA1a;
                        anonymousClass7222.A02 = str2;
                        anonymousClass7222.A05 = z6;
                        anonymousClass7222.A00 = num;
                        anonymousClass7222.A01 = num2;
                        anonymousClass7222.A06 = z9;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c72c2 = anonymousClass7222;
                        interfaceC1518978u.Cvj(c72c2);
                        return;
                    }
                    c146906tL = this.A08;
                    C24750yX.A0I(c137236bs, c146906tL);
                    QuickReplySendEvent quickReplySendEvent = (QuickReplySendEvent) c146906tL.A00;
                    if (quickReplySendEvent == null) {
                        return;
                    }
                    AbstractC167517se.A02(c137236bs, quickReplySendEvent);
                    bool = null;
                    c146906tL.A00 = bool;
                    return;
                }
                interfaceC144396ol = this.A04;
                if (interfaceC144396ol == null) {
                    return;
                } else {
                    c74e = C74E.A02;
                }
            }
            c72c2 = new C72C(str, z2, z3, zA0V, z4, z, z5, c72c.A03);
            interfaceC1518978u.Cvj(c72c2);
            return;
        }
        interfaceC144396ol = this.A04;
        AbstractC22356AkH.A1T(c137236bs, 0);
        Context context = c137236bs.A00;
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(context);
        C273418w c273418wA00 = C273518x.A00(16691);
        C273418w c273418wA002 = C273518x.A00(98461);
        if (C18N.A1X(AbstractC93734aB.A0o(fbUserSessionA0M, 0), 72340211486691877L)) {
            C0M4 c0m4 = c273418wA00.A00;
            if (((C40691qE) c0m4.get()).A03() && ((C64592wF) C273418w.A0D(c273418wA002)).A00()) {
                C40691qE c40691qE = (C40691qE) c0m4.get();
                String strA00 = C18M.A00(47);
                if (c40691qE.A05(strA00)) {
                    ((C41719JmP) AbstractC272018e.A05(115075)).A01(context, new DJ9(C29675DwU.A00(interfaceC144396ol, 19)), strA00);
                    return;
                }
            }
        }
        if (interfaceC144396ol == null) {
            return;
        } else {
            c74e = C74E.A04;
        }
        interfaceC144396ol.DET(c74e);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (this.A0B) {
            return;
        }
        ThreadKey threadKey = this.A02;
        long j = this.A00;
        boolean zA0V = C24750yX.A0V(c137236bs, threadKey);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
        WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c137236bs);
        WeakReference weakReferenceA1C2 = AbstractC93734aB.A1C(threadKey);
        C24750yX.A0G(fbUserSessionA0M, zA0V ? 1 : 0);
        RunnableC28568Dcw runnableC28568Dcw = new RunnableC28568Dcw();
        runnableC28568Dcw.A00 = fbUserSessionA0M;
        runnableC28568Dcw.A01 = weakReferenceA1C;
        runnableC28568Dcw.A02 = weakReferenceA1C2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass001.A09().postDelayed(runnableC28568Dcw, j);
        this.A0B = zA0V;
    }
}
