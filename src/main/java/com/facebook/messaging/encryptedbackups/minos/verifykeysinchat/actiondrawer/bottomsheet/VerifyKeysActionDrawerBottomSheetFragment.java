package com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.actiondrawer.bottomsheet;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.minos.verifykeysinchat.model.UserAction;
import com.facebook.messaging.encryptedbackups.utils.lce.Lce;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import p000X.AbstractC069908w;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C22448Alo;
import p000X.C22938AuA;
import p000X.C23107AxE;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29677DwW;
import p000X.C29688Dwh;
import p000X.C41681s6;
import p000X.D4Q;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class VerifyKeysActionDrawerBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public C41681s6 A00;
    public LithoView A01;
    public MigColorScheme A02;
    public final C0K4 A03;

    public VerifyKeysActionDrawerBottomSheetFragment() {
        C29688Dwh c29688DwhA01 = C29688Dwh.A01(this, 38);
        C0K4 c0k4A00 = C29688Dwh.A00(C0RG.A0C, C29688Dwh.A01(this, 35), 36);
        this.A03 = AbstractC22352AkD.A0C(C29688Dwh.A01(c0k4A00, 37), c29688DwhA01, C29677DwW.A00(c0k4A00, null, 31), AbstractC93734aB.A1G(C23107AxE.class));
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        int iA02 = C0DX.A02(176539572);
        super.onCreate(bundle);
        ArrayList arrayListA02 = AbstractC069908w.A02(requireArguments(), UserAction.class, "userActions");
        C0K4 c0k4 = this.A03;
        C23107AxE c23107AxE = (C23107AxE) c0k4.getValue();
        if (arrayListA02 != null) {
            C0WC c0wc = c23107AxE.A04;
            Lce.Content content = new Lce.Content();
            content.A00 = arrayListA02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC22356AkH.A1U(c0wc, content);
            if (arrayListA02.size() == 1) {
                c23107AxE.A07.D60(arrayListA02.get(0));
            }
        }
        ((C23107AxE) c0k4.getValue()).A00 = requireArguments().getString("messagePk");
        C23107AxE c23107AxE2 = (C23107AxE) c0k4.getValue();
        Integer numValueOf = arrayListA02 != null ? Integer.valueOf(arrayListA02.size()) : null;
        D4Q d4q = (D4Q) C273418w.A0D(c23107AxE2.A03);
        if (d4q.A00 == null) {
            long jGenerateNewFlowId = AbstractC93744aC.A0O(d4q.A01).generateNewFlowId(231350646);
            Long lValueOf = Long.valueOf(jGenerateNewFlowId);
            d4q.A00 = lValueOf;
            if (lValueOf != null) {
                AbstractC22359AkK.A1R(AbstractC93744aC.A0O(d4q.A01), "CHAT_THREAD", jGenerateNewFlowId);
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(d4q.A01);
                if (numValueOf == null || (string = numValueOf.toString()) == null) {
                    string = ConstantsKt.CAMERA_ID_FRONT;
                }
                userFlowLoggerA0O.flowAnnotate(jGenerateNewFlowId, "ACTION_COUNT", string);
            }
        }
        C23107AxE c23107AxE3 = (C23107AxE) c0k4.getValue();
        String str = c23107AxE3.A00;
        AbstractC42681u7.A02(null, null, new C22938AuA(str != null ? AbstractC18180ln.A0g(str) : null, c23107AxE3, null, 48), ViewModelKt.getViewModelScope(c23107AxE3), 3);
        C0DX.A08(1658632461, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1031501106);
        this.A01 = null;
        super.onDestroyView();
        C0DX.A08(610643155, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C22448Alo.A02(this, AbstractC22356AkH.A13(getViewLifecycleOwner()), 4);
    }
}
