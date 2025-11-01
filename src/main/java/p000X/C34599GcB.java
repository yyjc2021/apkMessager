package p000X;

import com.facebook.fblibraries.fblogin.SsoSource;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.GcB */
/* loaded from: classes7.dex */
public final class C34599GcB implements C44B {
    public SsoSource A00;

    @Override // p000X.C44B
    public synchronized Map Ail() {
        ImmutableMap.Builder builderA15;
        SsoSource ssoSource;
        builderA15 = ECF.A15();
        ssoSource = this.A00;
        return new HashMap(ECF.A16(builderA15, "LatestSsoSource", ssoSource == null ? "" : ssoSource.toString()));
    }
}
