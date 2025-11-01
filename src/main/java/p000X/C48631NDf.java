package p000X;

import com.facebook.graphservice.interfaces.GraphQLService;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.NDf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48631NDf {
    public GraphQLService.OperationCallbacks A00;
    public final AtomicReference A05 = new AtomicReference();
    public final AtomicReference A04 = new AtomicReference();
    public final C0M4 A02 = AbstractC44811L6q.A0D();
    public final C0M4 A03 = C271918d.A00(132707);
    public EnumC46569MFw A01 = EnumC46569MFw.INITIAL_STATE;

    public static void A00(EnumC46569MFw enumC46569MFw, C48631NDf c48631NDf, Throwable th) {
        synchronized (c48631NDf) {
            c48631NDf.A01 = enumC46569MFw;
        }
        MSD msd = (MSD) c48631NDf.A05.get();
        if (msd != null) {
            synchronized (msd) {
                if (enumC46569MFw == msd.A01 && th == msd.A02) {
                    return;
                }
                C44101wk c44101wk = msd.A00;
                if (c44101wk == null || c44101wk.A0V() == null) {
                    return;
                }
                c44101wk.A0T(new C52122Sr(new Object[]{enumC46569MFw, th}, 0), "updateState:BaseInternalPaginableListSection.updateState");
            }
        }
    }
}
