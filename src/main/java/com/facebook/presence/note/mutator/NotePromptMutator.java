package com.facebook.presence.note.mutator;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC1519679d;
import p000X.AbstractC165647oU;
import p000X.AbstractC18180ln;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22364AkP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.BLX;
import p000X.BLY;
import p000X.BM8;
import p000X.BM9;
import p000X.BMA;
import p000X.BMM;
import p000X.BT1;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CP;
import p000X.C23782BLn;
import p000X.C23783BLo;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C28995Dkl;
import p000X.C56662gH;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.ECE;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotePromptMutator {
    public static final Object A00(FbUserSession fbUserSession, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C06T c06tA02 = GraphQlCallInput.A02.A02();
        GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str, "prompt_id");
        GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "data");
        Object objA00 = C5L7.A00(AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BMM.class, "MessengerNotesPromptsDeletionMutation", null, null, "fbandroid", 22110884, 0, 1874730623L, 1874730623L, false, true)), interfaceC09350Kg);
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, BT1 bt1, NotePrompt notePrompt, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        String strA0m;
        Long lA0g;
        C23783BLo c23783BLo;
        String strA0k;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        NotePrompt notePrompt2 = notePrompt;
        if (C28995Dkl.A00(37, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 37);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            String str = bt1.A00;
            C24750yX.A0G(str, 0);
            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "prompt_id");
            String str2 = bt1.A01;
            C24750yX.A0G(str2, 0);
            C06T.A00(c06tA0Q, str2, "prompt_response_text");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, C18O.A0e(), ECE.A00(13));
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
            SettableFuture settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(BMA.class, "MessengerNotesPromptResponseCreationMutation", null, null, "fbandroid", -1710402588, 0, 626484050L, 626484050L, false, true));
            c28995Dkl.A01 = notePrompt2;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0h, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            notePrompt2 = (NotePrompt) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        HT4 ht4A0K = (ht4 == null || (ht4A0J = C18N.A0J(ht4, BM9.class, 612529138, 1390003292)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, BM8.class, -1471397531, 1002746955)) == null) ? null : AbstractC165647oU.A0K(ht4A0J2, BLY.class, -1185367382, -798707520);
        C24750yX.A0G(notePrompt2, 1);
        if (ht4A0K != null && (strA0m = ht4A0K.A0m()) != null && (lA0g = AbstractC18180ln.A0g(strA0m)) != null) {
            long jLongValue = lA0g.longValue();
            HT4 ht4A0J3 = C18N.A0J(ht4A0K, BLX.class, 106164915, 1242331372);
            if (ht4A0J3 != null && (c23783BLo = (C23783BLo) ht4A0J3.A0W(C23783BLo.class, 795697904, 2645995, 931936464)) != null && (strA0k = ht4A0K.A0k()) != null) {
                C1CP c1cpA0Z = AbstractC22364AkP.A0Z(c23783BLo, AbstractC22361AkM.A0p(c23783BLo, C23782BLn.class, -1848667369), ((C56662gH) C272118f.A01(16824)).A01());
                c1cpA0Z.A1f = AbstractC22362AkN.A1a(c23783BLo);
                return new NotePromptResponse(notePrompt2, new User(c1cpA0Z), strA0k, jLongValue, ht4A0K.getTimeValue(1932333101));
            }
        }
        return null;
    }
}
