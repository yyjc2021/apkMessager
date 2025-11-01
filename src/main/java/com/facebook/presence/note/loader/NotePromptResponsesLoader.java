package com.facebook.presence.note.loader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.api.model.NotePromptResponseQueryResult;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BLY;
import p000X.BLZ;
import p000X.BMI;
import p000X.BMJ;
import p000X.BMK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C18O;
import p000X.C23777BLi;
import p000X.C23778BLj;
import p000X.C23779BLk;
import p000X.C23780BLl;
import p000X.C27778D3s;
import p000X.C28997Dkn;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NotePromptResponsesLoader {
    public Context A00;
    public FbUserSession A01;
    public AtomicBoolean A02;

    /* JADX WARN: Removed duplicated region for block: B:108:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(NotePrompt notePrompt, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        NotePromptResponsesLoader notePromptResponsesLoader;
        HT4 ht4A0K;
        ArrayList arrayListA0y;
        NotePromptResponse notePromptResponse;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0K2;
        NotePrompt notePrompt2 = notePrompt;
        if (C28997Dkn.A00(5, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 5);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        String strA0t = null;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AtomicBoolean atomicBoolean = this.A02;
            if (atomicBoolean.get()) {
                return null;
            }
            atomicBoolean.set(true);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("prompt_id", String.valueOf(notePrompt2.A03));
            AbstractC22357AkI.A1B(graphQlQueryParamSetA0U, 18);
            AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "should_exclude_prompt_owner_response", notePrompt2.A0A);
            graphQlQueryParamSetA0U.A06("after", str);
            SettableFuture settableFutureA0k = AbstractC22360AkL.A0k(this.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BMK.class, null, "MessengerNotesPromptResponsesQuery", null, "fbandroid", null, 1786651770, 0, 744999567L, 744999567L, false, true)));
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = notePrompt2;
            c28997Dkn.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0k, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            notePromptResponsesLoader = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            notePrompt2 = (NotePrompt) c28997Dkn.A02;
            notePromptResponsesLoader = (NotePromptResponsesLoader) c28997Dkn.A01;
            C0AX.A01(objA00);
        }
        HT4 ht42 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht42 != null && (ht4A0J = C18N.A0J(ht42, BMJ.class, 312165533, 1940465386)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BMI.class, 1931525527, 1947483699)) != null) {
            ht4A0K = AbstractC165647oU.A0K(ht4A0J2, C23780BLl.class, -486938519, 493898580);
            if (ht4A0K != null) {
                ImmutableList immutableListA0b = ht4A0K.A0b(725144860, C23778BLj.class);
                arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
                Iterator<E> it = immutableListA0b.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    C27778D3s c27778D3s = NotePromptsLoader.A0B;
                    HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C23777BLi.class, 1958424027);
                    NotePromptResponse notePromptResponseA01 = c27778D3s.A01(notePrompt2, ht4A0N != null ? (BLY) AbstractC165607oQ.A0H(ht4A0N, BLY.class, -1185367382, -798707520) : null);
                    if (notePromptResponseA01 != null) {
                        arrayListA0y.add(notePromptResponseA01);
                    }
                }
                HT4 ht43 = (HT4) ht4A0K.A0S(C23779BLk.class, 2085657770);
                if (ht43 != null && (ht4A0K2 = AbstractC165647oU.A0K(ht43, BLZ.class, 1182806183, -645501508)) != null) {
                    strA0t = ht4A0K2.A0t(-77796550);
                }
            }
            boolean zA1Y = (ht4A0K != null || (ht4 = (HT4) ht4A0K.A0S(C23779BLk.class, 2085657770)) == null) ? false : AbstractC22353AkE.A1Y(AbstractC165607oQ.A0H(ht4, BLZ.class, 1182806183, -645501508));
            NotePromptPaginationInfo notePromptPaginationInfo = new NotePromptPaginationInfo();
            notePromptPaginationInfo.A00 = strA0t;
            notePromptPaginationInfo.A01 = zA1Y;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            notePromptResponsesLoader.A02.set(false);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            notePromptResponse = notePrompt2.A05;
            if (notePromptResponse != null) {
                arrayListA0t.add(notePromptResponse);
            }
            if (notePrompt2.A0A) {
                User user = notePrompt2.A06;
                if (!AbstractC22356AkH.A1Y(notePromptResponsesLoader.A01, user.A17)) {
                    NotePromptResponse notePromptResponse2 = notePrompt2.A04;
                    if (notePromptResponse2 == null) {
                        notePromptResponse2 = new NotePromptResponse(notePrompt2, user, null, 0L, 0L);
                    }
                    arrayListA0t.add(notePromptResponse2);
                }
            }
            if (arrayListA0y != null) {
                arrayListA0t.addAll(arrayListA0y);
            }
            NotePromptResponseQueryResult notePromptResponseQueryResult = new NotePromptResponseQueryResult();
            notePromptResponseQueryResult.A01 = arrayListA0t;
            notePromptResponseQueryResult.A00 = notePromptPaginationInfo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return notePromptResponseQueryResult;
        }
        ht4A0K = null;
        arrayListA0y = null;
        if (ht4A0K != null) {
        }
        NotePromptPaginationInfo notePromptPaginationInfo2 = new NotePromptPaginationInfo();
        notePromptPaginationInfo2.A00 = strA0t;
        notePromptPaginationInfo2.A01 = zA1Y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        notePromptResponsesLoader.A02.set(false);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        notePromptResponse = notePrompt2.A05;
        if (notePromptResponse != null) {
        }
        if (notePrompt2.A0A) {
        }
        if (arrayListA0y != null) {
        }
        NotePromptResponseQueryResult notePromptResponseQueryResult2 = new NotePromptResponseQueryResult();
        notePromptResponseQueryResult2.A01 = arrayListA0t2;
        notePromptResponseQueryResult2.A00 = notePromptPaginationInfo2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return notePromptResponseQueryResult2;
    }
}
