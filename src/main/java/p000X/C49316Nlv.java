package p000X;

import android.content.Context;
import com.facebook.fbservice.service.OperationResult;
import java.util.Map;

/* renamed from: X.Nlv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49316Nlv implements C4G0 {
    public Context A00;
    public Map A01;

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws Exception {
        C24750yX.A0G(c1nl, 0);
        AbstractC46914MWc abstractC46914MWc = (AbstractC46914MWc) this.A01.get(c1nl.A06);
        if (abstractC46914MWc == null) {
            throw new Exception("Unknown operation");
        }
        C24750yX.A0C(c1nl.A01);
        return abstractC46914MWc.A00(c1nl);
    }
}
