package p000X;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.util.Arrays;
import java.util.Collection;
import javax.crypto.spec.SecretKeySpec;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class REZ implements InterfaceC55750Rnu {

    /* renamed from: $t */
    public final int f3196$t;

    public REZ(int i) {
        this.f3196$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0308  */
    @Override // p000X.InterfaceC55750Rnu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object AHr(PlJ plJ) throws GeneralSecurityException {
        byte[] bArrArray;
        ByteBuffer byteBufferAllocate;
        Object obj;
        Object obj2;
        byte[] bArrArray2;
        ByteBuffer byteBufferAllocate2;
        QRP qrp;
        InterfaceC55833RqY interfaceC55833RqY;
        byte[] bArrArray3;
        ByteBuffer byteBufferAllocate3;
        REN ren;
        O5G o5g;
        switch (this.f3196$t) {
            case 0:
                PPG ppg = (PPG) plJ;
                O5G o5g2 = new O5G();
                MF8 mf8 = O5J.A04;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("HMAC");
                PPI ppi = ppg.A00;
                o5g2.A01 = new O5J(AnonymousClass001.A0b(ppi.A02, sbA0k), new SecretKeySpec(ppg.A02.A00.A01(), "HMAC"));
                o5g2.A00 = ppi.A01;
                o5g2.A02 = ppg.A01.A01();
                obj = ppi.A03;
                obj2 = QN1.A02;
                o5g = o5g2;
                o5g.A03 = !obj.equals(obj2) ? Arrays.copyOf(O5G.A04, 1) : new byte[0];
                ren = o5g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 1:
                PPG ppg2 = (PPG) plJ;
                C54622REe c54622REe = new C54622REe();
                if (!C54622REe.A01.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                }
                c54622REe.A00 = ppg2;
                ren = c54622REe;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 2:
                C51936POx c51936POx = (C51936POx) plJ;
                MF8 mf82 = O59.A02;
                PP8 pp8 = c51936POx.A00;
                int i = pp8.A00;
                if (i != 12) {
                    throw AbstractC50864Ofz.A19("Expected IV Size 12, got ", i);
                }
                int i2 = pp8.A02;
                if (i2 != 16) {
                    throw AbstractC50864Ofz.A19("Expected tag Size 16, got ", i2);
                }
                byte[] bArrA01 = c51936POx.A02.A00.A01();
                QRP qrp2 = c51936POx.A01;
                O59 o59 = new O59();
                if (!O59.A02.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                }
                AbstractC53837Qh2.A01(bArrA01.length);
                o59.A00 = new SecretKeySpec(bArrA01, "AES");
                o59.A01 = qrp2.A01();
                ren = o59;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 3:
                C51937POy c51937POy = (C51937POy) plJ;
                ThreadLocal threadLocal = O5B.A02;
                byte[] bArrA012 = c51937POy.A02.A00.A01();
                byte[] bArrA013 = c51937POy.A01.A01();
                O5B o5b = new O5B();
                o5b.A01 = bArrA013;
                AbstractC53837Qh2.A01(bArrA012.length);
                o5b.A00 = new SecretKeySpec(bArrA012, "AES");
                ren = o5b;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 4:
                C51930POr c51930POr = (C51930POr) plJ;
                C54619REb c54619REb = c51930POr.A00;
                InterfaceC55833RqY interfaceC55833RqY2 = (InterfaceC55833RqY) C53842Qh8.A00(AbstractC54628REk.A0A(c54619REb), InterfaceC55833RqY.class);
                PjK pjK = c54619REb.A01;
                int iOrdinal = pjK.ordinal();
                if (iOrdinal != 3) {
                    if (iOrdinal == 2 || iOrdinal == 4) {
                        byteBufferAllocate3 = ByteBuffer.allocate(5);
                        byteBufferAllocate3.put((byte) 0);
                    } else {
                        if (iOrdinal != 1) {
                            throw AbstractC50865Og0.A14(pjK, "unknown output prefix type ", AnonymousClass001.A0k());
                        }
                        byteBufferAllocate3 = ByteBuffer.allocate(5);
                        byteBufferAllocate3.put((byte) 1);
                    }
                    byteBufferAllocate3.putInt(c51930POr.A00.A04.intValue());
                    bArrArray3 = byteBufferAllocate3.array();
                } else {
                    bArrArray3 = new byte[0];
                }
                return new REJ(interfaceC55833RqY2, bArrArray3);
            case 5:
                PP0 pp0 = (PP0) plJ;
                InterfaceC55576Rkj interfaceC55576Rkj = QDB.A01;
                String str = pp0.A00.A01;
                InterfaceC55833RqY interfaceC55833RqYA01 = AbstractC53644QUo.A00(str).A01(str);
                qrp = pp0.A01;
                interfaceC55833RqY = interfaceC55833RqYA01;
                return new REJ(interfaceC55833RqY, qrp.A01());
            case 6:
                PP1 pp1 = (PP1) plJ;
                InterfaceC55576Rkj interfaceC55576Rkj2 = QDC.A01;
                PP9 pp9 = pp1.A00;
                String str2 = pp9.A03;
                PPC ppc = pp9.A00;
                O5C o5cA01 = AbstractC53644QUo.A00(str2).A01(str2);
                try {
                    byte[] bArrA0F = ((C54618REa) C54042Qmq.A01.A07(ppc)).A00.A0F();
                    C53853QhN c53853QhNA00 = C53853QhN.A00();
                    C51968PQd c51968PQd = C51968PQd.DEFAULT_INSTANCE;
                    C51968PQd c51968PQd2 = (C51968PQd) PPK.A04(c53853QhNA00, c51968PQd, bArrA0F);
                    REK rek = new REK();
                    if (!REK.A03.contains(c51968PQd2.typeUrl_)) {
                        throw C18O.A0S("Unsupported DEK key type: ", c51968PQd2.typeUrl_, ". Only Tink AEAD key types are supported.");
                    }
                    rek.A02 = c51968PQd2.typeUrl_;
                    PPJ ppjA0C = AbstractC54628REk.A0C(c51968PQd);
                    ppjA0C.A06(c51968PQd2);
                    PQ3 pq3 = (PQ3) ppjA0C;
                    pq3.A07(PjK.RAW);
                    rek.A01 = QA1.A00(pq3.A04().A0F());
                    rek.A00 = o5cA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    qrp = pp1.A01;
                    interfaceC55833RqY = rek;
                    return new REJ(interfaceC55833RqY, qrp.A01());
                } catch (Pd2 e) {
                    throw new GeneralSecurityException(e);
                }
            case 7:
                C51931POs c51931POs = (C51931POs) plJ;
                PPD ppd = c51931POs.A00;
                QJ8 qj8 = QDP.A03;
                int i3 = ppd.A00;
                if (i3 != 64) {
                    throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0q("invalid key size: ", ". Valid keys must have ", " bytes.", i3, 64));
                }
                Collection collection = O5F.A04;
                byte[] bArrA014 = c51931POs.A02.A00.A01();
                QRP qrp3 = c51931POs.A01;
                O5F o5f = new O5F();
                if (!O5F.A03.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use AES-SIV in FIPS-mode.");
                }
                Collection collection2 = O5F.A04;
                int length = bArrA014.length;
                if (!collection2.contains(Integer.valueOf(length))) {
                    throw new InvalidKeyException(AbstractC10760Rg.A0i("invalid key size: ", " bytes; key must have 64 bytes", length));
                }
                int i4 = length / 2;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA014, 0, i4);
                o5f.A01 = Arrays.copyOfRange(bArrA014, i4, length);
                o5f.A00 = new O5I(bArrCopyOfRange);
                o5f.A02 = qrp3.A01();
                ren = o5f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 8:
                C51930POr c51930POr2 = (C51930POr) plJ;
                C54619REb c54619REb2 = c51930POr2.A00;
                InterfaceC55834RqZ interfaceC55834RqZ = (InterfaceC55834RqZ) C53842Qh8.A00(AbstractC54628REk.A0A(c54619REb2), InterfaceC55834RqZ.class);
                PjK pjK2 = c54619REb2.A01;
                int iOrdinal2 = pjK2.ordinal();
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 2 || iOrdinal2 == 4) {
                        byteBufferAllocate2 = ByteBuffer.allocate(5);
                        byteBufferAllocate2.put((byte) 0);
                    } else {
                        if (iOrdinal2 != 1) {
                            throw AbstractC50864Ofz.A19("unknown output prefix type ", pjK2.A01());
                        }
                        byteBufferAllocate2 = ByteBuffer.allocate(5);
                        byteBufferAllocate2.put((byte) 1);
                    }
                    byteBufferAllocate2.putInt(c51930POr2.A00.A04.intValue());
                    bArrArray2 = byteBufferAllocate2.array();
                } else {
                    bArrArray2 = new byte[0];
                }
                REM rem = new REM();
                rem.A00 = interfaceC55834RqZ;
                rem.A01 = pjK2;
                rem.A02 = bArrArray2;
                ren = rem;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 9:
                PPF ppf = (PPF) plJ;
                QJ8 qj82 = QDQ.A02;
                if (ppf.A00.A00 != 32) {
                    throw AbstractC44810L6p.A0w("AesCmacKey size wrong, must be 32 bytes");
                }
                C54621REd c54621REd = new C54621REd();
                if (!C54621REd.A01.A00()) {
                    throw AbstractC44810L6p.A0w(AbstractC44809L6o.A00(209));
                }
                c54621REd.A00 = ppf;
                ren = c54621REd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 10:
                PPF ppf2 = (PPF) plJ;
                QJ8 qj83 = QDQ.A02;
                if (ppf2.A00.A00 != 32) {
                    throw AbstractC44810L6p.A0w("AesCmacKey size wrong, must be 32 bytes");
                }
                O5G o5g3 = new O5G();
                MF8 mf83 = O5I.A03;
                o5g3.A01 = new O5I(ppf2.A02.A00.A01());
                PPH pph = ppf2.A00;
                o5g3.A00 = pph.A01;
                o5g3.A02 = ppf2.A01.A01();
                obj = pph.A02;
                obj2 = QN0.A02;
                o5g = o5g3;
                o5g.A03 = !obj.equals(obj2) ? Arrays.copyOf(O5G.A04, 1) : new byte[0];
                ren = o5g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            case 11:
                C51930POr c51930POr3 = (C51930POr) plJ;
                C54619REb c54619REb3 = c51930POr3.A00;
                OVX ovx = (OVX) C53842Qh8.A00(AbstractC54628REk.A0A(c54619REb3), OVX.class);
                int iOrdinal3 = c54619REb3.A01.ordinal();
                if (iOrdinal3 != 3) {
                    if (iOrdinal3 == 2 || iOrdinal3 == 4) {
                        byteBufferAllocate = ByteBuffer.allocate(5);
                        byteBufferAllocate.put((byte) 0);
                    } else {
                        if (iOrdinal3 != 1) {
                            throw AbstractC44810L6p.A0w("unknown output prefix type");
                        }
                        byteBufferAllocate = ByteBuffer.allocate(5);
                        byteBufferAllocate.put((byte) 1);
                    }
                    byteBufferAllocate.putInt(c51930POr3.A00.A04.intValue());
                    bArrArray = byteBufferAllocate.array();
                } else {
                    bArrArray = new byte[0];
                }
                REN ren2 = new REN();
                ren2.A00 = ovx;
                ren2.A01 = bArrArray;
                ren = ren2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ren;
            default:
                return null;
        }
    }
}
