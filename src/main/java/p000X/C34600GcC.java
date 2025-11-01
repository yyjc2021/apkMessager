package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.Map;

/* renamed from: X.GcC */
/* loaded from: classes7.dex */
public final class C34600GcC implements C44B {
    public String A00;

    @Override // p000X.C44B
    public synchronized Map Ail() {
        ImmutableMap.Builder builderA15;
        builderA15 = ECF.A15();
        String str = this.A00;
        if (str == null) {
            str = "";
        }
        builderA15.put("latestStoryAdId", str);
        return AbstractC93744aC.A0R(builderA15);
    }
}
