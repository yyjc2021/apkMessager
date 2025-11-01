package p000X;

import com.facebook.cameracore.ardelivery.model.ModelPathsHolder;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NiD implements OTR {
    public final /* synthetic */ VersionedCapability A00;
    public final /* synthetic */ Function1 A01;

    public NiD(VersionedCapability versionedCapability, Function1 function1) {
        this.A00 = versionedCapability;
        this.A01 = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @Override // p000X.OTR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BwO(C48303Myv c48303Myv, Exception exc) {
        Integer numValueOf;
        if (c48303Myv != null) {
            ModelPathsHolder modelPathsHolder = (ModelPathsHolder) c48303Myv.A00.get(this.A00);
            numValueOf = modelPathsHolder != null ? Integer.valueOf(modelPathsHolder.mVersion) : null;
        }
        this.A01.invoke(numValueOf);
    }
}
