package p000X;

import com.facebook.models.ModelLoader;
import com.facebook.models.ModelLoaderCallbacks;
import com.facebook.models.ModelMetadata;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.5X8, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5X8 implements ModelLoaderCallbacks {
    public final /* synthetic */ ModelLoader A00;
    public final /* synthetic */ SettableFuture A01;

    public C5X8(ModelLoader modelLoader, SettableFuture settableFuture) {
        this.A00 = modelLoader;
        this.A01 = settableFuture;
    }

    @Override // com.facebook.models.ModelLoaderCallbacks
    public void onError(String str) {
        Class cls = ModelLoader.TAG;
        C18960nH.A0C(ModelLoader.class, "Failed to resolve ModelMetadata: %s", str);
        this.A01.setException(AnonymousClass001.A0H(str));
    }

    @Override // com.facebook.models.ModelLoaderCallbacks
    public void onResult(ModelMetadata modelMetadata) {
        this.A01.set(modelMetadata);
    }
}
