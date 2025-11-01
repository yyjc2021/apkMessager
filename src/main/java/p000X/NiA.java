package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes9.dex */
public final class NiA implements OTQ {
    public final /* synthetic */ EffectItem A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ boolean A02;

    public NiA(EffectItem effectItem, SettableFuture settableFuture, boolean z) {
        this.A00 = effectItem;
        this.A02 = z;
        this.A01 = settableFuture;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OTQ
    public final void Bwe(C48015Ms7 c48015Ms7) throws Exception {
        ARRequestAsset aRRequestAsset;
        boolean zA06;
        ARRequestAsset aRRequestAsset2;
        EffectItem effectItem = this.A00;
        boolean z = effectItem.A0n;
        Boolean boolValueOf = null;
        ImmutableList immutableListA02 = effectItem.A02(this.A02);
        if (z) {
            if (immutableListA02 != null && (aRRequestAsset2 = (ARRequestAsset) immutableListA02.get(0)) != null) {
                String str = aRRequestAsset2.A02.A09;
                C24750yX.A0G(str, 0);
                SettableFuture settableFutureA0f = C18N.A0f();
                c48015Ms7.A00.A00(new LVu(settableFutureA0f), str);
                zA06 = false;
                try {
                    ARRequestAsset aRRequestAsset3 = (ARRequestAsset) settableFutureA0f.get(5L, TimeUnit.SECONDS);
                    if (aRRequestAsset3 != null) {
                        if (c48015Ms7.A01.A06(aRRequestAsset3)) {
                            zA06 = true;
                        }
                    }
                } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                }
                boolValueOf = Boolean.valueOf(zA06);
            }
        } else if (immutableListA02 != null && (aRRequestAsset = (ARRequestAsset) immutableListA02.get(0)) != null) {
            zA06 = c48015Ms7.A01.A06(aRRequestAsset);
            boolValueOf = Boolean.valueOf(zA06);
        }
        this.A01.set(AbstractC22359AkK.A1Y(boolValueOf) ? EnumC39817IvO.A02 : EnumC39817IvO.A04);
    }
}
