package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class K4L implements AnonymousClass448 {
    public static final Map A00;

    static {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put(C40261pM.class, AbstractC36436HSr.A0m());
        A00 = ECF.A16(builderA0O, C37811Hxt.class, AbstractC22354AkF.A0s());
    }

    @Override // p000X.AnonymousClass448
    public int AbB(Class cls) {
        Object obj = A00.get(cls);
        AnonymousClass066.A00(obj);
        return AnonymousClass001.A01(obj);
    }
}
