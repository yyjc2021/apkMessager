package com.facebook.messaging.communitymessaging.adminassist.adminassistupsell;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.List;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C26079CQw;
import p000X.C26781CjS;
import p000X.C273418w;
import p000X.C28276DSw;
import p000X.C29105DnE;
import p000X.C29961E3c;
import p000X.C5Rs;
import p000X.DGL;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class AdminAssistUnsendMessageUpsellBottomSheet extends MigBottomSheetDialogFragment {
    public C0M4 A00;
    public C26781CjS A01;
    public String A02;
    public String A03;
    public List A04;
    public boolean A05;
    public final C273418w A06 = AbstractC22354AkF.A0S();

    @Override // p000X.AbstractC48312Ay, p000X.C4C1
    public void A1F(Bundle bundle, LayoutInflater layoutInflater, View view, ViewGroup viewGroup) throws NumberFormatException {
        C24750yX.A0G(layoutInflater, 0);
        super.A1F(bundle, layoutInflater, view, viewGroup);
        if (this.A05) {
            return;
        }
        C0M4 c0m4 = this.A00;
        if (c0m4 == null) {
            C24750yX.A0O("adminAssistCommandSequenceResource");
            throw C0RU.createAndThrow();
        }
        C26079CQw c26079CQw = (C26079CQw) c0m4.get();
        String str = this.A02;
        if (str != null) {
            long j = Long.parseLong(str);
            if (Long.valueOf(j) != null) {
                MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(c26079CQw.A00);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C28276DSw(4, j, mailboxFeatureA0Z, mailboxFutureImplA04), false);
                AbstractC22357AkI.A0S(this.A06).A02(new CommunityMessagingLoggerModel(null, null, this.A02, this.A03, null, null, null, "admin_assit_upsell_bottomsheet", "admin_assist_upsell_sheet_rendered", "thread_view", null, null));
                this.A05 = true;
                return;
            }
        }
        throw AnonymousClass001.A0O();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Long lA0c;
        int iA02 = C0DX.A02(458065041);
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        this.A02 = bundleRequireArguments.getString("community_id");
        this.A03 = bundleRequireArguments.getString("group_id");
        if (bundle != null) {
            this.A02 = bundle.getString("community_id");
            this.A03 = bundle.getString("group_id");
            this.A05 = bundle.getBoolean("impression_logged");
        }
        C273418w c273418wA02 = AbstractC29061Hl.A02(this.fbUserSession, 82406);
        this.A00 = c273418wA02;
        this.A01 = new C26781CjS(this);
        Object objA0D = C273418w.A0D(c273418wA02);
        String str = this.A02;
        if (str == null || (lA0c = C18O.A0c(str)) == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1849533911, iA02);
            throw illegalStateExceptionA0O;
        }
        DGL.A00(this, C5Rs.A00(new C29105DnE(objA0D, lA0c.longValue(), 6), C29961E3c.A00(objA0D, 7)), C29961E3c.A00(this, 5), 9);
        C0DX.A08(-861286477, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putString("community_id", this.A02);
        bundle.putString("group_id", this.A03);
        bundle.putBoolean("impression_logged", this.A05);
    }
}
