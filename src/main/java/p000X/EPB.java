package p000X;

import android.widget.TextView;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.messaging.montage.viewer.seensheet.MontageSeenByListItemView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EPB extends C44C {
    public final /* synthetic */ EOu A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPB(MontageSeenByListItemView montageSeenByListItemView, EOu eOu, MigColorScheme migColorScheme) {
        super(montageSeenByListItemView);
        C24750yX.A0J(montageSeenByListItemView, migColorScheme);
        this.A00 = eOu;
        ViewOnClickListenerC34508Gag.A00(montageSeenByListItemView, eOu, this, 39);
        montageSeenByListItemView.A06 = new C34012G0c(this, eOu);
        C24750yX.A0G(eOu.A02, 0);
        montageSeenByListItemView.setBackgroundColor(migColorScheme.AlR());
        if (montageSeenByListItemView.A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (montageSeenByListItemView.A02 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MontageReactionBadgeUserTileView montageReactionBadgeUserTileView = montageSeenByListItemView.A05;
        if (montageReactionBadgeUserTileView == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        montageReactionBadgeUserTileView.A01(migColorScheme.AlR());
        TextView textView = montageSeenByListItemView.A01;
        if (textView != null) {
            AbstractC22355AkG.A16(textView, migColorScheme);
        }
        TextView textView2 = montageSeenByListItemView.A02;
        if (textView2 != null) {
            AbstractC22355AkG.A16(textView2, migColorScheme);
        }
    }
}
