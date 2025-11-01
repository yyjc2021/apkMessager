package com.facebook.messaging.aibot.aiplugins.search.dialog;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.List;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AnonymousClass001;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C15450fI;
import p000X.C16070gR;
import p000X.C187228rQ;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2J8;
import p000X.C41681s6;
import p000X.C4A5;
import p000X.GSD;
import p000X.InterfaceC09250Jq;

/* loaded from: classes6.dex */
public final class AISearchSourceBottomSheetDialogFragment extends MigBottomSheetDialogFragment {
    public static final C4A5 A08;
    public static final boolean A09;
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public List A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;

    static {
        C4A5 c4a5A03 = C1CO.A03();
        A08 = c4a5A03;
        A09 = C18N.A1X(c4a5A03, 72341104829864466L);
    }

    public AISearchSourceBottomSheetDialogFragment() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        this.A05 = AbstractC22354AkF.A0Q();
        this.A06 = C273518x.A00(101175);
        this.A07 = C273318u.A00(66216);
    }

    public static final void A06(C41681s6 c41681s6, AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment, String str) {
        if (str != null) {
            C271918d c271918dA00 = C271918d.A00(66261);
            C15450fI c15450fI = new C15450fI(new C16070gR("android.intent.action.VIEW"), C0RG.A0N);
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    boolean zAreEqual = C24750yX.areEqual(uriA04.getScheme(), "https");
                    boolean zAreEqual2 = C24750yX.areEqual(uriA04.getScheme(), "fb");
                    if (zAreEqual) {
                        Context context = c41681s6.A0C;
                        if (!c15450fI.Bd4(context, uriA04)) {
                            C187228rQ c187228rQ = (C187228rQ) c271918dA00.get();
                            FbUserSession fbUserSession = aISearchSourceBottomSheetDialogFragment.fbUserSession;
                            C24750yX.A0C(context);
                            c187228rQ.A02(context, uriA04, fbUserSession);
                            return;
                        }
                    }
                    if (zAreEqual2 && A09) {
                        ((GSD) C273418w.A0D(aISearchSourceBottomSheetDialogFragment.A06)).A05(C41681s6.A00(c41681s6), C24750yX.A03(uriA04));
                        return;
                    }
                    InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(aISearchSourceBottomSheetDialogFragment.A07)).ACl("Invalid AI Search Source URL", 817366327);
                    interfaceC09250JqACl.A8c("category", "AISearchSourceBottomSheetDialogFragment");
                    interfaceC09250JqACl.report();
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-40215085);
        super.onCreate(bundle);
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("param_sources_list");
        if (parcelableArrayList != null) {
            this.A04 = parcelableArrayList;
            String string = requireArguments().getString("source_query");
            if (string != null) {
                this.A02 = string;
                this.A03 = requireArguments().getString("source_query_url");
                this.A01 = requireArguments().getString("bot_response_id");
                this.A00 = requireArguments().getString("agent_id");
                C0DX.A08(221188692, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1771305894;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1405932963;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C2J8 c2j8A0d = AbstractC22357AkI.A0d(this.A05);
        FbUserSession fbUserSession = this.fbUserSession;
        String str = this.A01;
        String str2 = this.A00;
        C24750yX.A0G(fbUserSession, 0);
        C2J8.A04(null, null, null, null, null, c2j8A0d, null, null, str2, null, null, str, null, null, 1, 13, Integer.MIN_VALUE);
    }
}
