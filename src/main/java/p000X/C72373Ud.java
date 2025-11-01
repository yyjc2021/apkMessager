package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;

/* renamed from: X.3Ud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72373Ud implements U8a {
    public C3I1 A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        String str;
        String str2;
        String str3;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SNX) {
            SNX snx = (SNX) abstractC57240SjS;
            C3I1 c3i1 = this.A00;
            String str4 = snx.A02;
            C1O2 c1o2 = snx.A00;
            String str5 = snx.A03;
            C72403Ug c72403Ug = snx.A01;
            InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) c3i1.A01.get()).A00;
            FbUserSession fbUserSessionA01 = C1BN.A01();
            if (interfaceC78003jp == null || !((C58412TDu) interfaceC78003jp.getState()).A0A) {
                return;
            }
            c3i1.A02.get();
            if (C30451Nw.A01(fbUserSessionA01)) {
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) c3i1.A00.get(), "iorg_campaign_api_fetch");
                if (c62112rgA0A.isSampled()) {
                    if (c72403Ug == null || (str = c72403Ug.A09) == null) {
                        str = "";
                    }
                    c62112rgA0A.A7f("carrier_id", str);
                    c62112rgA0A.A7f("reason", str5);
                    c62112rgA0A.A7f("event", str4);
                    if (c72403Ug == null || (str2 = c72403Ug.A0D) == null) {
                        str2 = "";
                    }
                    c62112rgA0A.A7f("fast_hash", str2);
                    if (c72403Ug == null || (str3 = c72403Ug.A0I) == null) {
                        str3 = "";
                    }
                    c62112rgA0A.A7f("token_hash", str3);
                    c62112rgA0A.A0E("is_graphql");
                    c62112rgA0A.A5N("is_dialtone", Boolean.valueOf(C18O.A1W(c1o2, C1O2.DIALTONE)));
                    c62112rgA0A.A0E("is_dual_token");
                    c62112rgA0A.A7f("eligibility_hash", c72403Ug != null ? c72403Ug.A0C : "");
                    c62112rgA0A.A0D("is_sdk");
                    c62112rgA0A.Beo();
                }
            }
        }
    }
}
