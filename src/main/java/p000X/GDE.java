package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GDE {
    public C273418w A00;

    public static final void A00(Context context, ImageAttachmentData imageAttachmentData, GDE gde, Message message, NavigationTrigger navigationTrigger, String str, boolean z) {
        Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", AbstractC93734aB.A0H("fb-messenger://share"));
        if (str == null) {
            str = "ShareType.forward";
        }
        intent.putExtra("ShareType", str);
        intent.putExtra("trigger2", navigationTrigger);
        if (imageAttachmentData != null) {
            intent.putExtra("media_resource", AbstractC157557aE.A00(imageAttachmentData, message));
        } else {
            intent.putExtra("message", AbstractC157347Zq.A01(message));
            intent.putExtra("android.intent.extra.TEXT", AbstractC93734aB.A13(message));
        }
        if (AbstractC31971Xk.A00(context)) {
            intent.addFlags(268435456);
            intent.putExtra("is_message_forward_or_room_call_create", true);
        }
        if (z) {
            intent.putExtra("should_show_nudity_warning", true);
        }
        AbstractC22362AkN.A15(context, intent, gde.A00);
    }

    @NeverInline
    public final void A01(Context context, ImageAttachmentData imageAttachmentData, Message message, NavigationTrigger navigationTrigger, boolean z) {
        AbstractC93764aE.A13(context, message, navigationTrigger);
        A00(context, imageAttachmentData, this, message, navigationTrigger, null, z);
    }

    @NeverInline
    public final void A02(Context context, Message message, NavigationTrigger navigationTrigger, boolean z) {
        C24750yX.A0G(message, 1);
        A00(context, null, this, message, navigationTrigger, null, z);
    }

    public final void A03(Context context, NavigationTrigger navigationTrigger, MediaResource mediaResource, boolean z) {
        boolean zA1Z = AbstractC22357AkI.A1Z(mediaResource);
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        AbstractC93734aB.A1H(intentA08, "fb-messenger://share");
        intentA08.putExtra("ShareType", "ShareType.forward");
        intentA08.putExtra("media_resource", mediaResource);
        intentA08.putExtra("trigger2", navigationTrigger);
        if (z) {
            intentA08.putExtra("should_show_nudity_warning", zA1Z);
        }
        AbstractC22362AkN.A15(context, intentA08, this.A00);
    }
}
