package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.stash.core.Stash;

/* renamed from: X.7qj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C166727qj implements InterfaceC30162EAw {
    public final C166737qk A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C78O A03;
    public final ThreadKey A04;
    public final C130046Ad A05;
    public final boolean A06;

    public C166727qj(Context context, FbUserSession fbUserSession, C78O c78o, ThreadKey threadKey, C130046Ad c130046Ad) {
        C24750yX.A0G(c130046Ad, 3);
        C24750yX.A0G(c78o, 4);
        this.A04 = threadKey;
        this.A02 = fbUserSession;
        this.A05 = c130046Ad;
        this.A03 = c78o;
        this.A01 = context;
        this.A00 = (C166737qk) C1C7.A02(null, fbUserSession, 68534);
        this.A06 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341736190451292L);
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ Float AMW() {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
        return null;
    }

    @Override // p000X.InterfaceC30162EAw
    public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
        return 2132026757;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    @Override // p000X.InterfaceC30162EAw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
        Long lA03;
        C24750yX.A0G(interfaceC21908AcS, 0);
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        if (C6EI.A09(interfaceC164647mX) && (lA03 = C6EI.A03(interfaceC164647mX)) != null) {
            long jLongValue = lA03.longValue();
            FbUserSession fbUserSession = this.A02;
            ThreadKey threadKey = this.A04;
            Context context = this.A01;
            if (!AbstractC31971Xk.A00(context)) {
                boolean z = AbstractC40721qH.A00(context);
                if (C78O.A00(fbUserSession, threadKey, false, z, false, false)) {
                    C130046Ad c130046Ad = this.A05;
                    if (C18N.A1V(C1DO.A09, C1CO.A03(), 72341736190385755L)) {
                        if (this.A06) {
                            ((Stash) this.A00.A01.getValue()).read(String.valueOf(jLongValue));
                        } else if (c130046Ad.A00(threadKey)) {
                            if (((Stash) this.A00.A01.getValue()).read(String.valueOf(jLongValue)) != null) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC30162EAw
    public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }

    @Override // p000X.InterfaceC30162EAw
    public /* synthetic */ boolean D9B() {
        return true;
    }
}
