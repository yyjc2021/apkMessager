package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Map;

/* renamed from: X.2OQ */
/* loaded from: classes2.dex */
public final class C2OQ {
    public C32471a2 A00;
    public File A01;
    public Map A02;
    public Map A03;

    public static final void A00(C2OQ c2oq, C4KT c4kt) {
        Map map = c2oq.A03;
        if (map != null) {
            map.put(c4kt.getIdentifier(), c4kt);
        } else {
            c2oq.A03 = C05A.A07(new C03R(c4kt.getIdentifier(), c4kt));
        }
    }

    public final void A01(C4KT c4kt) {
        if (c4kt instanceof C1S8) {
            throw AbstractC10760Rg.A04("You cannot add a scope or version plugin at runtime = ", c4kt.getIdentifier());
        }
        A00(this, c4kt);
    }

    @NeverInline
    public final void A02(String str, String str2) {
        C24750yX.A0G(str, 0);
        Map map = this.A02;
        if (map != null) {
            map.put(str, str2);
        } else {
            this.A02 = C05A.A07(C18N.A17(str, str2));
        }
    }
}
