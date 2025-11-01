package p000X;

import androidx.lifecycle.ViewModelKt;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

@Deprecated(message = "Use WriteWithAIFragment instead")
/* renamed from: X.Ism, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39658Ism extends AbstractC39659Isn {
    public static final C40524JHr A0B = new C40524JHr();
    public EnumC39955Ixc A00;
    public C41782JnS A01;
    public C37463HrA A02;
    public C37465HrF A03;
    public C41862Jqi A04;
    public C42017Jtt A05;
    public WriteWithAICreationViewModel A06;
    public C39663Isr A07;
    public C0K4 A08;
    public Function1 A09;
    public boolean A0A;

    @NeverInline
    public static final String A00(C39658Ism c39658Ism) {
        C39701ItT c39701ItT;
        String str;
        WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
        if (writeWithAICreationViewModel == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        AbstractC40255J6s abstractC40255J6s = ((C40959JZo) writeWithAICreationViewModel.A0D.getValue()).A01;
        return (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null || (str = c39701ItT.A00) == null) ? "" : str;
    }

    @NeverInline
    public static final String A01(C39658Ism c39658Ism) {
        C39701ItT c39701ItT;
        String str;
        WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
        if (writeWithAICreationViewModel == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        AbstractC40255J6s abstractC40255J6s = ((C40959JZo) writeWithAICreationViewModel.A0D.getValue()).A01;
        return (!(abstractC40255J6s instanceof C39701ItT) || (c39701ItT = (C39701ItT) abstractC40255J6s) == null || (str = c39701ItT.A01) == null) ? "" : str;
    }

    public static final void A02(C39658Ism c39658Ism) {
        KP3 kp3 = c39658Ism.A09().A03;
        if (kp3 != null) {
            kp3.A03(new C43376KeO(null, kp3, "WriteWithAIActivity", 25));
        }
        A03(c39658Ism);
    }

    public static final void A03(C39658Ism c39658Ism) {
        C42023Ju0 c42023Ju0A08;
        String str;
        C42023Ju0 c42023Ju0A00;
        String strA05 = c39658Ism.A09().A05();
        if (strA05 != null) {
            int iHashCode = strA05.hashCode();
            if (iHashCode != -1408769476) {
                str = "feedbackViewModel";
                if (iHashCode != -1071416520) {
                    if (iHashCode != 1322647522 || !strA05.equals("WriteWithAIFeedbackBottomSheet")) {
                        return;
                    }
                    C37463HrA c37463HrA = c39658Ism.A02;
                    if (c37463HrA != null) {
                        c42023Ju0A08 = c37463HrA.A01();
                        c42023Ju0A00 = C42023Ju0.A00(null, c39658Ism.A00, c42023Ju0A08, null, null, null, null, 16773119, 0L, false, false, false, false);
                    }
                } else {
                    if (!strA05.equals("WriteWithAIBadReasonBottomSheet")) {
                        return;
                    }
                    C37463HrA c37463HrA2 = c39658Ism.A02;
                    if (c37463HrA2 != null) {
                        c42023Ju0A00 = C42023Ju0.A00(null, c39658Ism.A00, c37463HrA2.A02(), null, null, null, null, 16773119, 0L, false, false, false, false);
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            if (!strA05.equals("WriteWithAIActivity")) {
                return;
            }
            WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
            if (writeWithAICreationViewModel == null) {
                str = "viewModel";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            c42023Ju0A08 = writeWithAICreationViewModel.A08();
            c42023Ju0A00 = C42023Ju0.A00(null, c39658Ism.A00, c42023Ju0A08, null, null, null, null, 16773119, 0L, false, false, false, false);
            c39658Ism.A0C(c42023Ju0A00);
        }
    }

    public static final void A04(C39658Ism c39658Ism) {
        WriteWithAICreationViewModel writeWithAICreationViewModel = c39658Ism.A06;
        if (writeWithAICreationViewModel != null) {
            writeWithAICreationViewModel.A09();
            WriteWithAICreationViewModel writeWithAICreationViewModel2 = c39658Ism.A06;
            if (writeWithAICreationViewModel2 != null) {
                c39658Ism.A0C((C42023Ju0) writeWithAICreationViewModel2.A0C.getValue());
                c39658Ism.A05.A08();
                WriteWithAICreationViewModel writeWithAICreationViewModel3 = c39658Ism.A06;
                if (writeWithAICreationViewModel3 != null) {
                    C40946JZb c40946JZb = c39658Ism.A07.A01.A02;
                    writeWithAICreationViewModel3.A0B(AbstractC41151Jd0.A01(c40946JZb), c40946JZb.A00);
                    WriteWithAICreationViewModel writeWithAICreationViewModel4 = c39658Ism.A06;
                    if (writeWithAICreationViewModel4 != null) {
                        C43328KdV.A01(writeWithAICreationViewModel4, ViewModelKt.getViewModelScope(writeWithAICreationViewModel4), 17);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("viewModel");
        throw C0RU.createAndThrow();
    }
}
