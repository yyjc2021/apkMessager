package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.Fdd */
/* loaded from: classes7.dex */
public final class C32865Fdd {
    public C1Ae A00;
    public C273418w A01;

    public final C1RC A00(FbUserSession fbUserSession) {
        C48402Bh c48402BhA00 = ((C32873Fdl) C273418w.A0D(this.A01)).A00(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) AbstractC93754aD.A0m(this.A00, fbUserSession, 66124);
        C8BD c8bd = (C8BD) C273418w.A0D(anonymousClass463.A0G);
        C8BD.A00(c8bd);
        ((C26R) C273418w.A0D(c8bd.A02)).A00.A01();
        ((C8Qg) C273418w.A0D(anonymousClass463.A0E)).A00(fbUserSession, new C8BL(anonymousClass463, null));
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        C1E5 c1e5 = C1E5.A01;
        C2AH c2ahA02 = C2AA.A02(ECW.A01(new ECX(5), 36), listenableFuture, c1e5);
        return C1E6.A05(c48402BhA00, c2ahA02).A01(new EDO(c48402BhA00, c2ahA02, 9), c1e5);
    }
}
