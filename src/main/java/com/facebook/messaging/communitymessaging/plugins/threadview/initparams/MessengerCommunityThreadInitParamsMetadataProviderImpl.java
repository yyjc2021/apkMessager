package com.facebook.messaging.communitymessaging.plugins.threadview.initparams;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata.MessengerCommunityThreadInitParamsMetadata;
import com.facebook.xapp.messaging.feature.communitymessaging.threadinitparamsmetadata.MessengerCommunityThreadInitParamsMetadataSpec;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.C88C;
import p000X.InterfaceC22114Afw;

/* loaded from: classes5.dex */
public abstract class MessengerCommunityThreadInitParamsMetadataProviderImpl {
    public static final C88C A00 = new InterfaceC22114Afw() { // from class: X.88C
        public final AnonymousClass289 A00;

        {
            C88E c88e = MessengerCommunityThreadInitParamsMetadataSpec.A00;
            this.A00 = C88E.A00;
        }

        @Override // p000X.InterfaceC22114Afw
        public AnonymousClass289 Auy() {
            return this.A00;
        }

        @Override // p000X.InterfaceC22114Afw
        public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
            C24750yX.A0G(threadViewParams, 0);
            ThreadKey threadKey = threadViewParams.A08;
            if (threadKey == null) {
                return null;
            }
            long j = threadViewParams.A04;
            if (threadKey.A1H()) {
                return new MessengerCommunityThreadInitParamsMetadata(Long.valueOf(j));
            }
            return null;
        }
    };
}
