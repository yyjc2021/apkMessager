package p000X;

import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;

/* renamed from: X.CdE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26423CdE {
    public static final String A00(C23908BQl c23908BQl) {
        StringBuilder sbA0n;
        Object obj = c23908BQl.A09;
        if (obj instanceof HighlightsFeedContent) {
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.HighlightsFeedContent");
            HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
            String str = highlightsFeedContent.A0O;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.HighlightsFeedContent");
            String str2 = highlightsFeedContent.A0Y;
            sbA0n = AnonymousClass001.A0n(str);
            sbA0n.append("::");
            sbA0n.append(str2);
        } else {
            if (!(obj instanceof ChatWithFriendsRecViewModel)) {
                return "";
            }
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
            ChatWithFriendsRecViewModel chatWithFriendsRecViewModel = (ChatWithFriendsRecViewModel) obj;
            String str3 = chatWithFriendsRecViewModel.A03.A0O;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
            long j = chatWithFriendsRecViewModel.A02;
            sbA0n = AnonymousClass001.A0n(str3);
            sbA0n.append("::");
            sbA0n.append(j);
        }
        return sbA0n.toString();
    }
}
