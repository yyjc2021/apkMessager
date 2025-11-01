package p000X;

import android.content.res.AssetManager;
import java.util.Map;

/* renamed from: X.CWd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26177CWd {
    public AssetManager A00;
    public Map A01;

    public final C27254CrS A00(String str) {
        C27254CrS c27254CrS;
        C24750yX.A0G(str, 0);
        Map map = this.A01;
        if (!map.containsKey(str) && this.A00 != null) {
            map.put(str, AnonymousClass016.A01(new C22410AlA(str, this, 39)));
        }
        C0K4 c0k4 = (C0K4) map.get(str);
        if (c0k4 == null || (c27254CrS = (C27254CrS) c0k4.getValue()) == null) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("No asset reader found for build config ", str));
        }
        return c27254CrS;
    }
}
