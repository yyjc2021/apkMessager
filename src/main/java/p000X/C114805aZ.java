package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import org.json.JSONObject;

/* renamed from: X.5aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114805aZ implements InterfaceC13230bV {
    public static final C114805aZ A00 = new C114805aZ();

    public static C114805aZ A00() {
        return A00;
    }

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A1H;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) {
        ReportFieldString reportFieldString = AbstractC19630oQ.A8z;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        try {
            Class[] clsArrA01 = C5FU.A04.A01();
            long[] jArrA00 = AbstractC95704dx.A00(clsArrA01);
            int i = 0;
            do {
                Class cls = clsArrA01[i];
                if (cls != null && jArrA00[i] <= 500000) {
                    jSONObjectA15.put(cls.getName(), jArrA00[i]);
                }
                i++;
            } while (i < 137);
        } catch (Throwable unused) {
        }
        c19700oY.A0A(reportFieldString, jSONObjectA15.toString());
    }
}
