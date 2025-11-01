package p000X;

import java.time.DateTimeException;
import java.time.ZoneId;
import kotlinx.datetime.TimeZone$Companion;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZn, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55074RZn implements C47R {
    public static final C55074RZn A00 = new C55074RZn();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.Rh2", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) throws Exception {
        C24750yX.A0G(decoder, 0);
        TimeZone$Companion timeZone$Companion = QQZ.Companion;
        String strANC = decoder.ANC();
        C24750yX.A0G(strANC, 0);
        try {
            ZoneId zoneIdOf = ZoneId.of(strANC);
            C24750yX.A0C(zoneIdOf);
            QQZ qqzA00 = TimeZone$Companion.A00(zoneIdOf);
            if (qqzA00 instanceof Rh2) {
                return qqzA00;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Timezone identifier '");
            sbA0k.append(qqzA00);
            throw new C79363mS(AnonymousClass001.A0e("' does not correspond to a fixed-offset timezone", sbA0k));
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
