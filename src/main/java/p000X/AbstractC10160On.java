package p000X;

import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* renamed from: X.0On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC10160On extends AbstractC878046y {
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0XL] */
    public static final C0XL A00(C45U c45u) {
        return new InterfaceC162087iA(new C1Ae(c45u, new int[0])) { // from class: X.0XL
            public final C1Ae A00;

            @Override // p000X.InterfaceC162087iA
            public boolean CtB(C51K c51k) {
                SettableFuture settableFutureCreate = SettableFuture.create();
                C11160Td c11160Td = (C11160Td) C273318u.A06(this.A00.A00().A00, 283);
                C273418w c273418wA00 = C273518x.A00(65727);
                C17Y c17y = new C17Y(settableFutureCreate, 1);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    Set setBdn = c11160Td.A02.Bdn();
                    c11160Td.A00.Bdo(new C11230Tl(c17y, c11160Td, new HashSet(setBdn), new HashSet(setBdn), jCurrentTimeMillis));
                } catch (IOException e) {
                    c11160Td.A01.Bfz(e);
                    c17y.onFailure(e);
                }
                try {
                    Object obj = settableFutureCreate.get();
                    C24750yX.A0C(obj);
                    return ((Boolean) obj).booleanValue();
                } catch (InterruptedException | ExecutionException e2) {
                    A00(c273418wA00).softReport("PublicKeyDownloadCW", "MobileFBSignedURL public key sync failed", e2);
                    return false;
                }
            }

            {
                this.A00 = c1Ae;
            }

            public static final C0NH A00(C273418w c273418w) {
                return (C0NH) c273418w.A0M();
            }
        };
    }

    @NeverInline
    public static final C10170Oo A01(C45U c45u) {
        return new C10170Oo(new C1Ae(c45u, new int[0]));
    }
}
