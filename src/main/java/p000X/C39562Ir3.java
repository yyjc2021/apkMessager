package p000X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.memu.impl.service.MEmuNetworkService;
import com.meta.metaai.imagine.memu.impl.viewmodel.MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ir3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39562Ir3 extends AbstractC37452Hqt {
    public int A00;
    public Application A01;
    public EnumC40068Izi A02;
    public AnonymousClass473 A03;
    public C41916Jrg A04;
    public MEmuDataRepository A05;
    public C41907JrW A06;
    public MEmuNetworkService A07;
    public C40816JTr A08;
    public C40961JZq A09;
    public ImagineMEmuParams A0A;
    public String A0B;
    public String A0C;
    public C0K4 A0D;
    public InterfaceC60216UDy A0E;
    public InterfaceC880948m A0F;
    public InterfaceC880948m A0G;
    public InterfaceC880948m A0H;
    public InterfaceC880948m A0I;
    public InterfaceC880948m A0J;
    public C0WC A0K;
    public C0WC A0L;
    public C0WF A0M;
    public C0WF A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;

    public static final void A00(C39562Ir3 c39562Ir3) {
        C40961JZq c40961JZq = c39562Ir3.A09;
        InterfaceC44177KsL interfaceC44177KsL = c40961JZq != null ? c40961JZq.A00 : KNY.A00;
        c39562Ir3.A02 = interfaceC44177KsL instanceof KNT ? EnumC40068Izi.DISMISS_CONSENT : interfaceC44177KsL instanceof KNV ? EnumC40068Izi.DISMISS_CAMERA : interfaceC44177KsL instanceof C42830KNb ? EnumC40068Izi.DISMISS_UPLOADING : interfaceC44177KsL instanceof C42829KNa ? EnumC40068Izi.DISMISS_MEMU_PREVIEW : interfaceC44177KsL instanceof KNW ? EnumC40068Izi.DISMISS_PHOTO_PICKER : c39562Ir3.A02;
    }

    public static final void A01(C39562Ir3 c39562Ir3, short s) {
        AbstractC42681u7.A02(null, AbstractC42631u1.A00, new C22587Ao6(c39562Ir3, null, s, 12), AbstractC36435HSq.A1O(c39562Ir3), 2);
    }

    public static final void A02(C39562Ir3 c39562Ir3, boolean z, boolean z2) {
        C40961JZq c40961JZq = c39562Ir3.A09;
        if (c40961JZq == null) {
            C24750yX.A0O("navigationManager");
            throw C0RU.createAndThrow();
        }
        if (c40961JZq.A00 instanceof C42830KNb) {
            c39562Ir3.A06 = new C41907JrW(null, null, null, null, 7);
            AbstractC42681u7.A02(null, AbstractC42631u1.A00, new MEmuOnboardingV2ViewModel$onUploadScreenProfileSuccess$1(c39562Ir3, null, z, z2), AbstractC36435HSq.A1O(c39562Ir3), 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:326:? A[RETURN, SYNTHETIC] */
    @Override // p000X.AbstractC37452Hqt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A08(J14 j14) throws JSONException, NumberFormatException {
        InterfaceC880948m interfaceC880948m;
        String str;
        InterfaceC44177KsL c42830KNb;
        C40961JZq c40961JZq;
        InterfaceC44177KsL interfaceC44177KsL;
        InterfaceC44177KsL knv;
        KNV knv2;
        int i;
        InterfaceC44178KsM interfaceC44178KsM;
        InterfaceC44178KsM interfaceC44178KsM2;
        boolean z;
        String str2;
        Integer num;
        InterfaceC44178KsM interfaceC44178KsM3;
        String str3;
        InterfaceC44175KsJ interfaceC44175KsJ;
        Long lValueOf = null;
        if (j14 instanceof C39558Iqz) {
            interfaceC880948m = this.A0I;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            if (lValueOf == null) {
                this.A0I = AbstractC22353AkE.A16(AbstractC42501to.A00, new C43331KdY(this, lValueOf, null, 47), ViewModelKt.getViewModelScope(this));
                return;
            }
            C40961JZq c40961JZq2 = this.A09;
            if (c40961JZq2 != null) {
                c40961JZq2.A00();
                return;
            }
            C24750yX.A0O("navigationManager");
        } else {
            if (j14 instanceof C39559Ir0) {
                C0WC c0wc = this.A0K;
                while (!c0wc.AH4(c0wc.getValue(), C41731Jmc.A00)) {
                }
                C40961JZq c40961JZq3 = this.A09;
                if (c40961JZq3 != null) {
                    c40961JZq3.A01();
                    return;
                }
            } else {
                if (j14 instanceof C39547Iqo) {
                    lValueOf = Long.valueOf(((C39547Iqo) j14).A00);
                } else {
                    if (j14 instanceof C39550Iqr) {
                        C41916Jrg.A02(EnumC40075Izp.A04, this.A04);
                        C40961JZq c40961JZq4 = this.A09;
                        if (c40961JZq4 != null) {
                            InterfaceC44177KsL interfaceC44177KsL2 = c40961JZq4.A00;
                            if ((interfaceC44177KsL2 instanceof C42830KNb) || ((interfaceC44177KsL2 instanceof KNV) && JH4.A00(((KNV) interfaceC44177KsL2).A00))) {
                                this.A02 = EnumC40068Izi.DISMISS_CAMERA;
                                C0WC c0wc2 = this.A0L;
                                while (!c0wc2.AH4(c0wc2.getValue(), EnumC39835Ivg.A04)) {
                                }
                                return;
                            }
                            A00(this);
                        }
                    } else if (!(j14 instanceof C39555Iqw)) {
                        if (j14 instanceof C39544Iql) {
                            boolean z2 = ((C39544Iql) j14).A00;
                            C40961JZq c40961JZq5 = this.A09;
                            str = "navigationManager";
                            if (c40961JZq5 != null) {
                                InterfaceC44177KsL interfaceC44177KsL3 = c40961JZq5.A00;
                                if (!(interfaceC44177KsL3 instanceof KNT) || interfaceC44177KsL3 == null) {
                                    return;
                                }
                                C41916Jrg.A02(EnumC40075Izp.A01, this.A04);
                                C40961JZq c40961JZq6 = this.A09;
                                if (c40961JZq6 != null) {
                                    KNT knt = new KNT();
                                    knt.A00 = z2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c40961JZq6.A02(knt);
                                }
                            }
                            C24750yX.A0O(str);
                        } else if (j14 instanceof C39554Iqv) {
                            this.A02 = EnumC40068Izi.DENY_CONSENT;
                            C41916Jrg.A02(EnumC40075Izp.A07, this.A04);
                        } else if (j14 instanceof C39549Iqq) {
                            C39549Iqq c39549Iqq = (C39549Iqq) j14;
                            boolean z3 = c39549Iqq.A01;
                            List list = c39549Iqq.A00;
                            C41916Jrg c41916Jrg = this.A04;
                            if (z3) {
                                C41916Jrg.A01(EnumC40075Izp.A0f, null, c41916Jrg, Integer.valueOf(this.A00), null);
                            } else {
                                C41916Jrg.A01(EnumC40075Izp.A0b, null, c41916Jrg, Integer.valueOf(list.size()), null);
                            }
                            this.A0Q = AbstractC165607oQ.A1b(list);
                            C41907JrW c41907JrW = this.A06;
                            this.A06 = new C41907JrW(c41907JrW.A00, c41907JrW.A01, list);
                        } else if (j14 instanceof C39546Iqn) {
                            JSONObject jSONObject = ((C39546Iqn) j14).A00;
                            C40961JZq c40961JZq7 = this.A09;
                            str = "navigationManager";
                            if (c40961JZq7 != null) {
                                InterfaceC44177KsL interfaceC44177KsL4 = c40961JZq7.A00;
                                if (!(interfaceC44177KsL4 instanceof KNV) || (knv2 = (KNV) interfaceC44177KsL4) == null || (knv2.A00 instanceof KNG)) {
                                    return;
                                }
                                String string = jSONObject.getString("event");
                                C24750yX.A0F(string);
                                Integer numA00 = JH2.A00(string);
                                if (numA00 == null) {
                                    return;
                                }
                                int iIntValue = numA00.intValue();
                                if (iIntValue == 0) {
                                    C41907JrW c41907JrW2 = this.A06;
                                    this.A06 = new C41907JrW(c41907JrW2.A00, c41907JrW2.A01, C17700kr.A00);
                                    c40961JZq = this.A09;
                                    if (c40961JZq != null) {
                                        C42838KNj c42838KNj = C42838KNj.A00;
                                        InterfaceC44175KsJ interfaceC44175KsJ2 = knv2.A00;
                                        boolean z4 = knv2.A03;
                                        C24750yX.A0G(c42838KNj, 1);
                                        knv = new KNV(interfaceC44175KsJ2, c42838KNj, false, z4);
                                        c40961JZq.A02(knv);
                                        return;
                                    }
                                } else {
                                    if (iIntValue != 1) {
                                        if (iIntValue != 2) {
                                            throw C18N.A16();
                                        }
                                        InterfaceC880948m interfaceC880948m2 = this.A0I;
                                        boolean z5 = true;
                                        if (interfaceC880948m2 != null) {
                                            interfaceC880948m2.ADv(null);
                                        }
                                        if (jSONObject.has("data")) {
                                            String string2 = jSONObject.getString("data");
                                            C24750yX.A0C(string2);
                                            Integer[] numArrA00 = C0RG.A00(10);
                                            int length = numArrA00.length;
                                            for (int i2 = 0; i2 < length; i2++) {
                                                Integer num2 = numArrA00[i2];
                                                switch (num2.intValue()) {
                                                    case 1:
                                                        str2 = "DETECTED";
                                                        break;
                                                    case 2:
                                                        str2 = "DETECTED_CENTER";
                                                        break;
                                                    case 3:
                                                        str2 = "DETECTED_LEFT";
                                                        break;
                                                    case 4:
                                                        str2 = "DETECTED_RIGHT";
                                                        break;
                                                    case 5:
                                                        str2 = "CENTER_FACE";
                                                        break;
                                                    case 6:
                                                        str2 = "TOO_CLOSE";
                                                        break;
                                                    case 7:
                                                        str2 = "TOO_FAR";
                                                        break;
                                                    case 8:
                                                        str2 = "POSE_NOT_DETECTED";
                                                        break;
                                                    case 9:
                                                        str2 = "FRAME_TOO_DARK";
                                                        break;
                                                    default:
                                                        str2 = "NONE";
                                                        break;
                                                }
                                                if (str2.equals(AbstractC93754aD.A0t(string2))) {
                                                    InterfaceC44175KsJ interfaceC44175KsJ3 = knv2.A00;
                                                    C40961JZq c40961JZq8 = this.A09;
                                                    if (c40961JZq8 != null) {
                                                        Integer num3 = C0RG.A0C;
                                                        if (num2 == num3 || !(interfaceC44175KsJ3 instanceof KNI)) {
                                                            if ((interfaceC44175KsJ3 instanceof KND) && (num2 == (num = C0RG.A0N) || num2 == C0RG.A0Y)) {
                                                                KND knd = (KND) interfaceC44175KsJ3;
                                                                if (!knd.A00) {
                                                                    boolean z6 = num2 == num;
                                                                    if (!knd.A01 && num2 != C0RG.A0Y) {
                                                                        z5 = false;
                                                                    }
                                                                    KND knd2 = new KND();
                                                                    knd2.A00 = z6;
                                                                    knd2.A01 = z5;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    interfaceC44175KsJ = knd2;
                                                                }
                                                            }
                                                            switch (num2.intValue()) {
                                                                case 0:
                                                                case 9:
                                                                    interfaceC44178KsM3 = C42835KNg.A00;
                                                                    break;
                                                                case 1:
                                                                case 2:
                                                                    interfaceC44178KsM3 = C42831KNc.A00;
                                                                    break;
                                                                case 3:
                                                                    interfaceC44178KsM3 = C42832KNd.A00;
                                                                    break;
                                                                case 4:
                                                                    interfaceC44178KsM3 = C42833KNe.A00;
                                                                    break;
                                                                case 5:
                                                                    interfaceC44178KsM3 = C42837KNi.A00;
                                                                    break;
                                                                case 6:
                                                                    interfaceC44178KsM3 = C42839KNk.A00;
                                                                    break;
                                                                case 7:
                                                                    interfaceC44178KsM3 = C42840KNl.A00;
                                                                    break;
                                                                case 8:
                                                                    interfaceC44178KsM3 = C42834KNf.A00;
                                                                    break;
                                                                default:
                                                                    throw C18N.A16();
                                                            }
                                                            InterfaceC44178KsM interfaceC44178KsM4 = interfaceC44178KsM3;
                                                            boolean z7 = knv2.A02;
                                                            boolean z8 = knv2.A03;
                                                            C24750yX.A0G(interfaceC44175KsJ3, 0);
                                                            C24750yX.A0G(interfaceC44178KsM4, 1);
                                                            c40961JZq8.A02(new KNV(interfaceC44175KsJ3, interfaceC44178KsM4, z7, z8));
                                                            if (num2 != num3 || num2 == C0RG.A0Y || num2 == C0RG.A0N) {
                                                                C41916Jrg c41916Jrg2 = this.A04;
                                                                if (num2 != num3) {
                                                                    num3 = num2 == C0RG.A0N ? C0RG.A00 : C0RG.A01;
                                                                }
                                                                switch (num3.intValue()) {
                                                                    case 0:
                                                                        str3 = "left";
                                                                        break;
                                                                    case 1:
                                                                        str3 = "right";
                                                                        break;
                                                                    default:
                                                                        str3 = "center";
                                                                        break;
                                                                }
                                                                C41916Jrg.A01(EnumC40075Izp.A03, null, c41916Jrg2, null, str3);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        interfaceC44175KsJ = KNE.A00;
                                                        interfaceC44175KsJ3 = interfaceC44175KsJ;
                                                        switch (num2.intValue()) {
                                                        }
                                                        InterfaceC44178KsM interfaceC44178KsM42 = interfaceC44178KsM3;
                                                        boolean z72 = knv2.A02;
                                                        boolean z82 = knv2.A03;
                                                        C24750yX.A0G(interfaceC44175KsJ3, 0);
                                                        C24750yX.A0G(interfaceC44178KsM42, 1);
                                                        c40961JZq8.A02(new KNV(interfaceC44175KsJ3, interfaceC44178KsM42, z72, z82));
                                                        if (num2 != num3) {
                                                        }
                                                        C41916Jrg c41916Jrg22 = this.A04;
                                                        if (num2 != num3) {
                                                        }
                                                        switch (num3.intValue()) {
                                                        }
                                                        C41916Jrg.A01(EnumC40075Izp.A03, null, c41916Jrg22, null, str3);
                                                        return;
                                                    }
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    InterfaceC880948m interfaceC880948m3 = this.A0I;
                                    if (interfaceC880948m3 != null) {
                                        interfaceC880948m3.ADv(null);
                                    }
                                    if (jSONObject.has("data")) {
                                        String string3 = jSONObject.getString("data");
                                        C24750yX.A0C(string3);
                                        i = Integer.parseInt(string3);
                                    } else {
                                        i = 0;
                                    }
                                    C40961JZq c40961JZq9 = this.A09;
                                    if (c40961JZq9 != null) {
                                        InterfaceC44175KsJ interfaceC44175KsJ4 = knv2.A00;
                                        boolean zA00 = JH4.A00(interfaceC44175KsJ4);
                                        if (zA00) {
                                            interfaceC44175KsJ4 = KNF.A00;
                                        }
                                        if (i == 0) {
                                            interfaceC44178KsM2 = C42835KNg.A00;
                                        } else if (i > 1) {
                                            interfaceC44178KsM2 = C42841KNm.A00;
                                        } else {
                                            if (i != 1 || !knv2.A02) {
                                                interfaceC44178KsM = knv2.A01;
                                                if (knv2.A02) {
                                                    z = i == 1;
                                                }
                                                boolean z9 = knv2.A03;
                                                C24750yX.A0G(interfaceC44178KsM, 1);
                                                c40961JZq9.A02(new KNV(interfaceC44175KsJ4, interfaceC44178KsM, z, z9));
                                                if (zA00) {
                                                    return;
                                                }
                                                this.A06 = new C41907JrW(null, null, null, null, 7);
                                                C0WC c0wc3 = this.A0L;
                                                while (!c0wc3.AH4(c0wc3.getValue(), EnumC39835Ivg.A07)) {
                                                }
                                                C41916Jrg.A00(EnumC40075Izp.A0d, null, null, null, null, null, i == 0 ? EnumC40057IzX.NO_FACE_DETECTED : i > 1 ? EnumC40057IzX.TOO_MANY_FACES_DETECTED : EnumC40057IzX.TRACKING_LOST, this.A04, null, null, null, null, null, false);
                                                return;
                                            }
                                            interfaceC44178KsM2 = C42838KNj.A00;
                                        }
                                        interfaceC44178KsM = interfaceC44178KsM2;
                                        if (knv2.A02) {
                                        }
                                        boolean z92 = knv2.A03;
                                        C24750yX.A0G(interfaceC44178KsM, 1);
                                        c40961JZq9.A02(new KNV(interfaceC44175KsJ4, interfaceC44178KsM, z, z92));
                                        if (zA00) {
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O(str);
                        } else {
                            if (j14 instanceof C39556Iqx) {
                                this.A02 = EnumC40068Izi.CAMERA_ERROR;
                                C0WC c0wc4 = this.A0L;
                                while (!c0wc4.AH4(c0wc4.getValue(), EnumC39835Ivg.A03)) {
                                }
                                return;
                            }
                            if (j14 instanceof C39545Iqm) {
                                Bitmap bitmap = ((C39545Iqm) j14).A00;
                                C41907JrW c41907JrW3 = this.A06;
                                this.A06 = C41902JrN.A01(c41907JrW3, new C41749Jmu(bitmap, C0RG.A0C, null), c41907JrW3.A00.A01);
                                C41916Jrg.A00(EnumC40075Izp.A02, null, EnumC40042IzI.CENTER, null, null, null, null, this.A04, null, null, null, null, null, false);
                            } else {
                                str = "navigationManager";
                                if (j14 instanceof C39560Ir1) {
                                    c40961JZq = this.A09;
                                    if (c40961JZq != null) {
                                        interfaceC44177KsL = KNX.A00;
                                        knv = interfaceC44177KsL;
                                        c40961JZq.A02(knv);
                                        return;
                                    }
                                    C24750yX.A0O(str);
                                } else if (j14 instanceof C39561Ir2) {
                                    C41916Jrg.A02(EnumC40075Izp.A0i, this.A04);
                                } else {
                                    if (j14 instanceof C39548Iqp) {
                                        InterfaceC44176KsK interfaceC44176KsK = ((C39548Iqp) j14).A00;
                                        if (interfaceC44176KsK instanceof KNN) {
                                            C41916Jrg.A02(EnumC40075Izp.A0Q, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNL) {
                                            C41916Jrg.A02(EnumC40075Izp.A0O, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNM) {
                                            C41916Jrg.A02(EnumC40075Izp.A0P, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNK) {
                                            C41916Jrg.A02(EnumC40075Izp.A0N, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNO) {
                                            C41916Jrg.A02(EnumC40075Izp.A0R, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNR) {
                                            C41916Jrg.A02(EnumC40075Izp.A0W, this.A04);
                                            return;
                                        }
                                        if (interfaceC44176KsK instanceof KNP) {
                                            C41916Jrg.A02(EnumC40075Izp.A0U, this.A04);
                                            return;
                                        } else if (interfaceC44176KsK instanceof KNQ) {
                                            C41916Jrg.A02(EnumC40075Izp.A0V, this.A04);
                                            return;
                                        } else {
                                            if (!(interfaceC44176KsK instanceof KNS)) {
                                                throw C18N.A16();
                                            }
                                            C41916Jrg.A02(EnumC40075Izp.A0X, this.A04);
                                            return;
                                        }
                                    }
                                    if (j14 instanceof C39552Iqt) {
                                        C0WC c0wc5 = this.A0L;
                                        while (!c0wc5.AH4(c0wc5.getValue(), EnumC39835Ivg.A02)) {
                                        }
                                        return;
                                    }
                                    if (j14 instanceof C39557Iqy) {
                                        c40961JZq = this.A09;
                                        if (c40961JZq != null) {
                                            interfaceC44177KsL = KNW.A00;
                                            knv = interfaceC44177KsL;
                                            c40961JZq.A02(knv);
                                            return;
                                        }
                                    } else {
                                        if (!(j14 instanceof C39553Iqu)) {
                                            return;
                                        }
                                        C40961JZq c40961JZq10 = this.A09;
                                        if (c40961JZq10 != null) {
                                            if (this.A06.A04) {
                                                this.A02 = EnumC40068Izi.DISMISS_UPLOAD_SUCCESS;
                                                c42830KNb = KNZ.A00;
                                            } else {
                                                c42830KNb = new C42830KNb(C42844KNp.A00);
                                            }
                                            c40961JZq10.A02(c42830KNb);
                                            return;
                                        }
                                    }
                                    C24750yX.A0O(str);
                                }
                            }
                        }
                    }
                    C40816JTr c40816JTr = this.A08;
                    if (c40816JTr == null) {
                        str = "bottomSheetConfigProvider";
                        C24750yX.A0O(str);
                    } else {
                        C0WC c0wc6 = c40816JTr.A04;
                        while (!c0wc6.AH4(c0wc6.getValue(), c40816JTr.A02)) {
                        }
                        C0WC c0wc7 = this.A0K;
                        while (!c0wc7.AH4(c0wc7.getValue(), C41729Jma.A00)) {
                        }
                        C40961JZq c40961JZq11 = this.A09;
                        if (c40961JZq11 != null) {
                            c40961JZq11.A02(KNY.A00);
                            return;
                        }
                    }
                }
                interfaceC880948m = this.A0I;
                if (interfaceC880948m != null) {
                }
                if (lValueOf == null) {
                }
            }
            str = "navigationManager";
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        InterfaceC880948m interfaceC880948m = this.A0F;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        InterfaceC880948m interfaceC880948m2 = this.A0J;
        if (interfaceC880948m2 != null) {
            interfaceC880948m2.ADv(null);
        }
        InterfaceC880948m interfaceC880948m3 = this.A0H;
        if (interfaceC880948m3 != null) {
            interfaceC880948m3.ADv(null);
        }
    }
}
