package p000X;

import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D0a, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27691D0a {
    @NeverInline
    public static CLU A00(HighlightsFeedContent highlightsFeedContent) {
        return A01(Integer.valueOf(highlightsFeedContent.A01));
    }

    @NeverInline
    public static final CLU A01(Integer num) {
        for (CLU clu : CLU.values()) {
            int i = clu.value;
            if (num != null && i == num.intValue()) {
                return clu;
            }
        }
        return null;
    }
}
