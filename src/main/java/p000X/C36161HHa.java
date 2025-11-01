package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;
import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36161HHa implements C44E {
    public static final C36161HHa A00;
    public static final SerialDescriptor A01;

    static {
        C36161HHa c36161HHa = new C36161HHa();
        A00 = c36161HHa;
        C2WO c2woA0p = ECJ.A0p("com.facebook.payments.p2m.messenger.plugins.payment.ctahandler.informationalmessagebottomsheet.P2mInformationalMessageBottomSheetXmaHandler.ActionContentBlob", c36161HHa, 4);
        c2woA0p.A01("bottom_sheet_pct_height");
        c2woA0p.A00(TraceFieldType.ContentType);
        c2woA0p.A01("target_id");
        c2woA0p.A01("extra_data");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        C47R[] c47rArr = C31742Erh.A04;
        C55085RZy c55085RZy = C55085RZy.A00;
        C5IV c5iv = C5IV.A01;
        return new C47R[]{c55085RZy, c5iv, AbstractC53297QAy.A00(c5iv), AbstractC53297QAy.A00(c47rArr[3])};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        C47R[] c47rArr = C31742Erh.A04;
        String strAND = null;
        float fAMs = 0.0f;
        String strA0k = null;
        Map map = null;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (2 != (i & 2)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 2);
                    throw C0RU.createAndThrow();
                }
                C31742Erh c31742Erh = new C31742Erh();
                if ((i & 1) == 0) {
                    fAMs = 0.4f;
                }
                c31742Erh.A00 = fAMs;
                c31742Erh.A01 = strAND;
                if ((i & 4) != 0) {
                    c31742Erh.A02 = strA0k;
                }
                if ((i & 8) != 0) {
                    c31742Erh.A03 = map;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31742Erh;
            }
            if (iAMp == 0) {
                fAMs = interfaceC56098RvoABN.AMs(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                strAND = interfaceC56098RvoABN.AND(serialDescriptor, 1);
                i |= 2;
            } else if (iAMp == 2) {
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                i |= 4;
            } else {
                if (iAMp != 3) {
                    throw C36256HLg.A00(iAMp);
                }
                map = (Map) interfaceC56098RvoABN.AN6(c47rArr[3], serialDescriptor, 3);
                i |= 8;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        C31742Erh c31742Erh = (C31742Erh) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, c31742Erh);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        C47R[] c47rArr = C31742Erh.A04;
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || Float.compare(c31742Erh.A00, 0.4f) != 0) {
            oz0ABO.AQy(serialDescriptor, c31742Erh.A00, 0);
        }
        oz0ABO.ARA(c31742Erh.A01, serialDescriptor, zA0Q ? 1 : 0);
        if (zD7h || c31742Erh.A02 != null) {
            oz0ABO.AR5(c31742Erh.A02, C5IV.A01, serialDescriptor, 2);
        }
        if (zD7h || c31742Erh.A03 != null) {
            oz0ABO.AR5(c31742Erh.A03, c47rArr[3], serialDescriptor, 3);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
