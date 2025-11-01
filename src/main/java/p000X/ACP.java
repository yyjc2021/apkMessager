package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.base.Objects;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public final class ACP implements InterfaceC22104Afm {
    public final /* synthetic */ C174528Cw A00;
    public final /* synthetic */ C9Y9 A01;
    public final /* synthetic */ EffectItem A02;

    public ACP(C174528Cw c174528Cw, C9Y9 c9y9, EffectItem effectItem) {
        this.A00 = c174528Cw;
        this.A01 = c9y9;
        this.A02 = effectItem;
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2X(String str) {
        C24750yX.A0G(str, 0);
        EffectItem effectItem = this.A02;
        Long lA0k = AbstractC165617oR.A0k(effectItem);
        C174528Cw c174528Cw = this.A00;
        ConcurrentHashMap concurrentHashMap = c174528Cw.A0R;
        C9Y9 c9y9 = this.A01;
        if (Objects.equal(lA0k, concurrentHashMap.get(c9y9))) {
            concurrentHashMap.remove(c9y9);
            if (effectItem.A07()) {
                ((C201669ha) AbstractC165617oR.A0m(c174528Cw.A0B, c174528Cw.A0A, 67108)).A02("assets_loading_failure", str);
            }
            C8HU c8huA00 = C174528Cw.A00(c174528Cw);
            String strValueOf = String.valueOf(effectItem.A01());
            C24750yX.A0G(strValueOf, 0);
            Iterator it = c8huA00.A0S.iterator();
            while (it.hasNext()) {
                ((AbstractC1919993c) it.next()).A04(strValueOf, null);
            }
            A0L.A00(effectItem, AbstractC165617oR.A0m(c174528Cw.A0B, c174528Cw.A0A, 67184));
        }
    }

    @Override // p000X.InterfaceC22104Afm
    public void C2Z(EffectItem effectItem, C209529xi c209529xi) {
        C174528Cw c174528Cw = this.A00;
        if (c174528Cw.A02 != null) {
            Long lA0k = AbstractC165617oR.A0k(effectItem);
            ConcurrentHashMap concurrentHashMap = c174528Cw.A0R;
            C9Y9 c9y9 = this.A01;
            if (Objects.equal(lA0k, concurrentHashMap.get(c9y9))) {
                concurrentHashMap.remove(c9y9);
                if (effectItem.A07()) {
                    C201669ha c201669ha = (C201669ha) AbstractC165617oR.A0m(c174528Cw.A0B, c174528Cw.A0A, 67108);
                    String str = c209529xi.A0G;
                    String str2 = c209529xi.A01;
                    boolean zIsMarkerOn = C273418w.A0C(c201669ha.A00).isMarkerOn(579669752);
                    C78353kW c78353kW = C78343kV.A03;
                    if (zIsMarkerOn) {
                        c78353kW.A05("AvatarEffectDeliveryQPLLogger", "markEffectAssetsLoaded, ardEffectSessionId: %s, ardOperationId: %s", str, str2);
                        C273418w.A0C(c201669ha.A00).markerPoint(579669752, "assets_ready");
                        if (str != null) {
                            C273418w.A0C(c201669ha.A00).markerAnnotate(579669752, "ard_effect_session_id", str);
                        }
                        if (str2 != null) {
                            C273418w.A0C(c201669ha.A00).markerAnnotate(579669752, "ard_operation_id", str2);
                        }
                    } else {
                        AbstractC165607oQ.A1T(c78353kW, "AvatarEffectDeliveryQPLLogger", "markEffectAssetsLoaded skipped because marker is not started");
                    }
                }
                C174978Eu c174978EuA02 = C174528Cw.A02(c174528Cw, c9y9);
                AHP ahp = new AHP(c209529xi, c174528Cw.A0Q);
                InterfaceC21937Acw interfaceC21937Acw = c174528Cw.A02;
                if (interfaceC21937Acw != null) {
                    interfaceC21937Acw.CvW(ahp, c174978EuA02);
                }
                A0L.A00(effectItem, AbstractC165617oR.A0m(c174528Cw.A0B, c174528Cw.A0A, 67184));
            }
        }
    }
}
