package com.facebook.messaging.threadview.summary.bottomsheet.viewmodel;

import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC07300Ae;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC36434HSp;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass189;
import p000X.BNV;
import p000X.BO3;
import p000X.BR9;
import p000X.C03G;
import p000X.C06T;
import p000X.C07400Ar;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0B1;
import p000X.C0BN;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C18A;
import p000X.C18B;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C22372AkY;
import p000X.C22440Alf;
import p000X.C22479AmJ;
import p000X.C22556Anb;
import p000X.C23139Axq;
import p000X.C23832BNl;
import p000X.C23838BNr;
import p000X.C29014DlA;
import p000X.C29049DmB;
import p000X.C29056DmN;
import p000X.C29057DmO;
import p000X.C2M9;
import p000X.C36497HVq;
import p000X.C4A5;
import p000X.C58472je;
import p000X.C84783ws;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.D8O;
import p000X.DAw;
import p000X.EnumC84823wx;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17500kW;

@DebugMetadata(m488c = "com.facebook.messaging.threadview.summary.bottomsheet.viewmodel.MetaAiThreadSummaryViewModel$getOpenThreadSummary$1", m489f = "MetaAiThreadSummaryViewModel.kt", i = {}, m490l = {193}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MetaAiThreadSummaryViewModel$getOpenThreadSummary$1 extends C0NU implements Function2 {
    public final /* synthetic */ long $responseId;
    public final /* synthetic */ double $startTimestampMs;
    public int label;
    public final /* synthetic */ C23139Axq this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(C23139Axq c23139Axq, InterfaceC09350Kg interfaceC09350Kg, double d, long j) {
        super(2, interfaceC09350Kg);
        this.this$0 = c23139Axq;
        this.$responseId = j;
        this.$startTimestampMs = d;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new MetaAiThreadSummaryViewModel$getOpenThreadSummary$1(this.this$0, interfaceC09350Kg, this.$startTimestampMs, this.$responseId);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MetaAiThreadSummaryViewModel$getOpenThreadSummary$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00fa A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object value;
        BR9 br9;
        Number numberA0m;
        Object anonymousClass189;
        Object anonymousClass1892;
        C18A c18a;
        C29014DlA c29014DlA;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C0WC c0wc = this.this$0.A0D;
            do {
                value = c0wc.getValue();
                br9 = (BR9) value;
            } while (!c0wc.AH4(value, BR9.A00(br9.A03, br9.A02, br9.A01, br9.A00, true)));
            long j = this.$responseId;
            if (j > 0) {
                numberA0m = AbstractC22352AkD.A0l(j);
            } else {
                numberA0m = C18N.A0m(Double.valueOf(this.$startTimestampMs), C23139Axq.A0H);
                if (numberA0m == null) {
                    MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) this.this$0.A09.getValue();
                    double d = this.$startTimestampMs;
                    if (d == 0.0d && C18N.A1X(AbstractC165617oR.A0Q(metaAiThreadSummaryRepository.A05), 72339764802882387L)) {
                        DAw dAw = (DAw) metaAiThreadSummaryRepository.A09.getValue();
                        ThreadKey threadKey = metaAiThreadSummaryRepository.A06;
                        String str = threadKey.A1L() ? "GROUP" : threadKey.A1H() ? "COMMUNITY_GROUP" : "ONE_TO_ONE";
                        String strA0g = C18O.A0g(threadKey);
                        C58472je c58472jeA0H = AbstractC22352AkD.A0H(151);
                        c58472jeA0H.A0A("param", "messages");
                        c58472jeA0H.A0A("thread_id", strA0g);
                        c58472jeA0H.A0A("thread_type", str);
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        String strA00 = AbstractC93724aA.A00(44);
                        C06T c06tA02 = anonymousClass067.A02();
                        c06tA02.A0I(c58472jeA0H.A03(), strA00);
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, "MESSENGER", "surface_type");
                        C06T.A00(c06tA0Q, "SUMMARIZE", "task_name");
                        c06tA0Q.A0I(c06tA02, AbstractC36434HSp.A00(418));
                        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "params");
                        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BNV.class, "GenAIMagicalMessengerTaskExecuteMutation", null, null, "fbandroid", 1776575486, 0, 1415908397L, 1415908397L, false, true));
                        c99824lLA02.A08 = EnumC84823wx.A03;
                        C03G c03gA0x = AbstractC22352AkD.A0x();
                        anonymousClass1892 = C22440Alf.A00(metaAiThreadSummaryRepository, new AnonymousClass189(new C29057DmO(dAw, c03gA0x, null, 22), AbstractC22355AkG.A0c(new C36497HVq(c03gA0x, (InterfaceC09350Kg) null, 8, 42), C22440Alf.A00(dAw, DAw.A04(c99824lLA02, dAw), 45)), 0), 33);
                    } else {
                        C0M4 c0m4 = metaAiThreadSummaryRepository.A05.A00;
                        if (C18N.A1X(C1CO.A04(c0m4), 72339764803406678L)) {
                            anonymousClass189 = AbstractC07300Ae.A01(new C22556Anb(metaAiThreadSummaryRepository, null, 32), new C07400Ar(new C29014DlA(metaAiThreadSummaryRepository, null, d, 1)), AbstractC07300Ae.A00);
                        } else {
                            c0m4.get();
                            ThreadKey threadKey2 = metaAiThreadSummaryRepository.A06;
                            C4A5 c4a5A03 = C1CO.A03();
                            boolean zA1X = (threadKey2.A06 != C2M9.A09 || C18N.A1X(c4a5A03, 72339764801964874L)) ? C18N.A1X(c4a5A03, 72339764801768264L) : false;
                            DAw dAw2 = (DAw) metaAiThreadSummaryRepository.A09.getValue();
                            C58472je c58472jeA00 = DAw.A00();
                            AnonymousClass067 anonymousClass0672 = GraphQlCallInput.A02;
                            boolean zA19 = threadKey2.A19();
                            if (zA1X) {
                                DAw.A05(anonymousClass0672, c58472jeA00, threadKey2, zA19 ? ConstantsKt.CAMERA_ID_BACK : C18O.A0g(threadKey2));
                                c58472jeA00.A0B("where_clause", ImmutableList.m411of((Object) DAw.A02(Double.valueOf(d))));
                                c58472jeA00.A0A("prompt_session_id", dAw2.A05);
                                C99824lL c99824lLA022 = C99824lL.A02(AbstractC22358AkJ.A0P(c58472jeA00), new C84803wu(C23832BNl.class, "GenAIThreadSummaryGenerateOpenConnectionMutation", null, null, "fbandroid", -342278117, 0, 2540208556L, 2540208556L, false, true));
                                c99824lLA022.A04(C18N.A08(C1CO.A03(), 72621239778542046L));
                                c99824lLA022.A08 = EnumC84823wx.A03;
                                C0BN c0bn = new C0BN();
                                C03G c03gA0x2 = AbstractC22352AkD.A0x();
                                anonymousClass189 = new AnonymousClass189(new C29057DmO(dAw2, c03gA0x2, null, 24), AbstractC22355AkG.A0c(new C29049DmB(c03gA0x2, (InterfaceC09350Kg) null, dAw2, c0bn, 34), C22440Alf.A00(dAw2, DAw.A04(c99824lLA022, dAw2), 47)), 0);
                            } else {
                                DAw.A05(anonymousClass0672, c58472jeA00, threadKey2, zA19 ? ConstantsKt.CAMERA_ID_BACK : C18O.A0g(threadKey2));
                                c58472jeA00.A0B("where_clause", ImmutableList.m411of((Object) DAw.A02(Double.valueOf(d))));
                                c58472jeA00.A0A("prompt_session_id", dAw2.A05);
                                C99824lL c99824lLA023 = C99824lL.A02(AbstractC22358AkJ.A0P(c58472jeA00), new C84803wu(BO3.class, "GenAIThreadSummaryWithAdminTextMutation", null, null, "fbandroid", -97911600, 0, 1080081327L, 1080081327L, false, true));
                                c99824lLA023.A08 = EnumC84823wx.A03;
                                C03G c03gA0x3 = AbstractC22352AkD.A0x();
                                anonymousClass189 = new AnonymousClass189(new C29057DmO(dAw2, c03gA0x3, null, 23), AbstractC22355AkG.A0c(new C36497HVq(c03gA0x3, (InterfaceC09350Kg) null, 9, 42), C22440Alf.A00(dAw2, DAw.A04(c99824lLA023, dAw2), 46)), 0);
                            }
                        }
                        D8O.A00(metaAiThreadSummaryRepository.A08, "summary_request_start");
                        anonymousClass1892 = new AnonymousClass189(new C22372AkY(metaAiThreadSummaryRepository, null, 27), new C22479AmJ(AbstractC22355AkG.A0c(new C22556Anb(metaAiThreadSummaryRepository, null, 31), new C18A((InterfaceC17500kW) C22440Alf.A00(metaAiThreadSummaryRepository, anonymousClass189, 34), 5)), 20), 0);
                    }
                }
                c18a = new C18A((InterfaceC17500kW) new C18B(new C29056DmN(this.this$0, null, 11), new AnonymousClass189(new C22372AkY(this.this$0, null, 26), anonymousClass1892, 0)), 5);
                c29014DlA = new C29014DlA(this.this$0, null, this.$startTimestampMs, 0);
                this.label = 1;
                if (C0B1.A00(this, c29014DlA, c18a) == c0ay) {
                    return c0ay;
                }
            }
            MetaAiThreadSummaryRepository metaAiThreadSummaryRepository2 = (MetaAiThreadSummaryRepository) this.this$0.A09.getValue();
            double d2 = this.$startTimestampMs;
            long jLongValue = numberA0m.longValue();
            D8O.A01(metaAiThreadSummaryRepository2.A08, "is_cached", "true");
            DAw dAw3 = (DAw) metaAiThreadSummaryRepository2.A09.getValue();
            ThreadKey threadKey3 = metaAiThreadSummaryRepository2.A06;
            Long lValueOf = Long.valueOf(jLongValue);
            C58472je c58472jeA002 = DAw.A00();
            c58472jeA002.A0A("response_id", AbstractC93754aD.A0s(lValueOf));
            DAw.A05(GraphQlCallInput.A02, c58472jeA002, threadKey3, threadKey3.A19() ? ConstantsKt.CAMERA_ID_BACK : C18O.A0g(threadKey3));
            c58472jeA002.A0B("where_clause", ImmutableList.m411of((Object) DAw.A02(Double.valueOf(d2))));
            anonymousClass1892 = C22440Alf.A00(metaAiThreadSummaryRepository2, C22440Alf.A00(dAw3, DAw.A04(C18O.A0F(AbstractC22358AkJ.A0P(c58472jeA002), new C84783ws(C23838BNr.class, null, "GenAIThreadSummaryQuery", null, "fbandroid", null, 184218364, 0, 888026918L, 888026918L, false, true)), dAw3), 48), 36);
            c18a = new C18A((InterfaceC17500kW) new C18B(new C29056DmN(this.this$0, null, 11), new AnonymousClass189(new C22372AkY(this.this$0, null, 26), anonymousClass1892, 0)), 5);
            c29014DlA = new C29014DlA(this.this$0, null, this.$startTimestampMs, 0);
            this.label = 1;
            if (C0B1.A00(this, c29014DlA, c18a) == c0ay) {
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
