package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.HashMap;

/* renamed from: X.95M */
/* loaded from: classes5.dex */
public final class C95M {
    public static final C28051Cd A04 = C1DM.A49;
    public HashMap A00;
    public final C0M4 A02 = AbstractC93744aC.A0F();
    public final C47P A03 = (C47P) C272118f.A01(98421);
    public final C0M4 A01 = AbstractC93744aC.A0G();

    @NeverInline
    public C95M() {
    }

    public static HashMap A00(C95M c95m, String str) {
        try {
            return (HashMap) c95m.A03.A0S(str, HashMap.class);
        } catch (IOException e) {
            C18N.A0I(c95m.A01).softReport("Invalid ThreadKey MenuState String", "", e);
            return null;
        }
    }
}
