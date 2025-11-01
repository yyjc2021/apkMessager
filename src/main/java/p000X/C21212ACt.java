package p000X;

import android.net.Uri;
import com.facebook.xapp.messaging.composer.emojipong.event.ShowGamesListEvent;

/* renamed from: X.ACt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21212ACt implements HNR {
    public EBH A00;

    @Override // p000X.HNR
    public boolean BR7(Uri uri) {
        String authority = uri.getAuthority();
        if (authority == null || !authority.equals("composer_game_list_open")) {
            return false;
        }
        this.A00.ARc(new ShowGamesListEvent());
        return true;
    }
}
