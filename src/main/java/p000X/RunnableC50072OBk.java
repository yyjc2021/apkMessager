package p000X;

import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueRecBaseData;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueTwoFacAuth;
import com.facebook.messaging.neue.nux.phoneconfirmation.ConfirmPhoneFragment;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;
import com.google.common.base.Preconditions;

/* renamed from: X.OBk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50072OBk implements Runnable {
    public static final String __redex_internal_original_name = "MessengerSmsCodeHandler$handle$1";
    public final /* synthetic */ NFA A00;
    public final /* synthetic */ String A01;

    public RunnableC50072OBk(NFA nfa, String str) {
        this.A00 = nfa;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NFA nfa = this.A00;
        String str = this.A01;
        nfa.A01 = null;
        if (str != null) {
            InterfaceC50420ORv interfaceC50420ORv = nfa.A00;
            if (interfaceC50420ORv == null) {
                nfa.A01 = str;
                return;
            }
            C49614NrT c49614NrT = (C49614NrT) interfaceC50420ORv;
            switch (c49614NrT.f2899$t) {
                case 0:
                    LtI ltI = (LtI) c49614NrT.A00;
                    ltI.A03 = true;
                    ltI.A08.A00 = str;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) ltI).A02).A05 = str;
                    ltI.A1d();
                    LtI.A03(ltI);
                    break;
                case 1:
                    C46207LtH c46207LtH = (C46207LtH) c49614NrT.A00;
                    c46207LtH.A02 = true;
                    c46207LtH.A09.A00 = str;
                    ((AccountLoginSegueRecBaseData) ((AbstractC44967LEr) c46207LtH).A02).A05 = str;
                    c46207LtH.A1d();
                    C46207LtH.A03(c46207LtH);
                    break;
                case 2:
                    C46191Lt1 c46191Lt1 = (C46191Lt1) c49614NrT.A00;
                    ((AccountLoginSegueTwoFacAuth) ((AbstractC44967LEr) c46191Lt1).A02).A03 = str;
                    C46191Lt1.A03(c46191Lt1);
                    break;
                case 3:
                    LTO lto = (LTO) c49614NrT.A00;
                    SplitFieldCodeInputView splitFieldCodeInputView = lto.A06;
                    Preconditions.checkNotNull(splitFieldCodeInputView);
                    splitFieldCodeInputView.A02();
                    if (str.length() == 6) {
                        SplitFieldCodeInputView splitFieldCodeInputView2 = lto.A06;
                        Preconditions.checkNotNull(splitFieldCodeInputView2);
                        splitFieldCodeInputView2.A03(str);
                        break;
                    }
                    break;
                default:
                    ConfirmPhoneFragment.A02((ConfirmPhoneFragment) c49614NrT.A00, str);
                    break;
            }
        }
    }
}
