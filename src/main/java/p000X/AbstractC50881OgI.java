package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.OgI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50881OgI implements OZ0, Encoder {
    public static void A00(SerialDescriptor serialDescriptor, AbstractC50881OgI abstractC50881OgI, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        abstractC50881OgI.A01(serialDescriptor, i);
    }

    public abstract void A01(SerialDescriptor serialDescriptor, int i);

    public abstract void AQr(boolean z);

    @Override // p000X.OZ0
    public final void AQs(SerialDescriptor serialDescriptor, int i, boolean z) {
        A00(serialDescriptor, this, i);
        AQr(z);
    }

    public abstract void AQt(byte b);

    public abstract void AQu(double d);

    @Override // p000X.OZ0
    public final void AQv(SerialDescriptor serialDescriptor, double d, int i) {
        A00(serialDescriptor, this, i);
        AQu(d);
    }

    public abstract void AQx(float f);

    @Override // p000X.OZ0
    public final void AQy(SerialDescriptor serialDescriptor, float f, int i) {
        A00(serialDescriptor, this, i);
        AQx(f);
    }

    public abstract Encoder AQz(SerialDescriptor serialDescriptor);

    public abstract void AR0(int i);

    @Override // p000X.OZ0
    public final void AR1(SerialDescriptor serialDescriptor, int i, int i2) {
        A00(serialDescriptor, this, i);
        AR0(i2);
    }

    public abstract void AR2(long j);

    @Override // p000X.OZ0
    public final void AR3(SerialDescriptor serialDescriptor, int i, long j) {
        A00(serialDescriptor, this, i);
        AR2(j);
    }

    @Override // p000X.OZ0
    public void AR5(Object obj, InterfaceC874545e interfaceC874545e, SerialDescriptor serialDescriptor, int i) {
        AbstractC93754aD.A1K(serialDescriptor, interfaceC874545e);
        A01(serialDescriptor, i);
        if (interfaceC874545e.getDescriptor().BZd() || obj != null) {
            AR7(obj, interfaceC874545e);
        } else {
            AR4();
        }
    }

    @Override // p000X.OZ0
    public void AR6(Object obj, InterfaceC874545e interfaceC874545e, SerialDescriptor serialDescriptor, int i) {
        C24750yX.A0G(serialDescriptor, 0);
        C24750yX.A0G(interfaceC874545e, 2);
        A01(serialDescriptor, i);
        AR7(obj, interfaceC874545e);
    }

    public abstract void AR7(Object obj, InterfaceC874545e interfaceC874545e);

    public abstract void AR8(short s);

    public abstract void AR9(String str);

    @Override // p000X.OZ0
    public final void ARA(String str, SerialDescriptor serialDescriptor, int i) {
        AbstractC93754aD.A1K(serialDescriptor, str);
        A01(serialDescriptor, i);
        AR9(str);
    }
}
