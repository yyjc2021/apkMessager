package p000X;

import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.RemoteModelVersionFetcher;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.XplatRemoteModelVersionFetchCompletionCallback;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NiZ implements RemoteModelVersionFetcher {
    public OTY A00;
    public MQD A01;
    public C4JT A02;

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
            Object objA0n = AbstractC93754aD.A0n(C48436N5b.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.cameracore.ardelivery.graphql.NMLMLCapabilityLatestAimVersionQuery.BuilderForModels");
            C49396NnN c49396NnN = (C49396NnN) objA0n;
            c49396NnN.A01.A07("models", C18N.A0d(arrayListA0t));
            InterfaceC89604Fx interfaceC89604FxACR = c49396NnN.ACR();
            if (interfaceC89604FxACR instanceof AbstractC91064Mx) {
                ((AbstractC91064Mx) interfaceC89604FxACR).A04 = 3600000L;
            }
            this.A02.ASb(new C49374Nmy(xplatRemoteModelVersionFetchCompletionCallback, 7), new C49379Nn3(3, list, arrayListA0t, this, xplatRemoteModelVersionFetchCompletionCallback), interfaceC89604FxACR);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
