package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Set;

/* renamed from: X.Mog, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47813Mog {
    public final ImmutableMap A00;

    public C47813Mog() {
        Set<AbstractC46870MTu> setA0B = AbstractC272018e.A0B(AbstractC272018e.A00(), 352);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        for (AbstractC46870MTu abstractC46870MTu : setA0B) {
            builderA0O.put(abstractC46870MTu.A00, abstractC46870MTu);
        }
        this.A00 = builderA0O.build();
    }
}
