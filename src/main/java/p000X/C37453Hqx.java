package p000X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Hqx */
/* loaded from: classes8.dex */
public final class C37453Hqx extends AndroidViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public C41857Jqc A02;
    public ImagineEditCanvasRepository A03;
    public ImagineEditCanvasParams A04;
    public C41689Jlq A05;
    public Function0 A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function2 A0C;
    public Function2 A0D;
    public InterfaceC880948m A0E;
    public InterfaceC880948m A0F;
    public InterfaceC17500kW A0G;
    public InterfaceC12030Wt A0H;
    public C0WC A0I;
    public C0WC A0J;
    public InterfaceC12090Wz A0K;
    public C0WF A0L;
    public C0WF A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;

    public static final String A00(C41763Jn8 c41763Jn8, C37453Hqx c37453Hqx) {
        if (c41763Jn8.A03 != null) {
            return "CANVAS_IMAGE";
        }
        switch (c37453Hqx.A04.A02.A03.intValue()) {
            case 0:
            case 1:
                return "CANVAS_IMAGE";
            case 2:
            case 3:
            default:
                return "META_AI_SENT_IMAGE";
            case 4:
                return "USER_SENT_IMAGE";
            case 5:
                return "USER_UPLOADED_IMAGE_HANDLE";
        }
    }

    public static final void A01(Bitmap bitmap, C37453Hqx c37453Hqx) {
        Object value;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value2;
        int i;
        List list;
        if (bitmap.getHeight() != 0) {
            C03R c03rA0y = C18O.A0y(Integer.valueOf(bitmap.getWidth()), bitmap.getHeight());
            ImagineEditCanvasRepository imagineEditCanvasRepository = c37453Hqx.A03;
            C41763Jn8 c41763Jn8A02 = imagineEditCanvasRepository.A02();
            if (c41763Jn8A02 != null && (imagineGeneratedMedia = c41763Jn8A02.A02) != null && !C24750yX.areEqual(imagineGeneratedMedia.A0J, c03rA0y)) {
                ImagineGeneratedMedia imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, imagineGeneratedMedia, null, null, null, c03rA0y, 4194175);
                boolean z = c41763Jn8A02.A05;
                C41763Jn8 c41763Jn8 = new C41763Jn8(c41763Jn8A02.A00, c41763Jn8A02.A01, imagineGeneratedMediaA00, c41763Jn8A02.A03, c41763Jn8A02.A04, z);
                C0WC c0wc = imagineEditCanvasRepository.A05;
                do {
                    value2 = c0wc.getValue();
                    C41742Jmn c41742Jmn = (C41742Jmn) value2;
                    i = c41742Jmn.A00;
                    list = c41742Jmn.A01;
                    list.set(i, c41763Jn8);
                } while (!c0wc.AH4(value2, new C41742Jmn(list, i)));
            }
            float fA04 = AbstractC22357AkI.A04(c03rA0y) / C18N.A00(c03rA0y.second);
            C0WC c0wc2 = c37453Hqx.A0J;
            do {
                value = c0wc2.getValue();
            } while (!c0wc2.AH4(value, C41995JtQ.A01(null, null, (C41995JtQ) value, null, null, null, null, null, null, null, fA04, 4193791, false, false, false, false, false, false, false)));
        }
    }

    public static final void A02(C41763Jn8 c41763Jn8, C37453Hqx c37453Hqx, String str) {
        String str2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        MediaEditE2eeParams mediaEditE2eeParams = null;
        c37453Hqx.A03.A07(c41763Jn8, null);
        String strA00 = A00(c41763Jn8, c37453Hqx);
        if (C24750yX.areEqual(strA00, "USER_UPLOADED_IMAGE_HANDLE") && (imagineGeneratedMedia = c41763Jn8.A02) != null && imagineGeneratedMedia.A08.length() == 0) {
            c37453Hqx.A0E = AbstractC22353AkE.A16(AbstractC42501to.A00, new C43313Kd0(c37453Hqx.A00, c37453Hqx, imagineGeneratedMedia.A0F, null, 0), ViewModelKt.getViewModelScope(c37453Hqx));
        } else {
            ImagineGeneratedMedia imagineGeneratedMedia2 = c41763Jn8.A02;
            if ((imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A00 : null) == EnumC39826IvX.A04) {
                if (imagineGeneratedMedia2 != null) {
                    str2 = imagineGeneratedMedia2.A08;
                    mediaEditE2eeParams = imagineGeneratedMedia2.A03;
                } else {
                    str2 = null;
                }
                A03(c37453Hqx, mediaEditE2eeParams, str2, strA00);
            } else {
                if ((imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A00 : null) == EnumC39826IvX.A07) {
                    C43331KdY.A00(c37453Hqx, c41763Jn8, ViewModelKt.getViewModelScope(c37453Hqx), 37);
                }
            }
        }
        if (str == null || AbstractC18130li.A0Q(str)) {
            return;
        }
        A05(c37453Hqx, str);
    }

    public static final void A03(C37453Hqx c37453Hqx, MediaEditE2eeParams mediaEditE2eeParams, String str, String str2) {
        AbstractC42681u7.A02(null, null, new C43321KdO(c37453Hqx, mediaEditE2eeParams, str, str2, null, 7), ViewModelKt.getViewModelScope(c37453Hqx), 3);
    }

    public static final void A04(C37453Hqx c37453Hqx, ImagineError imagineError, ImagineGeneratedMedia imagineGeneratedMedia, String str) {
        Object value;
        Object value2;
        C39530IqX c39530IqX;
        boolean z = imagineError instanceof ImagineError.NoMEmuProfile;
        if (!z || !c37453Hqx.A0O || str == null) {
            ImagineError imagineError2 = null;
            if (!z) {
                imagineError2 = imagineError;
            }
            A02(new C41763Jn8(C42852KNx.A00, imagineError2, imagineGeneratedMedia, null, null, false), c37453Hqx, null);
            return;
        }
        C0WC c0wc = c37453Hqx.A0J;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C41995JtQ.A01(KM1.A00, null, (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, true, false, false, true)));
        C0WC c0wc2 = c37453Hqx.A0I;
        do {
            value2 = c0wc2.getValue();
            c39530IqX = new C39530IqX();
            c39530IqX.A00 = str;
        } while (!AbstractC36436HSr.A1Z(value2, c39530IqX, c0wc2));
    }

    public static final void A05(C37453Hqx c37453Hqx, CharSequence charSequence) {
        Object value;
        C41857Jqc c41857Jqc = c37453Hqx.A02;
        C41857Jqc.A01(c41857Jqc);
        C41857Jqc.A02(c41857Jqc, "submit_edit_prompt");
        String strA0r = AbstractC93744aC.A0r(charSequence);
        if (!c37453Hqx.A04.A0J) {
            c37453Hqx.A07();
        } else if (!AbstractC18130li.A0Q(strA0r)) {
            C0WC c0wc = c37453Hqx.A0J;
            do {
                value = c0wc.getValue();
            } while (!c0wc.AH4(value, C41995JtQ.A01(KM0.A00, new KMK(null, strA0r), (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, false, false, false, false)));
            c37453Hqx.A06(AbstractC42681u7.A02(null, null, new C29053DmF(c37453Hqx, strA0r, null, 49), ViewModelKt.getViewModelScope(c37453Hqx), 3));
        }
        c37453Hqx.A0P = true;
    }

    private final void A06(InterfaceC880948m interfaceC880948m) {
        InterfaceC880948m interfaceC880948m2 = this.A0F;
        if (interfaceC880948m2 != null && interfaceC880948m2.BV1()) {
            AbstractC22357AkI.A1V(this.A0F);
        }
        this.A0F = interfaceC880948m;
    }

    public final void A07() {
        C41857Jqc c41857Jqc = this.A02;
        C0WF c0wf = this.A0M;
        ImagineGeneratedMedia imagineGeneratedMedia = ((C41995JtQ) c0wf.getValue()).A03;
        String str = imagineGeneratedMedia != null ? imagineGeneratedMedia.A08 : null;
        ImagineGeneratedMedia imagineGeneratedMedia2 = ((C41995JtQ) c0wf.getValue()).A03;
        String str2 = imagineGeneratedMedia2 != null ? imagineGeneratedMedia2.A0D : null;
        boolean z = this.A0N;
        C41857Jqc.A01(c41857Jqc);
        Map map = c41857Jqc.A04;
        map.put("current_screen", z ? "prompt" : "landing_page");
        AbstractC36436HSr.A1U(str, "media_id", map);
        AbstractC36436HSr.A1U(str2, "response_id", map);
        C41857Jqc.A02(c41857Jqc, "done_click");
        C43335Kdc.A04(this, ViewModelKt.getViewModelScope(this), 18);
    }

    public final void A08(InterfaceC44173KsH interfaceC44173KsH) {
        Function0 function0;
        Object value;
        C41857Jqc c41857Jqc;
        String str;
        String strValueOf;
        Map map;
        Object value2;
        Object objA0f;
        Object value3;
        String str2;
        boolean z;
        String str3;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value4;
        C42701u9 c42701u9A02;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        Object value5;
        C0WC c0wc;
        C41742Jmn c41742Jmn;
        int i;
        if (interfaceC44173KsH instanceof KN8) {
            C41857Jqc c41857Jqc2 = this.A02;
            C41857Jqc.A00(c41857Jqc2);
            C41857Jqc.A02(c41857Jqc2, "undo_button_click");
            ImagineEditCanvasRepository imagineEditCanvasRepository = this.A03;
            imagineEditCanvasRepository.A06();
            c0wc = imagineEditCanvasRepository.A05;
            int i2 = ((C41742Jmn) c0wc.getValue()).A00;
            if (i2 <= 0) {
                return;
            }
            c41742Jmn = (C41742Jmn) c0wc.getValue();
            i = i2 - 1;
        } else {
            if (!(interfaceC44173KsH instanceof KN6)) {
                if (interfaceC44173KsH instanceof KN7) {
                    C41857Jqc c41857Jqc3 = this.A02;
                    C41857Jqc.A00(c41857Jqc3);
                    C41857Jqc.A02(c41857Jqc3, "regenerate_button_click");
                    C41763Jn8 c41763Jn8A02 = this.A03.A02();
                    if (c41763Jn8A02 == null || (imagineGeneratedMedia2 = c41763Jn8A02.A02) == null) {
                        return;
                    }
                    ImagineGeneratedMedia imagineGeneratedMedia3 = c41763Jn8A02.A03;
                    C0WC c0wc2 = this.A0J;
                    do {
                        value5 = c0wc2.getValue();
                    } while (!c0wc2.AH4(value5, C41995JtQ.A01(KM0.A00, KMZ.A00, (C41995JtQ) value5, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, false, false, false, false)));
                    c42701u9A02 = AbstractC42681u7.A02(null, null, new C43336Kdd(imagineGeneratedMedia2, this, imagineGeneratedMedia3, (InterfaceC09350Kg) null, 18), ViewModelKt.getViewModelScope(this), 3);
                } else {
                    if (!(interfaceC44173KsH instanceof KN0)) {
                        if (interfaceC44173KsH instanceof C42824KMv) {
                            ImagineEditCanvasRepository imagineEditCanvasRepository2 = this.A03;
                            C42824KMv c42824KMv = (C42824KMv) interfaceC44173KsH;
                            String str4 = c42824KMv.A01;
                            Bitmap bitmap = c42824KMv.A00;
                            C18O.A1K(str4, 0, bitmap);
                            imagineEditCanvasRepository2.A02.A00.put(str4, bitmap);
                            return;
                        }
                        if (interfaceC44173KsH instanceof C42825KMw) {
                            c41857Jqc = this.A02;
                            C42825KMw c42825KMw = (C42825KMw) interfaceC44173KsH;
                            str2 = c42825KMw.A00;
                            z = this.A0N;
                            str3 = c42825KMw.A01;
                        } else {
                            if (!(interfaceC44173KsH instanceof C42826KMx)) {
                                if (interfaceC44173KsH instanceof KN2) {
                                    return;
                                }
                                if (!(interfaceC44173KsH instanceof KN3)) {
                                    if (interfaceC44173KsH instanceof C42820KMr) {
                                        ImagineGeneratedMedia imagineGeneratedMedia4 = ((C42820KMr) interfaceC44173KsH).A00;
                                        C41857Jqc c41857Jqc4 = this.A02;
                                        C41803Jns c41803Jns = c41857Jqc4.A03;
                                        ImagineEditCanvasParams imagineEditCanvasParams = c41857Jqc4.A02;
                                        c41803Jns.A06(EnumC40067Izh.EDIT, TIM.A00(imagineEditCanvasParams.A03), imagineEditCanvasParams.A09);
                                        C43331KdY.A00(this, imagineGeneratedMedia4, ViewModelKt.getViewModelScope(this), 38);
                                        this.A0C.invoke(imagineGeneratedMedia4, Float.valueOf(((C41995JtQ) this.A0M.getValue()).A00));
                                        return;
                                    }
                                    if (interfaceC44173KsH instanceof C42821KMs) {
                                        ImagineGeneratedMedia imagineGeneratedMedia5 = ((C42821KMs) interfaceC44173KsH).A00;
                                        C41857Jqc c41857Jqc5 = this.A02;
                                        C41803Jns c41803Jns2 = c41857Jqc5.A03;
                                        ImagineEditCanvasParams imagineEditCanvasParams2 = c41857Jqc5.A02;
                                        c41803Jns2.A09(EnumC40067Izh.EDIT, TIM.A00(imagineEditCanvasParams2.A03), imagineEditCanvasParams2.A09);
                                        C43331KdY.A00(this, imagineGeneratedMedia5, ViewModelKt.getViewModelScope(this), 39);
                                        function0 = this.A07;
                                    } else {
                                        if (interfaceC44173KsH instanceof C42823KMu) {
                                            ImagineGeneratedMedia imagineGeneratedMedia6 = ((C42823KMu) interfaceC44173KsH).A00;
                                            C41857Jqc c41857Jqc6 = this.A02;
                                            C41803Jns c41803Jns3 = c41857Jqc6.A03;
                                            ImagineEditCanvasParams imagineEditCanvasParams3 = c41857Jqc6.A02;
                                            C41803Jns.A01(EnumC40067Izh.EDIT, TIM.A00(imagineEditCanvasParams3.A03), c41803Jns3, "download_button_click", imagineEditCanvasParams3.A09, null, C05A.A0E());
                                            C41857Jqc.A00(c41857Jqc6);
                                            C41857Jqc.A02(c41857Jqc6, "download_button_click");
                                            String str5 = imagineGeneratedMedia6.A08;
                                            String strA0q = AbstractC36439HSu.A0q(str5, str5);
                                            C41649Jl8.A00.A00(this.A00, imagineGeneratedMedia6.A00, strA0q, imagineGeneratedMedia6.A0F, AbstractC10760Rg.A0Z("Imagine_", strA0q));
                                            return;
                                        }
                                        if (interfaceC44173KsH instanceof C42828KMz) {
                                            C42828KMz c42828KMz = (C42828KMz) interfaceC44173KsH;
                                            EnumC39904Iwn enumC39904Iwn = c42828KMz.A01;
                                            C40341JAk c40341JAk = c42828KMz.A00;
                                            String str6 = c42828KMz.A02;
                                            C41857Jqc c41857Jqc7 = this.A02;
                                            String strValueOf2 = String.valueOf(c40341JAk.A06);
                                            String str7 = c40341JAk.A04;
                                            C0WF c0wf = this.A0M;
                                            ImagineGeneratedMedia imagineGeneratedMedia7 = ((C41995JtQ) c0wf.getValue()).A03;
                                            Object obj = null;
                                            String strValueOf3 = String.valueOf(imagineGeneratedMedia7 != null ? imagineGeneratedMedia7.A08 : null);
                                            C24750yX.A0G(strValueOf2, 0);
                                            C18Q.A0W(str7, str6, strValueOf3);
                                            C41857Jqc.A01(c41857Jqc7);
                                            Map map2 = c41857Jqc7.A04;
                                            AbstractC36437HSs.A1W("suggestion_type", "tile", strValueOf2, map2);
                                            map2.put("prompt", str7);
                                            map2.put("current_screen", "landing_page");
                                            map2.put("tile_index", str6);
                                            map2.put("media_id", strValueOf3);
                                            C41857Jqc.A02(c41857Jqc7, "suggestion_tile_tap");
                                            List listA0o = (List) ((C41995JtQ) c0wf.getValue()).A09.get(enumC39904Iwn);
                                            if (listA0o == null) {
                                                listA0o = C17700kr.A00;
                                            }
                                            Iterator it = ((C41995JtQ) c0wf.getValue()).A08.iterator();
                                            while (true) {
                                                if (!it.hasNext()) {
                                                    break;
                                                }
                                                Object next = it.next();
                                                if (((C40331JAa) next).A02 == enumC39904Iwn) {
                                                    obj = next;
                                                    break;
                                                }
                                            }
                                            C40331JAa c40331JAa = (C40331JAa) obj;
                                            int i3 = c40331JAa != null ? c40331JAa.A00 : 0;
                                            if (listA0o.contains(c40341JAk)) {
                                                objA0f = AbstractC12100Xa.A0r(listA0o, c40341JAk);
                                            } else {
                                                if (listA0o.size() >= i3) {
                                                    listA0o = AbstractC12100Xa.A0o(listA0o, 1);
                                                }
                                                objA0f = AbstractC12100Xa.A0f(c40341JAk, listA0o);
                                            }
                                            Map map3 = ((C41995JtQ) c0wf.getValue()).A09;
                                            LinkedHashMap linkedHashMapA10 = AbstractC36438HSt.A10(map3);
                                            Iterator itA12 = AnonymousClass001.A12(map3);
                                            while (itA12.hasNext()) {
                                                Map.Entry entry = (Map.Entry) itA12.next();
                                                Object key = entry.getKey();
                                                Object key2 = entry.getKey();
                                                Object value6 = entry.getValue();
                                                if (key2 == enumC39904Iwn) {
                                                    value6 = objA0f;
                                                }
                                                linkedHashMapA10.put(key, value6);
                                            }
                                            LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMapA10);
                                            if (!linkedHashMapA04.containsKey(enumC39904Iwn)) {
                                                linkedHashMapA04.put(enumC39904Iwn, objA0f);
                                            }
                                            C0WC c0wc3 = this.A0J;
                                            do {
                                                value3 = c0wc3.getValue();
                                            } while (!c0wc3.AH4(value3, C41995JtQ.A01(null, null, (C41995JtQ) value3, null, null, null, null, null, null, linkedHashMapA04, 0.0f, 4194047, false, false, false, false, false, false, false)));
                                            this.A0B.invoke(linkedHashMapA04);
                                            A05(this, str7);
                                            return;
                                        }
                                        if (interfaceC44173KsH instanceof C28554Dci) {
                                            C28554Dci c28554Dci = (C28554Dci) interfaceC44173KsH;
                                            String str8 = c28554Dci.A02;
                                            String str9 = c28554Dci.A03;
                                            EnumC39904Iwn enumC39904Iwn2 = c28554Dci.A01;
                                            int i4 = c28554Dci.A00;
                                            C41857Jqc c41857Jqc8 = this.A02;
                                            String strValueOf4 = String.valueOf(i4);
                                            ImagineGeneratedMedia imagineGeneratedMedia8 = ((C41995JtQ) this.A0M.getValue()).A03;
                                            String strValueOf5 = String.valueOf(imagineGeneratedMedia8 != null ? imagineGeneratedMedia8.A08 : null);
                                            C24750yX.A0G(str8, 0);
                                            C18P.A1J(str9, strValueOf5);
                                            C41857Jqc.A01(c41857Jqc8);
                                            Map map4 = c41857Jqc8.A04;
                                            AbstractC36437HSs.A1W("suggestion_type", "pill", str8, map4);
                                            map4.put("title", str9);
                                            map4.put("current_screen", "landing_page");
                                            map4.put("tile_index", strValueOf4);
                                            map4.put("media_id", strValueOf5);
                                            C41857Jqc.A02(c41857Jqc8, "suggestion_tile_tap");
                                            C0WC c0wc4 = this.A0J;
                                            do {
                                                value2 = c0wc4.getValue();
                                            } while (!c0wc4.AH4(value2, C41995JtQ.A01(null, null, (C41995JtQ) value2, null, null, enumC39904Iwn2, null, str8, null, null, 0.0f, 4194111, false, false, false, false, false, false, false)));
                                            return;
                                        }
                                        if (interfaceC44173KsH instanceof C42817KMo) {
                                            return;
                                        }
                                        if (interfaceC44173KsH instanceof KN4) {
                                            c41857Jqc = this.A02;
                                            C41857Jqc.A00(c41857Jqc);
                                            str = "edit_modal_impression";
                                        } else {
                                            if (interfaceC44173KsH instanceof C28553Dch) {
                                                c41857Jqc = this.A02;
                                                C28553Dch c28553Dch = (C28553Dch) interfaceC44173KsH;
                                                String str10 = c28553Dch.A00;
                                                String str11 = c28553Dch.A02;
                                                String str12 = c28553Dch.A01;
                                                ImagineGeneratedMedia imagineGeneratedMedia9 = ((C41995JtQ) this.A0M.getValue()).A03;
                                                strValueOf = String.valueOf(imagineGeneratedMedia9 != null ? imagineGeneratedMedia9.A08 : null);
                                                C24750yX.A0G(str10, 0);
                                                C18Q.A0W(str11, str12, strValueOf);
                                                C41857Jqc.A01(c41857Jqc);
                                                map = c41857Jqc.A04;
                                                AbstractC36437HSs.A1W("suggestion_type", "pill", str10, map);
                                                map.put("title", str11);
                                                map.put("current_screen", "landing_page");
                                                map.put("tile_index", str12);
                                            } else if (interfaceC44173KsH instanceof C42827KMy) {
                                                c41857Jqc = this.A02;
                                                C42827KMy c42827KMy = (C42827KMy) interfaceC44173KsH;
                                                String str13 = c42827KMy.A00;
                                                String str14 = c42827KMy.A01;
                                                String str15 = c42827KMy.A02;
                                                ImagineGeneratedMedia imagineGeneratedMedia10 = ((C41995JtQ) this.A0M.getValue()).A03;
                                                strValueOf = String.valueOf(imagineGeneratedMedia10 != null ? imagineGeneratedMedia10.A08 : null);
                                                C24750yX.A0J(str15, strValueOf);
                                                C41857Jqc.A01(c41857Jqc);
                                                map = c41857Jqc.A04;
                                                AbstractC36437HSs.A1W("suggestion_type", "tile", str13, map);
                                                map.put("prompt", str14);
                                                map.put("tile_index", str15);
                                                map.put("current_screen", "landing_page");
                                            } else if (interfaceC44173KsH instanceof KN5) {
                                                c41857Jqc = this.A02;
                                                C41857Jqc.A01(c41857Jqc);
                                                str = "ask_for_edit_click";
                                            } else if (interfaceC44173KsH instanceof C42818KMp) {
                                                c41857Jqc = this.A02;
                                                String str16 = ((C42818KMp) interfaceC44173KsH).A00;
                                                C24750yX.A0G(str16, 0);
                                                C41857Jqc.A01(c41857Jqc);
                                                Map map5 = c41857Jqc.A04;
                                                map5.put("suggestion_type", "pill");
                                                AbstractC36437HSs.A1W(TraceFieldType.ContentType, "suggestion", str16, map5);
                                                map5.put("current_screen", "prompt");
                                                str = "suggestion_tile_impression";
                                            } else if (interfaceC44173KsH instanceof C42819KMq) {
                                                c41857Jqc = this.A02;
                                                String str17 = ((C42819KMq) interfaceC44173KsH).A00;
                                                C24750yX.A0G(str17, 0);
                                                C41857Jqc.A01(c41857Jqc);
                                                Map map6 = c41857Jqc.A04;
                                                AbstractC36437HSs.A1W("suggestion_type", "pill", str17, map6);
                                                map6.put("current_screen", "prompt");
                                                str = "suggestion_tile_tap";
                                            } else {
                                                if (interfaceC44173KsH instanceof C42822KMt) {
                                                    String str18 = ((C42822KMt) interfaceC44173KsH).A00;
                                                    if (this.A0P && AbstractC93744aC.A0r(str18).length() > 0) {
                                                        C41857Jqc c41857Jqc9 = this.A02;
                                                        C41857Jqc.A01(c41857Jqc9);
                                                        C41857Jqc.A02(c41857Jqc9, "begin_typing");
                                                        this.A0P = false;
                                                    }
                                                    if (AbstractC93744aC.A0r(str18).length() == 0) {
                                                        this.A0P = true;
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (interfaceC44173KsH.equals(KN1.A00)) {
                                                    C0WC c0wc5 = this.A0J;
                                                    do {
                                                        value = c0wc5.getValue();
                                                    } while (!c0wc5.AH4(value, C41995JtQ.A01(null, null, (C41995JtQ) value, null, null, null, null, null, null, null, 0.0f, 4194295, true, false, false, false, false, false, false)));
                                                    this.A0H.DG3(C41728JmZ.A00);
                                                    return;
                                                }
                                                if (!interfaceC44173KsH.equals(KN9.A00)) {
                                                    throw C18N.A16();
                                                }
                                                function0 = this.A08;
                                            }
                                            map.put("media_id", strValueOf);
                                            str = "suggestion_tile_impression";
                                        }
                                    }
                                    function0.invoke();
                                    return;
                                }
                                c41857Jqc = this.A02;
                                C41857Jqc.A00(c41857Jqc);
                                str = "open_context_menu_three_dots";
                                C41857Jqc.A02(c41857Jqc, str);
                                return;
                            }
                            c41857Jqc = this.A02;
                            C42826KMx c42826KMx = (C42826KMx) interfaceC44173KsH;
                            str2 = c42826KMx.A00;
                            z = this.A0N;
                            str3 = c42826KMx.A01;
                        }
                        C24750yX.A0G(str2, 0);
                        C41857Jqc.A01(c41857Jqc);
                        Map map7 = c41857Jqc.A04;
                        AbstractC36437HSs.A1W("current_screen", z ? "prompt" : "landing_page", str2, map7);
                        if (str3 == null) {
                            str3 = "";
                        }
                        map7.put(TraceFieldType.RequestID, str3);
                        str = "imagine_media_impression";
                        C41857Jqc.A02(c41857Jqc, str);
                        return;
                    }
                    C41857Jqc c41857Jqc10 = this.A02;
                    C41857Jqc.A00(c41857Jqc10);
                    C41857Jqc.A02(c41857Jqc10, "animate_button_click");
                    C41763Jn8 c41763Jn8A022 = this.A03.A02();
                    if (c41763Jn8A022 == null || (imagineGeneratedMedia = c41763Jn8A022.A02) == null) {
                        return;
                    }
                    C0WC c0wc6 = this.A0J;
                    do {
                        value4 = c0wc6.getValue();
                    } while (!c0wc6.AH4(value4, C41995JtQ.A01(KM0.A00, KMO.A00, (C41995JtQ) value4, null, null, null, null, null, null, null, 0.0f, 3792891, false, false, false, false, false, false, false)));
                    c42701u9A02 = AbstractC42681u7.A02(null, null, new C43331KdY(this, imagineGeneratedMedia, null, 36), ViewModelKt.getViewModelScope(this), 3);
                }
                A06(c42701u9A02);
                return;
            }
            C41857Jqc c41857Jqc11 = this.A02;
            C41857Jqc.A00(c41857Jqc11);
            C41857Jqc.A02(c41857Jqc11, "redo_button_click");
            c0wc = this.A03.A05;
            int i5 = ((C41742Jmn) c0wc.getValue()).A00;
            if (i5 >= ((C41742Jmn) c0wc.getValue()).A01.size()) {
                return;
            }
            c41742Jmn = (C41742Jmn) c0wc.getValue();
            i = i5 + 1;
        }
        List list = c41742Jmn.A01;
        C24750yX.A0G(list, 0);
        c0wc.D60(new C41742Jmn(list, i));
    }
}
