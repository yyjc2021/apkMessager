package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.7rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C167187rr implements InterfaceC44631Kzp {
    public final C273418w A00;
    public final ThreadKey A01;

    public C167187rr(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        this.A01 = threadKey;
        this.A00 = C273318u.A00(69015);
    }

    @Override // p000X.InterfaceC44631Kzp
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        C24750yX.A0G(interfaceC21908AcS, 0);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C168687uf c168687uf = (C168687uf) ((C131016Ek) interfaceC21908AcS).A01.A01.A00(C168687uf.A04);
        if (c168687uf == null || !c168687uf.A02) {
            return false;
        }
        this.A00.A00.get();
        return true;
    }
}
