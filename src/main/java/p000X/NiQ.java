package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARModelMetadataRequest;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.modelmanager.metadataloader.ARModelMetadataDownloader;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class NiQ implements ARModelMetadataDownloader {
    public final C0M4 A00 = AbstractC44811L6q.A0C();
    public final C0M4 A01 = C271918d.A00(131777);
    public final C0M4 A03 = C271818c.A00(131745);
    public final Map A02 = AbstractC44812L6r.A1D();

    @Override // com.facebook.cameracore.ardelivery.modelmanager.metadataloader.ARModelMetadataDownloader
    public void downloadModelMetadata(List list, C48168MvA c48168MvA, OTV otv) {
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ARModelMetadataRequest aRModelMetadataRequest = (ARModelMetadataRequest) it.next();
            map.put(aRModelMetadataRequest.mCapability, aRModelMetadataRequest);
            MUn mUn = ((MZV) this.A03.get()).A00;
            String str = c48168MvA.A01;
            boolean z = c48168MvA.A04;
            String strName = aRModelMetadataRequest.mCapability.name();
            int i = z ? 22413318 : 22413317;
            int iA03 = AbstractC93744aC.A03(str, strName);
            QuickPerformanceLogger quickPerformanceLogger = mUn.A05;
            if (quickPerformanceLogger.isMarkerOn(i, iA03)) {
                quickPerformanceLogger.markerPoint(i, iA03, "model_cache_metadata_download_start");
                quickPerformanceLogger.markerAnnotate(i, iA03, "is_model_metadata_downloader_nmlml", Boolean.toString(true));
                C24750yX.A0G(str, 2);
                C48188Mva c48188Mva = mUn.A01;
                if (z) {
                    continue;
                } else {
                    synchronized (c48188Mva.A01) {
                        if (!str.equals(c48188Mva.A00)) {
                            c48188Mva.A00 = "";
                            c48188Mva.A02.clear();
                            c48188Mva.A08.clear();
                            c48188Mva.A06.clear();
                            c48188Mva.A07.clear();
                            c48188Mva.A05.clear();
                            c48188Mva.A03.clear();
                            c48188Mva.A04.clear();
                            c48188Mva.A00 = str;
                        }
                        Map map2 = c48188Mva.A08;
                        if (!map2.containsKey(aRModelMetadataRequest)) {
                            map2.put(aRModelMetadataRequest, Collections.synchronizedList(C18N.A11()));
                        }
                        Object obj = map2.get(aRModelMetadataRequest);
                        if (obj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ((List) obj).add("model_cache_metadata_download_start");
                    }
                }
            }
        }
        C0M4 c0m4 = this.A01;
        c0m4.get();
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(FbInjector.A00());
        Set<VersionedCapability> setKeySet = map.keySet();
        ListenableFuture listenableFutureA0f = C18N.A0f();
        Map map3 = this.A02;
        synchronized (map3) {
            if (map3.containsKey(setKeySet)) {
                listenableFutureA0f = (ListenableFuture) map3.get(setKeySet);
            } else {
                map3.put(setKeySet, listenableFutureA0f);
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (VersionedCapability versionedCapability : setKeySet) {
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(68);
                    c58472jeA0H.A0A("name", versionedCapability.name());
                    arrayListA0t.add(c58472jeA0H);
                }
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                C24750yX.A0G(immutableListCopyOf, 0);
                graphQlQueryParamSetA0U.A07("model_request_metadatas", immutableListCopyOf);
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(11);
                c58472jeA0H2.A0B("bytecodeVersion", AnonymousClass001.A0t());
                c58472jeA0H2.A0B("supportedCompressions", ImmutableList.m412of((Object) ARRequestAsset.CompressionMethod.TAR_BROTLI.getCompressionMethod(), (Object) ARRequestAsset.CompressionMethod.NONE.getCompressionMethod()));
                graphQlQueryParamSetA0U.A01(c58472jeA0H2, "client_capability_metadata");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C45530LfS.class, null, "FetchCapabilityNMLMLMetadataQuery", null, "fbandroid", null, 1632564438, 0, 3195605453L, 3195605453L, false, true));
                c0m4.get();
                c84793wtA0F.A0C(Math.round(((MobileConfigUnsafeContext) AbstractC93764aE.A0K()).AkJ(37155362646851748L) * 3600.0d));
                c0m4.get();
                c84793wtA0F.A0B(Math.round(((MobileConfigUnsafeContext) AbstractC93764aE.A0K()).AkJ(37155362646851748L) * 3600.0d));
                FbInjector.A00();
                C1OB c1obA02 = C1O9.A02(fbUserSessionA0N);
                AbstractC93734aB.A1N(c84793wtA0F, 1433659610122556L);
                C1E6.A0C(this.A00, new LGU(4, listenableFutureA0f, setKeySet, this), c1obA02.A03(c84793wtA0F));
            }
        }
        C1E6.A0D(new LGU(3, otv, list, this), listenableFutureA0f);
    }
}
