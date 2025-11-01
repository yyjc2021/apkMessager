package com.facebook.presence.note.graphql.mutator;

import android.content.Context;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC16250gj;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC33469Fq8;
import p000X.AbstractC33471FqA;
import p000X.AbstractC44809L6o;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass214;
import p000X.C06T;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28995Dkl;
import p000X.C28997Dkn;
import p000X.C31508Eno;
import p000X.C31511Enr;
import p000X.C31512Ens;
import p000X.C31513Ent;
import p000X.C31521Eo6;
import p000X.C31522Eo7;
import p000X.C31533EoJ;
import p000X.C31534EoK;
import p000X.C31727ErS;
import p000X.C31740Erf;
import p000X.C32308FAk;
import p000X.C32309FAl;
import p000X.C32310FAm;
import p000X.C32311FAn;
import p000X.C58472je;
import p000X.C5L7;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.ECG;
import p000X.ECJ;
import p000X.EnumC25957CLd;
import p000X.EnumC81683qh;
import p000X.GGL;
import p000X.HIZ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GraphQLNotesMutator {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public AnonymousClass214 A03;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0429 A[Catch: Exception -> 0x045d, TryCatch #0 {Exception -> 0x045d, blocks: (B:343:0x03ed, B:344:0x03f0, B:346:0x03f9, B:348:0x0409, B:350:0x0419, B:352:0x041f, B:355:0x0429, B:356:0x0442), top: B:364:0x03ed }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0442 A[Catch: Exception -> 0x045d, TRY_LEAVE, TryCatch #0 {Exception -> 0x045d, blocks: (B:343:0x03ed, B:344:0x03f0, B:346:0x03f9, B:348:0x0409, B:350:0x0419, B:352:0x041f, B:355:0x0429, B:356:0x0442), top: B:364:0x03ed }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        GraphQLNotesMutator graphQLNotesMutator;
        String str2;
        String strA00;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        NoteWithUserInfo noteWithUserInfoA00;
        C32311FAn c32311FAn;
        C31512Ens c31512Ens;
        C31511Enr c31511Enr;
        C31508Eno c31508EnoA0T;
        C31740Erf c31740Erf2 = c31740Erf;
        if (C28997Dkn.A00(1, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 1);
            }
        }
        Object objA00 = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c31740Erf2 = (C31740Erf) c28997Dkn.A02;
            graphQLNotesMutator = (GraphQLNotesMutator) c28997Dkn.A01;
            try {
                C0AX.A01(objA00);
                C31513Ent c31513Ent = (C31513Ent) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
                noteWithUserInfoA00 = (c31513Ent != null || (c31512Ens = (C31512Ens) c31513Ent.A0L(81964883, C31512Ens.class, 1134995715)) == null || (c31511Enr = (C31511Enr) c31512Ens.A0L(3387378, C31511Enr.class, 1504693911)) == null || (c31508EnoA0T = ECJ.A0T(c31511Enr)) == null) ? null : AbstractC33469Fq8.A00(graphQLNotesMutator.A01, c31508EnoA0T);
                if (noteWithUserInfoA00 == null) {
                    graphQLNotesMutator.A03.A02("GraphQLNotesMutator", AbstractC10760Rg.A0W("Successfully created note with ID: ", noteWithUserInfoA00.A00.A05), new Object[0]);
                    C32310FAm c32310FAm = new C32310FAm();
                    c32310FAm.A00 = noteWithUserInfoA00;
                    c32311FAn = c32310FAm;
                } else {
                    graphQLNotesMutator.A03.A03("GraphQLNotesMutator", "Failed to create note: no note in response", new Object[0]);
                    C24750yX.A0G(c31740Erf2, 1);
                    C32311FAn c32311FAn2 = new C32311FAn();
                    c32311FAn2.A01 = c31740Erf2;
                    c32311FAn2.A00 = null;
                    c32311FAn = c32311FAn2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32311FAn;
            } catch (Exception e) {
                e = e;
                C31727ErS c31727ErSA00 = AbstractC33471FqA.A00(e);
                graphQLNotesMutator.A03.A01("GraphQLNotesMutator", "Exception occurred while creating note", e);
                C24750yX.A0G(c31740Erf2, 1);
                C32311FAn c32311FAn3 = new C32311FAn();
                c32311FAn3.A01 = c31740Erf2;
                c32311FAn3.A00 = c31727ErSA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32311FAn3;
            }
        }
        C0AX.A01(objA00);
        AnonymousClass214 anonymousClass214 = this.A03;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("setNote(");
        anonymousClass214.A02("GraphQLNotesMutator", AnonymousClass001.A0a(c31740Erf2, sbA0k), new Object[0]);
        try {
            int iA04 = AbstractC93754aD.A04(c31740Erf2, notesAudienceControlType, 0);
            C24750yX.A0G(enumC81683qh, 3);
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(122);
            c58472jeA0H.A0A("text", c31740Erf2.A0F);
            c58472jeA0H.A09("duration_sec", Integer.valueOf((int) TimeUnit.MILLISECONDS.toSeconds(c31740Erf2.A00)));
            switch (c31740Erf2.A02.ordinal()) {
                case 0:
                    str2 = "TEXT_NOTE";
                    break;
                case 1:
                    str2 = "MUSIC_NOTE_WITH_TEXT";
                    break;
                case 2:
                    str2 = "MUSIC_NOTE_MUSIC_ONLY";
                    break;
                case 3:
                    str2 = "POLL_NOTE";
                    break;
                case 4:
                    str2 = "GIF_NOTE";
                    break;
                case 5:
                    str2 = "MOODS_NOTE";
                    break;
                default:
                    throw C18N.A16();
            }
            c58472jeA0H.A0A("note_type", str2);
            int iOrdinal = notesAudienceControlType.ordinal();
            if (iOrdinal == 0) {
                strA00 = "FRIENDS";
            } else if (iOrdinal == 1) {
                strA00 = "CONTACTS";
            } else if (iOrdinal == iA04) {
                strA00 = "CUSTOM";
            } else if (iOrdinal == 3) {
                strA00 = AbstractC22351AkC.A00(343);
            } else {
                if (iOrdinal != 4) {
                    throw C18N.A16();
                }
                strA00 = "PUBLIC";
            }
            c58472jeA0H.A0A("privacy", strA00);
            c58472jeA0H.A0A("creation_entry_point", "MESSENGER");
            Integer num = c31740Erf2.A06;
            NotesAudienceListType[] notesAudienceListTypeArrValues = NotesAudienceListType.values();
            int length = notesAudienceListTypeArrValues.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    NotesAudienceListType notesAudienceListType = notesAudienceListTypeArrValues[i3];
                    int i4 = notesAudienceListType.value;
                    if (num == null || i4 != num.intValue()) {
                        i3++;
                    } else {
                        int iOrdinal2 = notesAudienceListType.ordinal();
                        if (iOrdinal2 == 0) {
                            str3 = "ALLOWLIST";
                        } else if (iOrdinal2 == 1) {
                            str3 = "BLOCKLIST";
                        }
                    }
                }
            }
            str3 = null;
            c58472jeA0H.A0A("audience_list_type", str3);
            c58472jeA0H.A0A(AbstractC44809L6o.A00(46), c31740Erf2.A0B);
            Long l = c31740Erf2.A07;
            if (l != null) {
                c58472jeA0H.A0A(AbstractC76793hO.A00(383), ECG.A12(l));
            }
            Long l2 = c31740Erf2.A09;
            if (l2 != null) {
                c58472jeA0H.A09("song_start_time_ms", Integer.valueOf((int) l2.longValue()));
            }
            c58472jeA0H.A07("uses_suggested_lyrics", Boolean.valueOf(c31740Erf2.A0I));
            c58472jeA0H.A0A(AbstractC44809L6o.A00(41), c31740Erf2.A0A);
            c58472jeA0H.A07("is_audio_from_search", c31740Erf2.A05);
            GIFMetadata gIFMetadata = c31740Erf2.A01;
            if (gIFMetadata != null) {
                C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C24750yX.A03(gIFMetadata.A02), AbstractC22351AkC.A00(61));
                C06T.A00(c06tA0Q, Integer.valueOf(gIFMetadata.A01), C18M.A00(445));
                C06T.A00(c06tA0Q, Integer.valueOf(gIFMetadata.A00), C18M.A00(444));
                AbstractC22354AkF.A1B(c06tA0Q, c58472jeA0H, "gif_metadata");
            }
            List<MentionData> list = c31740Erf2.A0H;
            if (list != null) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                for (MentionData mentionData : list) {
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(123);
                    String str8 = mentionData.A04;
                    C24750yX.A0G(str8, 0);
                    c58472jeA0H2.A0A("user_id", str8);
                    c58472jeA0H2.A09("length", Integer.valueOf((int) mentionData.A01));
                    c58472jeA0H2.A09("start_position", Integer.valueOf(mentionData.A00));
                    arrayListA1R.add(c58472jeA0H2);
                }
                c58472jeA0H.A0B("mentions", arrayListA1R);
            }
            Long lA00 = c31740Erf2.A00();
            if (lA00 != null) {
                c58472jeA0H.A09("manual_capabilities", Integer.valueOf((int) lA00.longValue()));
            }
            Long l3 = c31740Erf2.A08;
            if (l3 != null) {
                c58472jeA0H.A0A("easter_egg_fbid", ECG.A12(l3));
            }
            NotePresentation notePresentation = c31740Erf2.A03;
            if (notePresentation != null) {
                GraphQlCallInput graphQlCallInputA0H = AbstractC22352AkD.A0H(126);
                NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
                Integer num2 = noteBubbleStyle.A01;
                if (num2 != null) {
                    graphQlCallInputA0H.A0A("text_color", GGL.A01(num2.intValue()));
                }
                Integer num3 = noteBubbleStyle.A00;
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    if (iIntValue == 0) {
                        str7 = "TOP_TO_BOTTOM";
                    } else if (iIntValue == 1) {
                        str7 = "TOP_LEFT_TO_BOTTOM_RIGHT";
                    } else if (iIntValue == iA04) {
                        str7 = "BOTTOM_LEFT_TO_TOP_RIGHT";
                    } else {
                        if (iIntValue != 3) {
                            throw C18N.A16();
                        }
                        str7 = "LEFT_TO_RIGHT";
                    }
                    graphQlCallInputA0H.A0A("bg_gradient_direction", str7);
                }
                List list2 = noteBubbleStyle.A02;
                if (!list2.isEmpty()) {
                    ArrayList arrayListA1S = AnonymousClass177.A1S(list2);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayListA1S.add(GGL.A01(C18P.A08(it)));
                    }
                    graphQlCallInputA0H.A0B("bg_colors", arrayListA1S);
                }
                List<NotePresentationDecoration> listA0j = AbstractC12100Xa.A0j(AbstractC16250gj.A1H(notePresentation.A01, notePresentation.A02));
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0j);
                for (NotePresentationDecoration notePresentationDecoration : listA0j) {
                    C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS);
                    c58472jeA0H3.A08("offsetX", Double.valueOf(notePresentationDecoration.A00));
                    c58472jeA0H3.A08("offsetY", Double.valueOf(notePresentationDecoration.A01));
                    c58472jeA0H3.A08(Property.ICON_TEXT_FIT_HEIGHT, notePresentationDecoration.A05 != null ? Double.valueOf(r0.floatValue()) : null);
                    c58472jeA0H3.A08(Property.ICON_TEXT_FIT_WIDTH, notePresentationDecoration.A06 != null ? Double.valueOf(r0.floatValue()) : null);
                    c58472jeA0H3.A08("rotation", Double.valueOf(notePresentationDecoration.A02));
                    c58472jeA0H3.A09("animation_play_count", notePresentationDecoration.A07);
                    int iOrdinal3 = notePresentationDecoration.A03.ordinal();
                    if (iOrdinal3 == 0) {
                        str5 = "ANIMATION";
                    } else if (iOrdinal3 == 1) {
                        str5 = "EMOJI";
                    } else {
                        if (iOrdinal3 != iA04) {
                            throw C18N.A16();
                        }
                        str5 = "IMAGE";
                    }
                    c58472jeA0H3.A0A("type", str5);
                    int iOrdinal4 = notePresentationDecoration.A04.ordinal();
                    if (iOrdinal4 == 0) {
                        str6 = "DECORATION_SMALL";
                    } else if (iOrdinal4 == 1) {
                        str6 = "DECORATION_STANDARD";
                    } else if (iOrdinal4 == iA04) {
                        str6 = "STORY_VIEWER_BACKGROUND";
                    } else {
                        if (iOrdinal4 != 3) {
                            throw C18N.A16();
                        }
                        str6 = "TOP_OF_HOME_BACKGROUND";
                    }
                    c58472jeA0H3.A0A("use", str6);
                    arrayListA1S2.add(c58472jeA0H3);
                }
                GraphQlCallInput graphQlCallInputA0H2 = AbstractC22352AkD.A0H(124);
                graphQlCallInputA0H2.A06(graphQlCallInputA0H, "bubble_style");
                graphQlCallInputA0H2.A0B("assets", arrayListA1S2);
                c58472jeA0H.A06(graphQlCallInputA0H2, "presentation");
            }
            C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "session_id");
            C06T.A00(c06tA0Q2, C18O.A0e(), "idempotence_token");
            switch (enumC81683qh) {
                case AN_TRAY:
                    str4 = "AN_TRAY";
                    break;
                case ME_SETTINGS:
                    str4 = "ME_SETTINGS";
                    break;
                case THREAD_DETAILS:
                    str4 = "THREAD_DETAILS";
                    break;
                case QP:
                    str4 = "QP";
                    break;
                case DEPRECATED:
                    str4 = "DEPRECATED";
                    break;
                case HIGHLIGHTS_TAB:
                    str4 = "HIGHLIGHTS_TAB";
                    break;
                case NOTE_UPDATE_NOTIFICATION:
                    str4 = "NOTE_UPDATE_NOTIFICATION";
                    break;
                case NOTE_CONSUMPTION_MIMICRY:
                    str4 = "NOTE_CONSUMPTION_MIMICRY";
                    break;
                case SHARED_VIEW_MIMICRY:
                    str4 = "SHARED_VIEW_MIMICRY";
                    break;
                case AN_TRAY_SHARED_VIEWER:
                    str4 = "AN_TRAY_SHARED_VIEWER";
                    break;
                case NOTE_MENTION_XMA:
                    str4 = "NOTE_MENTION_XMA";
                    break;
                case RESHARE:
                    str4 = "RESHARE";
                    break;
                default:
                    throw C18N.A16();
            }
            C06T.A00(c06tA0Q2, str4, "msgr_entrypoint");
            AbstractC22354AkF.A1B(c06tA0Q2, c58472jeA0H, C18M.A00(8));
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A01(c58472jeA0H, "data");
            C273418w.A0G(this.A02);
            graphQlQueryParamSetA0U.A04("enable_music_note_bubble_animation", Boolean.valueOf(AbstractC93754aD.A1T(C18N.A08(AbstractC93734aB.A0o(this.A01, 0), 72624869024663264L), 1)));
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31513Ent.class, "MessengerNotesCreateNoteMutation", null, null, "fbandroid", -224048696, 0, 4071761883L, 4071761883L, false, true)));
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = c31740Erf2;
            c28997Dkn.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28997Dkn);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesMutator = this;
            C31513Ent c31513Ent2 = (C31513Ent) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
            if (c31513Ent2 != null) {
            }
            if (noteWithUserInfoA00 == null) {
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32311FAn;
        } catch (Exception e2) {
            e = e2;
            graphQLNotesMutator = this;
            C31727ErS c31727ErSA002 = AbstractC33471FqA.A00(e);
            graphQLNotesMutator.A03.A01("GraphQLNotesMutator", "Exception occurred while creating note", e);
            C24750yX.A0G(c31740Erf2, 1);
            C32311FAn c32311FAn32 = new C32311FAn();
            c32311FAn32.A01 = c31740Erf2;
            c32311FAn32.A00 = c31727ErSA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32311FAn32;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be A[Catch: Exception -> 0x00ea, TryCatch #1 {Exception -> 0x00ea, blocks: (B:59:0x0098, B:60:0x009b, B:62:0x00a3, B:64:0x00b3, B:67:0x00be, B:68:0x00d3), top: B:79:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d3 A[Catch: Exception -> 0x00ea, TRY_LEAVE, TryCatch #1 {Exception -> 0x00ea, blocks: (B:59:0x0098, B:60:0x009b, B:62:0x00a3, B:64:0x00b3, B:67:0x00be, B:68:0x00d3), top: B:79:0x0098 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, InterfaceC09350Kg interfaceC09350Kg, long j) {
        HIZ hiz;
        GraphQLNotesMutator graphQLNotesMutator;
        String strA0t;
        C32309FAl c32309FAl;
        C31521Eo6 c31521Eo6;
        long j2 = j;
        if (HIZ.A01(2, interfaceC09350Kg)) {
            hiz = (HIZ) interfaceC09350Kg;
            int i = hiz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                hiz.A00 = i - Integer.MIN_VALUE;
            } else {
                hiz = new HIZ(this, interfaceC09350Kg, 2);
            }
        }
        Object objA00 = hiz.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = hiz.A00;
        if (i2 != 0) {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            j2 = hiz.A01;
            graphQLNotesMutator = (GraphQLNotesMutator) hiz.A02;
            try {
                C0AX.A01(objA00);
                C31522Eo7 c31522Eo7 = (C31522Eo7) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
                strA0t = (c31522Eo7 != null || (c31521Eo6 = (C31521Eo6) c31522Eo7.A0L(98800642, C31521Eo6.class, -1498350113)) == null) ? null : c31521Eo6.A0t(-1386081694);
                if (strA0t == null) {
                    graphQLNotesMutator.A03.A02("GraphQLNotesMutator", AbstractC10760Rg.A0Z("Successfully deleted note with ID: ", strA0t), new Object[0]);
                    C32308FAk c32308FAk = new C32308FAk();
                    c32308FAk.A00 = j2;
                    c32309FAl = c32308FAk;
                } else {
                    graphQLNotesMutator.A03.A03("GraphQLNotesMutator", "Failed to delete note: no deleted_note_id in response", new Object[0]);
                    C32309FAl c32309FAl2 = new C32309FAl();
                    c32309FAl2.A00 = j2;
                    c32309FAl2.A01 = null;
                    c32309FAl = c32309FAl2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32309FAl;
            } catch (Exception e) {
                e = e;
                C31727ErS c31727ErSA00 = AbstractC33471FqA.A00(e);
                graphQLNotesMutator.A03.A01("GraphQLNotesMutator", "Exception occurred while deleting note", e);
                C32309FAl c32309FAl3 = new C32309FAl();
                c32309FAl3.A00 = j2;
                c32309FAl3.A01 = c31727ErSA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c32309FAl3;
            }
        }
        C0AX.A01(objA00);
        this.A03.A02("GraphQLNotesMutator", AbstractC10760Rg.A0S("deleteNote(", ')', j2), new Object[0]);
        try {
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, String.valueOf(j2), "note_id");
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, C18O.A0e(), "idempotence_token");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "data");
            SettableFuture settableFutureA0h = AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0E, new C84803wu(C31522Eo7.class, "MessengerNotesDeleteNoteMutation", null, null, "fbandroid", 1806210098, 0, 1241247081L, 1241247081L, false, true));
            hiz.A02 = this;
            hiz.A01 = j2;
            hiz.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0h, hiz);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesMutator = this;
            C31522Eo7 c31522Eo72 = (C31522Eo7) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
            if (c31522Eo72 != null) {
            }
            if (strA0t == null) {
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32309FAl;
        } catch (Exception e2) {
            e = e2;
            graphQLNotesMutator = this;
            C31727ErS c31727ErSA002 = AbstractC33471FqA.A00(e);
            graphQLNotesMutator.A03.A01("GraphQLNotesMutator", "Exception occurred while deleting note", e);
            C32309FAl c32309FAl32 = new C32309FAl();
            c32309FAl32.A00 = j2;
            c32309FAl32.A01 = c31727ErSA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c32309FAl32;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(EnumC25957CLd enumC25957CLd, InterfaceC09350Kg interfaceC09350Kg, long j) {
        C28995Dkl c28995Dkl;
        GraphQLNotesMutator graphQLNotesMutator;
        HT4 ht4A0J;
        C31508Eno c31508EnoA0T;
        if (C28995Dkl.A00(30, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(this, interfaceC09350Kg, 30);
            }
        }
        Object objA00 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, String.valueOf(j), "note_id");
            C24750yX.A0G(enumC25957CLd, 0);
            String str = enumC25957CLd.stringValue;
            if (str == null) {
                str = "NA";
            }
            C24750yX.A0G(str, 0);
            GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str, "interaction_type");
            GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "params");
            C273418w.A0G(this.A02);
            graphQlQueryParamSetA0E.A04("enable_music_note_bubble_animation", Boolean.valueOf(AbstractC93754aD.A1T(C18N.A08(AbstractC93734aB.A0o(this.A01, 0), 72624869024663264L), 1)));
            SettableFuture settableFutureA0T = AbstractC93744aC.A0T(this.A01, C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31534EoK.class, "MessengerNotesInteractMutation", null, null, "fbandroid", -1137176885, 0, 551855955L, 551855955L, false, true)));
            c28995Dkl.A01 = this;
            c28995Dkl.A00 = 1;
            objA00 = C5L7.A00(settableFutureA0T, c28995Dkl);
            if (objA00 == c0ay) {
                return c0ay;
            }
            graphQLNotesMutator = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            graphQLNotesMutator = (GraphQLNotesMutator) c28995Dkl.A01;
            C0AX.A01(objA00);
        }
        HT4 ht4 = (HT4) ((AbstractC1519679d) objA00).A03;
        if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C31533EoJ.class, 1765930016, -163284418)) == null || (c31508EnoA0T = ECJ.A0T(ht4A0J)) == null) {
            return null;
        }
        return AbstractC33469Fq8.A00(graphQLNotesMutator.A01, c31508EnoA0T);
    }
}
