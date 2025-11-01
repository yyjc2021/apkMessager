package kotlinx.serialization.encoding;

import kotlinx.serialization.descriptors.SerialDescriptor;
import p000X.InterfaceC874545e;
import p000X.OZ0;

/* loaded from: classes10.dex */
public interface Encoder {
    OZ0 ABO(SerialDescriptor serialDescriptor);

    void AQr(boolean z);

    void AQt(byte b);

    void AQu(double d);

    void AQw(SerialDescriptor serialDescriptor, int i);

    void AQx(float f);

    Encoder AQz(SerialDescriptor serialDescriptor);

    void AR0(int i);

    void AR2(long j);

    void AR4();

    void AR7(Object obj, InterfaceC874545e interfaceC874545e);

    void AR8(short s);

    void AR9(String str);
}
