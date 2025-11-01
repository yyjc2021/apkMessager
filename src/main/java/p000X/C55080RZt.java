package p000X;

import java.time.DateTimeException;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalQuery;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55080RZt implements C47R {
    public static final C55080RZt A00 = new C55080RZt();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.Qa3", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C0K4 c0k4;
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        C0K4 c0k42 = QDW.A01;
        RZ8 rz8 = (RZ8) c0k42.getValue();
        C18O.A1K(strANC, 0, rz8);
        if (rz8 == c0k42.getValue()) {
            c0k4 = QDE.A02;
        } else if (rz8 == QDW.A02.getValue()) {
            c0k4 = QDE.A01;
        } else {
            if (rz8 != QDW.A00.getValue()) {
                return rz8.CgS(strANC);
            }
            c0k4 = QDE.A00;
        }
        DateTimeFormatter dateTimeFormatter = (DateTimeFormatter) c0k4.getValue();
        C24750yX.A0C(dateTimeFormatter);
        try {
            return new C53737Qa3((ZoneOffset) dateTimeFormatter.parse(strANC, new TemporalQuery() { // from class: X.RWo
                @Override // java.time.temporal.TemporalQuery
                public final Object queryFrom(TemporalAccessor temporalAccessor) {
                    return ZoneOffset.from(temporalAccessor);
                }
            }));
        } catch (DateTimeException e) {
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
