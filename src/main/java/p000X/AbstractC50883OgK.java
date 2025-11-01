package p000X;

import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.OgK */
/* loaded from: classes10.dex */
public abstract class AbstractC50883OgK extends AbstractC872043v {
    public final C47R A00;
    public final C47R A01;

    public AbstractC50883OgK(C47R c47r, C47R c47r2) {
        this.A00 = c47r;
        this.A01 = c47r2;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0048  */
    @Override // p000X.AbstractC872043v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A03(Object obj, InterfaceC56098Rvo interfaceC56098Rvo, int i, boolean z) {
        int iAMp;
        Object objAN8;
        Map map = (Map) obj;
        C24750yX.A0G(interfaceC56098Rvo, 0);
        C24750yX.A0G(map, 2);
        SerialDescriptor descriptor = getDescriptor();
        Object objAN82 = interfaceC56098Rvo.AN8(this.A00, descriptor, i);
        if (z) {
            iAMp = interfaceC56098Rvo.AMp(descriptor);
            if (iAMp != i + 1) {
                throw AbstractC50864Ofz.A0p("Value must follow key in a map, index for key: ", ", returned index for value: ", i, iAMp);
            }
        } else {
            iAMp = i + 1;
        }
        if (map.containsKey(objAN82)) {
            C47R c47r = this.A01;
            if (c47r.getDescriptor().AvE() instanceof AbstractC55417RhX) {
                objAN8 = interfaceC56098Rvo.AN8(this.A01, descriptor, iAMp);
            } else {
                C0NO.A0H(objAN82, map);
                objAN8 = interfaceC56098Rvo.AN8(c47r, descriptor, iAMp);
            }
        }
        map.put(objAN82, objAN8);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return ((C55431Rhl) this).A00;
    }

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        A01(obj);
        SerialDescriptor descriptor = getDescriptor();
        C24750yX.A0G(descriptor, 1);
        OZ0 oz0ABO = encoder.ABO(descriptor);
        Iterator itA07 = A07(obj);
        int i = 0;
        while (itA07.hasNext()) {
            Map.Entry entry = (Map.Entry) itA07.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i2 = i + 1;
            oz0ABO.AR6(key, this.A00, descriptor, i);
            i = i2 + 1;
            oz0ABO.AR6(value, this.A01, descriptor, i2);
        }
        oz0ABO.ARW();
    }
}
