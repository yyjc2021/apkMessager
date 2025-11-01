package p000X;

import com.facebook.mantle.common.mantledatavalue.MantleDataValue;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.80s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1719280s {
    public static final /* synthetic */ C1719280s A00 = new C1719280s();

    public static final ImmutableMap A00(MantleDataValue mantleDataValue, String str, boolean z, boolean z2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(mantleDataValue, 2);
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        builder.put("textInput", new MantleDataValue(EnumC123975sa.A0A, str));
        EnumC123975sa enumC123975sa = EnumC123975sa.A02;
        builder.put("lexiconStemmerEnabled", new MantleDataValue(enumC123975sa, Boolean.valueOf(z)));
        builder.put("lexiconCacheKey", mantleDataValue);
        if (z2) {
            builder.put("lexiconInitialization", new MantleDataValue(enumC123975sa, AnonymousClass001.A0K()));
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }
}
