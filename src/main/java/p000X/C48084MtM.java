package p000X;

import com.facebook.advancedcryptotransport.backgroundsync.worker.BackgroundSyncCoroutineWorker;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.MtM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48084MtM {
    public final /* synthetic */ BackgroundSyncCoroutineWorker A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ InterfaceC09350Kg A03;

    public C48084MtM(BackgroundSyncCoroutineWorker backgroundSyncCoroutineWorker, FbUserSession fbUserSession, Map map, InterfaceC09350Kg interfaceC09350Kg) {
        this.A01 = fbUserSession;
        this.A02 = map;
        this.A00 = backgroundSyncCoroutineWorker;
        this.A03 = interfaceC09350Kg;
    }
}
