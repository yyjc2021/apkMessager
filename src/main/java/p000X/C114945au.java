package p000X;

import com.facebook.advancedcryptotransport.mlmodelpathupdater.MlModelPathUpdater;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.models.ModelMetadata;
import com.facebook.models.interfaces.ModelLoaderBase;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.5au */
/* loaded from: classes4.dex */
public final class C114945au {
    public static final String A03;
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273518x.A00(66159);
    public final C273418w A02 = C273518x.A00(16494);

    static {
        Map map = C08O.A03;
        A03 = String.valueOf(AbstractC069208n.A01(C114945au.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [X.3kW] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.2t9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.common.util.concurrent.ListenableFuture] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public final void A00(final FbUserSession fbUserSession, final C114925as c114925as) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c114925as, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 131258);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        boolean z = c114925as.A05;
        ?? r10 = C78343kV.A03;
        if (!z) {
            r10.A05(A03, " %s model version %s download is not allowed, model path null", c114925as.A04, Long.valueOf(c114925as.A00));
            return;
        }
        ?? fj2 = A03;
        String str = c114925as.A04;
        long j = c114925as.A00;
        Long lValueOf = Long.valueOf(j);
        r10.A05(fj2, "Retrieving model %s with version  %d", str, lValueOf);
        long jAxJ = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxJ(36607290459103398L, 0L);
        final boolean z2 = false;
        if (jAxJ == 1) {
            z2 = true;
            int iA00 = C063805w.A00(FbInjector.A00().getApplicationContext());
            C0M4 c0m4 = this.A02.A00;
            ((QuickPerformanceLogger) c0m4.get()).markerStart(262088077);
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(262088077, "model_name", str);
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(262088077, "model_version", String.valueOf(j));
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(262088077, "device_year_class", String.valueOf(iA00));
            ((QuickPerformanceLogger) c0m4.get()).markerPoint(262088077, "download_started");
        }
        try {
            fj2 = j > 0 ? ((ModelLoaderBase) c29931Lm.get()).load(str, j) : ((ModelLoaderBase) c29931Lm.get()).load(str);
        } catch (UnsatisfiedLinkError e) {
            r10.A06(fj2, "Failed to load model %s version %s: %s", str, lValueOf, e.getMessage());
            fj2 = new FJ2();
            fj2.setException(e);
        }
        C1E6.A0E(new C4LW() { // from class: X.5av
            @Override // p000X.C4LW
            public void onFailure(Throwable th) {
                C24750yX.A0G(th, 0);
                try {
                    if (z2) {
                        C114945au c114945au = this;
                        String str2 = C114945au.A03;
                        C273418w.A0C(c114945au.A02).markerEnd(262088077, (short) 3);
                    }
                    C78353kW c78353kW = C78343kV.A03;
                    String str3 = C114945au.A03;
                    C114925as c114925as2 = c114925as;
                    c78353kW.A05(str3, "onFailure: Retrieval of model %s version %s failed, error : %s ", c114925as2.A04, Long.valueOf(c114925as2.A00), th);
                } catch (Exception e2) {
                    C78353kW c78353kW2 = C78343kV.A03;
                    String str4 = C114945au.A03;
                    C114925as c114925as3 = c114925as;
                    c78353kW2.A06(str4, "onFailure: Error handling model load failure for %s version %s: %s", c114925as3.A04, Long.valueOf(c114925as3.A00), e2.getMessage());
                }
            }

            @Override // p000X.C4LW
            public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                ModelMetadata modelMetadata = (ModelMetadata) obj;
                try {
                    if (z2) {
                        C114945au c114945au = this;
                        String str2 = C114945au.A03;
                        ((QuickPerformanceLogger) c114945au.A02.A00.get()).markerEnd(262088077, (short) 2);
                    }
                    if (modelMetadata == null) {
                        C78353kW c78353kW = C78343kV.A03;
                        String str3 = C114945au.A03;
                        C114925as c114925as2 = c114925as;
                        c78353kW.A05(str3, "onSuccess: model %s version %s - metadata is null, model path null", c114925as2.A04, Long.valueOf(c114925as2.A00));
                        return;
                    }
                    C114925as c114925as3 = c114925as;
                    String asset = modelMetadata.getAsset(c114925as3.A02);
                    C78353kW c78353kW2 = C78343kV.A03;
                    String str4 = C114945au.A03;
                    String str5 = c114925as3.A04;
                    c78353kW2.A05(str4, "onSuccess: Retrieval of model %s version %s was successful, model path: %s", str5, Long.valueOf(c114925as3.A00), asset);
                    C114945au c114945au2 = this;
                    if (asset == null) {
                        c78353kW2.A08(str4, " %s cannot save null model path", str5);
                        return;
                    }
                    C28051Cd c28051Cd = c114925as3.A01;
                    c78353kW2.A05(str4, "   %s saving model path with key %s  and path %s ", str5, c28051Cd.toString(), asset);
                    C48c c48cEdit = ((FbSharedPreferences) c114945au2.A00.A00.get()).edit();
                    c48cEdit.CkF(c28051Cd, asset);
                    c48cEdit.commit();
                    String str6 = c114925as3.A03;
                    if (str6 != null) {
                        c78353kW2.A05(str4, "Saving %s model path to Platform storage with key %s", str5, str6);
                        ((MlModelPathUpdater) C273418w.A0D(c114945au2.A01)).setMlModelPath(str6, asset);
                    }
                } catch (Exception e2) {
                    C78353kW c78353kW3 = C78343kV.A03;
                    String str7 = C114945au.A03;
                    C114925as c114925as4 = c114925as;
                    c78353kW3.A06(str7, "onSuccess: Error processing model metadata for %s version %s: %s", c114925as4.A04, Long.valueOf(c114925as4.A00), e2.getMessage());
                }
            }
        }, fj2, (Executor) C272118f.A01(16436));
    }
}
