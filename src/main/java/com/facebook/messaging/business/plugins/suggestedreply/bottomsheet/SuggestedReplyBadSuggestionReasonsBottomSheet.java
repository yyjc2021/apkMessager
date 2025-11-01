package com.facebook.messaging.business.plugins.suggestedreply.bottomsheet;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Set;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C18Q;
import p000X.C24939Bns;
import p000X.C27223Cqs;
import p000X.C41681s6;
import p000X.InterfaceC44436Kwe;
import p000X.JXV;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class SuggestedReplyBadSuggestionReasonsBottomSheet extends MigBottomSheetDialogFragment {
    public JXV A00;
    public InterfaceC44436Kwe A01;
    public final Set A02 = AnonymousClass001.A0x();

    public static final C24939Bns A06(C41681s6 c41681s6, SuggestedReplyBadSuggestionReasonsBottomSheet suggestedReplyBadSuggestionReasonsBottomSheet) {
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        MigColorScheme migColorSchemeA1U = suggestedReplyBadSuggestionReasonsBottomSheet.A1U();
        Set set = suggestedReplyBadSuggestionReasonsBottomSheet.A02;
        C27223Cqs c27223Cqs = new C27223Cqs(fbUserSessionA09, c41681s6, suggestedReplyBadSuggestionReasonsBottomSheet);
        C18Q.A0W(fbUserSessionA09, migColorSchemeA1U, set);
        C24939Bns c24939Bns = new C24939Bns();
        c24939Bns.A00 = fbUserSessionA09;
        c24939Bns.A02 = migColorSchemeA1U;
        c24939Bns.A03 = set;
        c24939Bns.A01 = c27223Cqs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24939Bns;
    }
}
