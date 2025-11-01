package p000X;

import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.Gir */
/* loaded from: classes7.dex */
public final class C34999Gir implements C4A8 {
    public C0Js A00;
    public GLS A01;
    public GLJ A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07 = EnumC32463FLf.A0E.analyticsName;
    public String A08;
    public boolean A09;
    public boolean A0A;

    public static final BroadcastFlowMnetItem A00(C35000Gis c35000Gis, String str, String str2, String str3, String str4, String str5, String str6, boolean z) throws NumberFormatException {
        String str7 = str2;
        String str8 = str;
        C18O.A1N(c35000Gis, 0, str5);
        int i = c35000Gis.A00;
        long j = Long.parseLong(c35000Gis.A06);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (str8 == null) {
            str8 = "bcfSessionId";
        }
        if (str7 == null) {
            str7 = "querySessionId";
        }
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.put(Long.valueOf(j), EnumC1079154t.FACEBOOK);
        return new BroadcastFlowMnetItem(null, z ? FO6.CREATE_GROUP_QUERY_STATE : FO6.CREATE_GROUP_NULL_STATE, AbstractC93744aC.A0R(builderA15), null, null, null, null, null, str8, str4, str3, null, str7, c35000Gis.A07, null, null, null, null, str5, str6, null, c35000Gis.A08, null, hashSetA0x, i, 0, i, c35000Gis.A02, j);
    }

    @Override // p000X.C4A8
    public void Bhh(List list) {
    }

    @Override // p000X.C4A8
    public void Bm2(C51802Rf c51802Rf) throws NumberFormatException {
        InterfaceC88884Cl interfaceC88884Cl;
        if (this.A01 == null || this.A00 == null || (interfaceC88884Cl = c51802Rf.A05) == null) {
            return;
        }
        BroadcastFlowMnetItem broadcastFlowMnetItemA00 = A00((C35000Gis) interfaceC88884Cl, this.A06, this.A05, this.A04, this.A03, this.A07, this.A08, this.A09);
        GLS gls = this.A01;
        String strA00 = AbstractC33349Fo4.A00(broadcastFlowMnetItemA00);
        Long lValueOf = Long.valueOf(this.A00.now());
        Integer numA0r = AbstractC22354AkF.A0r();
        gls.A04(numA0r, numA0r, lValueOf, broadcastFlowMnetItemA00, strA00);
    }

    @Override // p000X.C4A8
    public void Bm4(C51802Rf c51802Rf) throws NumberFormatException {
        InterfaceC88884Cl interfaceC88884Cl;
        if (this.A01 == null || this.A00 == null || (interfaceC88884Cl = c51802Rf.A05) == null) {
            return;
        }
        BroadcastFlowMnetItem broadcastFlowMnetItemA00 = A00((C35000Gis) interfaceC88884Cl, this.A06, this.A05, this.A04, this.A03, this.A07, this.A08, this.A09);
        this.A01.A01(Long.valueOf(this.A00.now()), broadcastFlowMnetItemA00, AbstractC33349Fo4.A00(broadcastFlowMnetItemA00));
    }

    @Override // p000X.C4A8
    public void D0Q(boolean z) {
        this.A0A = z;
    }

    @Override // p000X.C4A8
    public void DII(AnonymousClass033 anonymousClass033, boolean z) {
        C4M3 c4m3;
        if (z != this.A0A) {
            this.A0A = z;
            GLJ glj = this.A02;
            if (glj == null || z || (c4m3 = glj.A0A) == null) {
                return;
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            int iA01 = anonymousClass033.A01();
            for (int i = 0; i < iA01; i++) {
                C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A05(i);
                if (c51802Rf != null && c51802Rf.A05 != null) {
                    arrayListA0t.add(c51802Rf);
                }
            }
            c4m3.Bhg(arrayListA0t);
        }
    }
}
