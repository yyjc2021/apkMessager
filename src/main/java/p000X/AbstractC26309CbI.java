package p000X;

import com.facebook.messaging.communitymessaging.channelimageediting.model.EmojiGradientModel;
import java.util.List;

/* renamed from: X.CbI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26309CbI {
    public static final boolean A00(E6N e6n, C22937Au9 c22937Au9, String str, List list) {
        C18P.A1J(list, c22937Au9);
        if (e6n instanceof EmojiGradientModel) {
            if (!((C53222Yx) C272118f.A01(68618)).A01() && (((str != null && (!AbstractC18130li.A0Q(str))) || C27816D5r.A01(list)) && c22937Au9.A02())) {
                EmojiGradientModel emojiGradientModel = (EmojiGradientModel) e6n;
                return C24750yX.areEqual(str, emojiGradientModel.emoji) && list.equals(emojiGradientModel.integerGradientColors);
            }
        } else if (!(e6n instanceof C28078DKx)) {
            throw AnonymousClass001.A0L("Unsupported model type");
        }
        return (str == null || !(AbstractC18130li.A0Q(str) ^ true)) && !C27816D5r.A01(list);
    }
}
