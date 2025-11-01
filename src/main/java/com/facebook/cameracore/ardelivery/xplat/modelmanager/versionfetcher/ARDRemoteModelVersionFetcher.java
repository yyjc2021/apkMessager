package com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher;

import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC91064Mx;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C47109McV;
import p000X.C49374Nmy;
import p000X.C49379Nn3;
import p000X.C49388NnF;
import p000X.C4JT;
import p000X.InterfaceC89604Fx;
import p000X.N57;
import p000X.OTY;

/* loaded from: classes9.dex */
public final class ARDRemoteModelVersionFetcher implements RemoteModelVersionFetcher {
    public static final C47109McV Companion = new C47109McV();
    public static final int REQUEST_CACHE_TTL_SECONDS = 3600;
    public static final String TAG = "ARDRemoteModelVersionFetcher";
    public final OTY forceDownloadFlagHandler;
    public final C4JT graphQLQueryExecutor;

    public ARDRemoteModelVersionFetcher(C4JT c4jt, OTY oty) {
        C18P.A1I(c4jt, oty);
        this.graphQLQueryExecutor = c4jt;
        this.forceDownloadFlagHandler = oty;
    }

    @Override // com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.RemoteModelVersionFetcher
    public void fetchServerPreferredVersions(List list, XplatRemoteModelVersionFetchCompletionCallback xplatRemoteModelVersionFetchCompletionCallback) throws Exception {
        C24750yX.A0I(list, xplatRemoteModelVersionFetchCompletionCallback);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String serverValue = ((VersionedCapability) it.next()).toServerValue();
            C24750yX.A0C(serverValue);
            arrayListA0t.add(serverValue);
        }
        try {
            Object objA0n = AbstractC93754aD.A0n(N57.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.CapabilityLatestVersionQuery.BuilderForCapabilityTypes");
            C49388NnF c49388NnF = (C49388NnF) objA0n;
            c49388NnF.A01.A07("capability_types", C18N.A0d(arrayListA0t));
            InterfaceC89604Fx interfaceC89604FxACR = c49388NnF.ACR();
            if (interfaceC89604FxACR instanceof AbstractC91064Mx) {
                ((AbstractC91064Mx) interfaceC89604FxACR).A04 = 3600000L;
            }
            this.graphQLQueryExecutor.ASb(new C49374Nmy(xplatRemoteModelVersionFetchCompletionCallback, 6), new C49379Nn3(2, list, arrayListA0t, this, xplatRemoteModelVersionFetchCompletionCallback), interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
