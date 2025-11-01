package p000X;

import kotlin.Deprecated;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;
import redex.C$StoreFenceHelper;

@Deprecated(level = EnumC12680ac.A03, message = "This synthesized declaration should not be used directly")
/* loaded from: classes9.dex */
public final /* synthetic */ class OJJ implements C44E {
    public static final SerialDescriptor A00;
    public static final OJJ A01;

    static {
        OJJ ojj = new OJJ();
        A01 = ojj;
        C2WO c2woA0p = ECJ.A0p("libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap", ojj, 10);
        c2woA0p.A01("chats");
        c2woA0p.A01("friendUpdates");
        c2woA0p.A01("groupUpdates");
        c2woA0p.A01("reactions");
        c2woA0p.A01("friendRequests");
        c2woA0p.A01("comments");
        c2woA0p.A01("follows");
        c2woA0p.A01("likes");
        c2woA0p.A01("birthdayReminders");
        c2woA0p.A01("totalNotifCount");
        A00 = c2woA0p;
    }

    @Override // p000X.C44E
    public final C47R[] childSerializers() {
        OIH oih = OIH.A01;
        return new C47R[]{oih, oih, oih, oih, oih, oih, oih, oih, oih, oih};
    }

    @Override // p000X.C4DL
    public /* bridge */ /* synthetic */ Object deserialize(Decoder decoder) {
        C24750yX.A0G(decoder, 0);
        SerialDescriptor serialDescriptor = A00;
        InterfaceC56098Rvo interfaceC56098RvoABN = decoder.ABN(serialDescriptor);
        int i = 0;
        int iAN0 = 0;
        int iAN02 = 0;
        int iAN03 = 0;
        int iAN04 = 0;
        int iAN05 = 0;
        int iAN06 = 0;
        int iAN07 = 0;
        int iAN08 = 0;
        int iAN09 = 0;
        int iAN010 = 0;
        while (true) {
            int iAMp = interfaceC56098RvoABN.AMp(serialDescriptor);
            switch (iAMp) {
                case -1:
                    interfaceC56098RvoABN.ARV(serialDescriptor);
                    SwitcherCategorizedNotifMap switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap();
                    if ((i & 1) == 0) {
                        switcherCategorizedNotifMap.A01 = 0;
                    } else {
                        switcherCategorizedNotifMap.A01 = iAN0;
                    }
                    if ((i & 2) == 0) {
                        switcherCategorizedNotifMap.A05 = 0;
                    } else {
                        switcherCategorizedNotifMap.A05 = iAN010;
                    }
                    if ((i & 4) == 0) {
                        switcherCategorizedNotifMap.A06 = 0;
                    } else {
                        switcherCategorizedNotifMap.A06 = iAN09;
                    }
                    if ((i & 8) == 0) {
                        switcherCategorizedNotifMap.A08 = 0;
                    } else {
                        switcherCategorizedNotifMap.A08 = iAN06;
                    }
                    if ((i & 16) == 0) {
                        switcherCategorizedNotifMap.A04 = 0;
                    } else {
                        switcherCategorizedNotifMap.A04 = iAN08;
                    }
                    if ((i & 32) == 0) {
                        switcherCategorizedNotifMap.A02 = 0;
                    } else {
                        switcherCategorizedNotifMap.A02 = iAN05;
                    }
                    if ((i & 64) == 0) {
                        switcherCategorizedNotifMap.A03 = 0;
                    } else {
                        switcherCategorizedNotifMap.A03 = iAN04;
                    }
                    if ((i & 128) == 0) {
                        switcherCategorizedNotifMap.A07 = 0;
                    } else {
                        switcherCategorizedNotifMap.A07 = iAN03;
                    }
                    if ((i & 256) == 0) {
                        switcherCategorizedNotifMap.A00 = 0;
                    } else {
                        switcherCategorizedNotifMap.A00 = iAN07;
                    }
                    if ((i & 512) == 0) {
                        switcherCategorizedNotifMap.A09 = AbstractC12100Xa.A0F(SwitcherCategorizedNotifMap.A00(switcherCategorizedNotifMap).values());
                    } else {
                        switcherCategorizedNotifMap.A09 = iAN02;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return switcherCategorizedNotifMap;
                case 0:
                    iAN0 = interfaceC56098RvoABN.AN0(serialDescriptor, 0);
                    i |= 1;
                    break;
                case 1:
                    iAN010 = interfaceC56098RvoABN.AN0(serialDescriptor, 1);
                    i |= 2;
                    break;
                case 2:
                    iAN09 = interfaceC56098RvoABN.AN0(serialDescriptor, 2);
                    i |= 4;
                    break;
                case 3:
                    iAN06 = interfaceC56098RvoABN.AN0(serialDescriptor, 3);
                    i |= 8;
                    break;
                case 4:
                    iAN08 = interfaceC56098RvoABN.AN0(serialDescriptor, 4);
                    i |= 16;
                    break;
                case 5:
                    iAN05 = interfaceC56098RvoABN.AN0(serialDescriptor, 5);
                    i |= 32;
                    break;
                case 6:
                    iAN04 = interfaceC56098RvoABN.AN0(serialDescriptor, 6);
                    i |= 64;
                    break;
                case 7:
                    iAN03 = interfaceC56098RvoABN.AN0(serialDescriptor, 7);
                    i |= 128;
                    break;
                case 8:
                    iAN07 = interfaceC56098RvoABN.AN0(serialDescriptor, 8);
                    i |= 256;
                    break;
                case 9:
                    iAN02 = interfaceC56098RvoABN.AN0(serialDescriptor, 9);
                    i |= 512;
                    break;
                default:
                    throw C36256HLg.A00(iAMp);
            }
        }
    }

    @Override // p000X.C47R, p000X.InterfaceC874545e, p000X.C4DL
    public final SerialDescriptor getDescriptor() {
        return A00;
    }

    @Override // p000X.InterfaceC874545e
    public /* bridge */ /* synthetic */ void serialize(Encoder encoder, Object obj) {
        SwitcherCategorizedNotifMap switcherCategorizedNotifMap = (SwitcherCategorizedNotifMap) obj;
        boolean zA0Q = C24750yX.A0Q(0, encoder, switcherCategorizedNotifMap);
        SerialDescriptor serialDescriptor = A00;
        OZ0 oz0ABO = encoder.ABO(serialDescriptor);
        boolean zD7h = oz0ABO.D7h();
        if (zD7h || switcherCategorizedNotifMap.A01 != 0) {
            oz0ABO.AR1(serialDescriptor, 0, switcherCategorizedNotifMap.A01);
        }
        if (zD7h || switcherCategorizedNotifMap.A05 != 0) {
            oz0ABO.AR1(serialDescriptor, zA0Q ? 1 : 0, switcherCategorizedNotifMap.A05);
        }
        if (zD7h || switcherCategorizedNotifMap.A06 != 0) {
            oz0ABO.AR1(serialDescriptor, 2, switcherCategorizedNotifMap.A06);
        }
        if (zD7h || switcherCategorizedNotifMap.A08 != 0) {
            oz0ABO.AR1(serialDescriptor, 3, switcherCategorizedNotifMap.A08);
        }
        if (zD7h || switcherCategorizedNotifMap.A04 != 0) {
            oz0ABO.AR1(serialDescriptor, 4, switcherCategorizedNotifMap.A04);
        }
        if (zD7h || switcherCategorizedNotifMap.A02 != 0) {
            oz0ABO.AR1(serialDescriptor, 5, switcherCategorizedNotifMap.A02);
        }
        if (zD7h || switcherCategorizedNotifMap.A03 != 0) {
            oz0ABO.AR1(serialDescriptor, 6, switcherCategorizedNotifMap.A03);
        }
        if (zD7h || switcherCategorizedNotifMap.A07 != 0) {
            oz0ABO.AR1(serialDescriptor, 7, switcherCategorizedNotifMap.A07);
        }
        if (zD7h || switcherCategorizedNotifMap.A00 != 0) {
            oz0ABO.AR1(serialDescriptor, 8, switcherCategorizedNotifMap.A00);
        }
        if (zD7h || switcherCategorizedNotifMap.A09 != AbstractC12100Xa.A0F(SwitcherCategorizedNotifMap.A00(switcherCategorizedNotifMap).values())) {
            oz0ABO.AR1(serialDescriptor, 9, switcherCategorizedNotifMap.A09);
        }
        oz0ABO.ARW();
    }

    @Override // p000X.C44E
    public C47R[] typeParametersSerializers() {
        return AbstractC33557Frb.A00;
    }
}
