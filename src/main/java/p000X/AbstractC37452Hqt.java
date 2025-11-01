package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.List;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqt */
/* loaded from: classes8.dex */
public abstract class AbstractC37452Hqt extends AndroidViewModel {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC37452Hqt(Application application) {
        super(application);
        C24750yX.A0G(application, 1);
    }

    public C0WF A05() {
        C40961JZq c40961JZq = this instanceof C39563Ir4 ? ((C39563Ir4) this).A09 : ((C39562Ir3) this).A09;
        if (c40961JZq != null) {
            return c40961JZq.A06;
        }
        C24750yX.A0O("navigationManager");
        throw C0RU.createAndThrow();
    }

    public void A06() {
        if (this instanceof C39563Ir4) {
            C39563Ir4 c39563Ir4 = (C39563Ir4) this;
            if (c39563Ir4.A02 == null) {
                C39563Ir4.A01(c39563Ir4);
            }
            InterfaceC880948m interfaceC880948m = c39563Ir4.A0H;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            InterfaceC880948m interfaceC880948m2 = c39563Ir4.A0G;
            if (interfaceC880948m2 != null) {
                interfaceC880948m2.ADv(null);
                return;
            }
            return;
        }
        C39562Ir3 c39562Ir3 = (C39562Ir3) this;
        if (c39562Ir3.A02 == null) {
            C39562Ir3.A00(c39562Ir3);
        }
        InterfaceC880948m interfaceC880948m3 = c39562Ir3.A0F;
        if (interfaceC880948m3 != null) {
            interfaceC880948m3.ADv(null);
        }
        InterfaceC880948m interfaceC880948m4 = c39562Ir3.A0J;
        if (interfaceC880948m4 != null) {
            interfaceC880948m4.ADv(null);
        }
        InterfaceC880948m interfaceC880948m5 = c39562Ir3.A0H;
        if (interfaceC880948m5 != null) {
            interfaceC880948m5.ADv(null);
        }
    }

