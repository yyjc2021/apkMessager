package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;

/* renamed from: X.4n5 */
/* loaded from: classes4.dex */
public final class C4n5 {
    public final C47P A00 = (C47P) C272118f.A01(98421);

    @NeverInline
    public C4n5() {
    }

    public static AbstractC38141kx A00(C0M4 c0m4, String str) {
        return ((C4n5) c0m4.get()).A01(str);
    }

    public final AbstractC38141kx A01(String str) {
        try {
            AbstractC38141kx abstractC38141kxA0F = this.A00.A0F(str);
            C24750yX.A0C(abstractC38141kxA0F);
            return abstractC38141kxA0F;
        } catch (IOException e) {
            throw new AWP(e);
        }
    }

    public final Object A02(String str, Class cls) {
        try {
            return this.A00.A0S(str, cls);
        } catch (IOException e) {
            throw new AWP(e);
        }
    }

    public final String A03(Object obj) {
        try {
            String strA0T = this.A00.A0T(obj);
            C24750yX.A0C(strA0T);
            return strA0T;
        } catch (AbstractC79203mA e) {
            throw new AWP(e);
        }
    }
}
