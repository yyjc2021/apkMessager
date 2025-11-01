package p000X;

import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;
import com.facebook.resources.p103ui.FbTextView;
import redex.C$StoreFenceHelper;

/* renamed from: X.Lwe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46318Lwe extends NFz {
    public FbUserSession A00;
    public C273418w A01;

    public static final void A00(C46318Lwe c46318Lwe) {
        FragmentActivity activity;
        FragmentActivity activity2;
        LSh lSh = ((NFz) c46318Lwe).A01;
        if (lSh == null || (activity = lSh.getActivity()) == null) {
            return;
        }
        DynamicDescriptorParams dynamicDescriptorParams = ((NFz) c46318Lwe).A00;
        String str = c46318Lwe.A02;
        LSh lSh2 = ((NFz) c46318Lwe).A01;
        DialogC37024HhJ dialogC37024HhJA00 = null;
        if (lSh2 != null && (activity2 = lSh2.getActivity()) != null) {
            C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(activity2);
            c37893HzjA0T.A03(2132021341);
            c37893HzjA0T.A0A(null);
            DialogInterfaceOnClickListenerC48749NQv.A03(c37893HzjA0T, c46318Lwe, 38, 2132021343);
            dialogC37024HhJA00 = DialogInterfaceOnClickListenerC48749NQv.A00(c37893HzjA0T, c46318Lwe, 39, 2132021342);
        }
        DialogC45229LaH dialogC45229LaH = new DialogC45229LaH(activity, 0);
        dialogC45229LaH.A00 = AnonymousClass001.A09();
        dialogC45229LaH.setContentView(C01932._name_removed__res_0x7f1e017a);
        dialogC45229LaH.setCancelable(false);
        dialogC45229LaH.setCanceledOnTouchOutside(false);
        dialogC45229LaH.A0B(false);
        dialogC45229LaH.A03 = dialogC37024HhJA00;
        dialogC45229LaH.A04 = (GlyphView) dialogC45229LaH.findViewById(R.id._name_removed__res_0x7f0b064e);
        dialogC45229LaH.A01 = (ProgressBar) dialogC45229LaH.findViewById(R.id._name_removed__res_0x7f0b0190);
        FbTextView fbTextView = (FbTextView) dialogC45229LaH.findViewById(R.id._name_removed__res_0x7f0b064f);
        dialogC45229LaH.A07 = fbTextView;
        dialogC45229LaH.A06 = dynamicDescriptorParams;
        dialogC45229LaH.A08 = str;
        if (fbTextView != null) {
            AbstractC36438HSt.A13(activity, fbTextView, dynamicDescriptorParams.A03, 2132018810);
        }
        dialogC45229LaH.A02 = AbstractC22361AkM.A0B(activity);
        dialogC45229LaH.A05 = C27791Ba.A00(activity, 132305);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dialogC45229LaH.show();
    }
}
