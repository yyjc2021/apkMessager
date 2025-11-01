package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* renamed from: X.HHm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final /* synthetic */ class C36173HHm implements C44E {
    public static final C36173HHm A00;
    public static final SerialDescriptor A01;

    static {
        C36173HHm c36173HHm = new C36173HHm();
        A00 = c36173HHm;
        C2WO c2woA0p = ECJ.A0p("com.meta.metaai.shared.nux.data.MAITextWithEntitiesModel.Entity", c36173HHm, 3);
        c2woA0p.A00("offset");
        c2woA0p.A00("length");
        c2woA0p.A01("url");
        A01 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        OIH oih = OIH.A01;
        return new C47R[]{oih, oih, AbstractC53297QAy.A00(C5IV.A01)};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A01;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        String strA0k = null;
        int iAN0 = 0;
        int iAN02 = 0;
        int i = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            if (iAMp == -1) {
                interfaceC56098RvoABN.ARV(serialDescriptor);
                if (3 != (i & 3)) {
                    AbstractC33497Fqa.A00(serialDescriptor, i, 3);
                    throw C0RU.createAndThrow();
                }
                GDT gdt = new GDT();
                gdt.A01 = iAN0;
                gdt.A00 = iAN02;
                if ((i & 4) != 0) {
                    gdt.A02 = strA0k;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gdt;
            }
            if (iAMp == 0) {
                iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                i |= 1;
            } else if (iAMp == 1) {
                iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
                i |= 2;
            } else {
                if (iAMp != 2) {
                    throw C36256HLg.A00(iAMp);
                }
                strA0k = ECJ.A0k(C5IV.A01, serialDescriptor, interfaceC56098RvoABN, 2);
                i |= 4;
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A01;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        GDT gdt = (GDT) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, gdt);
        SerialDescriptor serialDescriptor = A01;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        oz0ABO.AR1(serialDescriptor, 0, gdt.A01);
        oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, gdt.A00);
        if (oz0ABO.D7h() || gdt.A02 != null) {
            oz0ABO.AR5(gdt.A02, C5IV.A01, serialDescriptor, 2);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
