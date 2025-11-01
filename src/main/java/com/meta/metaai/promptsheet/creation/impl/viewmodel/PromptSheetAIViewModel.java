package com.meta.metaai.promptsheet.creation.impl.viewmodel;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.metaai.promptsheet.creation.impl.data.PromptSheetAIRepository;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AnonymousClass001;
import p000X.AnonymousClass473;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C39580IrW;
import p000X.C39581IrX;
import p000X.C40203J4r;
import p000X.C40321J9q;
import p000X.C43306Kco;
import p000X.C43744KkS;
import p000X.InterfaceC09350Kg;
import p000X.JR5;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class PromptSheetAIViewModel extends ViewModel {
    public Context A00;
    public AnonymousClass473 A01;
    public JR5 A02;
    public C40203J4r A03;
    public PromptSheetAIRepository A04;
    public C40321J9q A05;
    public C0WC A06;
    public C0WF A07;
    public boolean A08;

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(PromptSheetAIViewModel promptSheetAIViewModel, PromptSheetAIViewModel promptSheetAIViewModel2, InterfaceC09350Kg interfaceC09350Kg) {
        C43306Kco c43306KcoA01;
        QuickPerformanceLogger quickPerformanceLogger;
        Object objA01;
        if (C43306Kco.A02(33, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(promptSheetAIViewModel, interfaceC09350Kg, 33);
            }
        }
        Object objA00 = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C40203J4r c40203J4r = promptSheetAIViewModel2.A03;
            if (!c40203J4r.A02.get() && (quickPerformanceLogger = c40203J4r.A00) != null) {
                quickPerformanceLogger.markerPoint(325717184, "start_query");
            }
            PromptSheetAIRepository promptSheetAIRepository = promptSheetAIViewModel2.A04;
            C40321J9q c40321J9q = promptSheetAIViewModel2.A05;
            c43306KcoA01.A01 = promptSheetAIViewModel2;
            c43306KcoA01.A00 = 1;
            objA00 = promptSheetAIRepository.A00(c40321J9q, c43306KcoA01);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            promptSheetAIViewModel2 = (PromptSheetAIViewModel) c43306KcoA01.A01;
            C0AX.A01(objA00);
        }
        List list = (List) objA00;
        if (list != null) {
            C43744KkS c43744KkSA00 = C43744KkS.A00(promptSheetAIViewModel2, 40);
            c43306KcoA01.A01 = promptSheetAIViewModel2;
            c43306KcoA01.A00 = 2;
            objA01 = A01(promptSheetAIViewModel2, list, c43306KcoA01, c43744KkSA00);
        } else {
            IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Result is null");
            c43306KcoA01.A01 = null;
            c43306KcoA01.A00 = 3;
            C0WC c0wc = promptSheetAIViewModel2.A06;
            C39580IrW c39580IrW = new C39580IrW();
            c39580IrW.A00 = illegalStateExceptionA0P;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (c0wc.emit(c39580IrW, c43306KcoA01) == c0ay) {
                return c0ay;
            }
            objA01 = C0Es.A00;
        }
        if (objA01 == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(PromptSheetAIViewModel promptSheetAIViewModel, List list, InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        C43306Kco c43306KcoA01;
        QuickPerformanceLogger quickPerformanceLogger;
        QuickPerformanceLogger quickPerformanceLogger2;
        if (C43306Kco.A02(32, interfaceC09350Kg)) {
            c43306KcoA01 = (C43306Kco) interfaceC09350Kg;
            int i = c43306KcoA01.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43306KcoA01.A00 = i - Integer.MIN_VALUE;
            } else {
                c43306KcoA01 = C43306Kco.A01(promptSheetAIViewModel, interfaceC09350Kg, 32);
            }
        }
        Object obj = c43306KcoA01.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43306KcoA01.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            if (list == null || list.isEmpty()) {
                C40203J4r c40203J4r = promptSheetAIViewModel.A03;
                if (!c40203J4r.A02.getAndSet(true) && (quickPerformanceLogger = c40203J4r.A00) != null) {
                    quickPerformanceLogger.markerEnd(325717184, (short) 3);
                }
                IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("There is no prompts");
                c43306KcoA01.A00 = 1;
                C0WC c0wc = promptSheetAIViewModel.A06;
                C39580IrW c39580IrW = new C39580IrW();
                c39580IrW.A00 = illegalStateExceptionA0P;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (c0wc.emit(c39580IrW, c43306KcoA01) == c0ay) {
                    return c0ay;
                }
            } else {
                C40203J4r c40203J4r2 = promptSheetAIViewModel.A03;
                if (!c40203J4r2.A02.getAndSet(true) && (quickPerformanceLogger2 = c40203J4r2.A00) != null) {
                    quickPerformanceLogger2.markerEnd(325717184, (short) 2);
                }
                C0WC c0wc2 = promptSheetAIViewModel.A06;
                C39581IrX c39581IrX = new C39581IrX();
                c39581IrX.A00 = list;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c43306KcoA01.A01 = function0;
                c43306KcoA01.A00 = 2;
                if (c0wc2.emit(c39581IrX, c43306KcoA01) == c0ay) {
                    return c0ay;
                }
                function0.invoke();
            }
        } else if (i2 == 1) {
            C0AX.A01(obj);
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            function0 = (Function0) c43306KcoA01.A01;
            C0AX.A01(obj);
            function0.invoke();
        }
        return C0Es.A00;
    }
}
