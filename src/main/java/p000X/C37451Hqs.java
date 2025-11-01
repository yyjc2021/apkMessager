package p000X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Hqs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37451Hqs extends AndroidViewModel {
    public Application A00;
    public AnonymousClass473 A01;
    public JT5 A02;
    public C42000JtW A03;
    public ImagineEditRepository A04;
    public ImagineEditParams A05;
    public C41689Jlq A06;
    public Map A07;
    public Function0 A08;
    public Function1 A09;
    public Function2 A0A;
    public InterfaceC17500kW A0B;
    public C0WC A0C;
    public C0WF A0D;

    public static final boolean A00(C37451Hqs c37451Hqs) {
        return ((C41740Jml) c37451Hqs.A04.A0B.getValue()).A01.size() > 1;
    }

    public final void A01(InterfaceC44170KsE interfaceC44170KsE) {
        InterfaceC44170KsE interfaceC44170KsE2;
        Object value;
        Object value2;
        Object value3;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (interfaceC44170KsE instanceof KM3) {
            C42000JtW c42000JtW = this.A03;
            c42000JtW.A08("rendered");
            C42000JtW.A00(c42000JtW).markerEnd(325724260, (short) 2);
            return;
        }
        if (interfaceC44170KsE instanceof KMO) {
            this.A03.A04();
            JT5.A00(this.A02, "animate_button_click");
            C0WC c0wc = this.A0C;
            do {
                value3 = c0wc.getValue();
            } while (!c0wc.AH4(value3, C41784JnU.A01(KM0.A00, KMO.A00, (C41784JnU) value3, null, null, null, null, 0.0f, 523133, false, false, false, false, false, false)));
            ImagineEditRepository imagineEditRepository = this.A04;
            C41762Jn7 c41762Jn7A04 = imagineEditRepository.A04();
            if (c41762Jn7A04 == null || (imagineGeneratedMedia = c41762Jn7A04.A01) == null) {
                return;
            }
            C43331KdY.A00(imagineEditRepository, imagineGeneratedMedia, imagineEditRepository.A06, 8);
            return;
        }
        if (interfaceC44170KsE instanceof KMZ) {
            this.A03.A05();
            JT5.A00(this.A02, "regenerate_button_click");
            C0WC c0wc2 = this.A0C;
            do {
                value2 = c0wc2.getValue();
            } while (!c0wc2.AH4(value2, C41784JnU.A01(KM0.A00, KMZ.A00, (C41784JnU) value2, null, null, null, null, 0.0f, 523133, false, false, false, false, false, false)));
            this.A04.A0C();
            return;
        }
        if (interfaceC44170KsE instanceof KMN) {
            return;
        }
        if (interfaceC44170KsE instanceof C42810KMh) {
            JT5.A00(this.A02, "undo_button_click");
            this.A04.A0A();
            return;
        }
        if (interfaceC44170KsE instanceof KMY) {
            JT5.A00(this.A02, "undo_button_click");
            this.A04.A0B();
            return;
        }
        if (interfaceC44170KsE instanceof KMX) {
            JT5.A00(this.A02, "open_context_menu_three_dots");
            return;
        }
        if (interfaceC44170KsE instanceof KMP) {
            C0K4 c0k4 = this.A03.A05;
            AbstractC36435HSq.A0y(c0k4).markerPoint(325726718, "rendered");
            AbstractC36435HSq.A0y(c0k4).markerEnd(325726718, (short) 2);
            return;
        }
        if (interfaceC44170KsE instanceof KM4) {
            String str = ((KM4) interfaceC44170KsE).A00;
            JT5.A00(this.A02, "edit_suggestions_button_clicked");
            if (this.A05.A02 != ImagineFeature.A05) {
                A02(str);
                return;
            }
            return;
        }
        if (interfaceC44170KsE instanceof KM5) {
            String str2 = ((KM5) interfaceC44170KsE).A00;
            C0WC c0wc3 = this.A0C;
            do {
                value = c0wc3.getValue();
            } while (!c0wc3.AH4(value, C41784JnU.A01(null, null, (C41784JnU) value, null, AbstractC10760Rg.A0M(str2, ' '), null, AbstractC10760Rg.A0M(str2, ' '), 0.0f, 786427, false, false, false, false, false, false)));
            return;
        }
        if (interfaceC44170KsE instanceof KMJ) {
            KMJ kmj = (KMJ) interfaceC44170KsE;
            this.A04.A03.A00.put(kmj.A01, kmj.A00);
        } else {
            if (!(interfaceC44170KsE instanceof KMQ) || (interfaceC44170KsE2 = ((C41784JnU) this.A0D.getValue()).A02) == null) {
                return;
            }
            A01(interfaceC44170KsE2);
        }
    }

    public final void A02(CharSequence charSequence) {
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value;
        C24750yX.A0G(charSequence, 0);
        String strA0r = AbstractC93744aC.A0r(charSequence);
        this.A03.A05();
        JT5.A00(this.A02, "generate_button_click");
        if (AbstractC18130li.A0Q(strA0r) || (imagineGeneratedMedia = ((C41784JnU) this.A0D.getValue()).A04) == null) {
            return;
        }
        C0WC c0wc = this.A0C;
        do {
            value = c0wc.getValue();
        } while (!c0wc.AH4(value, C41784JnU.A01(KM0.A00, new KMK(null, strA0r), (C41784JnU) value, null, null, null, null, 0.0f, 1571705, false, false, false, false, false, false)));
        ImagineEditParams imagineEditParams = this.A05;
        if (imagineEditParams.A02 != ImagineFeature.A05) {
            MediaEditParams mediaEditParams = imagineEditParams.A04;
            boolean zA1W = C18O.A1W(mediaEditParams != null ? mediaEditParams.A02 : null, C0RG.A01);
            boolean zA03 = C42031JuB.A03(this.A01);
            ImagineEditRepository imagineEditRepository = this.A04;
            C24750yX.A0G(strA0r, 1);
            AbstractC42681u7.A02(null, null, new C43314Kd6(imagineEditRepository, imagineGeneratedMedia, strA0r, null, 1, zA03, zA1W), imagineEditRepository.A06, 3);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        Map map = this.A07;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            ((InterfaceC880948m) C18P.A0g(itA12)).ADv(null);
        }
        map.clear();
    }
}
