package p000X;

import android.content.Intent;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.quicksilver.common.sharing.GameShareExtras;

/* renamed from: X.Fjl, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33089Fjl {
    public static final Intent A00(GameShareExtras gameShareExtras) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
        AbstractC93734aB.A1H(intentA08, "fb-messenger-sametask://share");
        intentA08.putExtra("ShareType", "ShareType.games");
        intentA08.putExtra("parcelable_share_extras", gameShareExtras);
        intentA08.putExtra("trigger2", NavigationTrigger.A03("game_share_surface"));
        return intentA08;
    }
}
