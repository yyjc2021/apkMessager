package p000X;

import android.os.Bundle;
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
import com.facebook.xapp.messaging.composer.audio.event.ActivateAudio;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.ActivateGalleryEvent;
import com.facebook.xapp.messaging.composer.send.event.SendMessageEvent;
import com.facebook.xapp.messaging.composer.text.event.ContentChangedEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class DZ8 implements InterfaceC164527mK {
    public InterfaceC144396ol A00;
    public HashSet A01;
    public boolean A02;

    public static void A00(DZ8 dz8) {
        if (dz8.A02) {
            return;
        }
        dz8.A02 = true;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A01;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSetA0y = AnonymousClass001.A0y(new Class[]{AiVoiceComposerEntryClickEvent.class, AiVoiceComposerMicrophoneIconTappedEvent.class, AiVoiceComposerEndCallClickEvent.class, AiVoiceSessionStatusUpdateEvent.class, LaunchAIBotDiscoverEvent.class, ActivateCameraEvent.class, OnSaveInstanceStateEvent.class, ContentChangedEvent.class, ImagineComposerEvent.class, AiVoiceConnectionStateUpdateEvent.class, ActivateGalleryEvent.class, AiVoiceHybridComposerPauseVoiceEvent.class, SendMessageEvent.class, ActivateAudio.class, TextInputTouchedEvent.class, AiVoiceUpdateMicIconEvent.class, AiVoiceComposerEntryImpressionEvent.class});
        this.A01 = hashSetA0y;
        return hashSetA0y;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "BizVoiceAgentModePlugin";
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    @Override // p000X.InterfaceC164527mK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        InterfaceC144396ol interfaceC144396ol;
        C74E c74eBJJ;
        C74E c74e;
        C72C c72c;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C72C c72c2;
        boolean z5;
        C74E c74eBJJ2;
        if (composerEvent instanceof AiVoiceComposerEntryClickEvent) {
            A00(this);
            InterfaceC144396ol interfaceC144396ol2 = this.A00;
            if (interfaceC144396ol2 != null) {
                interfaceC144396ol2.AS0(null, null);
                return;
            }
            return;
        }
        if (!(composerEvent instanceof TextInputTouchedEvent)) {
            if (composerEvent instanceof AiVoiceComposerMicrophoneIconTappedEvent) {
                A00(this);
                AiVoiceComposerMicrophoneIconTappedEvent aiVoiceComposerMicrophoneIconTappedEvent = (AiVoiceComposerMicrophoneIconTappedEvent) composerEvent;
                InterfaceC144396ol interfaceC144396ol3 = this.A00;
                C24750yX.A0G(aiVoiceComposerMicrophoneIconTappedEvent, 0);
                if (interfaceC144396ol3 != null) {
                    interfaceC144396ol3.CFW(aiVoiceComposerMicrophoneIconTappedEvent.A00);
                    return;
                }
                return;
            }
            if (composerEvent instanceof AiVoiceComposerEntryImpressionEvent) {
                if (this.A02) {
                    return;
                }
                this.A02 = true;
                return;
            }
            if (!(composerEvent instanceof AiVoiceComposerEndCallClickEvent)) {
                if (composerEvent instanceof OnSaveInstanceStateEvent) {
                    A00(this);
                    OnSaveInstanceStateEvent onSaveInstanceStateEvent = (OnSaveInstanceStateEvent) composerEvent;
                    InterfaceC144396ol interfaceC144396ol4 = this.A00;
                    C24750yX.A0G(onSaveInstanceStateEvent, 0);
                    Bundle bundle = onSaveInstanceStateEvent.A00;
                    bundle.putSerializable("ai_bot_thread_view_state", interfaceC144396ol4 != null ? interfaceC144396ol4.BJJ() : null);
                    if (interfaceC144396ol4 != null) {
                        z5 = interfaceC144396ol4.Bcd();
                    }
                    bundle.putBoolean("host_voice_mode_view_in_half_bottom_sheet", z5);
                    bundle.putBoolean("switched_from_voice_to_text_mode", interfaceC144396ol4 != null && interfaceC144396ol4.DEV());
                    return;
                }
                if (!(composerEvent instanceof AiVoiceHybridComposerPauseVoiceEvent)) {
                    if (composerEvent instanceof AiVoiceUpdateMicIconEvent) {
                        A00(this);
                        c72c2 = AbstractC22363AkO.A0a(interfaceC1518978u, composerEvent);
                    } else {
                        if (composerEvent instanceof AiVoiceSessionStatusUpdateEvent) {
                            A00(this);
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
                        } else if (composerEvent instanceof ContentChangedEvent) {
                            A00(this);
                            interfaceC144396ol = this.A00;
                            Preconditions.checkNotNull(interfaceC1518978u.AW9(C70B.class));
                            C24750yX.A0G(c137236bs, 0);
                            if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) != C74E.A05) {
                                if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) != C74E.A04) {
                                    return;
                                } else {
                                    interfaceC144396ol.DET(C74E.A02);
                                }
                            }
                        } else if (composerEvent instanceof AiVoiceConnectionStateUpdateEvent) {
                            A00(this);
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
                        } else {
                            if (composerEvent instanceof SendMessageEvent) {
                                A00(this);
                                interfaceC144396ol = this.A00;
                                if (interfaceC144396ol == null || (c74eBJJ = interfaceC144396ol.BJJ()) == null) {
                                    return;
                                }
                                c74e = C74E.A02;
                                if (c74eBJJ != c74e && c74eBJJ != C74E.A03) {
                                    return;
                                }
                                interfaceC144396ol.DET(c74e);
                            }
                            if (!(composerEvent instanceof LaunchAIBotDiscoverEvent) && !(composerEvent instanceof ActivateCameraEvent) && !(composerEvent instanceof ActivateGalleryEvent) && !(composerEvent instanceof ImagineComposerEvent) && !(composerEvent instanceof ActivateAudio)) {
                                return;
                            }
                            A00(this);
                            interfaceC144396ol = this.A00;
                            C24750yX.A0G(interfaceC1518978u, 0);
                            if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) != C74E.A05) {
                                if ((interfaceC144396ol != null ? interfaceC144396ol.BJJ() : null) != C74E.A04) {
                                    return;
                                }
                            }
                        }
                        c72c2 = new C72C(c72c.A00, z4, z3, z, z2, c72c.A02, c72c.A06, c72c.A03);
                    }
                    interfaceC1518978u.Cvj(c72c2);
                    return;
                }
                A00(this);
                interfaceC144396ol = this.A00;
                if (interfaceC144396ol == null) {
                    return;
                }
                c74e = C74E.A03;
                interfaceC144396ol.DET(c74e);
            }
            A00(this);
            C70B c70b = (C70B) InterfaceC1518978u.A00(interfaceC1518978u, C70B.class);
            InterfaceC144396ol interfaceC144396ol5 = this.A00;
            C24750yX.A0I(c137236bs, c70b);
            if (interfaceC144396ol5 != null) {
                interfaceC144396ol5.DET(C74E.A02);
            }
            if (!c70b.A03) {
                return;
            }
            AbstractC167517se.A02(c137236bs, FocusTextEvent.A03);
            return;
        }
        A00(this);
        TextInputTouchedEvent textInputTouchedEvent = (TextInputTouchedEvent) composerEvent;
        interfaceC144396ol = this.A00;
        C24750yX.A0G(textInputTouchedEvent, 0);
        if (interfaceC144396ol == null || (c74eBJJ2 = interfaceC144396ol.BJJ()) == null || c74eBJJ2 != C74E.A04 || textInputTouchedEvent.A00 != 1) {
            return;
        }
        c74e = C74E.A02;
        interfaceC144396ol.DET(c74e);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A02) {
            return;
        }
        this.A02 = true;
    }
}
