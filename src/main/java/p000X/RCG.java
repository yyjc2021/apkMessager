package p000X;

import android.net.Uri;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RCG implements InterfaceC55943Rsu {
    public C51316OqH A00;
    public C104044tm A01;
    public InterfaceC55736Rnb A02;
    public InterfaceC55942Rst A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    private final void A00(InterfaceC55827RqN interfaceC55827RqN, String str, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(this.A00.A0F);
        mapA0w.putAll(C54085QoJ.A01(this.A02, null, this.A04));
        if (map != null) {
            try {
                mapA0w.putAll(map);
            } catch (RuntimeException | URISyntaxException e) {
                Map mapEmptyMap = Collections.emptyMap();
                C24750yX.A0C(mapEmptyMap);
                interfaceC55827RqN.C4m(e, mapEmptyMap, 0, false);
                return;
            }
        }
        C104044tm c104044tm = this.A01;
        EnumC52156Pdg enumC52156Pdg = EnumC52156Pdg.A03;
        C51316OqH c51316OqH = this.A00;
        String strA0Z = c51316OqH.A0B;
        if (strA0Z == null || strA0Z.length() == 0) {
            strA0Z = AbstractC10760Rg.A0Z("rupload.", "facebook.com");
        }
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderEncodedAuthority = builder.scheme("https").encodedAuthority(strA0Z);
        String str2 = c51316OqH.A09;
        if (str2 == null) {
            str2 = c51316OqH.A03.uriPathElement;
        }
        builderEncodedAuthority.appendPath(str2).appendPath(UUID.randomUUID().toString()).appendQueryParameter("segmented", "true").appendQueryParameter("phase", str);
        String str3 = c51316OqH.A0D;
        if (str3 != null && str3.length() != 0) {
            builder.appendQueryParameter("target", str3);
        }
        URI uri = new URI(AbstractC44811L6q.A0U(builder));
        C51734Ozc c51734Ozc = new C51734Ozc();
        c51734Ozc.A00 = interfaceC55827RqN;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c104044tm.A00(c51734Ozc, enumC52156Pdg, null, uri, mapA0w);
    }

    @Override // p000X.InterfaceC55943Rsu
    public InterfaceC55942Rst BAJ() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55943Rsu
    public void Cut(C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN) {
        if (this.A05) {
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            interfaceC55827RqN.Bwl("", 0, mapEmptyMap);
        } else {
            try {
                A00(interfaceC55827RqN, "cancel", this.A03.Adt(c52402Pmi));
            } catch (JSONException e) {
                Map mapEmptyMap2 = Collections.emptyMap();
                C24750yX.A0C(mapEmptyMap2);
                interfaceC55827RqN.C4m(e, mapEmptyMap2, 0, false);
            }
        }
    }

    @Override // p000X.InterfaceC55943Rsu
    public void Cv0(C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN) {
        if (this.A06) {
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            interfaceC55827RqN.Bwl("", 0, mapEmptyMap);
        } else {
            try {
                A00(interfaceC55827RqN, "end", this.A03.AmG(c52402Pmi));
            } catch (JSONException e) {
                Map mapEmptyMap2 = Collections.emptyMap();
                C24750yX.A0C(mapEmptyMap2);
                interfaceC55827RqN.C4m(e, mapEmptyMap2, 0, false);
            }
        }
    }

    @Override // p000X.InterfaceC55943Rsu
    public void CvU(C53928Qj7 c53928Qj7, C52402Pmi c52402Pmi, InterfaceC55827RqN interfaceC55827RqN, C53769Qah c53769Qah) {
        if (c53928Qj7 == null) {
            Map mapEmptyMap = Collections.emptyMap();
            C24750yX.A0C(mapEmptyMap);
            interfaceC55827RqN.Bwl("", 0, mapEmptyMap);
        } else {
            int i = c53928Qj7.A00;
            Map mapEmptyMap2 = c53928Qj7.A0A;
            if (mapEmptyMap2 == null) {
                mapEmptyMap2 = Collections.emptyMap();
                C24750yX.A0C(mapEmptyMap2);
            }
            interfaceC55827RqN.Bwl("", i, mapEmptyMap2);
        }
    }

    @Override // p000X.InterfaceC55943Rsu
    public void CvY(C53733QZw c53733QZw, C54044Qmv c54044Qmv, InterfaceC55827RqN interfaceC55827RqN) {
        if (!this.A07) {
            A00(interfaceC55827RqN, "start", this.A03.BFG(c53733QZw, c54044Qmv));
            return;
        }
        Map mapEmptyMap = Collections.emptyMap();
        C24750yX.A0C(mapEmptyMap);
        interfaceC55827RqN.Bwl("", 0, mapEmptyMap);
    }
}
