package p000X;

import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class ALV implements InterfaceC22277Aix {
    public final /* synthetic */ C205919pm A00;
    public final /* synthetic */ ImmutableList.Builder A01;

    public ALV(C205919pm c205919pm, ImmutableList.Builder builder) {
        this.A00 = c205919pm;
        this.A01 = builder;
    }

    @Override // p000X.InterfaceC22277Aix
    public final void CO1(List list) {
        C24750yX.A0G(list, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Reaction reaction = (Reaction) it.next();
            BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) AbstractC165627oS.A0y(this.A00.A00), reaction.A01);
            if (basicEmojiA03 != null) {
                builder.add((Object) basicEmojiA03);
            }
        }
        this.A01.add((Object) new EmojiSet(new EmojiSet.Metadata(EnumC681738u.A08, C1C4.A01(builder)), 0, 2132026167, 2132026167));
    }
}
