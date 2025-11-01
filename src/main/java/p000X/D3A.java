package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.stickers.model.Sticker;
import java.util.Set;

/* loaded from: classes6.dex */
public final class D3A {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final Set A02 = AbstractC165607oQ.A1B();
    public final C273418w A01 = C273318u.A00(69152);

    /* JADX WARN: Removed duplicated region for block: B:30:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(C62112rg c62112rg, ThreadKey threadKey, Sticker sticker, String str, String str2) {
        String str3;
        c62112rg.A7f("item_id", str);
        c62112rg.A7f("item_collection_id", sticker.A0F);
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1446666299:
                    str3 = "keyframes";
                    if (!str2.equals(str3)) {
                        str3 = null;
                        break;
                    }
                    break;
                case -1096937569:
                    str3 = "lottie";
                    if (!str2.equals(str3)) {
                    }
                    break;
                case 111145:
                    str3 = "png";
                    if (!str2.equals(str3)) {
                    }
                    break;
                case 3645340:
                    str3 = "webp";
                    if (!str2.equals(str3)) {
                    }
                    break;
            }
        }
        c62112rg.A7f("format", str3);
        EnumC77263iL enumC77263iL = null;
        if (threadKey != null) {
            if (threadKey.A12()) {
                enumC77263iL = EnumC77263iL.A03;
            } else if (threadKey.A11()) {
                enumC77263iL = EnumC77263iL.A02;
            }
        }
        c62112rg.A5q(enumC77263iL, "thread_type");
        c62112rg.A5q(EnumC198459Zb.PAIR_AI_GENERATED, "sticker_type");
    }
}
