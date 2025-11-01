package p000X;

import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.6xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149586xx extends C0RQ implements Function0 {
    public static final C149586xx A00 = new C149586xx();

    public C149586xx() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        List<EmojiSet> listAKC = ((InterfaceC77103i2) C272118f.A01(66287)).AKC();
        ImmutableList.Builder builder = ImmutableList.builder();
        for (EmojiSet emojiSet : listAKC) {
            if (!emojiSet.A00()) {
                builder.add((Object) emojiSet);
            }
        }
        return C1C4.A01(builder);
    }
}
