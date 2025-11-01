package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.2AU */
/* loaded from: classes2.dex */
public final class C2AU {
    public final FbUserSession A00;

    public C2AU(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public final boolean A00(int i, int i2) {
        return i > ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239776903638L)) - ((i2 - 1) * ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777624537L)));
    }

    public final boolean A01(ThreadKey threadKey) {
        C4A5 c4a5A03;
        long j;
        if (threadKey.A15()) {
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764801440582L) || ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764802095948L);
        }
        if (!threadKey.A1H()) {
            if (!threadKey.A1R()) {
                return false;
            }
            c4a5A03 = C1CO.A03();
            j = ((MobileConfigUnsafeContext) c4a5A03).Ac4(72339764799998789L) ? 72339764801702727L : 72339764802227021L;
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764802030411L);
        }
        c4a5A03 = C1CO.A03();
        if (!((MobileConfigUnsafeContext) c4a5A03).Ac4(j)) {
            return false;
        }
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764802030411L);
    }

    public final boolean A02(ThreadKey threadKey, Capabilities capabilities, long j, boolean z) {
        if (A03(threadKey, capabilities, j, z, false)) {
            return C18N.A1V(C1DO.A09, C1CO.A03(), threadKey.A15() ? 72339764802554704L : 72339764801899337L);
        }
        return false;
    }

    public final boolean A03(ThreadKey threadKey, Capabilities capabilities, long j, boolean z, boolean z2) {
        if (z) {
            return false;
        }
        if (C065606s.A07(C06q.A08, AbstractC065506r.A03(C06q.A05, j)) < ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621239777821146L)) {
            return false;
        }
        if (!z2 && (capabilities == null || !capabilities.A00(256))) {
            return false;
        }
        if (!A01(threadKey)) {
            if (threadKey.A1H()) {
                return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339764801702727L);
            }
            if (!threadKey.A1R()) {
                return false;
            }
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
            if (!mobileConfigUnsafeContext.Ac4(72339764799998789L) && !mobileConfigUnsafeContext.Ac4(72339764802227021L)) {
                return false;
            }
        }
        return true;
    }
}
