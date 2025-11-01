package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.zero.sdk.fb4a.statusupdate.notifyserver.NotifyServerUserAckedParams;

/* loaded from: classes9.dex */
public final class O1G implements U8a {
    public C48066Mt0 A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNI) {
            C48066Mt0 c48066Mt0 = this.A00;
            TG0 tg0 = ((SNI) abstractC57240SjS).A00;
            C47991Mrg c47991Mrg = new C47991Mrg(u8u, this);
            C1BN.A0G(AbstractC272018e.A05(65552));
            Nj2 nj2 = (Nj2) c48066Mt0.A02.get();
            String str = tg0.A02;
            NotifyServerUserAckedParams notifyServerUserAckedParams = new NotifyServerUserAckedParams();
            notifyServerUserAckedParams.A00 = str;
            Bundle bundleA07 = ECG.A07();
            bundleA07.putParcelable("notifyServerUserAckedParams", notifyServerUserAckedParams);
            FbUserSession fbUserSessionA0A = AbstractC44810L6p.A0A(AbstractC272018e.A05(65552));
            String strA00 = C18M.A00(512);
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA07, fbUserSessionA0A, CallerContext.A06(Nj2.class), (BlueServiceOperationFactory) nj2.A00.get(), strA00, -191782956), true);
            C1E6.A0C(c48066Mt0.A01, new C49924O4j(c48066Mt0, c47991Mrg, str, 4), c1ezA00);
        }
    }
}
