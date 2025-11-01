package p000X;

import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C060804o implements InterfaceC13230bV {
    public final AbstractC20710qO A00;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0D;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.InterfaceC13230bV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws JSONException {
        AbstractC20710qO abstractC20710qO = this.A00;
        if (abstractC20710qO != null) {
            AbstractC20710qO abstractC20710qO2 = C20800qY.A00;
            HashMap mapA00 = abstractC20710qO.A00();
            if (mapA00.isEmpty()) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : mapA00.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                EnumC20320pd enumC20320pd2 = EnumC20320pd.CRITICAL_REPORT;
                String str3 = enumC20320pd2.prefix;
                if (str.startsWith(str3) || enumC20320pd != enumC20320pd2) {
                    if (!str.startsWith(AbstractC10760Rg.A0Z(str3, "cadm_"))) {
                        EnumC20320pd enumC20320pd3 = EnumC20320pd.LARGE_REPORT;
                        if (str.startsWith(AbstractC10760Rg.A0Z(enumC20320pd3.prefix, "cadm_"))) {
                            try {
                                jSONObject.put(str.replaceFirst(str3, "").replaceFirst(EnumC20320pd.LARGE_REPORT.prefix, "").replaceFirst("cadm_", ""), str2);
                            } catch (JSONException e) {
                                AbstractC23000uN.A00().C3q(AbstractC19750od.A00(C0RG.A0D), e, null);
                            }
                        } else {
                            c19700oY.A0C(str.replaceFirst(str3, "").replaceFirst(enumC20320pd3.prefix, "").replaceFirst("cadm_", ""), str2);
                        }
                    }
                }
            }
            c19700oY.A0A(AbstractC19630oQ.A5f, jSONObject.toString());
        }
    }

    public C060804o(AbstractC20710qO abstractC20710qO) {
        this.A00 = abstractC20710qO;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}
