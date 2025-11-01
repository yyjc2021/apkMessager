package p000X;

import com.facebook.video.heroplayer.ipc.AudioFocusLossSettings;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.R8u */
/* loaded from: classes10.dex */
public final class C54511R8u implements InterfaceC162817jQ {
    public final /* synthetic */ AbstractC90674Kz A00;
    public final /* synthetic */ C1279360w A01;

    public C54511R8u(AbstractC90674Kz abstractC90674Kz, C1279360w c1279360w) {
        this.A01 = c1279360w;
        this.A00 = abstractC90674Kz;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0091 A[PHI: r8
      0x0091: PHI (r8v7 java.lang.String) = (r8v6 java.lang.String), (r8v10 java.lang.String) binds: [B:106:0x0060, B:108:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC162817jQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        C130476Cb c130476Cb;
        List<C51761P0x> listA0e;
        LinkedHashMap linkedHashMap;
        P1N p1n;
        BTR btrA00;
        C51761P0x c51761P0x;
        LinkedHashMap linkedHashMap2;
        P17 p17 = (P17) obj;
        C23953BSq c23953BSq = (C23953BSq) obj2;
        C61Z c61z = (C61Z) obj3;
        C1279360w c1279360w = this.A01;
        AbstractC90674Kz abstractC90674Kz = this.A00;
        boolean zA1Z = AbstractC22357AkI.A1Z(p17);
        C24750yX.A0C(c1279360w.A00);
        C52794PtU c52794PtU = (C52794PtU) abstractC90674Kz.A00(148466);
        if (c23953BSq != null) {
            C53900QiG c53900QiG = c52794PtU.A03;
            C23953BSq c23953BSq2 = c53900QiG.A02;
            if (c23953BSq2 == null || (linkedHashMap2 = (LinkedHashMap) c23953BSq2.A04) == null || !(!linkedHashMap2.isEmpty())) {
                c53900QiG.A02 = c23953BSq;
                c53900QiG.A08 = zA1Z;
                Iterator itA1D = AbstractC50864Ofz.A1D((AbstractMap) c23953BSq.A04);
                while (itA1D.hasNext()) {
                    Iterator itA1D2 = AbstractC50864Ofz.A1D((AbstractMap) ((C194999Ho) itA1D.next()).A01);
                    while (itA1D2.hasNext()) {
                        Iterator itA1D3 = AbstractC50864Ofz.A1D((AbstractMap) ((C194999Ho) itA1D2.next()).A02);
                        while (itA1D3.hasNext()) {
                            Iterator itA1D4 = AbstractC50864Ofz.A1D((AbstractMap) ((BTF) itA1D3.next()).A01);
                            while (itA1D4.hasNext()) {
                                C51286OpT c51286OpT = (C51286OpT) itA1D4.next();
                                C24750yX.A0F(c51286OpT);
                                Collections.shuffle((List) c51286OpT.A02);
                            }
                        }
                    }
                }
                P1N p1n2 = (P1N) c23953BSq.A01;
                if (p1n2 == null) {
                    p1n2 = new P1N(null, null, null, null, 63);
                }
                c53900QiG.A03 = p1n2;
                C23953BSq c23953BSq3 = c53900QiG.A02;
                if (c23953BSq3 == null) {
                    listA0e = C17700kr.A00;
                } else {
                    Collection collection = (Collection) c23953BSq3.A03;
                    Collection collectionValues = ((AbstractMap) c23953BSq3.A04).values();
                    C24750yX.A0C(collectionValues);
                    listA0e = AbstractC12100Xa.A0e(C09O.A03(C09O.A05(C55330Rfg.A00, C09O.A07(C55329Rff.A00, C09O.A07(C55328Rfe.A00, C09O.A07(C55327Rfd.A00, C09O.A07(C55326Rfc.A00, new C18160ll(collectionValues, 0))))))), collection);
                }
                for (C51761P0x c51761P0x2 : listA0e) {
                    c53900QiG.A07.add(new C53475QIz(c51761P0x2.A04, c51761P0x2.A03, c51761P0x2.A02));
                }
                for (C53434QHd c53434QHd : c53900QiG.A05) {
                    C23953BSq c23953BSq4 = c53900QiG.A02;
                    boolean z = (c23953BSq4 == null || (linkedHashMap = (LinkedHashMap) c23953BSq4.A04) == null) ? false : !linkedHashMap.isEmpty();
                    C3Iq c3Iq = c53434QHd.A01;
                    C53898QiE c53898QiE = (C53898QiE) c3Iq.A0C.getValue();
                    C130476Cb c130476Cb2 = c53898QiE.A00;
                    c53898QiE.A00 = new C130476Cb(z, c130476Cb2.A03, c130476Cb2.A02, c130476Cb2.A01);
                    C53898QiE.A00(c53898QiE);
                    C53672QWe c53672QWe = (C53672QWe) C273418w.A0D(c3Iq.A0A);
                    C273418w.A0C(c53672QWe.A02).markerPoint(814286340, c53672QWe.A00, "data_fetched");
                }
            }
            if (!c52794PtU.A08) {
                c52794PtU.A01 = null;
                C53900QiG c53900QiG2 = c52794PtU.A03;
                C23953BSq c23953BSq5 = c53900QiG2.A02;
                if (c23953BSq5 != null && (p1n = (P1N) c23953BSq5.A01) != null && (btrA00 = C53900QiG.A00(c53900QiG2, p1n)) != null && (c51761P0x = (C51761P0x) btrA00.A00) != null) {
                    String str = c51761P0x.A02;
                    if (str.length() == 0) {
                        str = c51761P0x.A03;
                        if (str.length() != 0) {
                            C52789PtP c52789PtP = c52794PtU.A04;
                            String str2 = c51761P0x.A04;
                            C24750yX.A0G(str2, 0);
                            C54037Qmk c54037Qmk = c52789PtP.A06;
                            R4D r4d = c54037Qmk != null ? new R4D(c54037Qmk) : null;
                            C132016Je c132016JeA02 = AbstractC132006Jd.A02(new AudioFocusLossSettings(), new C103414sZ(), C131986Jb.A01(C0C4.A04(str), str2, C05A.A0E()), C0RG.A00, "", AnonymousClass001.A0t(), AnonymousClass001.A0t(), AnonymousClass001.A0t(), -1, -1, C6J3.AUDIO_VIDEO.mValue, zA1Z, zA1Z, zA1Z);
                            c132016JeA02.A0M = r4d;
                            BTS bts = new BTS(c132016JeA02);
                            C54037Qmk c54037Qmk2 = new C54037Qmk(c52789PtP.A01, c52789PtP.A00);
                            c52789PtP.A06 = c54037Qmk2;
                            C54517R9e c54517R9e = c52789PtP.A05;
                            C24750yX.A0G(c54517R9e, 0);
                            c54037Qmk2.A0A.add(c54517R9e);
                            C54037Qmk c54037Qmk3 = c52789PtP.A06;
                            if (c54037Qmk3 != null) {
                                C132016Je c132016Je = (C132016Je) bts.A01;
                                if (c54037Qmk3.A07) {
                                    c54037Qmk3.A06(bts);
                                }
                                C51383Os8 c51383Os8 = c54037Qmk3.A0D[c54037Qmk3.A00 % 2];
                                C24750yX.A0G(c132016Je, 0);
                                C118835ih c118835ih = c51383Os8.A08;
                                c118835ih.A0S(c132016Je);
                                c51383Os8.A06 = false;
                                c51383Os8.A03 = c132016Je;
                                String str3 = c132016Je.A0Z;
                                if (str3 == null) {
                                    str3 = "";
                                }
                                c51383Os8.A05 = str3;
                                c51383Os8.A00 = 0L;
                                c118835ih.A0J();
                                c51383Os8.setAlpha(1.0f);
                                c54037Qmk3.A07 = zA1Z;
                            }
                            c52794PtU.A08 = zA1Z;
                        }
                    }
                }
            }
        }
        if (c61z == null || (c130476Cb = (C130476Cb) c61z.A00) == null) {
            c130476Cb = new C130476Cb(false, false, false, false);
        }
        return new P17(p17.A01, p17.A02, p17.A04, p17.A03, p17.A05, p17.A00, p17.A07, p17.A06, c130476Cb.A00());
    }
}
