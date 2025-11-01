package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K4K implements AnonymousClass448 {
    public final Map A00;

    public K4K() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put(C40261pM.class, AbstractC36436HSr.A0m());
        this.A00 = ECF.A16(builderA0O, C37810Hxs.class, AbstractC22354AkF.A0s());
    }

    @Override // p000X.AnonymousClass448
    public int AbB(Class cls) {
        Object obj = this.A00.get(cls);
        Preconditions.checkNotNull(obj);
        return AnonymousClass001.A01(obj);
    }
}
