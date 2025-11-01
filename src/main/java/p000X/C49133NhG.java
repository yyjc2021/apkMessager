package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.NhG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49133NhG implements OTK {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Mm3 A01;
    public final /* synthetic */ LVK A02;
    public final /* synthetic */ Map A03;

    public C49133NhG(FbUserSession fbUserSession, Mm3 mm3, LVK lvk, Map map) {
        this.A00 = fbUserSession;
        this.A02 = lvk;
        this.A01 = mm3;
        this.A03 = map;
    }

    @Override // p000X.OTK
    public void C5l(File file) {
        if (file != null) {
            this.A03.put("html_source_uri", file.getCanonicalPath());
        }
        if (!C18N.A1X(C1CO.A08(), 36314614208602723L)) {
            Mm3 mm3 = this.A01;
            Map map = this.A03;
            C49082NgD c49082NgD = mm3.A00;
            c49082NgD.A01.A07(c49082NgD.A00, map);
            return;
        }
        LVK lvk = this.A02;
        MWN mwn = lvk.A0B;
        Integer num = C0RG.A00;
        Integer num2 = C0RG.A01;
        Context contextA03 = lvk.A03();
        C49055Nfl c49055Nfl = new C49055Nfl();
        c49055Nfl.A00 = contextA03;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mwn.A00(new C49038NfU(this.A01, this.A03), c49055Nfl, num, num2);
    }
}
