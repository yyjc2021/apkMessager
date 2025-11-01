package p000X;

import android.content.res.Resources;
import com.facebook.messaging.suggestedkeyboard.plugins.core.composer.rows.avatar.AvatarSearchSuggestedRow;

/* loaded from: classes11.dex */
public final class TtS implements Runnable {
    public static final String __redex_internal_original_name = "AvatarSearchSuggestedRow$onInit$1$onSuccess$1";
    public final /* synthetic */ AvatarSearchSuggestedRow A00;

    public TtS(AvatarSearchSuggestedRow avatarSearchSuggestedRow) {
        this.A00 = avatarSearchSuggestedRow;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        AvatarSearchSuggestedRow avatarSearchSuggestedRow = this.A00;
        avatarSearchSuggestedRow.A08.setVisibility(0);
        avatarSearchSuggestedRow.A02.setVisibility(0);
        avatarSearchSuggestedRow.A09.A07();
    }
}
