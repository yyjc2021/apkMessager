package p000X;

import android.content.Context;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.messenger.common.idv.IdvPhaseLifecycleData;
import com.facebook.payments.p2p.model.P2pThemeOrGiftWrap;
import com.facebook.payments.p2p.service.model.request.CreateGroupRequestResult;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O48 implements Function {

    /* renamed from: $t */
    public final int f2988$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public O48(int i, Object obj, Object obj2, Object obj3) {
        this.f2988$t = i;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        EnumC37701k2 enumC37701k2;
        String str;
        switch (this.f2988$t) {
            case 0:
                return ((C2DT) ((C183398k4) this.A02).A00.A01.get()).A0A((C2CD) obj, this.A01);
            case 1:
                CreateGroupRequestResult createGroupRequestResult = (CreateGroupRequestResult) obj;
                if (createGroupRequestResult == null || createGroupRequestResult.A01 != null) {
                    C6UO c6uo = ((NvY) this.A00).A06;
                    MZp mZpA04 = C45074LNr.A04("fail");
                    mZpA04.A01(MLA.A0X);
                    P2pPaymentData p2pPaymentData = (P2pPaymentData) this.A01;
                    mZpA04.A06(p2pPaymentData.A0B);
                    mZpA04.A04(p2pPaymentData.A06);
                    mZpA04.A00(p2pPaymentData.A00());
                    mZpA04.A0B(AnonymousClass001.A1S(p2pPaymentData.A04));
                    mZpA04.A00.A0G("has_rich_media", p2pPaymentData.A05 != null);
                    P2pThemeOrGiftWrap p2pThemeOrGiftWrap = p2pPaymentData.A03;
                    mZpA04.A09(p2pThemeOrGiftWrap == null ? null : p2pThemeOrGiftWrap.A06);
                    mZpA04.A0A(p2pThemeOrGiftWrap == null ? null : p2pThemeOrGiftWrap.A07);
                    String str2 = p2pThemeOrGiftWrap == null ? null : p2pThemeOrGiftWrap.A05 == MFR.THEME ? "theme" : "gift_wrap";
                    if (!AbstractC29281Ij.A0A(str2)) {
                        mZpA04.A00.A0E("theme_type", str2);
                    }
                    mZpA04.A00.A0E(TraceFieldType.ErrorCode, (createGroupRequestResult == null || (enumC37701k2 = createGroupRequestResult.A01) == null) ? null : enumC37701k2.toString());
                    mZpA04.A00.A0E("error_message", createGroupRequestResult != null ? createGroupRequestResult.A02 : null);
                    c6uo.A06(mZpA04);
                    return NDT.A01(false);
                }
                NvY nvY = (NvY) this.A00;
                C6UO c6uo2 = nvY.A06;
                MZp mZpA042 = C45074LNr.A04("success");
                mZpA042.A01(MLA.A0X);
                mZpA042.A00.A0E(TraceFieldType.RequestID, createGroupRequestResult.A03);
                mZpA042.A00.A0D("thread_id", createGroupRequestResult.A00);
                P2pPaymentData p2pPaymentData2 = (P2pPaymentData) this.A01;
                mZpA042.A06(p2pPaymentData2.A0B);
                mZpA042.A04(p2pPaymentData2.A06);
                mZpA042.A00(p2pPaymentData2.A00());
                mZpA042.A0B(AnonymousClass001.A1S(p2pPaymentData2.A04));
                mZpA042.A00.A0G("has_rich_media", p2pPaymentData2.A05 != null);
                P2pThemeOrGiftWrap p2pThemeOrGiftWrap2 = p2pPaymentData2.A03;
                mZpA042.A09(p2pThemeOrGiftWrap2 == null ? null : p2pThemeOrGiftWrap2.A06);
                mZpA042.A0A(p2pThemeOrGiftWrap2 != null ? p2pThemeOrGiftWrap2.A07 : null);
                String str3 = p2pThemeOrGiftWrap2 == null ? null : p2pThemeOrGiftWrap2.A05 == MFR.THEME ? "theme" : "gift_wrap";
                if (!AbstractC29281Ij.A0A(str3)) {
                    mZpA042.A00.A0E("theme_type", str3);
                }
                c6uo2.A06(mZpA042);
                Context context = nvY.A00;
                String string = context.getString(2132033639);
                String string2 = context.getString(2132033638);
                String string3 = context.getString(2132020687);
                NDT ndt = new NDT();
                ndt.A03 = true;
                ndt.A02 = string;
                ndt.A01 = string2;
                ndt.A00 = string3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ndt;
            default:
                C45879Llj c45879Llj = (C45879Llj) obj;
                if (c45879Llj == null) {
                    return ImmutableList.m410of();
                }
                C45676LiH c45676LiHA0w = c45879Llj.A0w();
                Preconditions.checkNotNull(c45676LiHA0w);
                String strA0v = c45676LiHA0w.A0v(GraphQLStringDefUtil.A00(), "GraphQLUserVerificationScreen", -907689876);
                C49728Nvm c49728Nvm = (C49728Nvm) this.A00;
                boolean zEquals = "SUCCESS".equals(strA0v);
                if (!zEquals) {
                    str = ("FAILURE".equals(strA0v) || "PENDING_MANUAL_REVIEW".equals(strA0v)) ? "fail" : "success";
                    if (!zEquals) {
                        if (!"FAILURE".equals(strA0v) && !"PENDING_MANUAL_REVIEW".equals(strA0v)) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            HT4 ht4A0J = C18N.A0J(c45879Llj.A0w(), C45675LiG.class, 106629499, 804207669);
                            Preconditions.checkNotNull(ht4A0J);
                            C58462jc c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J, C58462jc.class, -346845387, -1637705107);
                            boolean z = c49728Nvm.A06;
                            C2N6.A07(strA0v, "screen");
                            IdvPhaseLifecycleData idvPhaseLifecycleData = new IdvPhaseLifecycleData();
                            idvPhaseLifecycleData.A01 = z;
                            C2N6.A07(strA0v, "screen");
                            idvPhaseLifecycleData.A00 = strA0v;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder.add((Object) AbstractC44813L6s.A0N(c58462jc, idvPhaseLifecycleData));
                            return C1C4.A02(builder, (ImmutableCollection) this.A01);
                        }
                        if (!c49728Nvm.A06) {
                            Context context2 = c49728Nvm.A00;
                            throw new OKQ(context2.getResources(), context2.getResources().getString(2132023670), context2.getResources().getString(2132023669));
                        }
                    }
                    return this.A01;
                }
                C6UO c6uo3 = c49728Nvm.A04;
                MZp mZpA043 = C45074LNr.A04(str);
                mZpA043.A01(MLA.A0E);
                c6uo3.A06(mZpA043);
                if (!zEquals) {
                }
                return this.A01;
        }
    }
}
