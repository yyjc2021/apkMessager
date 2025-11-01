package p000X;

import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPF extends AbstractC878046y {
    public static final C26136CTj A00(Object obj) {
        AnonymousClass473 anonymousClass473A0V = AbstractC165647oU.A0V(obj);
        C26136CTj c26136CTj = new C26136CTj();
        C273418w c273418wA02 = AbstractC29061Hl.A02(anonymousClass473A0V, 16585);
        c26136CTj.A02 = c273418wA02;
        L7B l7b = LAD.A00;
        c26136CTj.A01 = new LAD(AbstractC22356AkH.A0Z(c273418wA02));
        c26136CTj.A03 = C18P.A0X();
        c26136CTj.A00 = TimeUnit.SECONDS.toMillis(30L);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26136CTj;
    }
}
