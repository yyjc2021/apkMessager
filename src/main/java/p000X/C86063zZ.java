package p000X;

import com.facebook.common.connectionstatus.FbDataConnectionManager;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.3zZ */
/* loaded from: classes3.dex */
public final class C86063zZ {
    public final C273418w A01 = C273518x.A00(65725);
    public final C273418w A04 = C273518x.A00(68940);
    public final C273418w A02 = C273518x.A00(67307);
    public final C273418w A06 = C273518x.A00(67308);
    public final C273418w A03 = C273518x.A00(65824);
    public final C273418w A05 = C273518x.A00(65950);
    public final FbDataConnectionManager A00 = (FbDataConnectionManager) C272118f.A01(16831);

    @NeverInline
    public static final Long A00(String str, Map map) {
        C24750yX.A0G(map, 0);
        String str2 = (String) map.get(str);
        if (str2 == null) {
            return null;
        }
        return Long.valueOf(Long.parseLong(str2));
    }

    public static final boolean A01(C86063zZ c86063zZ) {
        C0M4 c0m4 = c86063zZ.A01.A00;
        if (c0m4.get() == null) {
            return false;
        }
        C1GO c1go = (C1GO) c0m4.get();
        if (c1go != null) {
            return !c1go.A0I() && ((C5HJ) c86063zZ.A04.A00.get()).A00();
        }
        C24750yX.A08();
        throw C0RU.createAndThrow();
    }
}
