package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.OnSaveInstanceStateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEndCallClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryClickEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerEntryImpressionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceComposerMicrophoneIconTappedEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceConnectionStateUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceHybridComposerPauseVoiceEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ImagineComposerEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAIBotDiscoverEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ShareScreenEvent;
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.ContentChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZN implements InterfaceC164527mK {
    public C2ON A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public InterfaceC144396ol A03;
    public String A04;
    public HashSet A05;
    public boolean A06;
    public boolean A07;

    private void A00() {
        if (this.A07) {
            return;
        }
        this.A07 = true;
    }

    public static final void A01(InterfaceC144396ol interfaceC144396ol, C137236bs c137236bs, boolean z) {
        if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) == C74E.A05) {
            interfaceC144396ol.DET(C74E.A03);
            return;
        }
        if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) == C74E.A04) {
            interfaceC144396ol.DET(C74E.A02);
            if (z) {
                AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
            }
        }
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A05;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{AiVoiceComposerEntryClickEvent.class, AiVoiceComposerMicrophoneIconTappedEvent.class, AiVoiceComposerEndCallClickEvent.class, AiVoiceSessionStatusUpdateEvent.class, LaunchAIBotDiscoverEvent.class, ShareScreenEvent.class, ActivateCameraEvent.class, OnSaveInstanceStateEvent.class, ContentChangedEvent.class, C28375DXs.class, ImagineComposerEvent.class, AiVoiceConnectionStateUpdateEvent.class, ActivateGalleryEvent.class, AiVoiceHybridComposerPauseVoiceEvent.class, SendMessageEvent.class, ActivateAudio.class, TextInputTouchedEvent.class, AiVoiceUpdateMicIconEvent.class, AiVoiceComposerEntryImpressionEvent.class});
        this.A05 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "AiBotVoiceModePlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e6  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        InterfaceC144396ol interfaceC144396ol;
        boolean zA0V;
        ThreadKey threadKey;
        C2ON c2on;
        String str;
        C2J8 c2j8A10;
        int i;
        int i2;
        String str2;
        C74E c74eBJJ;
        Activity activity;
        C74E c74eBJJ2;
        C74E c74eBJJ3;
        ThreadKey threadKey2;
        C2ON c2on2;
        String str3;
        C74E c74eBJJ4;
        C2J8 c2j8A102;
        int i3;
        String str4;
        int i4;
        String str5;
        C72C c72c;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C72C c72c2;
        C80113nm c80113nmA00;
        C74E c74eBJJ5;
        boolean z5;
        int i5;
        C74E c74eBJJ6;
        C74E c74eBJJ7;
        int i6;
        C74E c74eBJJ8;
        if (composerEvent instanceof AiVoiceComposerEntryClickEvent) {
            A00();
            InterfaceC144396ol interfaceC144396ol2 = this.A03;
            ThreadKey threadKey3 = this.A02;
            C2ON c2on3 = this.A00;
            boolean z6 = this.A06;
            String strA03 = this.A04;
            AbstractC93754aD.A1K(c137236bs, threadKey3);
            C2J8 c2j8A103 = AbstractC165627oS.A10();
            if (interfaceC144396ol2 == null || (c74eBJJ8 = interfaceC144396ol2.BJJ()) == null) {
                i6 = 24;
            } else {
                i6 = 36;
                if (!c74eBJJ8.A02()) {
                }
            }
            int i7 = !z6 ? 1 : 0;
            String strA0o = AbstractC22361AkM.A0o();
            String strA0g = C18O.A0g(threadKey3);
            if (strA03 == null) {
                strA03 = C24750yX.A03(c2j8A103.A00.A01);
            }
            C23261Azt c23261Azt = new C23261Azt();
            c23261Azt.A07("local_call_id", strA0o);
            C2J8.A0D(c2on3, c23261Azt, c2j8A103, AbstractC76793hO.A00(131), strA0g, strA03, i6, i7);
            C40691qE c40691qE = (C40691qE) C272118f.A01(16691);
            if (c40691qE.A03() && ((C64592wF) C272118f.A01(98461)).A00()) {
                String strA00 = C18M.A00(29);
                if (c40691qE.A05(strA00)) {
                    ((C41719JmP) AbstractC272018e.A05(115075)).A01(c137236bs.A00, new DJ8(new C22688Apo(42, c137236bs, interfaceC144396ol2)), strA00);
                    return;
                }
            }
            AbstractC26582Cg7.A00(interfaceC144396ol2, c137236bs, null, null);
            return;
        }
        if (composerEvent instanceof C28375DXs) {
            A00();
            C28375DXs c28375DXs = (C28375DXs) composerEvent;
            InterfaceC144396ol interfaceC144396ol3 = this.A03;
            C24750yX.A0I(c137236bs, c28375DXs);
            AbstractC26582Cg7.A00(interfaceC144396ol3, c137236bs, c28375DXs.A00, c28375DXs.A01);
            return;
        }
        if (composerEvent instanceof TextInputTouchedEvent) {
            A00();
            TextInputTouchedEvent textInputTouchedEvent = (TextInputTouchedEvent) composerEvent;
            InterfaceC144396ol interfaceC144396ol4 = this.A03;
            ThreadKey threadKey4 = this.A02;
            C2ON c2on4 = this.A00;
            boolean z7 = this.A06;
            String strA032 = this.A04;
            AbstractC93754aD.A1K(textInputTouchedEvent, threadKey4);
            if (interfaceC144396ol4 == null || (c74eBJJ7 = interfaceC144396ol4.BJJ()) == null || c74eBJJ7 != C74E.A04 || textInputTouchedEvent.A00 != 1) {
                return;
            }
            C2J8 c2j8A104 = AbstractC165627oS.A10();
            int i8 = !z7 ? 1 : 0;
            String strA0o2 = AbstractC22361AkM.A0o();
            EnumC77263iL enumC77263iL = EnumC77263iL.A01;
            String strA0g2 = C18O.A0g(threadKey4);
            if (strA032 == null) {
                strA032 = C24750yX.A03(c2j8A104.A00.A01);
            }
            C23261Azt c23261Azt2 = new C23261Azt();
            c23261Azt2.A07("local_call_id", strA0o2);
            C2J8.A05(c2on4, enumC77263iL, c23261Azt2, c2j8A104, null, "typing_to_text_mode", strA0g2, strA032, 0, 36, i8);
            interfaceC144396ol4.DET(C74E.A02);
            return;
        }
        if (composerEvent instanceof AiVoiceComposerMicrophoneIconTappedEvent) {
            A00();
            AiVoiceComposerMicrophoneIconTappedEvent aiVoiceComposerMicrophoneIconTappedEvent = (AiVoiceComposerMicrophoneIconTappedEvent) composerEvent;
            InterfaceC144396ol interfaceC144396ol5 = this.A03;
            ThreadKey threadKey5 = this.A02;
            C2ON c2on5 = this.A00;
            boolean z8 = this.A06;
            String strA033 = this.A04;
            AbstractC93754aD.A1K(aiVoiceComposerMicrophoneIconTappedEvent, threadKey5);
            if (interfaceC144396ol5 != null) {
                interfaceC144396ol5.CFW(aiVoiceComposerMicrophoneIconTappedEvent.A00);
            }
            C2J8 c2j8A105 = AbstractC165627oS.A10();
            int i9 = !z8 ? 1 : 0;
            boolean z9 = aiVoiceComposerMicrophoneIconTappedEvent.A00;
            String strA0o3 = AbstractC22361AkM.A0o();
            String str6 = z9 ? "mute_input_icon" : "unmute_input_icon";
            String strA0g3 = C18O.A0g(threadKey5);
            if (strA033 == null) {
                strA033 = C24750yX.A03(c2j8A105.A00.A01);
            }
            C23261Azt c23261Azt3 = new C23261Azt();
            c23261Azt3.A07("local_call_id", strA0o3);
            C2J8.A0D(c2on5, c23261Azt3, c2j8A105, str6, strA0g3, strA033, 36, i9);
            return;
        }
        if (composerEvent instanceof AiVoiceComposerEntryImpressionEvent) {
            A00();
            ThreadKey threadKey6 = this.A02;
            C2ON c2on6 = this.A00;
            boolean z10 = this.A06;
            InterfaceC144396ol interfaceC144396ol6 = this.A03;
            String str7 = this.A04;
            boolean zA0V2 = C24750yX.A0V(c137236bs, threadKey6);
            if (interfaceC144396ol6 == null || (c74eBJJ6 = interfaceC144396ol6.BJJ()) == null) {
                i5 = 24;
            } else {
                i5 = 36;
                if (c74eBJJ6.A02() != zA0V2) {
                }
            }
            AbstractC165627oS.A10().A0b(c2on6, threadKey6, str7, AbstractC22360AkL.A0p(), !z10 ? 1 : 0, i5, AbstractC22361AkM.A1V(c137236bs.A00));
            return;
        }
        if (composerEvent instanceof AiVoiceComposerEndCallClickEvent) {
            A00();
            C70B c70b = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
            ThreadKey threadKey7 = this.A02;
            FbUserSession fbUserSession = this.A01;
            C2ON c2on7 = this.A00;
            boolean z11 = this.A06;
            InterfaceC144396ol interfaceC144396ol7 = this.A03;
            String strA034 = this.A04;
            C18Q.A0J(0, c137236bs, c70b, threadKey7, fbUserSession);
            AbstractC26240CZz.A00(fbUserSession).ChN();
            A01(interfaceC144396ol7, c137236bs, c70b.A03);
            C2J8 c2j8A106 = AbstractC165627oS.A10();
            int i10 = !z11 ? 1 : 0;
            String strA0o4 = AbstractC22361AkM.A0o();
            String strA0g4 = C18O.A0g(threadKey7);
            if (strA034 == null) {
                strA034 = C24750yX.A03(c2j8A106.A00.A01);
            }
            C23261Azt c23261Azt4 = new C23261Azt();
            c23261Azt4.A07("local_call_id", strA0o4);
            C2J8.A0D(c2on7, c23261Azt4, c2j8A106, "stop_ai_voice_button", strA0g4, strA034, 36, i10);
            return;
        }
        if (composerEvent instanceof OnSaveInstanceStateEvent) {
            A00();
            OnSaveInstanceStateEvent onSaveInstanceStateEvent = (OnSaveInstanceStateEvent) composerEvent;
            InterfaceC144396ol interfaceC144396ol8 = this.A03;
            C24750yX.A0G(onSaveInstanceStateEvent, 0);
            Bundle bundle = onSaveInstanceStateEvent.A00;
            bundle.putSerializable("ai_bot_thread_view_state", interfaceC144396ol8 != null ? interfaceC144396ol8.BJJ() : null);
            if (interfaceC144396ol8 != null) {
                z5 = interfaceC144396ol8.Bcd();
            }
            bundle.putBoolean("host_voice_mode_view_in_half_bottom_sheet", z5);
            bundle.putBoolean("switched_from_voice_to_text_mode", interfaceC144396ol8 != null && interfaceC144396ol8.DEV());
            return;
        }
        if (!(composerEvent instanceof AiVoiceHybridComposerPauseVoiceEvent)) {
            String str8 = null;
            str4 = null;
            str4 = null;
            str8 = null;
            str8 = null;
            str8 = null;
            str8 = null;
            window = null;
            Window window = null;
            if (composerEvent instanceof AiVoiceUpdateMicIconEvent) {
                A00();
                c72c2 = AbstractC22363AkO.A0a(interfaceC1518978u, composerEvent);
            } else {
                if (!(composerEvent instanceof AiVoiceSessionStatusUpdateEvent)) {
                    if (composerEvent instanceof ContentChangedEvent) {
                        A00();
                        interfaceC144396ol = this.A03;
                        zA0V = C24750yX.A0V(c137236bs, interfaceC1518978u);
                    } else if (composerEvent instanceof AiVoiceConnectionStateUpdateEvent) {
                        A00();
                        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent = (AiVoiceConnectionStateUpdateEvent) composerEvent;
                        c72c = (C72C) interfaceC1518978u.AWb(C72C.class);
                        C24750yX.A0G(aiVoiceConnectionStateUpdateEvent, 1);
                        if (c72c == null) {
                            c72c = new C72C(null, false, true, false, true, false, false, false);
                        }
                        z = aiVoiceConnectionStateUpdateEvent.A01;
                        z2 = aiVoiceConnectionStateUpdateEvent.A02;
                        z3 = aiVoiceConnectionStateUpdateEvent.A00;
                        z4 = c72c.A01;
                    } else if (composerEvent instanceof SendMessageEvent) {
                        A00();
                        threadKey2 = this.A02;
                        c2on2 = this.A00;
                        boolean z12 = this.A06;
                        InterfaceC144396ol interfaceC144396ol9 = this.A03;
                        str3 = this.A04;
                        C24750yX.A0G(threadKey2, 0);
                        if (interfaceC144396ol9 == null) {
                            return;
                        }
                        C74E c74eBJJ9 = interfaceC144396ol9.BJJ();
                        if ((c74eBJJ9 == null || !(c74eBJJ9 == C74E.A02 || c74eBJJ9 == C74E.A03)) && ((c74eBJJ4 = interfaceC144396ol9.BJJ()) == null || !c74eBJJ4.A01())) {
                            return;
                        }
                        interfaceC144396ol9.DET(C74E.A02);
                        c2j8A102 = AbstractC165627oS.A10();
                        i3 = 24;
                        if (interfaceC144396ol9.BJJ().A02()) {
                            i3 = 36;
                            C80113nm c80113nmA002 = AbstractC79973nY.A00();
                            if (c80113nmA002 != null) {
                                str4 = c80113nmA002.A04;
                            }
                        }
                        i4 = !z12 ? 1 : 0;
                        str5 = "send_button";
                    } else if (composerEvent instanceof LaunchAIBotDiscoverEvent) {
                        A00();
                        interfaceC144396ol = this.A03;
                        zA0V = false;
                        C18O.A1K(c137236bs, 0, interfaceC1518978u);
                    } else {
                        if (composerEvent instanceof ActivateCameraEvent) {
                            A00();
                            threadKey = this.A02;
                            c2on = this.A00;
                            boolean z13 = this.A06;
                            interfaceC144396ol = this.A03;
                            str = this.A04;
                            zA0V = false;
                            boolean zA1a = AbstractC22361AkM.A1a(c137236bs, interfaceC1518978u, threadKey);
                            c2j8A10 = AbstractC165627oS.A10();
                            if (interfaceC144396ol == null || (c74eBJJ3 = interfaceC144396ol.BJJ()) == null || c74eBJJ3.A02() != zA1a) {
                                i = 24;
                            } else {
                                i = 36;
                                C80113nm c80113nmA003 = AbstractC79973nY.A00();
                                if (c80113nmA003 != null) {
                                    str8 = c80113nmA003.A04;
                                }
                            }
                            i2 = !z13 ? 1 : 0;
                            str2 = "camera_button";
                        } else if (composerEvent instanceof ActivateGalleryEvent) {
                            A00();
                            threadKey = this.A02;
                            c2on = this.A00;
                            boolean z14 = this.A06;
                            interfaceC144396ol = this.A03;
                            str = this.A04;
                            zA0V = false;
                            boolean zA1a2 = AbstractC22361AkM.A1a(c137236bs, interfaceC1518978u, threadKey);
                            c2j8A10 = AbstractC165627oS.A10();
                            if (interfaceC144396ol == null || (c74eBJJ2 = interfaceC144396ol.BJJ()) == null || c74eBJJ2.A02() != zA1a2) {
                                i = 24;
                            } else {
                                i = 36;
                                C80113nm c80113nmA004 = AbstractC79973nY.A00();
                                if (c80113nmA004 != null) {
                                    str8 = c80113nmA004.A04;
                                }
                            }
                            i2 = !z14 ? 1 : 0;
                            str2 = "photos_button";
                        } else {
                            if (composerEvent instanceof ShareScreenEvent) {
                                A00();
                                C24750yX.A0G(c137236bs, 0);
                                Context context = c137236bs.A00;
                                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                                    window = activity.getWindow();
                                }
                                C80113nm c80113nmA005 = AbstractC79973nY.A00();
                                String str9 = c80113nmA005 != null ? c80113nmA005.A04 : null;
                                if (window == null || str9 == null) {
                                    return;
                                }
                                C41889JrA.A00(window, (AnonymousClass469) C272118f.A01(16406), C41889JrA.A0C, str9, AbstractC42831uN.A02(AbstractC42501to.A00));
                                return;
                            }
                            if (!(composerEvent instanceof ImagineComposerEvent)) {
                                if (!(composerEvent instanceof ActivateAudio)) {
                                    return;
                                }
                                A00();
                                threadKey = this.A02;
                                c2on = this.A00;
                                boolean z15 = this.A06;
                                interfaceC144396ol = this.A03;
                                str = this.A04;
                                zA0V = false;
                                boolean zA1a3 = AbstractC22361AkM.A1a(c137236bs, interfaceC1518978u, threadKey);
                                c2j8A10 = AbstractC165627oS.A10();
                                if (interfaceC144396ol == null || (c74eBJJ = interfaceC144396ol.BJJ()) == null) {
                                    i = 24;
                                    i2 = !z15 ? 1 : 0;
                                    str2 = "async_voice";
                                } else {
                                    i = 36;
                                    if (c74eBJJ.A02() != zA1a3) {
                                    }
                                    i2 = !z15 ? 1 : 0;
                                    str2 = "async_voice";
                                }
                            }
                            A00();
                            interfaceC144396ol = this.A03;
                            zA0V = false;
                            C18O.A1K(c137236bs, 0, interfaceC1518978u);
                        }
                        c2j8A10.A0e(c2on, threadKey, str2, str, str8, i2, i);
                    }
                    A01(interfaceC144396ol, c137236bs, zA0V);
                    return;
                }
                A00();
                AiVoiceSessionStatusUpdateEvent aiVoiceSessionStatusUpdateEvent = (AiVoiceSessionStatusUpdateEvent) composerEvent;
                c72c = (C72C) interfaceC1518978u.AWb(C72C.class);
                C24750yX.A0G(aiVoiceSessionStatusUpdateEvent, 0);
                if (c72c == null) {
                    c72c = new C72C(null, false, true, false, true, false, false, false);
                }
                z4 = aiVoiceSessionStatusUpdateEvent.A00;
                z3 = c72c.A04;
                z = c72c.A05;
                z2 = c72c.A07;
                c72c2 = new C72C(c72c.A00, z4, z3, z, z2, c72c.A02, c72c.A06, c72c.A03);
            }
            interfaceC1518978u.Cvj(c72c2);
            return;
        }
        A00();
        threadKey2 = this.A02;
        c2on2 = this.A00;
        boolean z16 = this.A06;
        InterfaceC144396ol interfaceC144396ol10 = this.A03;
        str3 = this.A04;
        C24750yX.A0G(threadKey2, 0);
        if (interfaceC144396ol10 != null) {
            interfaceC144396ol10.DET(C74E.A03);
        }
        c2j8A102 = AbstractC165627oS.A10();
        boolean z17 = false;
        if (interfaceC144396ol10 == null || (c74eBJJ5 = interfaceC144396ol10.BJJ()) == null || !c74eBJJ5.A02()) {
            i3 = 24;
        } else {
            z17 = true;
            i3 = 36;
        }
        str4 = null;
        str4 = null;
        if (z17 && (c80113nmA00 = AbstractC79973nY.A00()) != null) {
            str4 = c80113nmA00.A04;
        }
        i4 = !z16 ? 1 : 0;
        str5 = "stop_ai_voice_button";
        c2j8A102.A0e(c2on2, threadKey2, str5, str3, str4, i4, i3);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z) {
            return;
        }
        A00();
    }
}
