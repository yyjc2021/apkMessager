package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class RA2 implements InterfaceC55818RqE {
    public final Map A00 = AnonymousClass001.A0w();

    @Override // p000X.InterfaceC55818RqE
    public void ATE(String str, Integer num, String str2) {
        C52683Prb c52683Prb;
        StringBuilder sbA0o = AnonymousClass001.A0o(str);
        if (str2 != null) {
            sbA0o.append(":");
            sbA0o.append(str2);
        }
        if (num != null) {
            sbA0o.append(":");
            sbA0o.append(num.intValue());
        }
        String strA03 = C24750yX.A03(sbA0o);
        Map map = this.A00;
        if (map.containsKey(strA03)) {
            c52683Prb = (C52683Prb) map.get(strA03);
            if (c52683Prb == null) {
                return;
            }
        } else {
            EnumC52164Pdu enumC52164Pdu = EnumC52164Pdu.A03;
            c52683Prb = new C52683Prb();
            c52683Prb.A03 = enumC52164Pdu;
            c52683Prb.A06 = str;
            c52683Prb.A04 = num;
            c52683Prb.A05 = str2;
            c52683Prb.A01 = -1.0f;
            c52683Prb.A00 = -1.0f;
            map.put(strA03, c52683Prb);
        }
        c52683Prb.A02++;
    }

    @Override // p000X.InterfaceC55818RqE
    public void BpW(float f, float f2) {
        C52683Prb c52683Prb;
        Map map = this.A00;
        if (map.containsKey("ASPECT_RATIO_MISMATCH")) {
            c52683Prb = (C52683Prb) map.get("ASPECT_RATIO_MISMATCH");
            if (c52683Prb == null) {
                return;
            }
        } else {
            EnumC52164Pdu enumC52164Pdu = EnumC52164Pdu.A02;
            c52683Prb = new C52683Prb();
            c52683Prb.A03 = enumC52164Pdu;
            c52683Prb.A06 = RA7.__redex_internal_original_name;
            c52683Prb.A04 = null;
            c52683Prb.A05 = null;
            c52683Prb.A01 = -1.0f;
            c52683Prb.A00 = -1.0f;
            c52683Prb.A01 = f;
            c52683Prb.A00 = f2;
            map.put("ASPECT_RATIO_MISMATCH", c52683Prb);
        }
        c52683Prb.A02++;
    }
}
