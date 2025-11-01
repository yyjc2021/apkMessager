package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.6Uo */
/* loaded from: classes4.dex */
public final class C134926Uo {
    public final C273418w A00 = C273518x.A00(16518);

    public static final void A00(EnumC198479Ze enumC198479Ze, FNf fNf, C134926Uo c134926Uo, Long l, String str, String str2, String str3, Map map) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c134926Uo.A00), C18M.A00(1197)), 42);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A08(enumC198479Ze, TraceFieldType.AdhocEventName);
            c56332fO.A08(fNf, "event_type");
            c56332fO.A0C(AbstractC165597oP.A00(16), str);
            c56332fO.A0C("surface_displayed", str2);
            if (str3 != null) {
                c56332fO.A0C("entry_point", str3);
            }
            if (l != null) {
                c56332fO.A0B("recipient_id", l);
            }
            if (map != null) {
                c56332fO.A0F(map);
            }
            c56332fO.Beo();
        }
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 1);
        if (C8VP.A00.A00()) {
            A00(EnumC198479Ze.A08, FNf.TAP, this, null, "", "THREAD_VIEW", str, null);
        }
    }
}
