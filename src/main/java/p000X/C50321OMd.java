package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowBloksActivity;
import com.mapbox.mapboxsdk.style.layers.Property;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;

/* renamed from: X.OMd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50321OMd extends C0RQ implements Function0 {
    public final /* synthetic */ String $appId;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $deviceId;
    public final /* synthetic */ AbstractC26087CRf $eventListener;
    public final /* synthetic */ String $experienceId;
    public final /* synthetic */ Bundle $extraFlowHostActivityParams;
    public final /* synthetic */ String $extraParamsJson;
    public final /* synthetic */ String $flowName;
    public final /* synthetic */ String $source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C50321OMd(Context context, Bundle bundle, AbstractC26087CRf abstractC26087CRf, String str, String str2, String str3, String str4, String str5, String str6) {
        super(0);
        this.$experienceId = str;
        this.$context = context;
        this.$flowName = str2;
        this.$source = str3;
        this.$deviceId = str4;
        this.$appId = str5;
        this.$extraParamsJson = str6;
        this.$extraFlowHostActivityParams = bundle;
        this.$eventListener = abstractC26087CRf;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        NMy nMy = NMy.A00;
        String strA0i = this.$experienceId;
        if (strA0i == null) {
            String str = (String) NMy.A03.A0S();
            strA0i = str != null ? (String) AbstractC12100Xa.A0U(AbstractC18130li.A0M(str, new char[]{'$'}, 0)) : null;
            if (strA0i == null) {
                synchronized (nMy) {
                    strA0i = C18P.A0i();
                    NMy.A02.put(strA0i, null);
                }
            }
        }
        String strA17 = AbstractC93734aB.A17(strA0i, NMy.A01);
        if (strA17 != null) {
            strA0i = strA17;
        }
        Context context = this.$context;
        C24750yX.A0G(context, 0);
        Intent intentA0E = C18N.A0E(context, MessengerPrivacyFlowBloksActivity.class);
        intentA0E.putExtra("flow_name", this.$flowName);
        intentA0E.putExtra("experience_id", strA0i);
        String str2 = this.$source;
        if (str2 != null) {
            intentA0E.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, str2);
        }
        String str3 = this.$deviceId;
        if (str3 != null) {
            intentA0E.putExtra("device_id", str3);
        }
        String str4 = this.$appId;
        if (str4 == null) {
            str4 = "flow.action";
        }
        intentA0E.putExtra("app_id", AbstractC10760Rg.A0Z("com.bloks.www.consent.", str4));
        String str5 = this.$extraParamsJson;
        if (str5 != null) {
            intentA0E.putExtra("extra_params_json", str5);
        }
        Bundle bundle = this.$extraFlowHostActivityParams;
        if (bundle != null) {
            intentA0E.putExtras(bundle);
        }
        String str6 = this.$flowName;
        C24750yX.A0G(str6, 1);
        String strA0b = AbstractC10760Rg.A0b(strA0i, str6, '$');
        NMy.A03.addLast(strA0b);
        AbstractC26087CRf abstractC26087CRf = this.$eventListener;
        if (abstractC26087CRf != null) {
            C24750yX.A0G(strA0b, 0);
            ReentrantReadWriteLock.WriteLock writeLock = DAe.A02.writeLock();
            C24750yX.A0C(writeLock);
            writeLock.lock();
            try {
                DAe.A00.put(strA0b, abstractC26087CRf);
            } finally {
                writeLock.unlock();
            }
        }
        Context context2 = this.$context;
        C24750yX.A0G(context2, 1);
        return Boolean.valueOf(AbstractC22359AkK.A0q().A06().A0B(context2, intentA0E));
    }
}
