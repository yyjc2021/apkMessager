package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.J8l, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40290J8l {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public List A04;
    public Map A05;
    public volatile C48015Ms7 A06;

    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(InterfaceC44080Kql interfaceC44080Kql, OW7 ow7, ImmutableList immutableList, String str, boolean z) {
        C24750yX.A0G(str, 5);
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this) {
            ARRequestAsset aRRequestAsset = (ARRequestAsset) immutableList.get(0);
            if (aRRequestAsset != null) {
                Map map = this.A05;
                String str2 = aRRequestAsset.A02.A09;
                C24750yX.A0C(str2);
                map.put(str2, EnumC39817IvO.A03);
            }
        }
        ((MY6) C273418w.A0D(this.A01)).A00(new NiB(interfaceC44080Kql, new K47(ow7, this, immutableList), immutableList, str, atomicReference, z));
    }

    public final synchronized void A01(InterfaceC44283Ku4 interfaceC44283Ku4) {
        if (this.A06 != null) {
            interfaceC44283Ku4.C7D();
        } else {
            this.A04.add(interfaceC44283Ku4);
        }
    }
}
