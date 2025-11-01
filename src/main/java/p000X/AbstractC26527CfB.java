package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.xma.template.activity.youtube.GenericXmaYoutubePlayerScreenActivity;

/* renamed from: X.CfB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26527CfB {
    public static final Intent A00(Context context, Message message, String str, boolean z) {
        C24750yX.A0G(str, 1);
        Intent intentA0E = C18N.A0E(context, GenericXmaYoutubePlayerScreenActivity.class);
        intentA0E.putExtra("arg_video_id", str);
        intentA0E.putExtra(AbstractC50862Ofx.A00(66), z);
        intentA0E.putExtra("arg_message", AbstractC08260Ek.A00(message));
        if (AbstractC41561rs.A01(context)) {
            intentA0E.putExtra(AnonymousClass000.A00(21), true);
        }
        return intentA0E;
    }
}
