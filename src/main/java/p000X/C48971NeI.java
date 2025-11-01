package p000X;

import com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon;
import com.facebook.advancedcryptotransport.backgroundsync.worker.BackgroundSyncCoroutineWorker;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.NeI, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48971NeI implements BackgroundSyncDaemon.HandlingCompletionCallback {
    public static final C48971NeI A00 = new C48971NeI();

    /* JADX WARN: Removed duplicated region for block: B:21:0x0097 A[Catch: IllegalStateException -> 0x00f8, TryCatch #0 {IllegalStateException -> 0x00f8, blocks: (B:7:0x0014, B:8:0x001a, B:9:0x001b, B:11:0x002b, B:13:0x0031, B:15:0x0035, B:16:0x0056, B:29:0x00f2, B:17:0x005d, B:19:0x0061, B:20:0x0091, B:25:0x00c5, B:27:0x00c9, B:28:0x00ed, B:21:0x0097, B:23:0x009b, B:24:0x00bf), top: B:34:0x000b }] */
    @Override // com.facebook.advancedcryptotransport.backgroundsync.daemon.BackgroundSyncDaemon.HandlingCompletionCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handlingCompletion(String str, Map map, int i, Object obj) {
        Object c111405Ki;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.advancedcryptotransport.backgroundsync.worker.BackgroundSyncCoordinator.HandlingCompletionCallback");
        C48084MtM c48084MtM = (C48084MtM) obj;
        try {
            if (i == 0) {
                OZC ozc = NBV.A00;
                if (ozc != null) {
                    FbUserSession fbUserSession = c48084MtM.A01;
                    Map map2 = c48084MtM.A02;
                    C24750yX.A0G(fbUserSession, 0);
                    C82913sv.A02((C82913sv) C273418w.A0D(((C48970NeH) ozc).A00), null, C0RG.A0K, null, null, C48970NeH.A00(map2), C48970NeH.A01(map2), null, null);
                }
                c111405Ki = new C111405Ki();
            } else if (i != 21) {
                switch (i) {
                    case 11:
                    case 12:
                        BackgroundSyncCoroutineWorker backgroundSyncCoroutineWorker = c48084MtM.A00;
                        int iA00 = backgroundSyncCoroutineWorker.mWorkerParams.A02.A00("retries_count", 10);
                        if (iA00 >= 0 && backgroundSyncCoroutineWorker.mWorkerParams.A01 >= iA00) {
                            OZC ozc2 = NBV.A00;
                            if (ozc2 != null) {
                                Map map3 = c48084MtM.A02;
                                C1BN.A0A();
                                C82913sv.A02((C82913sv) C273418w.A0D(((C48970NeH) ozc2).A00), null, C0RG.A0M, null, null, C48970NeH.A00(map3), C48970NeH.A01(map3), null, null);
                            }
                            c111405Ki = new C45051LMe();
                            break;
                        } else {
                            OZC ozc3 = NBV.A00;
                            if (ozc3 != null) {
                                FbUserSession fbUserSession2 = c48084MtM.A01;
                                int i2 = backgroundSyncCoroutineWorker.mWorkerParams.A01;
                                Map map4 = c48084MtM.A02;
                                C24750yX.A0G(fbUserSession2, 0);
                                C82913sv c82913sv = (C82913sv) C273418w.A0D(((C48970NeH) ozc3).A00);
                                String strA00 = C48970NeH.A00(map4);
                                String strA01 = C48970NeH.A01(map4);
                                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                                c2l6A0v.A0n("currentRunAttemptCount", i2);
                                C82913sv.A02(c82913sv, c2l6A0v, C0RG.A0L, null, null, strA00, strA01, null, null);
                            }
                            c111405Ki = new C45050LMd();
                            break;
                        }
                    case 13:
                        break;
                    default:
                        throw AnonymousClass001.A0P("Unsupported outcome");
                }
            } else {
                OZC ozc4 = NBV.A00;
                if (ozc4 != null) {
                    FbUserSession fbUserSession3 = c48084MtM.A01;
                    Map map5 = c48084MtM.A02;
                    C24750yX.A0G(fbUserSession3, 0);
                    C82913sv.A02((C82913sv) C273418w.A0D(((C48970NeH) ozc4).A00), null, C0RG.A0O, null, null, C48970NeH.A00(map5), C48970NeH.A01(map5), null, null);
                }
                c111405Ki = new C45051LMe();
            }
            c48084MtM.A03.resumeWith(c111405Ki);
        } catch (IllegalStateException e) {
            c48084MtM.A03.resumeWith(AbstractC22352AkD.A0u(e));
        }
    }
}
