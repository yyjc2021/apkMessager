package p000X;

import com.facebook.litho.LithoView;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALE implements HOX {

    /* renamed from: $t */
    public final int f819$t;
    public final Object A00;
    public final Object A01;

    public ALE(Object obj, Object obj2, int i) {
        this.f819$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HOX
    public final void C5B(List list) {
        if (this.f819$t != 0) {
            ((A2C) this.A01).A03((LithoView) this.A00, null, ReactionsRepository.A01(list));
            return;
        }
        EmojiSet emojiSet = new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A08, list), 0, 0, 2132032665);
        C2JG c2jg = (C2JG) this.A00;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(emojiSet);
        Object objA00 = c2jg.A00();
        if (objA00 == null || !objA00.equals(immutableListA0y)) {
            c2jg.A05(new C22405Al5(immutableListA0y, 10));
        }
    }
}
