package p000X;

import java.util.ArrayList;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RZm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55073RZm implements C47R {
    public static final C55073RZm A00 = new C55073RZm();
    public static final C47R A01 = C55451Ri5.A00;

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        int[] iArr = (int[]) decoder.AN9(A01);
        ArrayList arrayListA0u = AnonymousClass001.A0u(iArr.length);
        for (int i : iArr) {
            arrayListA0u.add(Byte.valueOf((byte) (i & 255)));
        }
        return AbstractC12100Xa.A16(arrayListA0u);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        SerialDescriptor descriptor = A01.getDescriptor();
        C24750yX.A0G(descriptor, 1);
        if (AbstractC18130li.A0Q("com.meta.mfa.credentials.MfaByteArray")) {
            throw AnonymousClass001.A0L("Blank serial names are prohibited");
        }
        if (descriptor.AvE() instanceof AbstractC55417RhX) {
            throw AnonymousClass001.A0L("For primitive descriptors please use 'PrimitiveSerialDescriptor' instead");
        }
        if ("com.meta.mfa.credentials.MfaByteArray".equals(descriptor.BD6())) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0y("The name of the wrapped descriptor (", "com.meta.mfa.credentials.MfaByteArray", ") cannot be the same as the name of the original descriptor (", descriptor.BD6(), ')'));
        }
        C55094RaB c55094RaB = new C55094RaB();
        c55094RaB.A01 = descriptor;
        c55094RaB.A00 = "com.meta.mfa.credentials.MfaByteArray";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55094RaB;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        byte[] bArr = (byte[]) obj;
        C24750yX.A0I(encoder, bArr);
        ArrayList arrayListA0u = AnonymousClass001.A0u(bArr.length);
        for (byte b : bArr) {
            AnonymousClass001.A1J(arrayListA0u, b & 255);
        }
        encoder.AR7(AbstractC12100Xa.A18(arrayListA0u), A01);
    }
}
