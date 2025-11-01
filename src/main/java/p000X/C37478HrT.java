package p000X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.HrT */
/* loaded from: classes8.dex */
public final class C37478HrT extends ViewModelProvider.AndroidViewModelFactory {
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
    public InterfaceC17500kW A0E;

    /* JADX WARN: Removed duplicated region for block: B:96:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0232  */
    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewModel create(Class cls) {
        Object value;
        C41995JtQ c41995JtQ;
        float f;
        C24750yX.A0G(cls, 0);
        Application application = this.A00;
        AnonymousClass473 anonymousClass473 = this.A01;
        ImagineEditCanvasParams imagineEditCanvasParams = this.A04;
        ImagineEditCanvasRepository imagineEditCanvasRepository = this.A03;
        C41857Jqc c41857Jqc = this.A02;
        C41689Jlq c41689Jlq = this.A05;
        InterfaceC17500kW interfaceC17500kW = this.A0E;
        Function2 function2 = this.A0D;
        Function1 function1 = this.A0B;
        Function1 function12 = this.A09;
        Function0 function0 = this.A07;
        Function2 function22 = this.A0C;
        Function0 function02 = this.A06;
        Function0 function03 = this.A08;
        Function1 function13 = this.A0A;
        C24750yX.A0G(interfaceC17500kW, 1);
        AbstractC22363AkO.A1V(application, anonymousClass473, imagineEditCanvasParams, imagineEditCanvasRepository, c41857Jqc);
        AbstractC22362AkN.A1U(c41689Jlq, function2, function1);
        AbstractC93764aE.A15(function12, function0, function22);
        AbstractC22360AkL.A1R(function02, function03);
        C24750yX.A0G(function13, 15);
        C37453Hqx c37453Hqx = new C37453Hqx(application);
        c37453Hqx.A0G = interfaceC17500kW;
        c37453Hqx.A00 = application;
        c37453Hqx.A01 = anonymousClass473;
        c37453Hqx.A04 = imagineEditCanvasParams;
        c37453Hqx.A03 = imagineEditCanvasRepository;
        c37453Hqx.A02 = c41857Jqc;
        c37453Hqx.A05 = c41689Jlq;
        c37453Hqx.A0D = function2;
        c37453Hqx.A0B = function1;
        c37453Hqx.A09 = function12;
        c37453Hqx.A07 = function0;
        c37453Hqx.A0C = function22;
        c37453Hqx.A06 = function02;
        c37453Hqx.A08 = function03;
        c37453Hqx.A0A = function13;
        boolean z = imagineEditCanvasParams.A0C;
        boolean z2 = imagineEditCanvasParams.A0J;
        boolean zA1X = AbstractC93744aC.A1X(imagineEditCanvasParams.A03, ImagineSource.A0n);
        KM1 km1 = KM1.A00;
        Integer num = C0RG.A01;
        C17700kr c17700kr = C17700kr.A00;
        C08540Fu c08540FuA0E = C05A.A0E();
        C18O.A1O(km1, 3, c17700kr);
        C24750yX.A0G(c08540FuA0E, 9);
        C41995JtQ c41995JtQ2 = new C41995JtQ();
        c41995JtQ2.A03 = null;
        c41995JtQ2.A04 = null;
        c41995JtQ2.A01 = km1;
        c41995JtQ2.A0I = z2;
        c41995JtQ2.A06 = num;
        c41995JtQ2.A08 = c17700kr;
        c41995JtQ2.A07 = null;
        c41995JtQ2.A05 = null;
        c41995JtQ2.A09 = c08540FuA0E;
        c41995JtQ2.A00 = 1.0f;
        c41995JtQ2.A0K = z2;
        c41995JtQ2.A0G = false;
        c41995JtQ2.A0E = false;
        c41995JtQ2.A0A = true;
        c41995JtQ2.A0H = true;
        c41995JtQ2.A0B = z;
        c41995JtQ2.A0F = false;
        c41995JtQ2.A0D = true;
        c41995JtQ2.A02 = null;
        c41995JtQ2.A0C = zA1X;
        c41995JtQ2.A0J = false;
        c41995JtQ2.A0L = false;
        C0VW c0vwA11 = AbstractC22355AkG.A11(c41995JtQ2);
        c37453Hqx.A0J = c0vwA11;
        c37453Hqx.A0M = AbstractC22352AkD.A0z(c0vwA11);
        C07370Ao c07370AoA00 = C0Am.A00(C0RG.A00, 1, 0);
        c37453Hqx.A0H = c07370AoA00;
        c37453Hqx.A0K = new C07380Ap(null, c07370AoA00);
        C0VW c0vwA00 = AbstractC07270Ab.A00(C39531IqY.A00);
        c37453Hqx.A0I = c0vwA00;
        c37453Hqx.A0L = AbstractC22352AkD.A0z(c0vwA00);
        c37453Hqx.A0O = C42031JuB.A02(anonymousClass473);
        c37453Hqx.A0P = true;
        EditCanvasMediaParams editCanvasMediaParams = imagineEditCanvasParams.A02;
        if (!imagineEditCanvasRepository.A08) {
            AnonymousClass473 anonymousClass4732 = imagineEditCanvasRepository.A01;
            C24750yX.A0G(anonymousClass4732, 0);
            ((JPB) AbstractC36439HSu.A0o(anonymousClass4732, JPB.class, C43609KiF.A00)).A00 = null;
        }
        C41857Jqc c41857Jqc2 = c37453Hqx.A02;
        C41857Jqc.A00(c41857Jqc2);
        C41857Jqc.A02(c41857Jqc2, "edit_modal_impression");
        C0WC c0wc = c37453Hqx.A0J;
        do {
            value = c0wc.getValue();
            c41995JtQ = (C41995JtQ) value;
            EditCanvasMediaParams editCanvasMediaParams2 = c37453Hqx.A04.A02;
            ImageAspectRatio imageAspectRatio = editCanvasMediaParams2.A00;
            if (imageAspectRatio != null) {
                f = imageAspectRatio.value;
                if (Float.valueOf(f) == null) {
                    Integer num2 = editCanvasMediaParams2.A04;
                    f = 1.0f;
                    if (num2 != null) {
                        float fIntValue = num2.intValue();
                        Integer num3 = editCanvasMediaParams2.A02;
                        if (num3 != null) {
                            float fIntValue2 = num3.intValue();
                            if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                                f = fIntValue / fIntValue2;
                            }
                        }
                    }
                }
            }
        } while (!c0wc.AH4(value, C41995JtQ.A01(null, null, c41995JtQ, null, null, null, null, null, null, null, f, 4193791, false, false, false, false, false, false, false)));
        if (editCanvasMediaParams.A03 != C0RG.A0j || !((C41742Jmn) c37453Hqx.A03.A06.getValue()).A01.isEmpty()) {
            AbstractC42681u7.A02(null, AbstractC42501to.A00, new C43313Kd0(c37453Hqx.A00, c37453Hqx, editCanvasMediaParams.A06, null, 1), ViewModelKt.getViewModelScope(c37453Hqx), 2);
        }
        if (((C41742Jmn) c37453Hqx.A03.A06.getValue()).A01.isEmpty()) {
            List list = editCanvasMediaParams.A0A;
            if (list.isEmpty()) {
                String str = editCanvasMediaParams.A06;
                String str2 = editCanvasMediaParams.A05;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = editCanvasMediaParams.A07;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = editCanvasMediaParams.A09;
                String str5 = editCanvasMediaParams.A08;
                EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
                ImagineEditCanvasParams imagineEditCanvasParams2 = c37453Hqx.A04;
                EditCanvasMediaParams editCanvasMediaParams3 = imagineEditCanvasParams2.A02;
                Integer num4 = editCanvasMediaParams3.A04;
                Integer num5 = editCanvasMediaParams3.A02;
                C03R c03rA17 = (num4 == null || num5 == null) ? ImagineNetworkService.A0B : C18N.A17(num4, num5);
                EnumC40013Iyc enumC40013Iyc = EnumC40013Iyc.A02;
                ImagineSource imagineSource = imagineEditCanvasParams2.A03;
                if (imagineSource != ImagineSource.A0R) {
                    boolean z3 = imagineSource != ImagineSource.A0q;
                    C37453Hqx.A02(new C41763Jn8(C42852KNx.A00, null, new ImagineGeneratedMedia(enumC39826IvX, enumC40013Iyc, null, editCanvasMediaParams3.A01, null, null, str, str2, str3, null, str4, str5, null, null, null, null, null, imagineEditCanvasParams2.A08, AnonymousClass001.A0t(), c03rA17, false, z3), null, null, false), c37453Hqx, imagineEditCanvasParams2.A07);
                }
            } else {
                Application application2 = c37453Hqx.A00;
                String str6 = c37453Hqx.A04.A02.A07;
                if (str6 == null) {
                    str6 = "";
                }
                AbstractC42681u7.A02(null, AbstractC42501to.A00, new C29050DmC(c37453Hqx, application2, list, str6, null, 18), ViewModelKt.getViewModelScope(c37453Hqx), 2);
            }
        }
        C43335Kdc.A04(c37453Hqx, ViewModelKt.getViewModelScope(c37453Hqx), 17);
        C43335Kdc.A04(c37453Hqx, ViewModelKt.getViewModelScope(c37453Hqx), 16);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37453Hqx;
    }
}
