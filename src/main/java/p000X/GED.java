package p000X;

import android.os.RemoteException;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.Set;

/* loaded from: classes7.dex */
public abstract class GED {
    public int A00;
    public C0NH A01;
    public C105114wV A02;
    public FbSharedPreferences A03;
    public HOL A04;
    public HQN A05;
    public C112895Qz A06;
    public Set A07;
    public InterfaceC12750aj A08;

    public static void A01(GED ged) {
        ged.A07.add(ged.A03());
        if (ged.A00 != Integer.MIN_VALUE) {
            C48c c48cEdit = ged.A03.edit();
            C28051Cd c28051Cd = GPS.A00;
            String str = (String) ged.A08.get();
            if (str == null) {
                str = StrictModeDI.empty;
            }
            c48cEdit.Ck8(C18N.A0S(c28051Cd.A06(str).A06("/"), ged.A03().apiString), ged.A00);
            c48cEdit.commit();
        }
        ged.A04();
    }

    public GKF A02(FbUserSession fbUserSession, GEB geb, String str, int i, long j) throws NumberFormatException {
        GKF gkfA01;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        A07(c2l6A0v);
        c2l6A0v.A0o("initial_titan_sequence_id", j);
        c2l6A0v.A0n("delta_batch_size", this.A05.AjV(fbUserSession));
        c2l6A0v.A0i(this.A06.A01(), "device_params");
        A09(c2l6A0v, str);
        if (i <= 0) {
            this.A01.DBH(C09D.A00("Sync", AbstractC10760Rg.A0V("api_version: ", i)));
        }
        c2l6A0v.A0n("sync_api_version", i);
        A05(fbUserSession, c2l6A0v);
        C81243pv c81243pvCfH = this.A04.CfH();
        try {
            try {
                gkfA01 = C81243pv.A00(geb, c81243pvCfH, "/messenger_sync_create_queue", AbstractC29281Ij.A0E(c2l6A0v.toString()), 3000L);
            } catch (RemoteException e) {
                gkfA01 = GKF.A01(e, c81243pvCfH.A02.now());
            }
            if (gkfA01.A04) {
                A01(this);
            }
            return gkfA01;
        } finally {
            c81243pvCfH.A07();
        }
    }

    public FLP A03() {
        return FLP.PAYMENTS_QUEUE_TYPE;
    }

    public void A04() {
    }

    public void A05(FbUserSession fbUserSession, C2L6 c2l6) {
    }

    public void A06(C2L6 c2l6) {
    }

    public void A07(C2L6 c2l6) {
        c2l6.A0r("queue_type", A03().apiString);
    }

    public void A08(C2L6 c2l6, String str) throws NumberFormatException {
        FEg fEg = (FEg) this;
        if (fEg.A00 != C02P.A0Q) {
            fEg.A09(c2l6, str);
        }
    }

    public void A09(C2L6 c2l6, String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            long j = Long.parseLong(str);
            if (j > 0) {
                c2l6.A0o("entity_fbid", j);
            }
        } catch (NumberFormatException unused) {
            this.A01.DBH(C09D.A00("Sync", AbstractC10760Rg.A0Z("Invalid entity_fbid: ", str)));
        }
    }
}
