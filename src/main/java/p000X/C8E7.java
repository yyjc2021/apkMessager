package p000X;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8E7, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8E7 implements InterfaceC22174Ah2 {
    public C8E6 A00;
    public C8EC A01;
    public Map A02;
    public final InterfaceC22229Ai7 A03;

    public C8E7(InterfaceC22229Ai7 interfaceC22229Ai7) {
        C24750yX.A0G(interfaceC22229Ai7, 1);
        this.A03 = interfaceC22229Ai7;
    }

    public static final void A00(C8E7 c8e7) {
        Collection collectionValues;
        C8E4 c8e4;
        InterfaceC22228Ai6 interfaceC22228Ai6;
        InterfaceC22229Ai7 interfaceC22229Ai7 = c8e7.A03;
        interfaceC22229Ai7.Bgh("recording_enable_encoding_audio");
        interfaceC22229Ai7.Bgh("recording_enable_encoding_video");
        interfaceC22229Ai7.Bgh("recording_enable_encoding");
        C8E6 c8e6 = c8e7.A00;
        if (c8e6 != null && (interfaceC22228Ai6 = (c8e4 = c8e6.A00).A0C) != null) {
            c8e4.A07.post(new AU4(interfaceC22228Ai6, c8e4, interfaceC22228Ai6.now()));
        }
        Map map = c8e7.A02;
        if (map == null || (collectionValues = map.values()) == null) {
            return;
        }
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            ((InterfaceC22248AiS) it.next()).DC5(new AFS(c8e7));
        }
    }

    @Override // p000X.InterfaceC22174Ah2
    public void ATv(Map map) {
        map.put("av_synchronizer_type", "NaiveAVSynchronizer");
    }

    @Override // p000X.InterfaceC22174Ah2
    public void CiY(C8E6 c8e6, C8EC c8ec, Map map) {
        AbstractC93764aE.A13(map, c8ec, c8e6);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            if (((InterfaceC22248AiS) entryA13.getValue()).BW2()) {
                AbstractC93754aD.A1Q(entryA13, linkedHashMapA10);
            }
        }
        this.A02 = linkedHashMapA10;
        this.A00 = c8e6;
        this.A01 = c8ec;
    }

    @Override // p000X.InterfaceC22174Ah2
    public void DCp(C209439xZ c209439xZ, InterfaceC22013AeB interfaceC22013AeB) {
        Collection<InterfaceC22248AiS> collectionValues;
        C10700Qz c10700Qz = new C10700Qz();
        c10700Qz.element = -1L;
        C10700Qz c10700Qz2 = new C10700Qz();
        c10700Qz2.element = -1L;
        C10700Qz c10700Qz3 = new C10700Qz();
        c10700Qz3.element = -1L;
        C10700Qz c10700Qz4 = new C10700Qz();
        c10700Qz4.element = -1L;
        this.A03.A8h("av_synchronizer_type", "NaiveAVSynchronizer");
        Map map = this.A02;
        AtomicInteger atomicInteger = new AtomicInteger(map != null ? map.size() : 0);
        Map map2 = this.A02;
        if (map2 == null || (collectionValues = map2.values()) == null) {
            return;
        }
        for (InterfaceC22248AiS interfaceC22248AiS : collectionValues) {
            if (interfaceC22248AiS.BW2()) {
                interfaceC22248AiS.DBe(c209439xZ.A00(), new C21273AFc(interfaceC22013AeB, this, atomicInteger, c10700Qz2, c10700Qz3, c10700Qz4, c10700Qz));
            }
        }
    }
}
