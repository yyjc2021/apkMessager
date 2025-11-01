package com.facebook.messaging.aibot.psi.util;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C18960nH;
import p000X.C46863MTn;
import p000X.InterfaceC09350Kg;
import p000X.MaG;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.psi.util.PsiUtil$queryRelevantMessages$1", m489f = "PsiUtil.kt", i = {}, m490l = {46}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class PsiUtil$queryRelevantMessages$1 extends C0NU implements Function2 {
    public final /* synthetic */ Double $distanceThreshold;
    public final /* synthetic */ Long $endTimestampMs;
    public final /* synthetic */ Integer $includeLastNMessages;
    public final /* synthetic */ Integer $maxRelevantResults;
    public final /* synthetic */ Integer $maxResultsPerQuery;
    public final /* synthetic */ Integer $maxTotalResults;
    public final /* synthetic */ Integer $minResultsPerQuery;
    public final /* synthetic */ Function1 $onCompletion;
    public final /* synthetic */ List $queries;
    public final /* synthetic */ String $queryType;
    public final /* synthetic */ Long $startTimestampMs;
    public final /* synthetic */ List $threadNamesToInclude;
    public final /* synthetic */ FbUserSession $userSession;
    public final /* synthetic */ Integer $windowAbove;
    public final /* synthetic */ Integer $windowBelow;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PsiUtil$queryRelevantMessages$1(FbUserSession fbUserSession, Double d, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Long l, Long l2, String str, List list, List list2, InterfaceC09350Kg interfaceC09350Kg, Function1 function1) {
        super(2, interfaceC09350Kg);
        this.$userSession = fbUserSession;
        this.$threadNamesToInclude = list;
        this.$queries = list2;
        this.$startTimestampMs = l;
        this.$endTimestampMs = l2;
        this.$maxRelevantResults = num;
        this.$maxResultsPerQuery = num2;
        this.$minResultsPerQuery = num3;
        this.$distanceThreshold = d;
        this.$windowAbove = num4;
        this.$windowBelow = num5;
        this.$includeLastNMessages = num6;
        this.$maxTotalResults = num7;
        this.$queryType = str;
        this.$onCompletion = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        FbUserSession fbUserSession = this.$userSession;
        List list = this.$threadNamesToInclude;
        List list2 = this.$queries;
        Long l = this.$startTimestampMs;
        Long l2 = this.$endTimestampMs;
        return new PsiUtil$queryRelevantMessages$1(fbUserSession, this.$distanceThreshold, this.$maxRelevantResults, this.$maxResultsPerQuery, this.$minResultsPerQuery, this.$windowAbove, this.$windowBelow, this.$includeLastNMessages, this.$maxTotalResults, l, l2, this.$queryType, list, list2, interfaceC09350Kg, this.$onCompletion);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((PsiUtil$queryRelevantMessages$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                C0AX.A01(objA00);
                PsiUtil psiUtil = PsiUtil.A00;
                FbUserSession fbUserSession = this.$userSession;
                List list = this.$threadNamesToInclude;
                List list2 = this.$queries;
                Long l = this.$startTimestampMs;
                Long l2 = this.$endTimestampMs;
                Integer num = this.$maxRelevantResults;
                Integer num2 = this.$maxResultsPerQuery;
                Integer num3 = this.$minResultsPerQuery;
                Double d = this.$distanceThreshold;
                Integer num4 = this.$windowAbove;
                Integer num5 = this.$windowBelow;
                Integer num6 = this.$includeLastNMessages;
                Integer num7 = this.$maxTotalResults;
                String strA00 = this.$queryType;
                if (strA00 == null) {
                    strA00 = MaG.A00(C0RG.A0N);
                }
                this.label = 1;
                objA00 = PsiUtil.A00(fbUserSession, psiUtil, d, num, num2, num3, num4, num5, num6, num7, l, l2, strA00, list, list2, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            this.$onCompletion.invoke((C46863MTn) objA00);
        } catch (Exception e) {
            C18960nH.A0H("queryRelevantMessages", "Error querying relevant messages", e);
        }
        return C0Es.A00;
    }
}
