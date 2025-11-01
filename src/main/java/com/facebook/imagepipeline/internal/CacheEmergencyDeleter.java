package com.facebook.imagepipeline.internal;

import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC28041Cc;
import p000X.C0NH;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C2DT;
import p000X.C4JC;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class CacheEmergencyDeleter {
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public final InterfaceC90164Io A02 = C1CO.A08();
    public final FbSharedPreferences A03 = (FbSharedPreferences) C272118f.A01(65663);
    public final C2DT A01 = (C2DT) C272118f.A01(32785);
    public final C0NH A00 = (C0NH) C272118f.A01(65727);

    static {
        C4JC c4jcA06 = AbstractC28041Cc.A04.A06("cache_deleter/");
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        A05 = c28051Cd;
        C4JC c4jcA062 = c28051Cd.A06("last_cache_clean_key");
        C24750yX.A0C(c4jcA062);
        A04 = (C28051Cd) c4jcA062;
    }
}
