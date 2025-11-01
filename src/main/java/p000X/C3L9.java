package p000X;

import com.facebook.proxygen.LigerHttpResponseHandler;
import java.util.HashMap;
import java.util.Set;

/* renamed from: X.3L9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3L9 {
    public final C273418w A01 = C273518x.A00(131160);
    public final C06E A0A = new C06E(25);
    public final Object A07 = AnonymousClass001.A0S();
    public final C273418w A03 = C273518x.A00(16518);
    public final C273418w A02 = C273518x.A00(16795);
    public final C273418w A05 = C273518x.A00(148385);
    public final C273418w A00 = C273518x.A00(66303);
    public final HashMap A08 = AnonymousClass001.A0w();
    public final C273418w A04 = C273518x.A00(131091);
    public final C273418w A06 = C273518x.A00(132518);
    public final Set A0B = AbstractC061004r.A0G(new String[]{"native_newsfeed", "reels_tab", "fb_stories", "unified_video_player", "warion_vdd_feed"});
    public final Set A09 = AbstractC061004r.A0G(new String[]{"app_background", "app_foreground", "native_newsfeed", "reels_tab", "fb_stories", "unified_video_player", "warion_vdd_feed", "marketplace", "friendly_feed", "profile_vnext_tab_posts", "notifications", "bookmarks", "search_typeahead", LigerHttpResponseHandler.DEFAULT_REASON});

    /* JADX WARN: Multi-variable type inference failed */
    public static final C677635p A00(C3L9 c3l9) {
        C3A1 c3a1;
        synchronized (c3l9.A07) {
            C06E c06e = c3l9.A0A;
            int size = c06e.size();
            do {
                size--;
                if (-1 >= size) {
                    return null;
                }
                c3a1 = (C3A1) c06e.get(size);
            } while (!(c3a1 instanceof C677635p));
            return (C677635p) c3a1;
        }
    }
}
