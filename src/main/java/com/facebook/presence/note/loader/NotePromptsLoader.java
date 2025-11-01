package com.facebook.presence.note.loader;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC18180ln;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22362AkN;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BLY;
import p000X.BMG;
import p000X.BMH;
import p000X.BMO;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0K4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C23769BLa;
import p000X.C23770BLb;
import p000X.C23771BLc;
import p000X.C23772BLd;
import p000X.C23773BLe;
import p000X.C23774BLf;
import p000X.C23775BLg;
import p000X.C23776BLh;
import p000X.C23783BLo;
import p000X.C24750yX;
import p000X.C27184CqF;
import p000X.C273418w;
import p000X.C27778D3s;
import p000X.C28013DIk;
import p000X.C28018DIp;
import p000X.C28995Dkl;
import p000X.C3JI;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class NotePromptsLoader {
    public static final C27778D3s A0B = new C27778D3s();
    public double A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C3JI A06;
    public C27184CqF A07;
    public ListenableFuture A08;
    public C0K4 A09;
    public C0K4 A0A;

    public static final ArrayList A00(NotePrompt notePrompt, C23776BLh c23776BLh) {
        if (c23776BLh == null) {
            return null;
        }
        ImmutableList immutableListA0b = c23776BLh.A0b(-77303745, C23775BLg.class);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0b);
        Iterator<E> it = immutableListA0b.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            C27778D3s c27778D3s = A0B;
            HT4 ht4A0N = AbstractC22353AkE.A0N(ht4A0V, C23774BLf.class, -1442303195);
            NotePromptResponse notePromptResponseA01 = c27778D3s.A01(notePrompt, ht4A0N != null ? (BLY) AbstractC165607oQ.A0H(ht4A0N, BLY.class, -1185367382, -798707520) : null);
            if (notePromptResponseA01 != null) {
                arrayListA0y.add(notePromptResponseA01);
            }
        }
        return arrayListA0y;
    }

    public static final void A01(FbUserSession fbUserSession, NotePromptsLoader notePromptsLoader) {
        if (C273418w.A00(notePromptsLoader.A02) > notePromptsLoader.A00) {
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            if (C18P.A0A(notePromptsLoader.A0A) > 0) {
                graphQlQueryParamSetA0U.A05("limit", Integer.valueOf(C18P.A0A(notePromptsLoader.A0A)));
            }
            AbstractC22353AkE.A0M(fbUserSession).ASb(C28013DIk.A00, new C28018DIp(notePromptsLoader, 20), C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BMO.class, null, "MessengerNotesPromptsQuery", null, "fbandroid", null, -423643695, 0, 628785423L, 628785423L, false, true)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0143  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        HT4 ht4A0J;
        HT4 ht4A0K;
        String strA0m;
        Long lA0g;
        C23783BLo c23783BLo;
        String strA0k;
        String strA0m2;
        Long lA0g2;
        C23783BLo c23783BLo2;
        if (C28995Dkl.A00(36, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 36);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            C24750yX.A0G(str, 0);
            graphQlQueryParamSetA0U.A06("response_id", str);
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BMH.class, null, "MessengerNotesPromptResponseQuery", null, "fbandroid", null, -1532045991, 0, 413088860L, 413088860L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 != null && (ht4A0J = C18N.A0J(ht4, BMG.class, 1386270718, -993956426)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J, C23773BLe.class, -645971230, 2026170037)) != null && (strA0m = ht4A0K.A0m()) != null && (lA0g = AbstractC18180ln.A0g(strA0m)) != null) {
            long jLongValue = lA0g.longValue();
            HT4 ht4A0J2 = C18N.A0J(ht4A0K, C23769BLa.class, 106164915, -1131189700);
            if (ht4A0J2 != null && (c23783BLo = (C23783BLo) ht4A0J2.A0W(C23783BLo.class, 795697904, 2645995, 931936464)) != null && (strA0k = ht4A0K.A0k()) != null) {
                long timeValue = ht4A0K.getTimeValue(1932333101);
                HT4 ht4A0J3 = C18N.A0J(ht4A0K, C23772BLd.class, -979805852, 2098611103);
                if (ht4A0J3 != null && (strA0m2 = ht4A0J3.A0m()) != null && (lA0g2 = AbstractC18180ln.A0g(strA0m2)) != null) {
                    long jLongValue2 = lA0g2.longValue();
                    String strA0k2 = ht4A0J3.A0k();
                    if (strA0k2 != null) {
                        long timeValue2 = ht4A0J3.getTimeValue(1932333101);
                        long timeValue3 = ht4A0J3.getTimeValue(767170141);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0J3, C23770BLb.class, 106164915, -1633106780);
                        if (ht4A0J4 != null && (c23783BLo2 = (C23783BLo) ht4A0J4.A0W(C23783BLo.class, 795697904, 2645995, 931936464)) != null) {
                            User userA00 = C27778D3s.A00(c23783BLo2);
                            TreeJNI treeJNIA0L = ht4A0J3.A0L(-1960086446, C23771BLc.class, 1733803409);
                            return new NotePromptResponse(new NotePrompt(null, null, userA00, null, strA0k2, null, treeJNIA0L != null ? AbstractC22354AkF.A01(treeJNIA0L) : 0, jLongValue2, timeValue2, timeValue3, AbstractC22362AkN.A1a(c23783BLo2)), C27778D3s.A00(c23783BLo), strA0k, jLongValue, timeValue);
                        }
                    }
                }
            }
        }
        return null;
    }
}
