package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* renamed from: X.KJs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42745KJs implements InterfaceC44482KxO {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ JWR A01;
    public final /* synthetic */ KQB A02;

    public C42745KJs(Context context, JWR jwr, KQB kqb) {
        this.A01 = jwr;
        this.A00 = context;
        this.A02 = kqb;
    }

    @Override // p000X.InterfaceC44482KxO
    public void ATH(C39368Inp c39368Inp) {
        JWR jwr = this.A01;
        jwr.A00 = XplatRemoteAsset.UNKNOWN;
        C37876HzS c37876HzSA00 = jwr.A00();
        C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, "editor_native_prefetch_end");
        C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, (short) 3);
    }

    @Override // p000X.InterfaceC44482KxO
    public void DE2() {
        JWR jwr = this.A01;
        jwr.A00 = "warm";
        C24750yX.A0G(AbstractC10760Rg.A0Z("AEv2 - screen query prefetch success ", C065606s.A09(C06q.A08, this.A02.A00())), 1);
        C37876HzS c37876HzSA00 = jwr.A00();
        C273418w.A0C(c37876HzSA00.A00).markerPoint(231933580, "editor_native_prefetch_end");
        C273418w.A0C(c37876HzSA00.A00).markerEnd(231933580, (short) 2);
    }
}
