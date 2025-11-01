package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Collection;
import java.util.List;

/* renamed from: X.Gqk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35363Gqk implements HSX {
    public FbUserSession A00;
    public C35310Gps A01;
    public C41321rL A02;
    public G65 A03;
    public G8Y A04;
    public C35312Gpu A05;
    public FY0 A06;
    public C35349GqW A07;
    public String A08;
    public boolean A09;
    public BTQ A0A;

    public void A00(BTQ btq) {
        C24750yX.A0G(btq, 0);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) btq.A01);
        G65 g65 = (G65) btq.A00;
        if (this.A04.A00(g65.A05)) {
            return;
        }
        this.A01.A00(!g65.A0A, g65.A0E);
        this.A0A = btq;
        C35349GqW c35349GqW = this.A07;
        C24750yX.A0F(immutableListCopyOf);
        c35349GqW.Cq4(g65, immutableListCopyOf);
    }

    @Override // p000X.HSX
    public boolean AuY() {
        G65 g65;
        BTQ btq = this.A0A;
        return btq != null && (g65 = (G65) btq.A00) != null && g65.A0E && C18N.A1X(C1CO.A05(this.A00), 72342165686722912L);
    }

    @Override // p000X.HSX
    public void Br0() {
        C30233EEf.A03((C30233EEf) C273418w.A0D(this.A06.A01), (short) 615);
    }

    @Override // p000X.HSX
    public void CBN(String str, int i) {
        BTQ btq;
        Integer num;
        G65 g65 = this.A03;
        if (g65 == null || (btq = this.A0A) == null || this.A04.A00(str) || ((List) btq.A01).size() - i >= C18N.A08(C1CO.A05(this.A00), 72623640663295418L)) {
            return;
        }
        C35312Gpu c35312Gpu = this.A05;
        if (g65.A05 == null || !g65.A0B || (num = c35312Gpu.A01.A02) == C0RG.A00 || num == C0RG.A0j) {
            return;
        }
        C35312Gpu.A01(g65, c35312Gpu, C0RG.A01);
    }

    @Override // p000X.HSX
    public void Ckc() {
    }

    @Override // p000X.InterfaceC36274HMa
    public void CzR(Long l) {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b1 A[FALL_THROUGH] */
    @Override // p000X.HSX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void D03(String str, String str2, List list, int i, boolean z) {
        Integer num;
        if (str == null || AbstractC18130li.A0Q(str)) {
            return;
        }
        String strA0r = AbstractC93744aC.A0r(str);
        this.A07.A00 = i == AbstractC33070FjS.A00(C0RG.A09) ? FN5.A0S : i == AbstractC33070FjS.A00(C0RG.A06) ? FN5.A05 : i == AbstractC33070FjS.A00(C0RG.A08) ? FN5.A0O : i == AbstractC33070FjS.A00(C0RG.A07) ? FN5.A0M : i == AbstractC33070FjS.A00(C0RG.A0D) ? FN5.A0J : FN5.A04;
        this.A04.A00.set(strA0r);
        this.A01.A00(true, false);
        G65 g65 = new G65();
        g65.A06 = str2;
        g65.A05 = strA0r;
        g65.A00 = i;
        g65.A07 = "UNIVERSAL";
        g65.A08 = list;
        boolean z2 = this.A09;
        String str3 = this.A08;
        g65.A0F = z2;
        g65.A03 = str3;
        g65.A09 = this.A02.A05();
        g65.A01 = this.A04;
        this.A03 = g65;
        C35312Gpu c35312Gpu = this.A05;
        String str4 = g65.A05;
        if (str4 != null) {
            FY0 fy0 = (FY0) C273418w.A0D(c35312Gpu.A07);
            ((C30233EEf) C273418w.A0D(fy0.A01)).A0B(str4, AbstractC34258GFc.A00(g65.A00), false);
            String str5 = g65.A06;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = g65.A04;
            C24750yX.A0C(str6);
            int length = str4.length();
            String str7 = g65.A07;
            C24750yX.A0C(str7);
            ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A0p;
            C17700kr c17700kr = C17700kr.A00;
            ((C48212Al) C273418w.A0D(fy0.A02)).A01(new C31768EsK(clientDataSourceIdentifier, str5, str6, str7, c17700kr, length, 0, false), "search started");
            EMV emv = C35312Gpu.A0G;
            c35312Gpu.A01 = emv;
            c35312Gpu.A02 = emv;
            if (g65.A08 == null || !(!r0.isEmpty())) {
                boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(c35312Gpu.A06), 72342165686067545L);
                boolean zA1X2 = C18N.A1X(C1CO.A03(), 72342165686460766L);
                if (zA1X && zA1X2) {
                    F3U f3u = c35312Gpu.A09;
                    String str8 = g65.A05;
                    C122825qL c122825qL = f3u.A0A;
                    if (c122825qL != null && str8 != null) {
                        int iA00 = g65.A00;
                        if (iA00 == -1) {
                            iA00 = f3u.A05.A00();
                        }
                        switch (iA00) {
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            default:
                                if (c122825qL.A00(f3u.A00, str8).size() >= 20) {
                                    num = C0RG.A00;
                                    break;
                                }
                            case 30:
                            case 31:
                            case 32:
                            case 34:
                                break;
                        }
                    }
                } else {
                    C0WC c0wc = c35312Gpu.A0C;
                    while (!c0wc.AH4(c0wc.getValue(), new BTQ(g65, (List) c17700kr, (List) c17700kr))) {
                    }
                    num = C0RG.A0C;
                }
            }
            C35312Gpu.A01(g65, c35312Gpu, num);
        }
    }

    @Override // p000X.InterfaceC36275HMb
    public void D4X(String str) {
        C35312Gpu c35312Gpu = this.A05;
        c35312Gpu.A09.D4X(str);
        c35312Gpu.A0A.D4X(str);
    }

    @Override // p000X.HSX
    public void D4g(boolean z, String str) {
        this.A09 = z;
        this.A08 = str;
    }

    @Override // p000X.HSX
    public void D5w() {
    }
}
