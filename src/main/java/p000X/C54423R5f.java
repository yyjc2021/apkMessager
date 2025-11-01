package p000X;

import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.R5f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54423R5f implements InterfaceC55908RsA {
    public final ValueMapFilterModel A00;

    @NeverInline
    public C54423R5f(ValueMapFilterModel valueMapFilterModel) {
        C24750yX.A0G(valueMapFilterModel, 1);
        this.A00 = valueMapFilterModel;
    }

    @Override // p000X.InterfaceC55908RsA
    public C53536QNb AKf(QFP qfp, String str) {
        C24750yX.A0G(qfp, 1);
        return new C53536QNb(qfp, -1.0f);
    }

    @Override // p000X.InterfaceC55908RsA
    public void CAq() {
    }

    @Override // p000X.InterfaceC55908RsA
    public void DHN(C54357R2e c54357R2e, int i) {
        Float fA00;
        Set setKeySet = c54357R2e.A02.keySet();
        C24750yX.A0C(setKeySet);
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            C24750yX.A0G(strA0h, 0);
            C53536QNb c53536QNb = (C53536QNb) c54357R2e.A02.get(strA0h);
            if (c53536QNb != null && (fA00 = c53536QNb.A00(i)) != null) {
                this.A00.A04(strA0h, fA00);
            }
        }
    }

    @Override // p000X.InterfaceC55908RsA
    public void DIK(C54357R2e c54357R2e, Map map, int i) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            long jA07 = AnonymousClass001.A07(entryA13.getKey());
            InterfaceC55544RkD interfaceC55544RkD = (InterfaceC55544RkD) entryA13.getValue();
            int i2 = ((int) jA07) + i;
            if (interfaceC55544RkD instanceof RB3) {
                RB3 rb3 = (RB3) interfaceC55544RkD;
                QQX qqx = rb3.A00;
                Iterator itA122 = AnonymousClass001.A12(rb3.A01);
                while (itA122.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                    c54357R2e.A01(qqx, AnonymousClass001.A0j(entryA132), C18N.A00(entryA132.getValue()), i2);
                }
            }
        }
    }
}
