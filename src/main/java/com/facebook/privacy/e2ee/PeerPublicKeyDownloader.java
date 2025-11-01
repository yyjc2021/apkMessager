package com.facebook.privacy.e2ee;

import java.util.List;

/* loaded from: classes9.dex */
public interface PeerPublicKeyDownloader {

    public interface Callback {
        void onFailure(Throwable th);

        void onSuccess(List list);
    }

    void downloadPeerPublicKeys(Callback callback);
}
