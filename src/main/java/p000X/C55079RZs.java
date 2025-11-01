package p000X;

import java.time.DateTimeException;
import java.time.ZoneId;
import kotlinx.datetime.TimeZone$Companion;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55079RZs implements C47R {
    public static final C55079RZs A00 = new C55079RZs();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.QQZ", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) throws Exception {
        C24750yX.A0G(decoder, 0);
        TimeZone$Companion timeZone$Companion = QQZ.Companion;
        String strANC = decoder.ANC();
        C24750yX.A0G(strANC, 0);
        try {
            ZoneId zoneIdOf = ZoneId.of(strANC);
            C24750yX.A0C(zoneIdOf);
            return TimeZone$Companion.A00(zoneIdOf);
        } catch (Exception e) {
            if (e instanceof DateTimeException) {
                throw new C52323Pke(e);
            }
            throw e;
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        QQZ qqz = (QQZ) obj;
        C24750yX.A0I(encoder, qqz);
        String id = qqz.A00.getId();
        C24750yX.A0C(id);
        encoder.AR9(id);
    }
}
