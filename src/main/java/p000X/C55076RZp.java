package p000X;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RZp, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55076RZp implements C47R {
    public static final C55076RZp A00 = new C55076RZp();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.RKJ", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        InterfaceC56074RvO interfaceC56074RvO = QCS.A00;
        C0K4 c0k4 = QVM.A00;
        InterfaceC56074RvO interfaceC56074RvO2 = (InterfaceC56074RvO) c0k4.getValue();
        boolean zA0Q = C24750yX.A0Q(0, strANC, interfaceC56074RvO2);
        if (interfaceC56074RvO2 != c0k4.getValue()) {
            return interfaceC56074RvO2.CgS(strANC);
        }
        try {
            LocalDate localDate = LocalDate.parse(strANC);
            C24750yX.A0G(localDate, zA0Q ? 1 : 0);
            RKJ rkj = new RKJ();
            rkj.A00 = localDate;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return rkj;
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
