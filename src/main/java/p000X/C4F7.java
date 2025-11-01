package p000X;

import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.4F7, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4F7 extends AbstractC872043v {
    public final C47R A00;

    public C4F7(C47R c47r) {
        this.A00 = c47r;
    }

    public abstract void A08(Object obj, int i, Object obj2);

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public abstract SerialDescriptor getDescriptor();

    @Override // p000X.InterfaceC874545e
    public void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        int iA01 = A01(obj);
        SerialDescriptor descriptor = getDescriptor();
        C24750yX.A0G(descriptor, 1);
        OZ0 oz0ABO = encoder.ABO(descriptor);
        Iterator itA07 = A07(obj);
        for (int i = 0; i < iA01; i++) {
            oz0ABO.AR6(itA07.next(), this.A00, descriptor, i);
        }
        oz0ABO.ARW();
    }
}
