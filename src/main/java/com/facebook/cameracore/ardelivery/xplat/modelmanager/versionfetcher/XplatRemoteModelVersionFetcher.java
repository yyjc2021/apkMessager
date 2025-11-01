package com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher;

import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC10760Rg;
import p000X.AbstractC22810u3;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C18P;
import p000X.C24750yX;
import p000X.EnumC16870jG;

/* loaded from: classes9.dex */
public final class XplatRemoteModelVersionFetcher {
    public final C0NH errorReporter;
    public final RemoteModelVersionFetcher modelVersionFetcher;

    public XplatRemoteModelVersionFetcher(RemoteModelVersionFetcher remoteModelVersionFetcher, C0NH c0nh) {
        C18P.A1I(remoteModelVersionFetcher, c0nh);
        this.modelVersionFetcher = remoteModelVersionFetcher;
        this.errorReporter = c0nh;
    }

    public final void fetchServerPreferredVersions(List list, XplatRemoteModelVersionFetchCompletionCallback xplatRemoteModelVersionFetchCompletionCallback) {
        String str;
        C24750yX.A0I(list, xplatRemoteModelVersionFetchCompletionCallback);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VersionedCapability versionedCapabilityFromXplatValue = VersionedCapability.fromXplatValue(C18P.A08(it));
            if (versionedCapabilityFromXplatValue != null) {
                arrayListA0t.add(versionedCapabilityFromXplatValue);
            }
        }
        try {
            this.modelVersionFetcher.fetchServerPreferredVersions(arrayListA0t, xplatRemoteModelVersionFetchCompletionCallback);
        } catch (IllegalArgumentException e) {
            this.errorReporter.CqM(EnumC16870jG.LOGGING, "ArDelivery", AbstractC10760Rg.A0Z("XplatRemoteModelVersionFetcher hits illegal argument exception: ", AbstractC22810u3.A00(e)));
            str = "XplatRemoteModelVersionFetcher hits illegal argument exception";
            xplatRemoteModelVersionFetchCompletionCallback.onFailure(str);
        } catch (IllegalStateException e2) {
            this.errorReporter.CqM(EnumC16870jG.LOGGING, "ArDelivery", AbstractC10760Rg.A0Z("XplatRemoteModelVersionFetcher hits illegal state exception: ", AbstractC22810u3.A00(e2)));
            str = "XplatRemoteModelVersionFetcher hits illegal state exception";
            xplatRemoteModelVersionFetchCompletionCallback.onFailure(str);
        } catch (Exception e3) {
            this.errorReporter.CqM(EnumC16870jG.LOGGING, "ArDelivery", AbstractC10760Rg.A0Z("XplatRemoteModelVersionFetcher hits exception: ", AbstractC22810u3.A00(e3)));
            str = "XplatRemoteModelVersionFetcher hits exception";
            xplatRemoteModelVersionFetchCompletionCallback.onFailure(str);
        }
    }
}
