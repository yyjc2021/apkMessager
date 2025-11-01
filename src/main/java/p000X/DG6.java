package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Fragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.encryptedbackups.hsm.p043ui.viewdata.PinSetupViewData$FragmentResult;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class DG6 implements InterfaceC11980Wo {

    /* renamed from: $t */
    public final int f1205$t;
    public final Object A00;

    @NeverInline
    public DG6(Object obj, int i) {
        this.f1205$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:266:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x013d  */
    @Override // p000X.InterfaceC11980Wo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C6n(String str, Bundle bundle) {
        B4N b4n;
        String str2;
        C23156Ay8 c23156Ay8A0Q;
        Integer num;
        String str3;
        NotePrompt notePrompt;
        Parcelable.Creator creator;
        NotePromptResponse notePromptResponse;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        BSc bScA00;
        BSc bSc;
        switch (this.f1205$t) {
            case 0:
                C24750yX.A0G(bundle, 1);
                String string = bundle.getString("game_mode");
                if (C24750yX.areEqual(string, "WIN")) {
                    c23156Ay8A0Q = AbstractC22355AkG.A0Q((B6C) this.A00);
                    num = C0RG.A01;
                } else {
                    if (!C24750yX.areEqual(string, "LOSE")) {
                        return;
                    }
                    c23156Ay8A0Q = AbstractC22355AkG.A0Q((B6C) this.A00);
                    num = C0RG.A0C;
                }
                while (!AbstractC22355AkG.A1a(new BTS(num, 2), c23156Ay8A0Q.A0G)) {
                }
                return;
            case 1:
                C24750yX.A0G(bundle, 1);
                C23336B4g c23336B4g = (C23336B4g) this.A00;
                String string2 = bundle.getString("emoji_selection_result_key");
                int i = C23336B4g.A0E;
                c23336B4g.A08 = string2;
                int[] intArray = bundle.getIntArray("gradient_selection_result_key");
                c23336B4g.A07 = ImmutableList.copyOf((Collection) (intArray != null ? AbstractC061004r.A0B(intArray) : null));
                if (C23336B4g.A08(c23336B4g)) {
                    C27807D5h c27807D5hA01 = C23336B4g.A01(c23336B4g);
                    C27807D5h.A01(ChannelCreationViewState.A01(null, c27807D5hA01.A02(), null, null, null, null, null, null, null, null, null, null, c23336B4g.A08, null, null, 261631, false, false), c27807D5hA01);
                    C27807D5h c27807D5hA012 = C23336B4g.A01(c23336B4g);
                    List listA02 = C23336B4g.A02(c23336B4g);
                    ChannelCreationViewState channelCreationViewStateA02 = c27807D5hA012.A02();
                    if (listA02 == null) {
                        listA02 = C17700kr.A00;
                    }
                    C27807D5h.A01(ChannelCreationViewState.A01(null, channelCreationViewStateA02, null, null, null, null, null, null, null, null, null, null, null, null, listA02, 261119, false, false), c27807D5hA012);
                    return;
                }
                C23128Axf c23128Axf = c23336B4g.A03;
                str3 = "channelCreationViewModel";
                if (c23128Axf != null) {
                    AbstractC22357AkI.A0G(c23128Axf.A06).A00(c23128Axf.A01, c23336B4g.A08);
                    ImmutableList immutableListA02 = C23336B4g.A02(c23336B4g);
                    if (immutableListA02 == null) {
                        return;
                    }
                    C23128Axf c23128Axf2 = c23336B4g.A03;
                    if (c23128Axf2 != null) {
                        AbstractC22357AkI.A0G(c23128Axf2.A06).A00(c23128Axf2.A02, immutableListA02);
                        return;
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 2:
                C24750yX.A0G(bundle, 1);
                String string3 = bundle.getString("emoji_selection_result_key");
                int[] intArray2 = bundle.getIntArray("gradient_selection_result_key");
                C23337B4h c23337B4h = (C23337B4h) this.A00;
                int i2 = C23337B4h.A0i;
                c23337B4h.A0B = string3;
                c23337B4h.A09 = ImmutableList.copyOf(intArray2 != null ? new C0U2(intArray2, 1) : C17700kr.A00);
                C23337B4h.A08(c23337B4h);
                return;
            case 3:
                b4n = (B4N) this.A00;
                str2 = "location";
                b4n.A1Z(str2);
                return;
            case 4:
                b4n = (B4N) this.A00;
                str2 = "external_link";
                b4n.A1Z(str2);
                return;
            case 5:
            case 6:
                b4n = (B4N) this.A00;
                str2 = "create_event";
                b4n.A1Z(str2);
                return;
            case 7:
                C23338B4i c23338B4i = (C23338B4i) this.A00;
                c23338B4i.A0M = false;
                C23338B4i.A05(c23338B4i);
                return;
            case 8:
                C24750yX.A0G(bundle, 1);
                if (bundle.getBoolean("fragmentResult", false)) {
                    C23081Awm c23081Awm = (C23081Awm) this.A00;
                    c23081Awm.A03.A09("DEFAULT_EB_UPSELL_FACEPILE_CREATE_PIN_CLICK");
                    C29054DmG.A04(c23081Awm, null, AbstractC93754aD.A10(), 35);
                    AbstractC22352AkD.A1W(c23081Awm.A09, null, true);
                    return;
                }
                return;
            case 9:
                C24750yX.A0G(bundle, 1);
                PinSetupViewData$FragmentResult pinSetupViewData$FragmentResult = (PinSetupViewData$FragmentResult) AbstractC069908w.A01(bundle, PinSetupViewData$FragmentResult.class, "fragmentResult");
                if (pinSetupViewData$FragmentResult != null) {
                    if (pinSetupViewData$FragmentResult.A00 > 0) {
                        C23081Awm c23081Awm2 = (C23081Awm) this.A00;
                        if (!AbstractC22359AkK.A1b(c23081Awm2.A0C)) {
                            c23081Awm2.A03.A09("DEFAULT_EB_UPSELL_BOTTOM_SHEET_PIN_EXPAND");
                            AbstractC22356AkH.A1U(c23081Awm2.A09, true);
                        }
                    }
                    if (pinSetupViewData$FragmentResult.A01) {
                        C23081Awm c23081Awm3 = (C23081Awm) this.A00;
                        InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23081Awm3.A0A, true);
                        C22F c22f = c23081Awm3.A05;
                        AbstractC22354AkF.A1X(C22F.A02(c22f), AbstractC462821t.A00(c22f, C1DM.A5r), true);
                        C29054DmG.A04(c23081Awm3, interfaceC09350KgA0z, AbstractC93754aD.A10(), 33);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                B6A b6a = (B6A) this.A00;
                b6a.A0F = false;
                B6A.A04(b6a);
                return;
            case 11:
                MontageProgressIndicatorView montageProgressIndicatorView = ((MemoryPresendViewerFragment) this.A00).A07;
                if (montageProgressIndicatorView != null) {
                    montageProgressIndicatorView.A03();
                    return;
                }
                return;
            case 12:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                EGJ egjA0B = MontageViewerFragment.A0B(montageViewerFragment);
                if (egjA0B != null) {
                    egjA0B.A1c();
                }
                if (bundle.getBoolean("RESPONSE_ID_ADD_YOURS_CLICK", false)) {
                    String string4 = bundle.getString("RESPONSE_STORY_ID");
                    Preconditions.checkNotNull(string4);
                    MessengerStoryViewerLoggerData messengerStoryViewerLoggerDataA0A = MontageViewerFragment.A0A(null, montageViewerFragment);
                    if (messengerStoryViewerLoggerDataA0A != null) {
                        D8M d8m = (D8M) montageViewerFragment.A1A.get();
                        Preconditions.checkNotNull(montageViewerFragment.A06);
                        D8M.A01(d8m).A01(null, C2KN.A05, C2KO.A0o, C2KS.A02, messengerStoryViewerLoggerDataA0A);
                    }
                    montageViewerFragment.A1S(string4);
                    return;
                }
                return;
            case 13:
                C24750yX.A0G(bundle, 1);
                B4Y b4y = (B4Y) this.A00;
                String string5 = bundle.getString("emoji_selection_result_key");
                int i3 = B4Y.A0O;
                b4y.A06 = string5;
                int[] intArray3 = bundle.getIntArray("gradient_selection_result_key");
                b4y.A05 = ImmutableList.copyOf(intArray3 != null ? new C0U2(intArray3, 1) : C17700kr.A00);
                B4Y.A01(b4y);
                return;
            case 14:
                C24750yX.A0G(bundle, 1);
                boolean z = bundle.getBoolean("audience_changed_result_data");
                boolean z2 = bundle.getBoolean("is_audience_creation_result_data");
                if (z) {
                    MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A00;
                    C23180AyY c23180AyY = msgrQuicksnapComposerFragment.A04;
                    if (c23180AyY == null) {
                        str3 = "audienceAdapter";
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                    c23180AyY.A0J(z2);
                    ((C23087Awt) msgrQuicksnapComposerFragment.A0O.getValue()).A00();
                    return;
                }
                return;
            case 15:
            case 16:
                C24750yX.A0I(str, bundle);
                B4U b4u = (B4U) this.A00;
                int iHashCode = str.hashCode();
                str3 = "consumptionController";
                if (iHashCode != -813549446) {
                    if (iHashCode != -583864765) {
                        if (iHashCode == 1521957460 && str.equals("PromptResponseCreationFragment")) {
                            Object objA0r = AbstractC22355AkG.A0r(NotePromptResponse.class);
                            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                                throw AbstractC22361AkM.A0i(NotePromptResponse.class);
                            }
                            Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundle, creator, NotePromptResponse.class, "mutation_result_response");
                            if ((parcelableA0I instanceof NotePromptResponse) && (notePromptResponse = (NotePromptResponse) parcelableA0I) != null) {
                                NotePrompt notePrompt2 = b4u.A01;
                                if (notePrompt2 != null) {
                                    if (notePrompt2.A05 == null) {
                                        int i4 = notePrompt2.A00 + 1;
                                        long j = notePrompt2.A03;
                                        User user = notePrompt2.A06;
                                        String str4 = notePrompt2.A08;
                                        long j2 = notePrompt2.A01;
                                        long j3 = notePrompt2.A02;
                                        NotePromptResponse notePromptResponse2 = notePrompt2.A04;
                                        List list = notePrompt2.A09;
                                        boolean z3 = notePrompt2.A0A;
                                        Double d = notePrompt2.A07;
                                        C24750yX.A0H(user, 1, str4);
                                        b4u.A01 = new NotePrompt(notePromptResponse2, notePromptResponse, user, d, str4, list, i4, j, j2, j3, z3);
                                        b4u.A0C.add(0, notePromptResponse);
                                        b4u.A05 = true;
                                        B4U.A01(b4u);
                                    }
                                }
                                C24750yX.A0O("notePrompt");
                            }
                        }
                    } else if (str.equals("NotePromptActionSheetFragment") && bundle.getBoolean("should_dismiss_hosting_fragment")) {
                        C27365CtU c27365CtU = b4u.A04;
                        if (c27365CtU != null) {
                            c27365CtU.A08.C40();
                        }
                        C24750yX.A0O(str3);
                    }
                    notePrompt = b4u.A01;
                    if (notePrompt != null) {
                        if (notePrompt.A00 != 0) {
                            return;
                        }
                        C27365CtU c27365CtU2 = b4u.A04;
                        if (c27365CtU2 != null) {
                            c27365CtU2.A08.C40();
                            return;
                        }
                        C24750yX.A0O(str3);
                    }
                    C24750yX.A0O("notePrompt");
                } else if (str.equals("PromptResponseSelfConsumptionFragment")) {
                    String string6 = bundle.getString("pending_deletion_response");
                    NotePrompt notePrompt3 = b4u.A01;
                    if (notePrompt3 != null) {
                        NotePromptResponse notePromptResponse3 = notePrompt3.A05;
                        if (C24750yX.areEqual(String.valueOf(notePromptResponse3 != null ? Long.valueOf(notePromptResponse3.A01) : null), string6)) {
                            NotePrompt notePrompt4 = b4u.A01;
                            if (notePrompt4 != null) {
                                int i5 = notePrompt4.A00 - 1;
                                long j4 = notePrompt4.A03;
                                User user2 = notePrompt4.A06;
                                String str5 = notePrompt4.A08;
                                long j5 = notePrompt4.A01;
                                long j6 = notePrompt4.A02;
                                NotePromptResponse notePromptResponse4 = notePrompt4.A04;
                                List list2 = notePrompt4.A09;
                                boolean z4 = notePrompt4.A0A;
                                Double d2 = notePrompt4.A07;
                                C24750yX.A0H(user2, 1, str5);
                                b4u.A01 = new NotePrompt(notePromptResponse4, null, user2, d2, str5, list2, i5, j4, j5, j6, z4);
                                List list3 = b4u.A0C;
                                Iterator it = list3.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        Object next = it.next();
                                        if (C24750yX.areEqual(String.valueOf(((NotePromptResponse) next).A01), string6)) {
                                            if (next != null) {
                                                list3.remove(next);
                                            }
                                        }
                                    }
                                }
                                notePrompt = b4u.A01;
                                if (notePrompt != null) {
                                }
                            }
                        } else {
                            notePrompt = b4u.A01;
                            if (notePrompt != null) {
                            }
                        }
                    }
                    C24750yX.A0O("notePrompt");
                }
                throw C0RU.createAndThrow();
            case 17:
                C24750yX.A0I(str, bundle);
                B4R b4r = (B4R) this.A00;
                if (str.equals("SelfConsumptionActionSheetFragment")) {
                    C27561Cxa c27561Cxa = b4r.A00;
                    if (c27561Cxa != null) {
                        c27561Cxa.A0B.Bzl();
                        return;
                    } else {
                        str3 = "notePromptResponseSelfConsumptionController";
                        C24750yX.A0O(str3);
                        throw C0RU.createAndThrow();
                    }
                }
                return;
            case 18:
                C24750yX.A0I(str, bundle);
                C23331B4a c23331B4a = (C23331B4a) this.A00;
                if (str.equals("SelfConsumptionActionSheetFragment")) {
                    c23331B4a.A0G.Bzl();
                    return;
                }
                return;
            case 19:
                boolean zA0Q = C24750yX.A0Q(0, str, bundle);
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A00;
                int iHashCode2 = str.hashCode();
                if (iHashCode2 == -2143354731) {
                    if (str.equals("music_notes_snippet_editor_result_key")) {
                        if (bundle.getBoolean("result_launch_picker", false)) {
                            NotesCreationFragment.A0I(notesCreationFragment);
                            return;
                        }
                        Object objA0r2 = AbstractC22355AkG.A0r(MusicData.class);
                        if (!(objA0r2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r2) == null) {
                            throw AbstractC22361AkM.A0i(MusicData.class);
                        }
                        MusicData musicData = (MusicData) AbstractC22358AkJ.A0I(bundle, creator2, MusicData.class, "result_music_data");
                        if (musicData == null) {
                            NotesCreationFragment.A0B(notesCreationFragment);
                            return;
                        }
                        long j7 = bundle.getLong("result_start_time_ms");
                        Object objA0r3 = AbstractC22355AkG.A0r(LyricsEntry.class);
                        if (!(objA0r3 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0r3) == null) {
                            throw AbstractC22361AkM.A0i(LyricsEntry.class);
                        }
                        NotesCreationFragment.A08((LyricsEntry) AbstractC22358AkJ.A0I(bundle, creator3, LyricsEntry.class, "result_lyrics_entry"), musicData, notesCreationFragment, j7);
                        return;
                    }
                    return;
                }
                str3 = "viewDataModel";
                if (iHashCode2 != 5098587) {
                    if (iHashCode2 != 2132282572 || !str.equals("NotesPreferenceFragment")) {
                        return;
                    }
                    NotesCreationFragment.A0F(notesCreationFragment);
                    if (notesCreationFragment.A08 != null) {
                        bSc = notesCreationFragment.A0C;
                        if (bSc != null) {
                            bScA00 = BSc.A00(null, bSc, null, 1023, false, false, false, true);
                            NotesCreationFragment.A06(bScA00, notesCreationFragment);
                            return;
                        }
                        C24750yX.A0O(str3);
                    } else {
                        InputMethodManager inputMethodManager = notesCreationFragment.A01;
                        if (inputMethodManager == null) {
                            str3 = "inputMethodManager";
                            C24750yX.A0O(str3);
                        } else {
                            inputMethodManager.toggleSoftInput(zA0Q ? 1 : 0, 0);
                            bSc = notesCreationFragment.A0C;
                            if (bSc != null) {
                            }
                            C24750yX.A0O(str3);
                        }
                    }
                } else {
                    if (!str.equals("NotesGIFSearchFragment")) {
                        return;
                    }
                    Object objA0r4 = AbstractC22355AkG.A0r(GIFMetadata.class);
                    if (!(objA0r4 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) objA0r4) == null) {
                        throw AbstractC22361AkM.A0i(GIFMetadata.class);
                    }
                    notesCreationFragment.A08 = (GIFMetadata) AbstractC22358AkJ.A0I(bundle, creator4, GIFMetadata.class, "result_gif");
                    notesCreationFragment.A0L = null;
                    LithoView lithoView = notesCreationFragment.A07;
                    if (lithoView == null) {
                        str3 = "lithoView";
                    } else {
                        C169037vG.A0D(lithoView.A0A, notesCreationFragment.A0T, null);
                        NotesCreationFragment.A0C(notesCreationFragment);
                        BSc bSc2 = notesCreationFragment.A0C;
                        if (bSc2 != null) {
                            bScA00 = BSc.A00(null, bSc2, null, 1983, false, false, false, false);
                            NotesCreationFragment.A06(bScA00, notesCreationFragment);
                            return;
                        }
                    }
                    C24750yX.A0O(str3);
                }
                throw C0RU.createAndThrow();
            case 20:
            case 21:
            default:
                AbstractC22352AkD.A1R(this.A00);
                return;
            case 22:
                C24750yX.A0G(bundle, 1);
                Serializable serializable = bundle.getSerializable("notes_nux_result_type");
                C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.model.NuxType");
                Serializable serializable2 = bundle.getSerializable("notes_nux_result_action");
                C24750yX.A0K(serializable2, "null cannot be cast to non-null type com.facebook.presence.note.ui.nux.result.NotesNuxResultAction");
                ((E8Z) ((Fragment) this.A00)).CI8((CLO) serializable, (CJC) serializable2);
                return;
        }
    }
}
