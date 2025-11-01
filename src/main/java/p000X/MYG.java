package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadata;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.effectmetadatamanager.models.EffectAssetMetadataWithLastFetchTimestamp;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class MYG {
    public long A00;
    public Context A01;
    public SharedPreferences A02;
    public MYQ A03;
    public InterfaceC17960lN A04;
    public C4JT A05;
    public InterfaceC22254Aia A06;
    public Gson A07;
    public Map A08;
    public Executor A09;

    public void A00(EffectAssetMetadataCompletionCallback effectAssetMetadataCompletionCallback, String str) throws Exception {
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(str);
        NCB ncb = new NCB(effectAssetMetadataCompletionCallback);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableListA0y);
        while (c4ggA0e.hasNext()) {
            Object next = c4ggA0e.next();
            EffectAssetMetadataWithLastFetchTimestamp effectAssetMetadataWithLastFetchTimestamp = (EffectAssetMetadataWithLastFetchTimestamp) this.A08.get(next);
            if (effectAssetMetadataWithLastFetchTimestamp == null || effectAssetMetadataWithLastFetchTimestamp.lastFetchTimestamp + this.A00 <= this.A04.now()) {
                C24750yX.A0F(next);
                hashSetA0x.add(next);
            } else {
                arrayListA0t.add(effectAssetMetadataWithLastFetchTimestamp.assetMetadata);
            }
        }
        immutableListA0y.size();
        arrayListA0t.size();
        hashSetA0x.size();
        if (hashSetA0x.isEmpty()) {
            boolean zIsEmpty = arrayListA0t.isEmpty();
            EffectAssetMetadataCompletionCallback effectAssetMetadataCompletionCallback2 = ncb.A00;
            if (zIsEmpty) {
                effectAssetMetadataCompletionCallback2.onFail("result list is empty");
                return;
            } else {
                effectAssetMetadataCompletionCallback2.onSuccess((EffectAssetMetadata) arrayListA0t.get(0));
                return;
            }
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(N5U.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.effectmetadatamanager.implementations.graphqlimpl.FetchCoreEffectMetadataQuery.BuilderForIds");
            C49394NnL c49394NnL = (C49394NnL) objA0n;
            ImmutableList immutableListA0d = C18N.A0d(hashSetA0x);
            GraphQlQueryParamSet graphQlQueryParamSet = c49394NnL.A01;
            graphQlQueryParamSet.A07("ids", immutableListA0d);
            graphQlQueryParamSet.A01(C209679yO.A00(this.A01, this.A06), AbstractC165597oP.A00(53));
            InterfaceC89604Fx interfaceC89604FxACR = c49394NnL.ACR();
            C49374Nmy c49374Nmy = new C49374Nmy(ncb, 3);
            this.A05.ASc(c49374Nmy, new C49379Nn3(1, c49374Nmy, arrayListA0t, this, ncb), interfaceC89604FxACR, this.A09);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
