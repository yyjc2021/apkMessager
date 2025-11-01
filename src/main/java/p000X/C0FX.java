package p000X;

import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0FX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FX extends Exception {
    public C0H5 appIdentity;
    public Map trustBoundaryResults;

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.trustBoundaryResults.isEmpty()) {
            return super.getMessage();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append("App ");
        sbA0k2.append(this.appIdentity);
        sbA0k.append(AnonymousClass001.A0e(" failed all TrustBoundary checks:\n", sbA0k2));
        Iterator itA12 = AnonymousClass001.A12(this.trustBoundaryResults);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            sbA0k.append(AbstractC10760Rg.A0y("\tFailed ", AbstractC069208n.A01(((C08O) ((InterfaceC09800Mt) entryA13.getKey())).A00), " check: ", ((C19100nV) entryA13.getValue()).A00, '\n'));
        }
        return sbA0k.toString();
    }
}
