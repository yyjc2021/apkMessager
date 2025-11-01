package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.FdH */
/* loaded from: classes7.dex */
public final class C32847FdH {
    public C273418w A00;

    public final SettableFuture A00(C4KG c4kg, C32268F8t c32268F8t, int i) {
        C24750yX.A0G(c4kg, 2);
        C479529d c479529d = new C479529d();
        if (AbstractC22357AkI.A0p(c32268F8t, i) == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKeyA00 = C2M7.A00(null, Integer.valueOf(c32268F8t.mResultSet.getInteger(i, 0)), AbstractC22357AkI.A0t(c32268F8t, i));
        ((C475527g) C273418w.A0D(this.A00)).A07(new Gn8(threadKeyA00, c4kg, this, c479529d, c32268F8t, i), AbstractC93734aB.A0y(ECG.A0o(c32268F8t.mResultSet, i, 5)));
        return c479529d.A00;
    }
}
