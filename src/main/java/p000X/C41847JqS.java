package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import java.util.Set;

/* renamed from: X.JqS */
/* loaded from: classes8.dex */
public final class C41847JqS {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final Set A01 = AbstractC165607oQ.A1B();

    public static final String A00(String str) {
        String str2;
        if (str != null) {
            switch (str.hashCode()) {
                case -1446666299:
                    str2 = "keyframes";
                    break;
                case -1096937569:
                    str2 = "lottie";
                    break;
                case 111145:
                    str2 = "png";
                    break;
                case 3645340:
                    str2 = "webp";
                    break;
            }
            if (str.equals(str2)) {
                return str2;
            }
        }
        return null;
    }

    public static void A01(C62112rg c62112rg, ThreadKey threadKey, Sticker sticker, String str) {
        c62112rg.A7f("item_collection_id", sticker.A0F);
        c62112rg.A7f("format", A00(str));
        c62112rg.A5q(AbstractC202359ip.A00(threadKey, false), "thread_type");
        c62112rg.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
    }
}
