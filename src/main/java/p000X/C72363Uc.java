package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.common.util.CarrierAndSimMccMnc;
import com.facebook.zero.protocol.params.FetchZeroTokenRequestParams;

/* renamed from: X.3Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72363Uc implements U8a {
    public C3IV A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOQ) {
            SOQ soq = (SOQ) abstractC57240SjS;
            C3IV c3iv = this.A00;
            C1O2 c1o2 = soq.A00;
            String str = soq.A01;
            String str2 = soq.A02;
            C3I2 c3i2 = new C3I2(u8u, soq, this);
            FbUserSession fbUserSessionA01 = C1BN.A01();
            String strA0H = ((C41771sF) c3iv.A02.get()).A0H();
            C5H9 c5h9 = (C5H9) c3iv.A00.get();
            C0M4 c0m4 = c3iv.A03;
            CarrierAndSimMccMnc carrierAndSimMccMncA00 = ((C57422hk) c0m4.get()).A00();
            String strA02 = ((C57422hk) c0m4.get()).A02();
            boolean zA1W = C18O.A1W(c1o2, C1O2.DIALTONE);
            if (str2 == null) {
                str2 = "";
            }
            FetchZeroTokenRequestParams fetchZeroTokenRequestParams = new FetchZeroTokenRequestParams(carrierAndSimMccMncA00, strA02);
            fetchZeroTokenRequestParams.A04 = zA1W;
            fetchZeroTokenRequestParams.A03 = false;
            fetchZeroTokenRequestParams.A01 = str2;
            fetchZeroTokenRequestParams.A02 = str;
            fetchZeroTokenRequestParams.A00 = "";
            c5h9.A03(fbUserSessionA01, fetchZeroTokenRequestParams, new C3VJ(fbUserSessionA01, c3i2, c3iv, c1o2, str, strA0H, 2));
        }
    }
}
