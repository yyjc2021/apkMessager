package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestParams;
import com.facebook.user.model.User;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NvY implements InterfaceC50841OfB, OUF {
    public Context A00;
    public C77713jH A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;
    public C48663NFh A04;
    public NvW A05;
    public C6UO A06;
    public NjN A07;

    @Override // p000X.OUF
    public void Byg(P2pPaymentConfig p2pPaymentConfig, C48209Mvy c48209Mvy) {
        ThreadKey threadKey = p2pPaymentConfig.A02;
        c48209Mvy.A0A = (threadKey == null || !threadKey.A1L()) ? null : Long.toString(threadKey.A04);
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6K(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        String str;
        String str2;
        ListenableFuture listenableFutureC6K;
        Function l7t;
        String str3;
        String str4;
        String str5;
        ImmutableList immutableList = p2pPaymentData.A06;
        if (immutableList.isEmpty()) {
            return AbstractC165617oR.A0h(ECF.A1I("No recipient"));
        }
        if (immutableList.size() > 1) {
            ImmutableMap.Builder builderA0O = C18O.A0O();
            C4GG it = p2pPaymentData.A06.iterator();
            while (it.hasNext()) {
                builderA0O.put(((User) it.next()).A17, p2pPaymentData.A00().A01.toString());
            }
            ThreadKey threadKey = p2pPaymentConfig.A02;
            NjN njN = this.A07;
            ImmutableMap immutableMapBuild = builderA0O.build();
            String strA0j = AbstractC93744aC.A0j();
            String str6 = p2pPaymentData.A0B;
            String string = threadKey != null ? Long.toString(threadKey.A04) : null;
            P2pThemeOrGiftWrap p2pThemeOrGiftWrap = p2pPaymentData.A03;
            if (p2pThemeOrGiftWrap != null) {
                str3 = p2pThemeOrGiftWrap.A06;
                str4 = p2pThemeOrGiftWrap.A07;
                str5 = str4;
                if (p2pThemeOrGiftWrap.A05 != MFR.GIFT_WRAP) {
                }
                MediaResource mediaResource = p2pPaymentData.A05;
                Bundle bundleA0G = C18N.A0G();
                C2N6.A07(immutableMapBuild, "amounts");
                C2N6.A07(strA0j, "offlineThreadingId");
                CreateGroupRequestParams createGroupRequestParams = new CreateGroupRequestParams();
                C2N6.A07(immutableMapBuild, "amounts");
                createGroupRequestParams.A01 = immutableMapBuild;
                createGroupRequestParams.A02 = str5;
                createGroupRequestParams.A03 = string;
                createGroupRequestParams.A00 = mediaResource;
                createGroupRequestParams.A04 = str6;
                C2N6.A07(strA0j, "offlineThreadingId");
                createGroupRequestParams.A05 = strA0j;
                createGroupRequestParams.A06 = null;
                createGroupRequestParams.A07 = str3;
                createGroupRequestParams.A08 = str4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable("CreateGroupRequestParams", createGroupRequestParams);
                listenableFutureC6K = L7T.A00(C1ER.A00(C1EO.A01(bundleA0G, fbUserSession, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(84), 0, 2011253463), true), njN, 40);
                l7t = new O48(1, fbUserSession, p2pPaymentData, this);
            } else {
                str3 = null;
                str4 = null;
            }
            str5 = null;
            MediaResource mediaResource2 = p2pPaymentData.A05;
            Bundle bundleA0G2 = C18N.A0G();
            C2N6.A07(immutableMapBuild, "amounts");
            C2N6.A07(strA0j, "offlineThreadingId");
            CreateGroupRequestParams createGroupRequestParams2 = new CreateGroupRequestParams();
            C2N6.A07(immutableMapBuild, "amounts");
            createGroupRequestParams2.A01 = immutableMapBuild;
            createGroupRequestParams2.A02 = str5;
            createGroupRequestParams2.A03 = string;
            createGroupRequestParams2.A00 = mediaResource2;
            createGroupRequestParams2.A04 = str6;
            C2N6.A07(strA0j, "offlineThreadingId");
            createGroupRequestParams2.A05 = strA0j;
            createGroupRequestParams2.A06 = null;
            createGroupRequestParams2.A07 = str3;
            createGroupRequestParams2.A08 = str4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bundleA0G2.putParcelable("CreateGroupRequestParams", createGroupRequestParams2);
            listenableFutureC6K = L7T.A00(C1ER.A00(C1EO.A01(bundleA0G2, fbUserSession, AbstractC93744aC.A0C(njN), njN.A09, C18M.A00(84), 0, 2011253463), true), njN, 40);
            l7t = new O48(1, fbUserSession, p2pPaymentData, this);
        } else {
            MLA mla = MLA.A0J;
            CurrencyAmount currencyAmountA00 = p2pPaymentData.A00();
            String str7 = p2pPaymentData.A0B;
            P2pThemeOrGiftWrap p2pThemeOrGiftWrap2 = p2pPaymentData.A03;
            String str8 = null;
            if (p2pThemeOrGiftWrap2 == null) {
                str = null;
                str2 = null;
            } else {
                str = p2pThemeOrGiftWrap2.A06;
                str8 = p2pThemeOrGiftWrap2.A07;
                str2 = p2pThemeOrGiftWrap2.A05 == MFR.THEME ? "theme" : "gift_wrap";
            }
            N2Z n2z = new N2Z(currencyAmountA00, mla, null, null, null, str7, null, null, null, null, str, str8, str2);
            NvW nvW = this.A05;
            nvW.A0A = n2z;
            listenableFutureC6K = nvW.C6K(context, fbUserSession, p2pPaymentConfig, p2pPaymentData);
            l7t = new L7T(this, 26);
        }
        return ECI.A0o(this.A02, l7t, listenableFutureC6K);
    }

    @Override // p000X.InterfaceC50841OfB
    public ListenableFuture C6L(Context context, FbUserSession fbUserSession, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        ListenableFuture listenableFutureC6L = this.A05.C6L(context, fbUserSession, p2pPaymentConfig, p2pPaymentData);
        C1E6.A0D(LFk.A00(this, 34), listenableFutureC6L);
        return listenableFutureC6L;
    }

    @Override // p000X.OUG
    public void D12(N2Z n2z) {
    }
}
