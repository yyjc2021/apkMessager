package com.facebook.presence.note.graphql.fetcher;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC22356AkH;
import p000X.AbstractC33469Fq8;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.AnonymousClass214;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C31508Eno;
import p000X.C31509Enp;
import p000X.C31510Enq;
import p000X.C31525EoB;
import p000X.C31526EoC;
import p000X.C31527EoD;
import p000X.C31528EoE;
import p000X.C31529EoF;
import p000X.C31530EoG;
import p000X.C31531EoH;
import p000X.C31532EoI;
import p000X.C5L7;
import p000X.C84783ws;
import p000X.ECJ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;

/* loaded from: classes7.dex */
public final class GraphQLNotesFetcher {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public AtomicBoolean A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x013f A[PHI: r5
      0x013f: PHI (r5v12 com.facebook.presence.api.model.NoteWithUserInfo) = 
      (r5v11 com.facebook.presence.api.model.NoteWithUserInfo)
      (r5v14 com.facebook.presence.api.model.NoteWithUserInfo)
      (r5v14 com.facebook.presence.api.model.NoteWithUserInfo)
     binds: [B:96:0x00a4, B:86:0x0068, B:88:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0148  */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Iterable, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v25, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(GraphQLNotesFetcher graphQLNotesFetcher, Integer num, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        String str;
        String str2;
        NoteWithUserInfo noteWithUserInfoA00;
        ?? A0y;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        C31508Eno c31508EnoA0T;
        GraphQLNotesFetcher graphQLNotesFetcher2 = graphQLNotesFetcher;
        if (C28995Dkl.A00(29, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(graphQLNotesFetcher2, interfaceC09350Kg, 29);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AnonymousClass214 anonymousClass214 = (AnonymousClass214) C273418w.A0D(graphQLNotesFetcher2.A01);
            if (num != null) {
                switch (num.intValue()) {
                    case 1:
                        str = "COLD_START";
                        break;
                    case 2:
                        str = "PULL_TO_REFRESH";
                        break;
                    case 3:
                        str = "WARM_START";
                        break;
                    default:
                        str = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                        break;
                }
            } else {
                str = StrictModeDI.empty;
            }
            anonymousClass214.A02("GraphQLNotesFetcher", AbstractC93764aE.A0b("fetchNotesWithTriggerSource(", str), new Object[0]);
            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
            switch (num.intValue()) {
                case 1:
                    str2 = "COLD_START";
                    break;
                case 2:
                    str2 = "PULL_TO_REFRESH";
                    break;
                case 3:
                    str2 = "WARM_START";
                    break;
                default:
                    str2 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                    break;
            }
            C06T c06tA02 = anonymousClass067.A02();
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA02, str2, UserFlowLoggerImpl.SOURCE_ANNOTATION);
            GraphQlQueryParamSet.A00(c06tA02, graphQlQueryParamSetA0E, "params");
            graphQlQueryParamSetA0E.A04("enable_music_note_bubble_animation", Boolean.valueOf(graphQLNotesFetcher2.A01()));
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(graphQLNotesFetcher2.A00, C18O.A0F(graphQlQueryParamSetA0E, new C84783ws(C31532EoI.class, null, "MessengerNotesInboxInventoryQuery", null, "fbandroid", null, 1790823069, 0, 2175976746L, 2175976746L, false, true)));
            c28995Dkl.A01 = graphQLNotesFetcher2;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesFetcher2 = (GraphQLNotesFetcher) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null || (ht4A0J2 = C18N.A0J(ht4, C31531EoH.class, -787953502, 949741267)) == null || (ht4A0J3 = C18N.A0J(ht4A0J2, C31530EoG.class, -1691203323, -688930966)) == null || (c31508EnoA0T = ECJ.A0T(ht4A0J3)) == null) {
            noteWithUserInfoA00 = null;
            if (ht4 == null) {
                A0y = C17700kr.A00;
            }
            return noteWithUserInfoA00 != null ? AbstractC12100Xa.A0m(A0y) : AbstractC12100Xa.A0f(noteWithUserInfoA00, A0y);
        }
        noteWithUserInfoA00 = AbstractC33469Fq8.A00(graphQLNotesFetcher2.A00, c31508EnoA0T);
        HT4 ht4A0J4 = C18N.A0J(ht4, C31531EoH.class, -787953502, 949741267);
        if (ht4A0J4 != null && (ht4A0J = C18N.A0J(ht4A0J4, C31529EoF.class, -1359371054, -557975444)) != null) {
            ImmutableList immutableListA0a = ht4A0J.A0a(-1691967930, C31528EoE.class);
            A0y = AbstractC22356AkH.A0y(immutableListA0a);
            Iterator it = immutableListA0a.iterator();
            while (it.hasNext()) {
                NoteWithUserInfo noteWithUserInfoA002 = AbstractC33469Fq8.A00(graphQLNotesFetcher2.A00, ECJ.A0T(AbstractC93734aB.A0V(it)));
                if (noteWithUserInfoA002 != null) {
                    A0y.add(noteWithUserInfoA002);
                }
            }
        }
        if (noteWithUserInfoA00 != null) {
        }
    }

    private final boolean A01() {
        C273418w.A0G(this.A02);
        return C18N.A08(AbstractC93734aB.A0o(this.A00, 0), 72624869024663264L) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C28995Dkl c28995Dkl;
        GraphQLNotesFetcher graphQLNotesFetcher;
        HT4 ht4A0J;
        C31508Eno c31508EnoA0T;
        if (C28995Dkl.A00(27, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 27);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) C273418w.A0D(this.A01)).A02("GraphQLNotesFetcher", AbstractC10760Rg.A0S("fetchNote(", ')', j), new Object[0]);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("id", String.valueOf(j));
            graphQlQueryParamSetA0U.A04("enable_music_note_bubble_animation", Boolean.valueOf(A01()));
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31510Enq.class, null, "MessengerNoteFromNoteId", null, "fbandroid", null, -819600512, 0, 945740834L, 945740834L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesFetcher = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesFetcher = (GraphQLNotesFetcher) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C31509Enp.class, 182660932, -692779943)) == null || (c31508EnoA0T = ECJ.A0T(ht4A0J)) == null) {
            return null;
        }
        return AbstractC33469Fq8.A00(graphQLNotesFetcher.A00, c31508EnoA0T);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg, long j) {
        C28995Dkl c28995Dkl;
        GraphQLNotesFetcher graphQLNotesFetcher;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C31508Eno c31508EnoA0T;
        if (C28995Dkl.A00(28, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 28);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            ((AnonymousClass214) C273418w.A0D(this.A01)).A02("GraphQLNotesFetcher", AbstractC10760Rg.A0S(C18M.A00(1299), ')', j), new Object[0]);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06("id", String.valueOf(j));
            graphQlQueryParamSetA0U.A04("enable_music_note_bubble_animation", Boolean.valueOf(A01()));
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A00, C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C31527EoD.class, null, "MessengerNotesFromOwnerQuery", null, "fbandroid", null, -578371609, 0, 496316164L, 496316164L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesFetcher = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesFetcher = (GraphQLNotesFetcher) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C31526EoC.class, 876023557, 1845480123)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, C31525EoB.class, -1764426667, 533738830)) == null || (c31508EnoA0T = ECJ.A0T(ht4A0J2)) == null) {
            return null;
        }
        return AbstractC33469Fq8.A00(graphQLNotesFetcher.A00, c31508EnoA0T);
    }
}
