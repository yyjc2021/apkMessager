package p000X;

import android.content.Context;
import com.facebook.fbservice.service.OperationResult;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Nlz implements C4G0 {
    public Context A00;
    public C49453NoZ A01;

    public static final Nlz A00(Object obj) {
        Nlz nlz = new Nlz();
        nlz.A01 = (C49453NoZ) AbstractC272018e.A05(100892);
        nlz.A00 = (Context) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nlz;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) {
        if (!C18M.A00(334).equals(c1nl.A06)) {
            throw AnonymousClass001.A0T("Unknown type");
        }
        return OperationResult.A05(AbstractC44812L6r.A0W().A05(c1nl.A02, this.A01, null, c1nl));
    }
}
