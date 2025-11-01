package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes5.dex */
public final class A0k {
    public static final List A02;
    public final C273418w A00;
    public final Set A01;

    static {
        EnumC105054wK[] enumC105054wKArr = {EnumC105054wK.A2g, EnumC105054wK.A2L, EnumC105054wK.A2M, EnumC105054wK.A0w};
        C08060Dl c08060Dl = new C08060Dl(4);
        Collections.addAll(c08060Dl, enumC105054wKArr);
        A02 = c08060Dl;
    }

    public A0k() {
        C273418w c273418wA00 = C273318u.A00(66684);
        this.A00 = c273418wA00;
        C273418w.A0G(c273418wA00);
        C273418w.A0G(this.A00);
        C1BN.A0A();
        ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593649645782689L);
        this.A01 = C18N.A0y(A02);
    }
}
