package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.CsN */
/* loaded from: classes6.dex */
public final class C27307CsN {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public List A03;
    public Map A04;

    public static final LinkedHashMap A00(C23908BQl c23908BQl, C27307CsN c27307CsN, Integer num) {
        Long lValueOf;
        num.intValue();
        AbstractC26423CdE.A00(c23908BQl);
        String str = null;
        if (c23908BQl.A07 >= 250 && c23908BQl.A03 >= 50.0f) {
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            Object obj = c23908BQl.A09;
            if (obj instanceof HighlightsFeedContent) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.HighlightsFeedContent");
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) obj;
                linkedHashMapA10.put("content_id", highlightsFeedContent.A0O);
                C18N.A1N("feed_type", linkedHashMapA10, highlightsFeedContent.A01);
                String str2 = highlightsFeedContent.A0V;
                if (str2 != null && !AbstractC18130li.A0Q(str2)) {
                    str = str2;
                }
                linkedHashMapA10.put("message_id", str);
                lValueOf = highlightsFeedContent.A0L;
            } else if (obj instanceof ChatWithFriendsRecViewModel) {
                C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.highlightstab.model.ChatWithFriendsRecViewModel");
                ChatWithFriendsRecViewModel chatWithFriendsRecViewModel = (ChatWithFriendsRecViewModel) obj;
                linkedHashMapA10.put("content_id", chatWithFriendsRecViewModel.A03.A0O);
                C18N.A1N("feed_type", linkedHashMapA10, CLU.A04.value);
                linkedHashMapA10.put("message_id", null);
                lValueOf = Long.valueOf(chatWithFriendsRecViewModel.A02);
            }
            linkedHashMapA10.put("thread_id", lValueOf);
            long jA00 = c23908BQl.A08;
            if (jA00 <= 0) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Expected impression event timestamp for ");
                sbA0k.append(AbstractC26423CdE.A00(c23908BQl));
                sbA0k.append(" (");
                sbA0k.append(jA00);
                C18960nH.A0F("SeenItemsCache", C18P.A0o(sbA0k));
                jA00 = C273418w.A00(c27307CsN.A01);
                c23908BQl.A08 = jA00;
            }
            AnonymousClass001.A1B("event_timestamp", jA00, linkedHashMapA10);
            C18N.A1N("max_visible_percentage", linkedHashMapA10, c23908BQl.A03);
            C18N.A1N("max_coverage_percentage", linkedHashMapA10, c23908BQl.A04);
            AnonymousClass001.A1B("impression_duration_ms", c23908BQl.A07, linkedHashMapA10);
            return linkedHashMapA10;
        }
        return null;
    }
}
