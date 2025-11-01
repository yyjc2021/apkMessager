package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.messaging.internalprefs.MessengerInternalBloksEmbeddedPlaygroundActivity;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.GIb */
/* loaded from: classes7.dex */
public final class C34321GIb {
    public final GI3 A02 = (GI3) AbstractC272018e.A05(101309);
    public final C0M4 A00 = C271918d.A00(67833);
    public final C0M4 A01 = C271918d.A00(99785);

    public static ListenableFuture A00(Context context, Intent intent, C83493uC c83493uC) {
        AbstractC272018e.A05(100096);
        if (GEJ.A00(context, intent)) {
            return c83493uC.A06(context, intent, C18N.A0E(context, MessengerInternalBloksEmbeddedPlaygroundActivity.class));
        }
        C18960nH.A0F("MessengerInternalBloksEmbeddedPlaygroundIntentHandler", "Deep link triggered but either the app or user is not permitted to handle deep links. Ignoring deep link.");
        return C1E6.A06();
    }
}
