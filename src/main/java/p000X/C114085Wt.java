package p000X;

import java.util.Map;

/* renamed from: X.5Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114085Wt {
    public static String A00(Map map) {
        if (!((Boolean) C272118f.A01(65719)).booleanValue()) {
            return null;
        }
        String str = (String) map.get("hot_emoji_size");
        return str == null ? (String) map.get("emoji_like") : str;
    }
}
