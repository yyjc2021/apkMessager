package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.time.DateTimeException;
import java.time.Instant;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* renamed from: X.RZo */
/* loaded from: classes10.dex */
public final class C55075RZo implements C47R {
    public static final C55075RZo A00 = new C55075RZo();
    public static final SerialDescriptor A01 = AbstractC51136Okk.A02("X.5HX", C5IW.A00);

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) throws Exception {
        C24750yX.A0G(decoder, 0);
        C5HX c5hx = C5HX.A01;
        String strANC = decoder.ANC();
        InterfaceC56074RvO interfaceC56074RvO = AbstractC53343QCz.A00;
        boolean zA0Q = C24750yX.A0Q(0, strANC, interfaceC56074RvO);
        try {
            RZA rza = ((C53873Qhk) interfaceC56074RvO.CgS(strANC)).A00;
            C53737Qa3 c53737Qa3A00 = rza.A03.A00();
            RKK rkkA00 = rza.A02.A00();
            RZ7 rz7AIY = rza.A01.AIY();
            Integer num = rz7AIY.A03;
            QVM.A00(num, "year");
            rz7AIY.A03 = Integer.valueOf(num.intValue() % HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            try {
                long jA00 = AbstractC53294QAv.A00(AbstractC50863Ofy.A0D(rza.A01.A03) / HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, 315569520000L);
                long epochDay = rz7AIY.A00().A00.toEpochDay();
                long jA002 = AbstractC53295QAw.A00(jA00, (((epochDay > 2147483647L ? Integer.MAX_VALUE : epochDay < -2147483648L ? Integer.MIN_VALUE : (int) epochDay) * 86400) + rkkA00.A00.toSecondOfDay()) - c53737Qa3A00.A00.getTotalSeconds());
                C5HX c5hx2 = C5HX.A02;
                if (jA002 >= c5hx2.A00.getEpochSecond()) {
                    C5HX c5hx3 = C5HX.A01;
                    if (jA002 <= c5hx3.A00.getEpochSecond()) {
                        try {
                            Instant instantOfEpochSecond = Instant.ofEpochSecond(jA002, rza.A02.A03 != null ? r2.intValue() : 0);
                            C24750yX.A0C(instantOfEpochSecond);
                            return new C5HX(instantOfEpochSecond);
                        } catch (Exception e) {
                            if ((e instanceof ArithmeticException) || (e instanceof DateTimeException)) {
                                return jA002 > 0 ? c5hx3 : c5hx2;
                            }
                            throw e;
                        }
                    }
                }
                throw new C52322Pkd("The parsed date is outside the range representable by Instant");
            } catch (ArithmeticException e2) {
                throw new C52322Pkd("The parsed date is outside the range representable by Instant", e2);
            }
        } catch (IllegalArgumentException e3) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to parse an instant from '");
            sbA0k.append((Object) strANC);
            String strA0g = AnonymousClass001.A0g(sbA0k, '\'');
            C24750yX.A0G(strA0g, zA0Q ? 1 : 0);
            throw new C52322Pkd(strA0g, e3);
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
