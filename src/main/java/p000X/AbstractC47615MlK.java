package p000X;

import com.google.common.base.CharMatcher;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.MlK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47615MlK {
    public static final Splitter A00;
    public static final Splitter A01;
    public static final ImmutableMap A02;

    static {
        Splitter splitterM408on = Splitter.m408on(',');
        CharMatcher charMatcher = CharMatcher.Whitespace.INSTANCE;
        Preconditions.checkNotNull(charMatcher);
        A00 = new Splitter(splitterM408on.strategy, false, charMatcher, Integer.MAX_VALUE);
        Splitter splitterM408on2 = Splitter.m408on('=');
        Preconditions.checkNotNull(charMatcher);
        A01 = new Splitter(splitterM408on2.strategy, false, charMatcher, Integer.MAX_VALUE);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("initialCapacity", new C46525MDx());
        builderA0O.put("maximumSize", new C46526MDy());
        builderA0O.put("maximumWeight", new C46527MDz());
        builderA0O.put("concurrencyLevel", new MDw());
        EnumC31791Wm enumC31791Wm = EnumC31791Wm.A01;
        builderA0O.put("weakKeys", new MNC());
        builderA0O.put("softValues", new MNE());
        builderA0O.put("weakValues", new MNE());
        builderA0O.put("recordStats", new C47436Mi6());
        builderA0O.put("expireAfterAccess", new MDt());
        builderA0O.put("expireAfterWrite", new MDv());
        builderA0O.put("refreshAfterWrite", new MDu());
        builderA0O.put("refreshInterval", new MDu());
        A02 = builderA0O.buildOrThrow();
    }
}
