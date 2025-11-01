package p000X;

import java.util.List;
import org.json.JSONException;

/* renamed from: X.KFe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42635KFe implements OWw {
    public final /* synthetic */ MJ1 A00;
    public final /* synthetic */ C38903Ic9 A01;
    public final /* synthetic */ L02 A02;
    public final /* synthetic */ L02 A03;
    public final /* synthetic */ C118825ig A04;
    public final /* synthetic */ String A05;

    public C42635KFe(MJ1 mj1, C38903Ic9 c38903Ic9, L02 l02, L02 l022, C118825ig c118825ig, String str) {
        this.A01 = c38903Ic9;
        this.A02 = l02;
        this.A04 = c118825ig;
        this.A00 = mj1;
        this.A05 = str;
        this.A03 = l022;
    }

    @Override // p000X.OWw
    public void CXz(N2X n2x) throws JSONException {
        C41911Jra c41911Jra;
        NP2 np2;
        L02 l02A00;
        String str;
        C38903Ic9 c38903Ic9 = this.A01;
        NH0 nh0 = c38903Ic9.A03;
        if (nh0 == null || (c41911Jra = c38903Ic9.A04) == null || (np2 = c38903Ic9.A01) == null || c38903Ic9.A02 == null) {
            return;
        }
        String str2 = n2x.A07;
        if (str2 != null && (str = nh0.A0G) != null && str2.equals(str)) {
            C38903Ic9.A01(c38903Ic9, this.A02, this.A04);
            np2.A0J("context_create_error", "Error changing to same context in NT Context Create Action");
        }
        C118825ig c118825ig = this.A04;
        c41911Jra.A03(AbstractC36939Hfp.A00(c118825ig));
        N00 n00 = new N00();
        n00.A00(this.A00);
        n00.A01 = this.A05;
        nh0.A0B = new N36(n00);
        String str3 = n2x.A07;
        nh0.A08(str3);
        nh0.A0D = Integer.valueOf(n2x.A00);
        nh0.A0F = n2x.A06;
        L02 l02 = this.A03;
        if (l02 == null) {
            C38903Ic9.A01(c38903Ic9, l02, c118825ig);
        } else {
            int iBGX = l02.BGX();
            if (iBGX == 50595) {
                l02A00 = C38903Ic9.A00(c38903Ic9, l02, str3);
            } else {
                if (iBGX == 40) {
                    List listAeZ = l02.AeZ(32);
                    C24750yX.A0C(listAeZ);
                    InterfaceC44369KvX interfaceC44369KvXACq = l02.ACq();
                    int size = listAeZ.size();
                    for (int i = 0; i < size; i++) {
                        L02 l02A15 = AbstractC36435HSq.A15(listAeZ, i);
                        if (l02A15 != null && l02A15.BGX() == 50595) {
                            listAeZ.set(i, C38903Ic9.A00(c38903Ic9, AbstractC36435HSq.A15(listAeZ, i), str3));
                        }
                    }
                    interfaceC44369KvXACq.put(32, listAeZ);
                    l02A00 = (C42731KJe) interfaceC44369KvXACq;
                }
                C38903Ic9.A01(c38903Ic9, l02, c118825ig);
            }
            C38903Ic9.A01(c38903Ic9, l02A00, c118825ig);
        }
        np2.A0F(MI4.A0B);
    }

    @Override // p000X.OWw
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C38903Ic9 c38903Ic9 = this.A01;
        C38903Ic9.A01(c38903Ic9, this.A02, this.A04);
        NP2 np2 = c38903Ic9.A01;
        if (np2 != null) {
            np2.A0L("context_create_error", "Error making network request to create a new IG context token in NT Context Create Action", th);
        }
    }
}
