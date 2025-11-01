package p000X;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OMc */
/* loaded from: classes9.dex */
public final class C50320OMc extends C0RQ implements Function0 {
    public final /* synthetic */ String $appId;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $deviceId;
    public final /* synthetic */ AbstractC27805D5f $experienceOutcomeListener;
    public final /* synthetic */ String $extraParamsJson;
    public final /* synthetic */ String $flowName;
    public final /* synthetic */ String $source;
    public final /* synthetic */ AbstractC26087CRf $flowEventListener = null;
    public final /* synthetic */ Bundle $extraFlowHostActivityParams = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50320OMc(Context context, AbstractC27805D5f abstractC27805D5f, String str, String str2, String str3, String str4, String str5) {
        super(0);
        this.$experienceOutcomeListener = abstractC27805D5f;
        this.$context = context;
        this.$flowName = str;
        this.$source = str2;
        this.$deviceId = str3;
        this.$appId = str4;
        this.$extraParamsJson = str5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String strA0i;
        NMy nMy = NMy.A00;
        AbstractC27805D5f abstractC27805D5f = this.$experienceOutcomeListener;
        synchronized (nMy) {
            strA0i = C18P.A0i();
            NMy.A02.put(strA0i, abstractC27805D5f);
        }
        Context context = this.$context;
        String str = this.$flowName;
        String str2 = this.$source;
        String str3 = this.$deviceId;
        String str4 = this.$appId;
        String str5 = this.$extraParamsJson;
        AbstractC26087CRf abstractC26087CRf = this.$flowEventListener;
        Bundle bundle = this.$extraFlowHostActivityParams;
        synchronized (nMy) {
            C24750yX.A0I(context, str);
            NL5.A00.A01(null, C0RG.A00, C05A.A0E(), new C50321OMd(context, bundle, abstractC26087CRf, strA0i, str, str2, str3, str4, str5));
        }
        return strA0i;
    }
}
