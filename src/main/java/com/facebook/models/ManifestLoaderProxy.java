package com.facebook.models;

import com.facebook.models.interfaces.IManifestLoader;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* loaded from: classes9.dex */
public abstract class ManifestLoaderProxy {
    public final IManifestLoader mManifestLoader;

    public abstract ListenableFuture load(String str, long j, Map map);

    public abstract ListenableFuture load(String str, Map map);
}
