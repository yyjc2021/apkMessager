package p000X;

import android.webkit.URLUtil;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hqy */
/* loaded from: classes8.dex */
public final class C37454Hqy extends AndroidViewModel {
    public AnonymousClass473 A00;
    public JT5 A01;
    public C42000JtW A02;
    public ImagineEditRepository A03;
    public C41688Jlp A04;
    public ImagineEditParams A05;
    public MediaEditParams A06;
    public PopoverParams A07;
    public Map A08;
    public Function1 A09;
    public Function1 A0A;
    public InterfaceC17500kW A0B;
    public InterfaceC17500kW A0C;
    public C0WC A0D;
    public C0WC A0E;
    public C0WC A0F;
    public C0WF A0G;
    public C0WF A0H;
    public C0WF A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;

    public static final float A00(C37454Hqy c37454Hqy) {
        Integer num;
        MediaEditParams mediaEditParams = c37454Hqy.A06;
        if (mediaEditParams != null && (num = mediaEditParams.A05) != null) {
            float fIntValue = num.intValue();
            Integer num2 = mediaEditParams.A04;
            if (num2 != null) {
                float fIntValue2 = num2.intValue();
                if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                    return fIntValue / fIntValue2;
                }
            }
        }
        return c37454Hqy.A05.A01.value;
    }

    public static final EnumC40059IzZ A01(C37454Hqy c37454Hqy) {
        Integer num;
        MediaEditParams mediaEditParams = c37454Hqy.A06;
        if (mediaEditParams != null && (num = mediaEditParams.A02) != C0RG.A00) {
            if (num == C0RG.A01) {
                return EnumC40059IzZ.GENERATED_MEMU;
            }
            if (!AbstractC22359AkK.A1Y(mediaEditParams.A01) && C18O.A1Y(mediaEditParams.A01, false)) {
                return EnumC40059IzZ.UPLOADED;
            }
        }
        return EnumC40059IzZ.GENERATED;
    }

    private final void A02() {
        InterfaceC44170KsE interfaceC44170KsE = ((C39513IqG) this.A0E.getValue()).A03;
        if (interfaceC44170KsE != null) {
            A0A(interfaceC44170KsE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A03(C37454Hqy c37454Hqy, Boolean bool, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        C0WC c0wc = c37454Hqy.A0F;
        PromptParams promptParams = c37454Hqy.A05.A06;
        if (promptParams == null || !promptParams.A03) {
            z = bool != null ? bool.booleanValue() : ((C41770JnF) c0wc.getValue()).A03;
        }
        if (promptParams != null) {
            z2 = promptParams.A02;
            z3 = promptParams.A04;
        } else {
            z2 = false;
            z3 = true;
        }
        c0wc.DG3(new C41770JnF(str, null, z, false, false, z2, z3, false));
    }

    public static final void A04(C37454Hqy c37454Hqy, String str) {
        Object value;
        KM0 km0;
        KMK kmk;
        ImagineGeneratedMedia imagineGeneratedMedia;
        boolean z;
        boolean z2;
        AbstractC40109J0y abstractC40109J0y;
        float f;
        boolean z3;
        List list;
        c37454Hqy.A0L = true;
        c37454Hqy.A0N = true;
        String strA0r = AbstractC93744aC.A0r(str);
        c37454Hqy.A02.A05();
        JT5 jt5 = c37454Hqy.A01;
        if (jt5 != null) {
            JT5.A00(jt5, "generate_button_click");
        }
        if (AbstractC18130li.A0Q(strA0r)) {
            return;
        }
        C0WC c0wc = c37454Hqy.A0E;
        ImagineGeneratedMedia imagineGeneratedMedia2 = ((C39513IqG) c0wc.getValue()).A04;
        if (imagineGeneratedMedia2 == null) {
            return;
        }
        do {
            value = c0wc.getValue();
            C39513IqG c39513IqG = (C39513IqG) value;
            km0 = KM0.A00;
            kmk = new KMK(null, strA0r);
            imagineGeneratedMedia = c39513IqG.A04;
            z = c39513IqG.A09;
            z2 = c39513IqG.A08;
            abstractC40109J0y = c39513IqG.A02;
            f = c39513IqG.A00;
            z3 = c39513IqG.A0A;
            list = c39513IqG.A06;
            C18P.A1K(abstractC40109J0y, km0);
        } while (!c0wc.AH4(value, new C39513IqG(km0, abstractC40109J0y, kmk, imagineGeneratedMedia, null, list, f, z, z2, false, z3)));
        if (c37454Hqy.A05.A02 == ImagineFeature.A05) {
            c37454Hqy.A06(strA0r, C0RG.A01);
        } else {
            MediaEditParams mediaEditParams = c37454Hqy.A06;
            boolean zA1W = C18O.A1W(mediaEditParams != null ? mediaEditParams.A02 : null, C0RG.A01);
            boolean zA03 = C42031JuB.A03(c37454Hqy.A00);
            ImagineEditRepository imagineEditRepository = c37454Hqy.A03;
            C24750yX.A0G(strA0r, 1);
            AbstractC42681u7.A02(null, null, new C43314Kd6(imagineEditRepository, imagineGeneratedMedia2, strA0r, null, 1, zA03, zA1W), imagineEditRepository.A06, 3);
        }
        A03(c37454Hqy, true, null);
    }

    public static final void A05(C37454Hqy c37454Hqy, Function2 function2, InterfaceC17500kW interfaceC17500kW) {
        AbstractC42681u7.A02(null, null, new C43336Kdd(function2, c37454Hqy, interfaceC17500kW, (InterfaceC09350Kg) null, 16), ViewModelKt.getViewModelScope(c37454Hqy), 3);
    }

    private final void A06(String str, Integer num) {
        Object value;
        KM0 km0;
        InterfaceC44170KsE kmk;
        ImagineGeneratedMedia imagineGeneratedMedia;
        boolean z;
        boolean z2;
        AbstractC40109J0y abstractC40109J0y;
        float f;
        boolean z3;
        List list;
        if (AbstractC18130li.A0Q(str)) {
            return;
        }
        this.A0L = true;
        ImagineEditRepository imagineEditRepository = this.A03;
        ImagineGeneratedMedia imagineGeneratedMediaA05 = imagineEditRepository.A05();
        if (imagineGeneratedMediaA05 != null) {
            String str2 = imagineGeneratedMediaA05.A0F;
            boolean zIsFileUrl = URLUtil.isFileUrl(str2);
            C0WC c0wc = this.A0D;
            if (!(c0wc.getValue() instanceof C39506Iq9)) {
                while (!c0wc.AH4(c0wc.getValue(), C39506Iq9.A00)) {
                }
            }
            C0WC c0wc2 = this.A0E;
            do {
                value = c0wc2.getValue();
                C39513IqG c39513IqG = (C39513IqG) value;
                km0 = KM0.A00;
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    C24750yX.A0G(str, 1);
                    KM4 km4 = new KM4();
                    km4.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    kmk = km4;
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    kmk = new KMK(null, str);
                }
                imagineGeneratedMedia = c39513IqG.A04;
                z = c39513IqG.A09;
                z2 = c39513IqG.A08;
                abstractC40109J0y = c39513IqG.A02;
                f = c39513IqG.A00;
                z3 = c39513IqG.A0A;
                list = c39513IqG.A06;
                C18P.A1K(abstractC40109J0y, km0);
            } while (!c0wc2.AH4(value, new C39513IqG(km0, abstractC40109J0y, kmk, imagineGeneratedMedia, null, list, f, z, z2, false, z3)));
            Object obj = this.A08.get(str2);
            C24750yX.A0G(str, 0);
            AbstractC42681u7.A02(null, null, new C29030Dls(imagineEditRepository, obj, str, null, 6, zIsFileUrl), imagineEditRepository.A06, 3);
            A03(this, true, null);
        }
    }

    public static final boolean A07(C37454Hqy c37454Hqy) {
        return ((C41740Jml) c37454Hqy.A03.A0B.getValue()).A01.size() > 1;
    }

    public final void A08() {
        JT5 jt5 = this.A01;
        if (jt5 != null) {
            JT5.A00(jt5, "download_button_click");
        }
        ImagineGeneratedMedia imagineGeneratedMediaA00 = ((AbstractC40253J6q) this.A0E.getValue()).A00();
        if (imagineGeneratedMediaA00 != null) {
            ImagineEditRepository imagineEditRepository = this.A03;
            if (imagineEditRepository.A0C) {
                AbstractC40487JGg.A00(imagineEditRepository.A01).A00 = AbstractC36439HSu.A0j(imagineEditRepository.A08);
            }
            JT5 jt52 = this.A01;
            if (jt52 != null) {
                JT5.A00(jt52, "download_button_click");
            }
            this.A09.invoke(new KML(imagineGeneratedMediaA00.A00, imagineGeneratedMediaA00.A01, imagineGeneratedMediaA00.A08, imagineGeneratedMediaA00.A0F, imagineGeneratedMediaA00.A0A, imagineGeneratedMediaA00.A0C, imagineGeneratedMediaA00.A0D, 0, 1, true));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09() {
        boolean z;
        String str;
        C39513IqG c39513IqG = (C39513IqG) this.A0E.getValue();
        JT5 jt5 = this.A01;
        if (jt5 != null) {
            ImagineGeneratedMedia imagineGeneratedMediaA00 = c39513IqG.A00();
            String str2 = null;
            if (imagineGeneratedMediaA00 != null) {
                str = imagineGeneratedMediaA00.A08;
                str2 = imagineGeneratedMediaA00.A0D;
            } else {
                str = null;
            }
            Map map = jt5.A03;
            AbstractC36436HSr.A1U(str, "media_id", map);
            AbstractC36436HSr.A1U(str2, "response_id", map);
            JT5.A00(jt5, "done_click");
        }
        ImagineGeneratedMedia imagineGeneratedMediaA002 = c39513IqG.A00();
        if (imagineGeneratedMediaA002 != null) {
            boolean z2 = c39513IqG.A09;
            ImagineEditRepository imagineEditRepository = this.A03;
            if (imagineEditRepository.A0C) {
                AbstractC40487JGg.A00(imagineEditRepository.A01).A00 = AbstractC36439HSu.A0j(imagineEditRepository.A08);
            }
            C41762Jn7 c41762Jn7A04 = imagineEditRepository.A04();
            if (c41762Jn7A04 != null) {
                z = c41762Jn7A04.A05;
            }
            Function1 function1 = this.A09;
            KMF kmf = new KMF();
            kmf.A01 = imagineGeneratedMediaA002;
            kmf.A02 = z2;
            kmf.A00 = 0;
            kmf.A03 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            function1.invoke(kmf);
        }
    }

    public final void A0A(InterfaceC44170KsE interfaceC44170KsE) {
        String string;
        JT5 jt5;
        String str;
        Object value;
        KM0 km0;
        KMZ kmz;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String str2;
        boolean z;
        boolean z2;
        AbstractC40109J0y abstractC40109J0y;
        float f;
        boolean z3;
        List list;
        Object value2;
        String strA0M;
        C39507IqA c39507IqA;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        boolean z4;
        boolean z5;
        InterfaceC44169KsD interfaceC44169KsD;
        InterfaceC44170KsE interfaceC44170KsE2;
        boolean z6;
        float f2;
        boolean z7;
        List list2;
        Object value3;
        KM0 km02;
        KMO kmo;
        ImagineGeneratedMedia imagineGeneratedMedia3;
        String str3;
        boolean z8;
        boolean z9;
        AbstractC40109J0y abstractC40109J0y2;
        float f3;
        boolean z10;
        List list3;
        ImagineGeneratedMedia imagineGeneratedMedia4;
        if (!(interfaceC44170KsE instanceof KM3)) {
            if (interfaceC44170KsE instanceof KMO) {
                this.A02.A04();
                JT5 jt52 = this.A01;
                if (jt52 != null) {
                    JT5.A00(jt52, "animate_button_click");
                }
                C0WC c0wc = this.A0E;
                do {
                    value3 = c0wc.getValue();
                    C39513IqG c39513IqG = (C39513IqG) value3;
                    km02 = KM0.A00;
                    kmo = KMO.A00;
                    imagineGeneratedMedia3 = c39513IqG.A04;
                    str3 = c39513IqG.A05;
                    z8 = c39513IqG.A09;
                    z9 = c39513IqG.A08;
                    abstractC40109J0y2 = c39513IqG.A02;
                    f3 = c39513IqG.A00;
                    z10 = c39513IqG.A0A;
                    list3 = c39513IqG.A06;
                    C18P.A1K(abstractC40109J0y2, km02);
                } while (!c0wc.AH4(value3, new C39513IqG(km02, abstractC40109J0y2, kmo, imagineGeneratedMedia3, str3, list3, f3, z8, z9, false, z10)));
                A03(this, AnonymousClass001.A0K(), null);
                ImagineEditRepository imagineEditRepository = this.A03;
                C41762Jn7 c41762Jn7A04 = imagineEditRepository.A04();
                if (c41762Jn7A04 == null || (imagineGeneratedMedia4 = c41762Jn7A04.A01) == null) {
                    return;
                }
                C43331KdY.A00(imagineEditRepository, imagineGeneratedMedia4, imagineEditRepository.A06, 8);
                return;
            }
            if (interfaceC44170KsE instanceof KM5) {
                String str4 = ((KM5) interfaceC44170KsE).A00;
                A03(this, null, AbstractC10760Rg.A0M(str4, ' '));
                C0WC c0wc2 = this.A0E;
                do {
                    value2 = c0wc2.getValue();
                    C39513IqG c39513IqG2 = (C39513IqG) value2;
                    strA0M = AbstractC10760Rg.A0M(str4, ' ');
                    c39507IqA = C39507IqA.A00;
                    imagineGeneratedMedia2 = c39513IqG2.A04;
                    z4 = c39513IqG2.A09;
                    z5 = c39513IqG2.A08;
                    interfaceC44169KsD = c39513IqG2.A01;
                    interfaceC44170KsE2 = c39513IqG2.A03;
                    z6 = c39513IqG2.A07;
                    f2 = c39513IqG2.A00;
                    z7 = c39513IqG2.A0A;
                    list2 = c39513IqG2.A06;
                    C18P.A1K(c39507IqA, interfaceC44169KsD);
                } while (!c0wc2.AH4(value2, new C39513IqG(interfaceC44169KsD, c39507IqA, interfaceC44170KsE2, imagineGeneratedMedia2, strA0M, list2, f2, z4, z5, z6, z7)));
                return;
            }
            if (interfaceC44170KsE instanceof KMZ) {
                this.A02.A05();
                JT5 jt53 = this.A01;
                if (jt53 != null) {
                    JT5.A00(jt53, "regenerate_button_click");
                }
                C0WC c0wc3 = this.A0E;
                do {
                    value = c0wc3.getValue();
                    C39513IqG c39513IqG3 = (C39513IqG) value;
                    km0 = KM0.A00;
                    kmz = KMZ.A00;
                    imagineGeneratedMedia = c39513IqG3.A04;
                    str2 = c39513IqG3.A05;
                    z = c39513IqG3.A09;
                    z2 = c39513IqG3.A08;
                    abstractC40109J0y = c39513IqG3.A02;
                    f = c39513IqG3.A00;
                    z3 = c39513IqG3.A0A;
                    list = c39513IqG3.A06;
                    C18P.A1K(abstractC40109J0y, km0);
                } while (!c0wc3.AH4(value, new C39513IqG(km0, abstractC40109J0y, kmz, imagineGeneratedMedia, str2, list, f, z, z2, false, z3)));
                A03(this, AnonymousClass001.A0K(), null);
                this.A03.A0C();
                return;
            }
            if (interfaceC44170KsE instanceof KMN) {
                Function1 function1 = this.A0A;
                C39527IqU c39527IqU = new C39527IqU();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (AbstractC165627oS.A1Z(c39527IqU, function1)) {
                    return;
                } else {
                    string = "Add me";
                }
            } else {
                if (interfaceC44170KsE instanceof C42810KMh) {
                    JT5 jt54 = this.A01;
                    if (jt54 != null) {
                        JT5.A00(jt54, "undo_button_click");
                    }
                    this.A03.A0A();
                    return;
                }
                if (interfaceC44170KsE instanceof KMY) {
                    JT5 jt55 = this.A01;
                    if (jt55 != null) {
                        JT5.A00(jt55, "redo_button_click");
                    }
                    this.A03.A0B();
                    return;
                }
                if (interfaceC44170KsE instanceof KMQ) {
                    A02();
                    return;
                }
                if (interfaceC44170KsE instanceof KMK) {
                    string = ((KMK) interfaceC44170KsE).A00.toString();
                } else {
                    if (interfaceC44170KsE instanceof KMA) {
                        String.valueOf(((KMA) interfaceC44170KsE).A00);
                        if (this.A0N) {
                            JT5 jt56 = this.A01;
                            if (jt56 != null) {
                                JT5.A00(jt56, "begin_typing");
                            }
                            this.A0N = false;
                            return;
                        }
                        return;
                    }
                    if (interfaceC44170KsE instanceof KMX) {
                        jt5 = this.A01;
                        if (jt5 == null) {
                            return;
                        } else {
                            str = "open_context_menu_three_dots";
                        }
                    } else {
                        if (interfaceC44170KsE instanceof KMP) {
                            C0K4 c0k4 = this.A02.A05;
                            AbstractC36435HSq.A0y(c0k4).markerPoint(325726718, "rendered");
                            AbstractC36435HSq.A0y(c0k4).markerEnd(325726718, (short) 2);
                            return;
                        }
                        if (interfaceC44170KsE instanceof KMT) {
                            jt5 = this.A01;
                            if (jt5 == null) {
                                return;
                            } else {
                                str = "add_button_click";
                            }
                        } else if (interfaceC44170KsE instanceof KMW) {
                            jt5 = this.A01;
                            if (jt5 == null) {
                                return;
                            } else {
                                str = "remove_button_click";
                            }
                        } else if (interfaceC44170KsE instanceof KMV) {
                            jt5 = this.A01;
                            if (jt5 == null) {
                                return;
                            } else {
                                str = "change_button_click";
                            }
                        } else if (interfaceC44170KsE instanceof KMU) {
                            jt5 = this.A01;
                            if (jt5 == null) {
                                return;
                            } else {
                                str = "change_background_button_click";
                            }
                        } else {
                            if (!(interfaceC44170KsE instanceof KM4)) {
                                this.A09.invoke(interfaceC44170KsE);
                                return;
                            }
                            JT5 jt57 = this.A01;
                            if (jt57 != null) {
                                JT5.A00(jt57, "edit_suggestions_button_clicked");
                            }
                            ImagineFeature imagineFeature = this.A05.A02;
                            ImagineFeature imagineFeature2 = ImagineFeature.A05;
                            string = ((KM4) interfaceC44170KsE).A00;
                            if (imagineFeature == imagineFeature2) {
                                A06(string, C0RG.A00);
                                return;
                            }
                        }
                    }
                }
            }
            A04(this, string);
            return;
        }
        C42000JtW c42000JtW = this.A02;
        c42000JtW.A08("rendered");
        C42000JtW.A00(c42000JtW).markerEnd(325724260, (short) 2);
        jt5 = this.A01;
        if (jt5 == null) {
            return;
        }
        String str5 = ((KM3) interfaceC44170KsE).A00;
        Map map = jt5.A03;
        if (str5 == null) {
            str5 = "";
        }
        map.put(TraceFieldType.RequestID, str5);
        str = "imagine_media_impression";
        JT5.A00(jt5, str);
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Map map = this.A08;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            ((InterfaceC880948m) C18P.A0g(itA12)).ADv(null);
        }
        map.clear();
    }
}
