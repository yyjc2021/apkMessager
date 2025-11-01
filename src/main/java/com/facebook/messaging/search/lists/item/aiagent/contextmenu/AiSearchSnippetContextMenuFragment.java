package com.facebook.messaging.search.lists.item.aiagent.contextmenu;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment;
import p000X.AbstractC165607oQ;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187098rB;
import p000X.C29471DtA;
import p000X.D19;
import p000X.EnumC40055IzV;

/* loaded from: classes6.dex */
public final class AiSearchSnippetContextMenuFragment extends AbstractContextMenuFragment {
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;

    public AiSearchSnippetContextMenuFragment() {
        Integer num = C0RG.A0C;
        this.A01 = AnonymousClass016.A00(num, new C187098rB(this, 43));
        this.A02 = AnonymousClass016.A00(num, new C187098rB(this, 44));
        this.A00 = AnonymousClass016.A00(num, C29471DtA.A00);
    }

    public static final void A06(AiSearchSnippetContextMenuFragment aiSearchSnippetContextMenuFragment, Integer num) {
        aiSearchSnippetContextMenuFragment.A00.getValue();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(aiSearchSnippetContextMenuFragment.A01);
        EnumC40055IzV enumC40055IzV = EnumC40055IzV.MSGR_UNIVERSAL_SEARCH;
        String string = aiSearchSnippetContextMenuFragment.requireArguments().getString("AiSearchSnippetContextMenuFragment.arg_ai_search_snippet_response_id");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        D19.A00(enumC40055IzV, fbUserSessionA0C, null, num, string, 35);
    }
}
