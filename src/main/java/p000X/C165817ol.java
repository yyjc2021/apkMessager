package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C165817ol implements InterfaceC22133AgJ {
    public final C273418w A00;
    public final ThreadKey A01;

    public C165817ol(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273518x.A00(68537);
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* synthetic */ C1GB AlU(FbUserSession fbUserSession) {
        return null;
    }

    @Override // p000X.InterfaceC22133AgJ
    public /* bridge */ /* synthetic */ boolean BWl(Object obj) {
        InterfaceC21908AcS interfaceC21908AcS = (InterfaceC21908AcS) obj;
        C24750yX.A0G(interfaceC21908AcS, 0);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return ((C1281061o) this.A00.A00.get()).A02(C1BN.A06(interfaceC90234Iy), this.A01, ((C131016Ek) interfaceC21908AcS).A01.A00);
    }
}
