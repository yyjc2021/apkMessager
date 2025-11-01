package com.facebook.cameracore.ardelivery.effectmetadatamanager.models;

import java.util.List;
import p000X.C0RU;

/* loaded from: classes5.dex */
public abstract class EffectMetadataCompletionCallback {
    public EffectMetadataCompletionCallback() {
        throw C0RU.createAndThrow();
    }

    public abstract void onFail(String str);

    public abstract void onSuccess(List list);
}
