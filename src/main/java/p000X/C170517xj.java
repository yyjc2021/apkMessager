package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.List;

/* renamed from: X.7xj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170517xj implements InterfaceC44631Kzp {
    public final FbUserSession A00;
    public final ThreadKey A01;
    public final HeterogeneousMap A02;

    public C170517xj(FbUserSession fbUserSession, ThreadKey threadKey, HeterogeneousMap heterogeneousMap) {
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = heterogeneousMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    @Override // p000X.InterfaceC44631Kzp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZY(InterfaceC21908AcS interfaceC21908AcS, int i) {
        boolean z;
        C186398pv c186398pv;
        List list;
        C24750yX.A0G(interfaceC21908AcS, 0);
        C34781ei c34781ei = (C34781ei) C272118f.A01(67762);
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
        HeterogeneousMap heterogeneousMap = c131016Ek.A01.A01;
        C142746ly c142746ly = (C142746ly) heterogeneousMap.A00(C142746ly.A01);
        C142756lz c142756lz = (C142756lz) heterogeneousMap.A00(C142756lz.A01);
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) this.A02.A00(ThreadViewAiBotParamsMetadata.A10);
        Long l = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A06 : null;
        if (l != null) {
            z = l.longValue() > ((AbstractC187088rA) interfaceC164647mX).A01;
        }
        if (C34781ei.A01().A00() == C0RG.A01 && c34781ei.A1J(this.A00, this.A01)) {
            if (C24750yX.areEqual(c142746ly != null ? c142746ly.A00 : null, interfaceC164647mX) && C6EI.A0A(interfaceC164647mX) && c142756lz != null && (c186398pv = c142756lz.A00) != null && (list = (List) c186398pv.A00) != null && AbstractC165607oQ.A1b(list) && i == 0 && !z) {
                return true;
            }
        }
        return false;
    }
}
