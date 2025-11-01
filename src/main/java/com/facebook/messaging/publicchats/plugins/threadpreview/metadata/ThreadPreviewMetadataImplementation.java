package com.facebook.messaging.publicchats.plugins.threadpreview.metadata;

import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.facebook.xapp.messaging.threadview.initparams.model.ThreadInitParamsMetadata;
import p000X.AnonymousClass883;
import p000X.InterfaceC22114Afw;

/* loaded from: classes5.dex */
public abstract class ThreadPreviewMetadataImplementation {
    public static final AnonymousClass883 A00 = new InterfaceC22114Afw() { // from class: X.883
        public final AnonymousClass289 A00 = ThreadPreviewParams.A04;

        @Override // p000X.InterfaceC22114Afw
        public AnonymousClass289 Auy() {
            return this.A00;
        }

        @Override // p000X.InterfaceC22114Afw
        public /* bridge */ /* synthetic */ ThreadInitParamsMetadata B08(ThreadViewParams threadViewParams) {
            C24750yX.A0G(threadViewParams, 0);
            return threadViewParams.A0F;
        }
    };
}
