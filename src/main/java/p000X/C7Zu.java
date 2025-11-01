package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.payments.p2p.stax.composer.PeerToPeerPaymentsCreation;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.customization.event.OpenQuickReactionPickerEvent;
import com.facebook.xapp.messaging.composer.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.composer.theme.customization.event.OpenThemeCustomizationEvent;
import com.facebook.xapp.messaging.jumppill.events.JumpToMessageEvent;
import com.facebook.xapp.messaging.publicchats.prompt.composer.events.ActivatePromptCreationEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Zu */
/* loaded from: classes4.dex */
public final class C7Zu {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, Intent intent, View view, FbUserSession fbUserSession, InterfaceC89624Gb interfaceC89624Gb, C137236bs c137236bs, InterfaceC875945w interfaceC875945w, int i, boolean z) {
        String stringExtra;
        InterfaceC872644c activatePollCreation;
        if (i == 111) {
            C18960nH.A0P("ThreadSettingsResultHandler", "Received thread settings action not supported: %s", AnonymousClass001.A1Z(i));
        } else {
            if (i != 112) {
                switch (i) {
                    case 101:
                        Integer num = C0RG.A0C;
                        C24750yX.A0G(num, 0);
                        OpenThemeCustomizationEvent openThemeCustomizationEvent = new OpenThemeCustomizationEvent();
                        openThemeCustomizationEvent.A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        activatePollCreation = openThemeCustomizationEvent;
                        AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                        break;
                    case 102:
                        activatePollCreation = OpenQuickReactionPickerEvent.A03;
                        AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                        break;
                    case 103:
                        AnonymousClass001.A09().post(new RunnableC50116ODc(context, intent, fbUserSession));
                        break;
                    case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                        if (interfaceC89624Gb != null) {
                            interfaceC89624Gb.Cpe();
                            break;
                        }
                        break;
                    case 105:
                        activatePollCreation = PeerToPeerPaymentsCreation.A03;
                        AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                        break;
                    case 106:
                        if (interfaceC89624Gb != null) {
                            interfaceC89624Gb.dismiss();
                            break;
                        }
                        break;
                    default:
                        switch (i) {
                            case 130:
                                activatePollCreation = FocusTextEvent.A03;
                                AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                                break;
                            case 131:
                                activatePollCreation = new ActivateCameraEvent(false);
                                AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                                break;
                            case 132:
                                activatePollCreation = ActivatePromptCreationEvent.A03;
                                AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                                break;
                            case 133:
                                activatePollCreation = new ActivatePollCreation(null, null);
                                AbstractC167517se.A02(c137236bs, (ComposerEvent) activatePollCreation);
                                break;
                        }
                }
            }
            if (intent != null && (stringExtra = intent.getStringExtra("MESSAGE_ID")) != null && stringExtra.length() != 0 && interfaceC875945w != null) {
                JumpToMessageEvent jumpToMessageEvent = new JumpToMessageEvent();
                jumpToMessageEvent.A00 = stringExtra;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC875945w.Cjl(jumpToMessageEvent);
            }
        }
        if (view == null || !z) {
            return;
        }
        AbstractC44921yC.A00(view).Coh(ECE.A00(212));
    }
}
