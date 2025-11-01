package p000X;

import com.facebook.messaging.composer.quickreply.QuickReplyContainerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.widget.text.BetterTextView;
import java.util.Map;

/* renamed from: X.ABt, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21189ABt implements C4Bx {

    /* renamed from: $t */
    public final int f762$t;
    public final Object A00;
    public final Object A01;

    public C21189ABt(Object obj, Object obj2, int i) {
        this.f762$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) {
        BetterTextView betterTextView;
        BetterTextView betterTextView2;
        BetterTextView betterTextView3;
        if (this.f762$t != 0) {
            C24750yX.A0G(user, 0);
            Map map = (Map) this.A00;
            UserKey userKey = ((C8JU) this.A01).A00;
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            map.put(userKey, user.A0a);
            return;
        }
        C24750yX.A0G(user, 0);
        C181748gx c181748gx = (C181748gx) this.A01;
        QuickReplyContainerView quickReplyContainerView = c181748gx.A0B;
        if (quickReplyContainerView != null && (betterTextView3 = quickReplyContainerView.A03) != null) {
            betterTextView3.setText(AbstractC93744aC.A0l(c181748gx.A0M.getResources(), user.A0a.displayName, 2132020947));
        }
        QuickReplyContainerView quickReplyContainerView2 = c181748gx.A0B;
        if (quickReplyContainerView2 != null && (betterTextView2 = quickReplyContainerView2.A03) != null) {
            betterTextView2.setVisibility(0);
        }
        QuickReplyContainerView quickReplyContainerView3 = c181748gx.A0B;
        if (quickReplyContainerView3 == null || (betterTextView = quickReplyContainerView3.A03) == null) {
            return;
        }
        betterTextView.setTextColor(((MigColorScheme) this.A00).BCT());
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        if (this.f762$t != 0) {
            AbstractC165647oU.A1H(th);
        }
    }
}
