package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.HashMap;

/* renamed from: X.2bq */
/* loaded from: classes2.dex */
public final class C54502bq {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;

    public C54502bq(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = C273518x.A00(65570);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65851);
        this.A02 = C273518x.A00(68423);
    }

    public HashMap A00() {
        HashMap map = new HashMap(3);
        this.A00.A00.get();
        map.put("ls_sv", "24768832572773976");
        String strA04 = ((C30841Pv) this.A01.A00.get()).A04(C1QL.A2g);
        if (strA04 == null) {
            strA04 = "";
        }
        map.put("ls_fdid", strA04);
        if (((C21G) this.A02.A00.get()).A02()) {
            map.put("presence_msys_consumption_enabled", ConstantsKt.CAMERA_ID_BACK);
        }
        return map;
    }
}
