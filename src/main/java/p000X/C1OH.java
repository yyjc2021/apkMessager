package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.1OH */
/* loaded from: classes2.dex */
public final class C1OH {
    public final C273418w A02 = C273518x.A00(131091);
    public final C30301Nb A03 = (C30301Nb) C272118f.A01(67424);
    public final C273418w A00 = C273518x.A00(98397);
    public final C273418w A01 = C273518x.A00(68545);

    public static final InterfaceC90164Io A00(C1OH c1oh) {
        return (InterfaceC90164Io) c1oh.A02.A00.get();
    }

    public final boolean A01() {
        return ((MobileConfigUnsafeContext) A00(this)).Ac4(36321696610863115L) || C18N.A1X(A00(this), 36321696610928652L);
    }

    public final boolean A02(ThreadKey threadKey) {
        return (!((MobileConfigUnsafeContext) A00(this)).Ac4(36321803982882984L) || ((MobileConfigUnsafeContext) A00(this)).Ac4(36320695881777894L) || ((AbstractC90794Lp) this.A00.A00.get()).A0T() || threadKey.A1D()) ? false : true;
    }
}
