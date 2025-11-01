package com.meta.metaai.imagine.canvas.viewmodel;

import android.app.Application;
import android.net.Uri;
import androidx.lifecycle.AndroidViewModel;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC40108J0x;
import p000X.AnonymousClass001;
import p000X.C03L;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18N;
import p000X.C18P;
import p000X.C23000AvB;
import p000X.C24750yX;
import p000X.C39482Ipl;
import p000X.C39483Ipm;
import p000X.C39484Ipn;
import p000X.C41759Jn4;
import p000X.C41789Jna;
import p000X.C42798KLv;
import p000X.C42799KLw;
import p000X.C42800KLx;
import p000X.C42801KLy;
import p000X.C42802KLz;
import p000X.C42884KPg;
import p000X.C43376KeO;
import p000X.C4D0;
import p000X.ECG;
import p000X.EnumC39780Iun;
import p000X.EnumC39783Iuq;
import p000X.EnumC39811IvI;
import p000X.HT9;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44168KsC;

/* loaded from: classes8.dex */
public final class InspirationViewModel extends AndroidViewModel {
    public int A00;
    public Application A01;
    public C41789Jna A02;
    public ImagineCanvasDataRepository A03;
    public ImagineCanvasParams A04;
    public EnumC39783Iuq A05;
    public C42884KPg A06;
    public List A07;
    public Function1 A08;
    public Function2 A09;
    public C4D0 A0A;
    public C0WC A0B;
    public C0WC A0C;
    public C0WF A0D;
    public C0WF A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public String[] A0M;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A00(InspirationViewModel inspirationViewModel) {
        boolean z;
        EnumC39811IvI[] enumC39811IvIArrValues = EnumC39811IvI.values();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (EnumC39811IvI enumC39811IvI : enumC39811IvIArrValues) {
            int iOrdinal = enumC39811IvI.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                String strName = enumC39811IvI.name();
                if (strName != null) {
                    arrayListA0t.add(strName);
                }
            } else {
                if (iOrdinal == 2) {
                    z = inspirationViewModel.A0F;
                } else if (iOrdinal == 3) {
                    z = inspirationViewModel.A0H;
                } else {
                    if (iOrdinal != 4) {
                        throw C18N.A16();
                    }
                    z = inspirationViewModel.A04.A0J;
                }
                if (z) {
                }
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0AY A01(InspirationViewModel inspirationViewModel, InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(41, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(inspirationViewModel, interfaceC09350Kg, 41);
            }
        }
        Object obj = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C0WF c0wf = inspirationViewModel.A03.A07;
            HT9 ht9 = new HT9(inspirationViewModel, 29);
            c23000AvB.A00 = 1;
            if (c0wf.collect(ht9, c23000AvB) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        throw AbstractC22352AkD.A0t();
    }

    public static final void A02(InspirationViewModel inspirationViewModel, EnumC39783Iuq enumC39783Iuq, String str, boolean z) {
        Object value;
        C39484Ipn c39484Ipn;
        C0WC c0wc = inspirationViewModel.A0B;
        do {
            value = c0wc.getValue();
            C24750yX.A0G(enumC39783Iuq, 2);
            c39484Ipn = new C39484Ipn();
            c39484Ipn.A01 = str;
            c39484Ipn.A00 = enumC39783Iuq;
            c39484Ipn.A02 = z;
        } while (!AbstractC36436HSr.A1Z(value, c39484Ipn, c0wc));
    }

    public static final void A03(InspirationViewModel inspirationViewModel, String str, boolean z, boolean z2) {
        Object value;
        Object value2;
        C39483Ipm c39483Ipm;
        C24750yX.A0G(str, 0);
        EnumC39783Iuq enumC39783Iuq = inspirationViewModel.A05;
        if (inspirationViewModel.A0J) {
            List list = inspirationViewModel.A07;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((C03L) it.next()).A08(str)) {
                        if (enumC39783Iuq != EnumC39783Iuq.A02) {
                            C0WC c0wc = inspirationViewModel.A0B;
                            do {
                                value2 = c0wc.getValue();
                                c39483Ipm = new C39483Ipm();
                                c39483Ipm.A00 = str;
                            } while (!AbstractC36436HSr.A1Z(value2, c39483Ipm, c0wc));
                            return;
                        }
                    }
                }
            }
        }
        if (!z) {
            A02(inspirationViewModel, enumC39783Iuq, str, z2);
            return;
        }
        C0WC c0wc2 = inspirationViewModel.A0C;
        do {
            value = c0wc2.getValue();
        } while (!C41759Jn4.A01((C41759Jn4) value, value, c0wc2, true));
        inspirationViewModel.A06.A00 = new C43376KeO(enumC39783Iuq, inspirationViewModel, str, 18);
    }

    public final void A04(Uri uri, AbstractC40108J0x abstractC40108J0x) {
        Object value;
        C39482Ipl c39482Ipl;
        if (uri == null) {
            this.A09.invoke((this.A0I && this.A0L) ? EnumC39780Iun.A02 : this.A0L ? EnumC39780Iun.A04 : EnumC39780Iun.A03, abstractC40108J0x);
            return;
        }
        C0WC c0wc = this.A0B;
        do {
            value = c0wc.getValue();
            String string = uri.toString();
            c39482Ipl = new C39482Ipl();
            c39482Ipl.A00 = string;
        } while (!AbstractC36436HSr.A1Z(value, c39482Ipl, c0wc));
    }

    public final void A05(InterfaceC44168KsC interfaceC44168KsC) {
        C41789Jna c41789Jna;
        String str;
        if (interfaceC44168KsC.equals(C42801KLy.A00)) {
            c41789Jna = this.A02;
            C41789Jna.A00(c41789Jna);
            c41789Jna.A03.put("current_screen", "inspiration");
            str = "screen_impression";
        } else if (interfaceC44168KsC.equals(C42802KLz.A00)) {
            c41789Jna = this.A02;
            C41789Jna.A00(c41789Jna);
            Map map = c41789Jna.A03;
            map.put(TraceFieldType.ContentType, "suggestion_tray");
            map.put("current_screen", "inspiration");
            str = "scroll_content";
        } else if (interfaceC44168KsC instanceof C42798KLv) {
            c41789Jna = this.A02;
            String str2 = ((C42798KLv) interfaceC44168KsC).A00;
            C24750yX.A0G(str2, 0);
            C41789Jna.A00(c41789Jna);
            Map map2 = c41789Jna.A03;
            map2.put(TraceFieldType.ContentType, "suggestion");
            map2.put("current_screen", "inspiration");
            map2.put("suggestion_section", str2);
            str = "scroll_content";
        } else if (interfaceC44168KsC instanceof C42799KLw) {
            c41789Jna = this.A02;
            C42799KLw c42799KLw = (C42799KLw) interfaceC44168KsC;
            String str3 = c42799KLw.A02;
            String str4 = c42799KLw.A03;
            int i = c42799KLw.A00;
            String str5 = c42799KLw.A04;
            String str6 = c42799KLw.A01;
            C24750yX.A0G(str3, 0);
            C18P.A1J(str4, str5);
            C24750yX.A0G(str6, 4);
            C41789Jna.A00(c41789Jna);
            Map map3 = c41789Jna.A03;
            map3.put("suggestion_section", str3);
            AbstractC36437HSs.A1W(AbstractC22351AkC.A00(15), str5, str4, map3);
            ECG.A1T("tile_index", map3, i);
            map3.put("intent", str6);
            map3.put("current_screen", "inspiration");
            map3.put("suggestion_type", "tile");
            str = "suggestion_tile_impression";
        } else {
            if (!(interfaceC44168KsC instanceof C42800KLx)) {
                throw C18N.A16();
            }
            c41789Jna = this.A02;
            C42800KLx c42800KLx = (C42800KLx) interfaceC44168KsC;
            String str7 = c42800KLx.A02;
            String str8 = c42800KLx.A03;
            int i2 = c42800KLx.A00;
            String str9 = c42800KLx.A04;
            String str10 = c42800KLx.A01;
            C24750yX.A0G(str7, 0);
            C18P.A1J(str8, str9);
            C24750yX.A0G(str10, 4);
            C41789Jna.A00(c41789Jna);
            Map map4 = c41789Jna.A03;
            map4.put("suggestion_section", str7);
            AbstractC36437HSs.A1W(AbstractC22351AkC.A00(15), str9, str8, map4);
            ECG.A1T("tile_index", map4, i2);
            map4.put("intent", str10);
            map4.put("current_screen", "inspiration");
            map4.put("suggestion_type", "tile");
            str = "suggestion_tile_tap";
        }
        C41789Jna.A01(c41789Jna, str, false);
    }
}
