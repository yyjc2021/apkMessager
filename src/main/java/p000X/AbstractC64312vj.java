package p000X;

import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64312vj implements InterfaceC883849v {
    public C1HD A00;
    public final C2O5 A01;
    public final C32411Zu A02;

    public AbstractC64312vj(C1HD c1hd, C32411Zu c32411Zu) {
        C18P.A1I(c32411Zu, c1hd);
        this.A02 = c32411Zu;
        this.A00 = c1hd;
        this.A01 = c32411Zu.A01("max_size");
    }

    public final void A01(C63422tx c63422tx, File file, long j) throws JSONException, IOException {
        try {
            String strA00 = C1SX.A00(file);
            JSONObject jSONObjectDF8 = c63422tx.DF8();
            if (((C1S6) c63422tx.A00).A03) {
                if (j < 0) {
                    j = this.A01.A01(strA00).optLong("last_measured_size", -1L);
                }
                jSONObjectDF8.put("last_measured_size", j);
            }
            this.A01.A02(strA00, jSONObjectDF8);
        } catch (JSONException unused) {
        }
    }

    public long A02(C63422tx c63422tx, String str) throws JSONException, IOException {
        C1S6 c1s6 = (C1S6) c63422tx.A00;
        C32411Zu c32411Zu = this.A02;
        long j = c32411Zu.A04() ? c1s6.A01 : c1s6.A00;
        if (j > 0) {
            File fileA0G = AnonymousClass001.A0G(str);
            long j2 = C5PK.A01(fileA0G).A02;
            if (c1s6.A03) {
                A01(c63422tx, fileA0G, j2);
                if (j2 > j) {
                    return -j2;
                }
            } else if (j2 > j) {
                c32411Zu.A05(fileA0G);
                this.A01.A00.Co2(str);
                fileA0G.mkdirs();
                return j2;
            }
        }
        return 0L;
    }
}
