package p000X;

import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class NiF implements OTS {
    public final /* synthetic */ VersionedCapability A00;
    public final /* synthetic */ Function1 A01;

    public NiF(VersionedCapability versionedCapability, Function1 function1) {
        this.A00 = versionedCapability;
        this.A01 = function1;
    }

    @Override // p000X.OTS
    public final void CFa(NjK njK) {
        VersionedCapability versionedCapability = this.A00;
        njK.A03(new NiD(versionedCapability, this.A01), ImmutableList.m411of((Object) versionedCapability), false);
    }
}