    public void A07(ImagineMEmuParams imagineMEmuParams) {
        if (this instanceof C39563Ir4) {
            C39563Ir4 c39563Ir4 = (C39563Ir4) this;
            C24750yX.A0G(imagineMEmuParams, 0);
            MEmuDataRepository mEmuDataRepository = c39563Ir4.A05;
            List listA0p = imagineMEmuParams.A0A;
            if (listA0p.isEmpty()) {
                listA0p = AbstractC12100Xa.A0p(AbstractC16950jO.A1N(MEmuDataRepository.A03), 4);
            }
            mEmuDataRepository.A01 = listA0p;
            c39563Ir4.A09 = new C40961JZq(c39563Ir4.A03, mEmuDataRepository, imagineMEmuParams);
            c39563Ir4.A08 = new C40816JTr(c39563Ir4.A01, imagineMEmuParams, AbstractC36435HSq.A1L(c39563Ir4, 42));
            c39563Ir4.A06 = new C41907JrW(null, null, null, null, 7);
            C43335Kdc.A04(c39563Ir4, ViewModelKt.getViewModelScope(c39563Ir4), 38);
            C43335Kdc.A04(c39563Ir4, ViewModelKt.getViewModelScope(c39563Ir4), 39);
            return;
        }
        C39562Ir3 c39562Ir3 = (C39562Ir3) this;
        C24750yX.A0G(imagineMEmuParams, 0);
        MEmuDataRepository mEmuDataRepository2 = c39562Ir3.A05;
        List listA0p2 = imagineMEmuParams.A0A;
        if (listA0p2.isEmpty()) {
            listA0p2 = AbstractC12100Xa.A0p(AbstractC16950jO.A1N(MEmuDataRepository.A03), 4);
        }
        mEmuDataRepository2.A01 = listA0p2;
        c39562Ir3.A09 = new C40961JZq(c39562Ir3.A03, mEmuDataRepository2, imagineMEmuParams);
        c39562Ir3.A08 = new C40816JTr(c39562Ir3.A01, imagineMEmuParams, AbstractC36435HSq.A1L(c39562Ir3, 41));
        c39562Ir3.A06 = new C41907JrW(null, null, null, null, 7);
        C43335Kdc.A04(c39562Ir3, ViewModelKt.getViewModelScope(c39562Ir3), 34);
        C43335Kdc.A04(c39562Ir3, ViewModelKt.getViewModelScope(c39562Ir3), 35);
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x0096, code lost:
    
        if (r1.A0O != false) goto L217;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(J14 j14) {
        String str;
        InterfaceC44177KsL c42830KNb;
        C40961JZq c40961JZq;
        InterfaceC44177KsL interfaceC44177KsL;
        InterfaceC44177KsL knv;
        KNV knv2;
        KNU knu;
        C39563Ir4 c39563Ir4 = (C39563Ir4) this;
        Long lValueOf = null;
        if (!(j14 instanceof C39558Iqz)) {
            if (j14 instanceof C39559Ir0) {
                C40961JZq c40961JZq2 = c39563Ir4.A09;
                if (c40961JZq2 != null) {
                    c40961JZq2.A01();
                    return;
                }
            } else if (j14 instanceof C39547Iqo) {
                lValueOf = Long.valueOf(((C39547Iqo) j14).A00);
            } else {
                if (!(j14 instanceof C39550Iqr)) {
                    if (!(j14 instanceof C39555Iqw)) {
                        if (j14 instanceof C39544Iql) {
                            boolean z = ((C39544Iql) j14).A00;
                            C40961JZq c40961JZq3 = c39563Ir4.A09;
                            str = "navigationManager";
                            if (c40961JZq3 != null) {
                                InterfaceC44177KsL interfaceC44177KsL2 = c40961JZq3.A00;
                                if (interfaceC44177KsL2 instanceof KNT) {
                                    KNT knt = new KNT();
                                    knt.A00 = z;
                                    knu = knt;
                                } else {
                                    if (!(interfaceC44177KsL2 instanceof KNU)) {
                                        return;
                                    }
                                    KNU knu2 = new KNU();
                                    knu2.A00 = z;
                                    knu = knu2;
                                }
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                KNU knu3 = knu;
                                C41916Jrg.A02(EnumC40075Izp.A01, c39563Ir4.A04);
                                C40961JZq c40961JZq4 = c39563Ir4.A09;
                                if (c40961JZq4 != null) {
                                    c40961JZq4.A02(knu3);
                                }
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (j14 instanceof C39554Iqv) {
                            c39563Ir4.A02 = EnumC40068Izi.DENY_CONSENT;
                            C41916Jrg.A02(EnumC40075Izp.A07, c39563Ir4.A04);
                        } else {
                            if (!(j14 instanceof C39549Iqq)) {
                                if (j14 instanceof C39546Iqn) {
                                    JSONObject jSONObject = ((C39546Iqn) j14).A00;
                                    C40961JZq c40961JZq5 = c39563Ir4.A09;
                                    str = "navigationManager";
                                    if (c40961JZq5 != null) {
                                        InterfaceC44177KsL interfaceC44177KsL3 = c40961JZq5.A00;
                                        if (!(interfaceC44177KsL3 instanceof KNV) || (knv2 = (KNV) interfaceC44177KsL3) == null || (knv2.A00 instanceof KNG)) {
                                            return;
                                        }
                                        String string = jSONObject.getString("event");
                                        C24750yX.A0F(string);
                                        Integer numA00 = JH2.A00(string);
                                        if (numA00 == null || numA00.intValue() != 0) {
                                            return;
                                        }
                                        C41907JrW c41907JrW = c39563Ir4.A06;
                                        c39563Ir4.A06 = new C41907JrW(c41907JrW.A00, c41907JrW.A01, C17700kr.A00);
                                        c40961JZq = c39563Ir4.A09;
                                        if (c40961JZq != null) {
                                            C42838KNj c42838KNj = C42838KNj.A00;
                                            InterfaceC44175KsJ interfaceC44175KsJ = knv2.A00;
                                            boolean z2 = knv2.A03;
                                            C24750yX.A0G(c42838KNj, 1);
                                            knv = new KNV(interfaceC44175KsJ, c42838KNj, false, z2);
                                            c40961JZq.A02(knv);
                                            return;
                                        }
                                    }
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                if (j14 instanceof C39556Iqx) {
                                    c39563Ir4.A02 = EnumC40068Izi.CAMERA_ERROR;
                                    C0WC c0wc = c39563Ir4.A0K;
                                    while (!c0wc.AH4(c0wc.getValue(), EnumC39835Ivg.A03)) {
                                    }
                                    return;
                                }
                                if (j14 instanceof C39545Iqm) {
                                    c39563Ir4.A0I = AbstractC42681u7.A02(null, null, C43336Kdd.A00(c39563Ir4, ((C39545Iqm) j14).A00, null, 21), ViewModelKt.getViewModelScope(c39563Ir4), 3);
                                    return;
                                }
                                str = "navigationManager";
                                if (j14 instanceof C39560Ir1) {
                                    c40961JZq = c39563Ir4.A09;
                                    if (c40961JZq != null) {
                                        interfaceC44177KsL = KNX.A00;
                                        knv = interfaceC44177KsL;
                                    }
                                    C24750yX.A0O(str);
                                    throw C0RU.createAndThrow();
                                }
                                if (!(j14 instanceof C39561Ir2)) {
                                    if (!(j14 instanceof C39548Iqp)) {
                                        if (j14 instanceof C39552Iqt) {
                                            C0WC c0wc2 = c39563Ir4.A0K;
                                            while (!c0wc2.AH4(c0wc2.getValue(), EnumC39835Ivg.A02)) {
                                            }
                                            return;
                                        }
                                        if (j14 instanceof C39557Iqy) {
                                            c40961JZq = c39563Ir4.A09;
                                            if (c40961JZq != null) {
                                                interfaceC44177KsL = KNW.A00;
                                                knv = interfaceC44177KsL;
                                            }
                                        } else {
                                            if (!(j14 instanceof C39553Iqu)) {
                                                return;
                                            }
                                            C40961JZq c40961JZq6 = c39563Ir4.A09;
                                            if (c40961JZq6 != null) {
                                                if (c39563Ir4.A06.A04) {
                                                    c39563Ir4.A02 = EnumC40068Izi.DISMISS_UPLOAD_SUCCESS;
                                                    c42830KNb = KNZ.A00;
                                                } else {
                                                    c42830KNb = new C42830KNb(C42844KNp.A00);
                                                }
                                                c40961JZq6.A02(c42830KNb);
                                                return;
                                            }
                                        }
                                        C24750yX.A0O(str);
                                        throw C0RU.createAndThrow();
                                    }
                                    InterfaceC44176KsK interfaceC44176KsK = ((C39548Iqp) j14).A00;
                                    if (interfaceC44176KsK instanceof KNN) {
                                        C41916Jrg.A02(EnumC40075Izp.A0Q, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNL) {
                                        C41916Jrg.A02(EnumC40075Izp.A0O, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNM) {
                                        C41916Jrg.A02(EnumC40075Izp.A0P, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNK) {
                                        C41916Jrg.A02(EnumC40075Izp.A0N, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNO) {
                                        C41916Jrg.A02(EnumC40075Izp.A0R, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNR) {
                                        C41916Jrg.A02(EnumC40075Izp.A0W, c39563Ir4.A04);
                                        return;
                                    }
                                    if (interfaceC44176KsK instanceof KNP) {
                                        C41916Jrg.A02(EnumC40075Izp.A0U, c39563Ir4.A04);
                                        return;
                                    } else if (interfaceC44176KsK instanceof KNQ) {
                                        C41916Jrg.A02(EnumC40075Izp.A0V, c39563Ir4.A04);
                                        return;
                                    } else {
                                        if (!(interfaceC44176KsK instanceof KNS)) {
                                            throw C18N.A16();
                                        }
                                        C41916Jrg.A02(EnumC40075Izp.A0X, c39563Ir4.A04);
                                        return;
                                    }
                                }
                                C41916Jrg.A02(EnumC40075Izp.A0i, c39563Ir4.A04);
                                c40961JZq.A02(knv);
                                return;
                            }
                            C39549Iqq c39549Iqq = (C39549Iqq) j14;
                            boolean z3 = c39549Iqq.A01;
                            List list = c39549Iqq.A00;
                            C41916Jrg c41916Jrg = c39563Ir4.A04;
                            if (z3) {
                                C41916Jrg.A01(EnumC40075Izp.A0f, null, c41916Jrg, Integer.valueOf(c39563Ir4.A00), null);
                            } else {
                                C41916Jrg.A01(EnumC40075Izp.A0b, null, c41916Jrg, Integer.valueOf(list.size()), null);
                            }
                            c39563Ir4.A0P = AbstractC165607oQ.A1b(list);
                            C41907JrW c41907JrW2 = c39563Ir4.A06;
                            c39563Ir4.A06 = new C41907JrW(c41907JrW2.A00, c41907JrW2.A01, list);
                        }
                    }
                    C39563Ir4.A00(c39563Ir4);
                    return;
                }
                C41916Jrg.A02(EnumC40075Izp.A04, c39563Ir4.A04);
                C40961JZq c40961JZq7 = c39563Ir4.A09;
                if (c40961JZq7 != null) {
                    InterfaceC44177KsL interfaceC44177KsL4 = c40961JZq7.A00;
                    if (!(interfaceC44177KsL4 instanceof C42830KNb) && (!(interfaceC44177KsL4 instanceof KNV) || !JH4.A00(((KNV) interfaceC44177KsL4).A00))) {
                        C39563Ir4.A01(c39563Ir4);
                        C39563Ir4.A00(c39563Ir4);
                        return;
                    } else {
                        c39563Ir4.A02 = EnumC40068Izi.DISMISS_CAMERA;
                        C0WC c0wc3 = c39563Ir4.A0K;
                        while (!c0wc3.AH4(c0wc3.getValue(), EnumC39835Ivg.A04)) {
                        }
                        return;
                    }
                }
            }
            str = "navigationManager";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        C39563Ir4.A02(c39563Ir4, lValueOf);
    }
}
