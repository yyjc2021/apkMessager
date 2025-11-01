package p000X;

import android.net.Uri;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55071RZk implements C47R {
    public static final C55071RZk A00 = new C55071RZk();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("Uri", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        if (strANC.length() == 0) {
            return null;
        }
        return Uri.parse(strANC);
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0G(encoder, 0);
        if (obj == null) {
            encoder.AR4();
            return;
        }
        String string = obj.toString();
        if (string == null) {
            string = "";
        }
        encoder.AR9(string);
    }
}
