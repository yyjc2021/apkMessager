package p000X;

import android.content.Context;
import android.os.Handler;
import android.util.Log;

/* renamed from: X.O3q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49908O3q implements OVV {
    public Context A00;
    public Handler A01;
    public MTB A02;
    public C48126MuE A03;

    @Override // p000X.OVV
    public final AnonymousClass416 AZW() {
        C48126MuE c48126MuE = this.A03;
        String packageName = this.A00.getPackageName();
        NG8 ng8 = c48126MuE.A01;
        if (ng8 != null) {
            C48126MuE.A05.A01("requestUpdateInfo(%s)", packageName);
            AnonymousClass415 anonymousClass415 = new AnonymousClass415();
            C46519MDa c46519MDa = new C46519MDa(anonymousClass415, anonymousClass415, c48126MuE);
            ng8.A01().post(new C46520MDb(((O9K) c46519MDa).A00, anonymousClass415, c46519MDa, ng8));
            return anonymousClass415.A00;
        }
        C48644NEd c48644NEd = C48126MuE.A05;
        Object[] objArrA1Z = AnonymousClass001.A1Z(-9);
        String strA00 = C18M.A00(520);
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", C48644NEd.A00(c48644NEd.A00, strA00, objArrA1Z));
        }
        M80 m80 = new M80(-9);
        AnonymousClass416 anonymousClass416 = new AnonymousClass416();
        anonymousClass416.A0C(m80);
        return anonymousClass416;
    }
}
