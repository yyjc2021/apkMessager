package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

/* renamed from: X.RaA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55093RaA implements C47R {
    public static final C55093RaA A00 = new C55093RaA();
    public static final SerialDescriptor A01 = new C5IX("X.0kl", C5IW.A00);

    public static final void A00(String str, int i) {
        if (str.charAt(i) == '-') {
            return;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Expected '-' (hyphen) at index ");
        sbA0k.append(i);
        sbA0k.append(", but was '");
        sbA0k.append(str.charAt(i));
        sbA0k.append('\'');
        throw C18O.A0R(sbA0k);
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        String strANC = decoder.ANC();
        C24750yX.A0G(strANC, 0);
        if (strANC.length() != 36) {
            throw AnonymousClass001.A0L("Expected a 36-char string in the standard uuid format.");
        }
        C18670md c18670md = C18670md.A03;
        long jA04 = AbstractC18850mx.A04(strANC, c18670md, 0, 8);
        A00(strANC, 8);
        long jA042 = AbstractC18850mx.A04(strANC, c18670md, 9, 13);
        A00(strANC, 13);
        long jA043 = AbstractC18850mx.A04(strANC, c18670md, 14, 18);
        A00(strANC, 18);
        long jA044 = AbstractC18850mx.A04(strANC, c18670md, 19, 23);
        A00(strANC, 23);
        long j = (jA04 << 32) | (jA042 << 16) | jA043;
        long jA045 = AbstractC18850mx.A04(strANC, c18670md, 24, 36) | (jA044 << 48);
        if (j == 0 && jA045 == 0) {
            return C17640kl.A00;
        }
        C17640kl c17640kl = new C17640kl();
        c17640kl.mostSignificantBits = j;
        c17640kl.leastSignificantBits = jA045;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c17640kl;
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
