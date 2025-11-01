package com.facebook.messaging.communitymessaging.mccoreevents.plugins.threadviewinitparamsmetadataprovider;

import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParams;
import com.facebook.xapp.messaging.feature.communitymessaging.coreevents.threadinitparamsmetadata.MessengerCommunityCoreEventsThreadInitParamsSpec;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.C88H;
import p000X.InterfaceC22114Afw;

/* loaded from: classes5.dex */
public abstract class MessengerCommunityCoreEventsThreadInitParamsMetadataProviderImpl {
    public static final C88H A00 = new InterfaceC22114Afw() { // from class: X.88H
        public final AnonymousClass289 A00;

        {
            C77j c77j = MessengerCommunityCoreEventsThreadInitParamsSpec.A00;
            this.A00 = C77j.A00;
        }

        @Override // p000X.InterfaceC22114Afw
        public AnonymousClass289 Auy() {
            return this.A00;
        }

        @Override // p000X.InterfaceC22114Afw
        public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
            C24750yX.A0G(threadViewParams, 0);
            return new MessengerCommunityCoreEventsThreadInitParams(Long.valueOf(threadViewParams.A05), threadViewParams.A0E.toString());
        }
    };
}
