package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: X.9xI */
/* loaded from: classes5.dex */
public final class C209289xI {
    public final C273418w A01 = C273518x.A00(66287);
    public final C273418w A00 = C273318u.A00(69523);

    public final ImmutableList A00(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        return A01(fbUserSession, C18N.A0c(), immutableList, null, false);
    }

    public final ImmutableList A01(FbUserSession fbUserSession, ImmutableList immutableList, ImmutableList immutableList2, HashSet hashSet, boolean z) {
        C24750yX.A0I(fbUserSession, immutableList);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (z) {
            C205919pm c205919pm = (C205919pm) C273418w.A0D(this.A00);
            C24750yX.A0F(builder);
            ((InterfaceC22346Ak7) C1C7.A05(fbUserSession, 66588)).B8q(new ALV(c205919pm, builder));
        }
        for (EmojiSet emojiSet : AbstractC165627oS.A0y(this.A01).AKD(((C201289gp) C1C7.A05(fbUserSession, 69490)).A00())) {
            if (emojiSet.A00()) {
                if (!immutableList.isEmpty()) {
                    builder.add((Object) new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A0A, immutableList), emojiSet.A01, 2132026160, 2132026160));
                }
                C273418w.A0G(this.A00);
                C24750yX.A0F(builder);
            } else {
                if (!immutableList2.isEmpty() && emojiSet.A03.A00 == EnumC681738u.A0B) {
                    Emoji[] emojiArr = (Emoji[]) immutableList2.toArray(new Emoji[0]);
                    ArrayList arrayListA0v = AnonymousClass001.A0v(AbstractC16250gj.A1H(Arrays.copyOf(emojiArr, emojiArr.length)));
                    arrayListA0v.addAll(emojiSet.A03.A01);
                    emojiSet = new EmojiSet(new EmojiSet.Metadata(emojiSet.A03.A00, arrayListA0v), emojiSet.A01, emojiSet.A00, emojiSet.A02);
                }
                builder.add((Object) emojiSet);
            }
        }
        if (hashSet != null && !hashSet.isEmpty()) {
            ImmutableList immutableListA01 = C1C4.A01(builder);
            builder = ImmutableList.builder();
            C4GG c4ggA0e = C18N.A0e(immutableListA01);
            while (c4ggA0e.hasNext()) {
                EmojiSet emojiSet2 = (EmojiSet) c4ggA0e.next();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                for (Emoji emoji : emojiSet2.A03.A01) {
                    if (!hashSet.contains(emoji.A00())) {
                        builder2.add((Object) emoji);
                    }
                }
                builder.add((Object) new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A08, C1C4.A01(builder2)), emojiSet2.A01, emojiSet2.A00, emojiSet2.A02));
            }
        }
        return C1C4.A01(builder);
    }
}
