package p000X;

import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class NiB implements OTQ {
    public final /* synthetic */ InterfaceC44080Kql A00;
    public final /* synthetic */ K47 A01;
    public final /* synthetic */ ImmutableList A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ AtomicReference A04;
    public final /* synthetic */ boolean A05;

    public NiB(InterfaceC44080Kql interfaceC44080Kql, K47 k47, ImmutableList immutableList, String str, AtomicReference atomicReference, boolean z) {
        this.A05 = z;
        this.A02 = immutableList;
        this.A04 = atomicReference;
        this.A03 = str;
        this.A01 = k47;
        this.A00 = interfaceC44080Kql;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OTQ
    public final void Bwe(C48015Ms7 c48015Ms7) throws Exception {
        boolean z = this.A05;
        Object objA00 = null;
        E e = this.A02.get(0);
        if (z) {
            ARRequestAsset aRRequestAsset = (ARRequestAsset) e;
            if (aRRequestAsset != null) {
                String str = this.A03;
                K47 k47 = this.A01;
                InterfaceC44080Kql interfaceC44080Kql = this.A00;
                String str2 = aRRequestAsset.A02.A09;
                C48168MvA c48168MvAA00 = NG2.A00(str);
                C24750yX.A0H(str2, 0, k47);
                c48168MvAA00.A04 = false;
                objA00 = C48015Ms7.A00(c48015Ms7, interfaceC44080Kql, k47, c48168MvAA00, str2);
            }
        } else if (e != 0) {
            String str3 = this.A03;
            K47 k472 = this.A01;
            C48168MvA c48168MvAA002 = NG2.A00(str3);
            C24750yX.A0G(k472, 2);
            NjK njK = c48015Ms7.A01;
            C24750yX.A0G(c48168MvAA002, 1);
            objA00 = NjK.A00(null, new NiO(k472, 0), njK.A06, njK, c48168MvAA002, C24750yX.A07(e), false);
        }
        this.A04.set(objA00);
    }
}
