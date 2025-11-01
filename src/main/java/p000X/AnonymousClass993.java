package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* renamed from: X.993 */
/* loaded from: classes5.dex */
public final class AnonymousClass993 extends Enum {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ AnonymousClass993[] A02;
    public static final AnonymousClass993 A03;
    public static final AnonymousClass993 A04;
    public static final AnonymousClass993 A05;
    public static final AnonymousClass993 A06;
    public static final AnonymousClass993 A07;
    public static final AnonymousClass993 A08;
    public static final AnonymousClass993 A09;
    public static final AnonymousClass993 A0A;
    public static final AnonymousClass993 A0B;
    public final String sourceName;

    static {
        AnonymousClass993 anonymousClass993 = new AnonymousClass993("FULL_SCREEN_RING", 0, "full_screen_ring");
        A05 = anonymousClass993;
        AnonymousClass993 anonymousClass9932 = new AnonymousClass993("BANNER_TO_FULL_SCREEN_RING", 1, "banner_to_full_screen_ring");
        A03 = anonymousClass9932;
        AnonymousClass993 anonymousClass9933 = new AnonymousClass993("PUSH_NOTIFICATION", 2, "push_notification");
        A0B = anonymousClass9933;
        AnonymousClass993 anonymousClass9934 = new AnonymousClass993("JOIN_BUTTON_INBOX", 3, "join_button_inbox");
        A07 = anonymousClass9934;
        AnonymousClass993 anonymousClass9935 = new AnonymousClass993("JOIN_BUTTON_XMA", 4, "join_button_xma");
        A09 = anonymousClass9935;
        AnonymousClass993 anonymousClass9936 = new AnonymousClass993("JOIN_BUTTON_THREAD_HEADER", 5, "join_button_thread_header");
        A08 = anonymousClass9936;
        AnonymousClass993 anonymousClass9937 = new AnonymousClass993("HANDS_FREE_ACTION", 6, "hands_free_action");
        A06 = anonymousClass9937;
        AnonymousClass993 anonymousClass9938 = new AnonymousClass993("MULTI_CALL_ANSWER", 7, "multi_call_answer");
        A0A = anonymousClass9938;
        AnonymousClass993 anonymousClass9939 = new AnonymousClass993("CROSS_PROFILE_AUTO_CONNECT", 8, "cross_profile_auto_connect");
        A04 = anonymousClass9939;
        AnonymousClass993[] anonymousClass993Arr = {anonymousClass993, anonymousClass9932, anonymousClass9933, anonymousClass9934, anonymousClass9935, anonymousClass9936, anonymousClass9937, anonymousClass9938, anonymousClass9939};
        A02 = anonymousClass993Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(anonymousClass993Arr);
        A01 = c268916yA00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c268916yA00));
        for (Object obj : c268916yA00) {
            linkedHashMap.put(((AnonymousClass993) obj).sourceName, obj);
        }
        A00 = linkedHashMap;
    }

    public AnonymousClass993(String str, int i, String str2) {
        super(str, i);
        this.sourceName = str2;
    }

    public static AnonymousClass993 valueOf(String str) {
        return (AnonymousClass993) Enum.valueOf(AnonymousClass993.class, str);
    }

    public static AnonymousClass993[] values() {
        return (AnonymousClass993[]) A02.clone();
    }
}
