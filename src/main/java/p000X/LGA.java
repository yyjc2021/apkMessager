package p000X;

import com.facebook.models.ModelMetadata;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class LGA implements InterfaceC878647k {

    /* renamed from: $t */
    public final int f2705$t;
    public final Object A00;

    public LGA(O4T o4t, int i) {
        this.f2705$t = i;
        this.A00 = o4t;
    }

    public static AbstractC62992t9 A00(ModelMetadata modelMetadata, LGA lga) {
        String asset = modelMetadata.getAsset("lite_model");
        AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) ((O4T) lga.A00).A02;
        Preconditions.checkNotNull(asset);
        abstractC62992t9.set(asset);
        return abstractC62992t9;
    }

    public static ListenableFuture A01(LGA lga, String str) {
        C18960nH.A0F(str, "model is not available");
        ((AbstractC62992t9) ((O4T) lga.A00).A02).set(null);
        return null;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        switch (this.f2705$t) {
            case 0:
                ModelMetadata modelMetadata = (ModelMetadata) obj;
                if (modelMetadata == null) {
                    return A01(this, "CloakingDetectionFbnetQatBulkPredictor");
                }
                String asset = modelMetadata.getAsset("lite_model");
                O4T o4t = (O4T) this.A00;
                ((NE1) o4t.A00).A00 = String.valueOf(modelMetadata.getVersion());
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) o4t.A02;
                Preconditions.checkNotNull(asset);
                abstractC62992t9.set(asset);
                return abstractC62992t9;
            case 1:
                ModelMetadata modelMetadata2 = (ModelMetadata) obj;
                return modelMetadata2 == null ? A01(this, "CloakingDetectionTorchTextPDCNNPredictor") : A00(modelMetadata2, this);
            case 2:
                ModelMetadata modelMetadata3 = (ModelMetadata) obj;
                return modelMetadata3 == null ? A01(this, "PhishingDetectionBytedocTextPredictor") : A00(modelMetadata3, this);
            case 3:
                ModelMetadata modelMetadata4 = (ModelMetadata) obj;
                return modelMetadata4 == null ? A01(this, "PhishingDetectionFbnetBulkPredictor") : A00(modelMetadata4, this);
            default:
                return (ListenableFuture) ((Function1) this.A00).invoke(obj);
        }
    }

    public LGA(Function1 function1, int i) {
        this.f2705$t = i;
        this.A00 = function1;
    }
}
