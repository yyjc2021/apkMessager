package p000X;

import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RZr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55078RZr implements C47R {
    public static final C55078RZr A00 = new C55078RZr();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.RKK", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        C0K4 c0k4 = QD2.A00;
        RZ8 rz8 = (RZ8) c0k4.getValue();
        boolean zA0Q = C24750yX.A0Q(0, strANC, rz8);
        if (rz8 != c0k4.getValue()) {
            return rz8.CgS(strANC);
        }
        try {
            LocalTime localTime = LocalTime.parse(strANC);
            C24750yX.A0G(localTime, zA0Q ? 1 : 0);
            RKK rkk = new RKK();
            rkk.A00 = localTime;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return rkk;
        } catch (DateTimeParseException e) {
            throw new C52322Pkd(e);
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C24750yX.A0I(encoder, obj);
        encoder.AR9(obj.toString());
    }
}
