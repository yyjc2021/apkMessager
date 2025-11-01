package p000X;

import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.9zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC210149zP {
    public static final ImmutableList A00(ImmutableList immutableList, Set set) {
        C24750yX.A0I(immutableList, set);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            EmojiSet emojiSet = (EmojiSet) it.next();
            List list = emojiSet.A03.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : list) {
                if (!A01((Emoji) obj, set)) {
                    arrayListA0t.add(obj);
                }
            }
            builder.add((Object) new EmojiSet(new EmojiSet.Metadata(emojiSet.A03.A00, arrayListA0t), emojiSet.A01, emojiSet.A00, emojiSet.A02));
        }
        return C1C4.A01(builder);
    }

    public static final boolean A01(Emoji emoji, Set set) {
        C24750yX.A0G(emoji, 0);
        int[] iArr = new int[11];
        int iA00 = C56642gE.A00(emoji.A00(), iArr);
        for (int i = 0; i < iA00; i++) {
            if (set.contains(Integer.valueOf(iArr[i]))) {
                return true;
            }
        }
        return false;
    }
}
