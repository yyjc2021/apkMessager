package com.facebook.messaging.integrity.frx.messagepicker;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.integrity.frx.messagepicker.model.MessagePickerPageData;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.collect.ImmutableMap;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C120185lX;
import p000X.C145216qE;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C199889ce;
import p000X.C199899cf;
import p000X.C1CL;
import p000X.C205689pL;
import p000X.C205699pM;
import p000X.C21307AGn;
import p000X.C21742AZd;
import p000X.C24750yX;
import p000X.C27261CrZ;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C41681s6;
import p000X.C93774aF;
import p000X.C9MG;
import p000X.InterfaceC165487o4;
import p000X.InterfaceC22249AiT;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC90084Ig;
import p000X.LFS;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class MessagePickerFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC90084Ig {
    public FbUserSession A00;
    public C27261CrZ A01;
    public LithoView A02;
    public MessagePickerPageData A03;
    public C9MG A04;
    public InterfaceC165487o4 A05;
    public InterfaceC22249AiT A06;
    public C199889ce A07;
    public final C273418w A08;
    public final C205689pL A09;
    public final C205699pM A0A;
    public final C199899cf A0B;
    public final InterfaceC36401HRb A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;

    public MessagePickerFragment() {
        Integer num = C0RG.A01;
        this.A0E = C21742AZd.A00(num, this, 6);
        this.A0D = C21742AZd.A00(num, this, 5);
        this.A08 = C273318u.A02(this, 66203);
        ImmutableMap immutableMapA0R = AbstractC93744aC.A0R(C18O.A0O());
        C199899cf c199899cf = new C199899cf();
        c199899cf.A00 = immutableMapA0R;
        this.A0B = c199899cf;
        this.A0C = new LFS(this, 5);
        this.A0A = new C205699pM(this);
        this.A09 = new C205689pL(this);
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        if (isAdded()) {
            return getChildFragmentManager();
        }
        return null;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1677007956);
        this.A02 = new LithoView(requireContext(), (AttributeSet) null);
        Context contextRequireContext = requireContext();
        C199889ce c199889ce = new C199889ce();
        c199889ce.A00 = contextRequireContext;
        c199889ce.A01 = C273318u.A00(49372);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c199889ce;
        this.A00 = C18P.A0L(this);
        this.A03 = (MessagePickerPageData) requireArguments().getParcelable("msg_picker_page_data");
        requireContext();
        C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            c93774aF.A02(window, AbstractC165627oS.A0o(this.A08));
        } else if (A1N()) {
            Window window = A1J().getWindow();
            c93774aF.A02(window, AbstractC165627oS.A0o(this.A08));
        }
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setBackgroundColor(AbstractC165627oS.A0o(this.A08).BHB());
        frameLayout.addView(this.A02);
        C0DX.A08(1485478564, iA02);
        return frameLayout;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-150369632);
        super.onDestroyView();
        this.A02 = null;
        C0DX.A08(-542307715, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        Object value = this.A0E.getValue();
        C199889ce c199889ce = new C199889ce();
        c199889ce.A00 = contextRequireContext;
        c199889ce.A01 = C273318u.A00(49372);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C41681s6 c41681s6 = new C41681s6(contextRequireContext);
        MailboxThreadSourceKey mailboxThreadSourceKey = (MailboxThreadSourceKey) this.A0D.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C205699pM c205699pM = this.A0A;
        C24750yX.A0J(value, mailboxThreadSourceKey);
        C24750yX.A0G(c205699pM, 5);
        C0M4 c0m4 = c199889ce.A01;
        C145216qE c145216qE = (C145216qE) c0m4.get();
        Context context = c199889ce.A00;
        c145216qE.A03(context, this, c41681s6, LoggingConfiguration.A00("MessagePickerView").A00(), C120185lX.A00(context, C1CL.A02(fbUserSession), mailboxThreadSourceKey));
        ((C145216qE) c0m4.get()).A00(new C21307AGn(fbUserSession, c205699pM, mailboxThreadSourceKey));
    }
}
