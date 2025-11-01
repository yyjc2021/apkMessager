package com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet;

import android.app.Dialog;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BB3;
import p000X.BTH;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C1E6;
import p000X.C22592AoB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27392CuF;
import p000X.C27744D2f;
import p000X.C28276DSw;
import p000X.C28534DcO;
import p000X.C29968E3j;
import p000X.C84783ws;
import p000X.DFG;
import p000X.E7O;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class DirectAddDisclosureBottomSheetFragment extends MigBottomSheetDialogFragment {
    public static final C27392CuF A0C = new C27392CuF();
    public long A00;
    public BTH A01;
    public E7O A02;
    public DisclosureBottomSheetParentSurface A03;
    public Long A04;
    public String A05;
    public boolean A06;
    public final View.OnClickListener A07;
    public final Function0 A09;
    public final Function0 A0A;
    public volatile boolean A0B = true;
    public final C273418w A08 = C273518x.A00(82095);

    public DirectAddDisclosureBottomSheetFragment() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        this.A09 = C22592AoB.A00(this, 7);
        this.A0A = C22592AoB.A00(this, 8);
        this.A07 = DFG.A00(this, 57);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-2127614844);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("parent_surface");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(573971903, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A03 = (DisclosureBottomSheetParentSurface) parcelable;
        this.A00 = bundleRequireArguments.getLong("community_id");
        this.A04 = AbstractC22356AkH.A0j(bundleRequireArguments, "community_group_id");
        this.A05 = bundleRequireArguments.getString("thread_id");
        requireContext();
        FbUserSession fbUserSession = this.fbUserSession;
        String strValueOf = String.valueOf(this.A00);
        C29968E3j c29968E3jA00 = C29968E3j.A00(this, 14);
        C24750yX.A0G(fbUserSession, 1);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", strValueOf);
        C1E6.A0D(C28534DcO.A00(c29968E3jA00, 19), AbstractC22360AkL.A0k(fbUserSession, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BB3.class, null, "DirectAddBottomSheetQuery", null, "fbandroid", null, 1038299190, 0, 900371189L, 900371189L, false, true))));
        C0DX.A08(1411228801, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(179547490);
        if (!this.A06) {
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC22353AkE.A0r(this, 65699);
            long j = this.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C28276DSw(2, j, mailboxFeature, mailboxFutureImplA04), false);
            DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = this.A03;
            if (disclosureBottomSheetParentSurface == null) {
                C24750yX.A0O("disclosureBottomSheetParentSurface");
                throw C0RU.createAndThrow();
            }
            if (disclosureBottomSheetParentSurface == DisclosureBottomSheetParentSurface.A02) {
                C27744D2f c27744D2f = (C27744D2f) C273418w.A0D(this.A08);
                FbUserSession fbUserSession = this.fbUserSession;
                String strValueOf = String.valueOf(this.A00);
                Long l = this.A04;
                String string = l != null ? l.toString() : null;
                String str = this.A05;
                C24750yX.A0G(fbUserSession, 0);
                AbstractC22357AkI.A0S(c27744D2f.A00).A03(new CommunityMessagingLoggerModel(null, null, strValueOf, string, str, null, null, "direct_add_disclosure_bottom_sheet", "thread_open", null, null, null));
            }
        }
        super.onDestroy();
        C0DX.A08(-1390688781, iA02);
    }
}
