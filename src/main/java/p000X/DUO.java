package p000X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.draft.MusicNoteDraftMetadata;
import com.facebook.presence.note.draft.NotesSavedDraft;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.models.MentionData;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.p096ui.creation.C0221x57808605;
import com.facebook.presence.note.p096ui.creation.C0222x426847d3;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment$createNote$2;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.facebook.presence.note.settings.p095ui.NotesSettingsCreationController;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DUO implements EBA {
    public final /* synthetic */ BSc A00;
    public final /* synthetic */ NotesCreationFragment A01;

    public DUO(BSc bSc, NotesCreationFragment notesCreationFragment) {
        this.A01 = notesCreationFragment;
        this.A00 = bSc;
    }

    @Override // p000X.EBA
    public void Btz() {
        String str;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            str = "notesCreationScreenInfoManager";
        } else {
            notesCreationScreenInfoManager.A02();
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                C169037vG.A09(lithoView.A0A, notesCreationFragment.A0T);
                NotesCreationFragment.A0J(notesCreationFragment);
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBA
    public void BuT() {
        NotesCreationFragment.A0B(this.A01);
    }

    @Override // p000X.EBA
    public void Bvr() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        NotesCreationFragment.A0G(notesCreationFragment);
    }

    @Override // p000X.EBA
    public void Bys(E8Y e8y) {
        String str;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            str = "notesCreationScreenInfoManager";
        } else {
            notesCreationScreenInfoManager.A02();
            if (e8y instanceof BW8) {
                MusicData musicData = ((BW8) e8y).A00;
                long jA0A = AbstractC93754aD.A0A(musicData.A02);
                notesCreationFragment.A0a.getValue();
                if (notesCreationFragment.A05 != null) {
                    if (C18N.A1X(C1CO.A03(), 72340576554587678L)) {
                        NotesCreationFragment.A09(null, musicData, notesCreationFragment, Long.valueOf(jA0A), false);
                        return;
                    } else {
                        NotesCreationFragment.A08(null, musicData, notesCreationFragment, jA0A);
                        return;
                    }
                }
                str = "fbUserSession";
            } else {
                if (!(e8y instanceof BW7)) {
                    throw AnonymousClass001.A0L("Unsupported inspiration item type");
                }
                String str2 = notesCreationFragment.A0L;
                if (str2 == null) {
                    str2 = "";
                }
                if (AbstractC26561Cfk.A00(str2) >= 60) {
                    return;
                }
                String str3 = notesCreationFragment.A0L;
                String strA0Z = AbstractC10760Rg.A0Z(str3 != null ? str3 : "", ((BW7) e8y).A00);
                LithoView lithoView = notesCreationFragment.A07;
                if (lithoView != null) {
                    C169037vG.A0D(lithoView.A0A, notesCreationFragment.A0T, strA0Z);
                    return;
                }
                str = "lithoView";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBA
    public void C2K(BT2 bt2) {
        this.A01.A06 = bt2;
    }

    @Override // p000X.EBA
    public void C2g(String str) {
        C24750yX.A0G(str, 0);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(notesCreationFragment.A0M);
        if (arrayListA0g.size() < 3) {
            arrayListA0g.add(str);
            notesCreationFragment.A0M = arrayListA0g;
            NotesCreationFragment.A06(this.A00, notesCreationFragment);
        }
    }

    @Override // p000X.EBA
    public void C7E() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        NotesCreationFragment.A0H(notesCreationFragment);
    }

    @Override // p000X.EBA
    public void CFs() {
        String str;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            str = "notesCreationScreenInfoManager";
        } else {
            notesCreationScreenInfoManager.A02();
            InputMethodManager inputMethodManager = notesCreationFragment.A01;
            if (inputMethodManager == null) {
                str = "inputMethodManager";
            } else {
                LithoView lithoView = notesCreationFragment.A07;
                if (lithoView != null) {
                    inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                    NotesCreationFragment.A0C(notesCreationFragment);
                    BSc bSc = this.A00;
                    NotesCreationFragment.A06(BSc.A00(null, bSc, null, 2031, true, false, false, false), notesCreationFragment);
                    C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment);
                    C2KO c2ko = C2KO.A0k;
                    C81443qI.A04(EnumC81693qi.A08, bSc.A00, bSc.A01, c2ko, c81443qIA0a, null, null, null, null);
                    return;
                }
                str = "lithoView";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBA
    public void CGR() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        NotesCreationFragment.A0I(notesCreationFragment);
    }

    @Override // p000X.EBA
    public void CN4() {
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        NotesCreationFragment.A0A(notesCreationFragment);
    }

    @Override // p000X.EBA
    public void CT2(List list) {
        C24750yX.A0G(list, 0);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            C24750yX.A0O("notesCreationScreenInfoManager");
            throw C0RU.createAndThrow();
        }
        notesCreationScreenInfoManager.A02();
        notesCreationFragment.A0M = list;
        NotesCreationFragment.A06(this.A00, notesCreationFragment);
    }

    @Override // p000X.EBA
    public void CT4() {
        NotesCreationFragment notesCreationFragment = this.A01;
        notesCreationFragment.A0a.getValue();
        FbUserSession fbUserSession = notesCreationFragment.A05;
        if (fbUserSession != null) {
            if (!C18N.A1X(C1CO.A05(fbUserSession), 72340576552883729L)) {
                return;
            }
            C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment);
            C2KO c2ko = C2KO.A0k;
            EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
            EnumC81693qi enumC81693qi = EnumC81693qi.A1H;
            FbUserSession fbUserSession2 = notesCreationFragment.A05;
            if (fbUserSession2 != null) {
                Long lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession2).A00);
                Long l = notesCreationFragment.A0J;
                MusicData musicData = notesCreationFragment.A0F;
                C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qIA0a, lA0c, l, musicData != null ? Long.valueOf(musicData.A01) : null, null);
                NotesCreationFragment.A09(notesCreationFragment.A0D, notesCreationFragment.A0F, notesCreationFragment, notesCreationFragment.A0K, true);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0154  */
    @Override // p000X.EBA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CU7() {
        String str;
        String str2;
        NoteTypeEnum noteTypeEnum;
        String strA0b;
        NotesSettingsCreationController notesSettingsCreationController;
        Long lValueOf;
        String str3;
        Boolean boolValueOf;
        String str4;
        String str5;
        String str6;
        Long lValueOf2;
        NotePresentation notePresentation;
        long j;
        int i;
        MusicData musicData;
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
        if (notesCreationScreenInfoManager == null) {
            str = "notesCreationScreenInfoManager";
        } else {
            notesCreationScreenInfoManager.A02();
            FbUserSession fbUserSession = notesCreationFragment.A05;
            if (fbUserSession != null) {
                Context context = notesCreationFragment.A00;
                if (context == null) {
                    str = "context";
                } else {
                    if (AbstractC203349kd.A00(context, fbUserSession, PfT.A03)) {
                        return;
                    }
                    if (notesCreationFragment.A0N) {
                        String str7 = notesCreationFragment.A0L;
                        if (str7 == null) {
                            return;
                        }
                        FragmentActivity activity = notesCreationFragment.getActivity();
                        if (notesCreationFragment.A0C != null) {
                            long j2 = r0.A02.A00 * 3600000;
                            NotesSettingsCreationController notesSettingsCreationController2 = notesCreationFragment.A0G;
                            str = "notesSettingsCreationController";
                            if (notesSettingsCreationController2 != null) {
                                NotesAudienceControlType notesAudienceControlTypeA01 = ((C126815yE) C273418w.A0D(notesSettingsCreationController2.A07)).A01();
                                NotesSettingsCreationController notesSettingsCreationController3 = notesCreationFragment.A0G;
                                if (notesSettingsCreationController3 != null) {
                                    AbstractC42681u7.A02(null, new C0222x426847d3(CoroutineExceptionHandler.Key, activity), new C22416AlG(new C23946BRx(notesAudienceControlTypeA01, notesSettingsCreationController3.A02(), str7, j2), notesCreationFragment, null, 9), AbstractC43061un.A01(AbstractC43031uk.A00()), 2);
                                    NotesCreationFragment.A0D(notesCreationFragment);
                                    Context context2 = notesCreationFragment.A00;
                                    if (context2 != null) {
                                        String strA0t = C18N.A0t(context2, 2132031134);
                                        AbstractC272018e.A05(83299);
                                        Context context3 = notesCreationFragment.A00;
                                        if (context3 != null) {
                                            D16.A00(context3, strA0t);
                                            return;
                                        } else {
                                            str2 = "context";
                                            C24750yX.A0O(str2);
                                        }
                                    }
                                    str = "context";
                                }
                            }
                        } else {
                            str = "viewDataModel";
                        }
                    } else {
                        C0M4 c0m4 = notesCreationFragment.A0S.A00;
                        C62R c62r = (C62R) c0m4.get();
                        C273418w.A0C(c62r.A04).markerStart(913375233, false);
                        c62r.A02 = false;
                        c62r.A03 = false;
                        c62r.A01 = false;
                        c62r.A00 = "";
                        C273418w.A0C(((D4K) notesCreationFragment.A0Y.getValue()).A00).markerEnd(91363306, (short) 2);
                        C0K4 c0k4 = notesCreationFragment.A0X;
                        C81443qI c81443qI = (C81443qI) c0k4.getValue();
                        C2KO c2ko = C2KO.A0l;
                        EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A1h;
                        FbUserSession fbUserSession2 = notesCreationFragment.A05;
                        str2 = "fbUserSession";
                        if (fbUserSession2 != null) {
                            Long lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession2).A00);
                            Long l = notesCreationFragment.A0J;
                            MusicData musicData2 = notesCreationFragment.A0F;
                            String str8 = null;
                            C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qI, lA0c, l, musicData2 != null ? Long.valueOf(musicData2.A01) : null, null);
                            if (notesCreationFragment.A08 != null) {
                                noteTypeEnum = NoteTypeEnum.A02;
                            } else if (!notesCreationFragment.A0M.isEmpty()) {
                                noteTypeEnum = NoteTypeEnum.A03;
                            } else if (notesCreationFragment.A0F != null) {
                                String str9 = notesCreationFragment.A0L;
                                noteTypeEnum = (str9 == null || str9.length() == 0) ? NoteTypeEnum.A05 : NoteTypeEnum.A04;
                            } else {
                                noteTypeEnum = NoteTypeEnum.A07;
                            }
                            if (noteTypeEnum == NoteTypeEnum.A05) {
                                MusicData musicData3 = notesCreationFragment.A0F;
                                if (musicData3 != null) {
                                    str8 = musicData3.A0C;
                                }
                                strA0b = C0CQ.A02(AbstractC10760Rg.A0x("\u1f3b5 ", str8, " \u00b7 ", musicData3 != null ? musicData3.A0B : null), 60);
                            } else {
                                strA0b = noteTypeEnum == NoteTypeEnum.A02 ? null : noteTypeEnum == NoteTypeEnum.A03 ? AbstractC12100Xa.A0b("", "", "", notesCreationFragment.A0M, null, -1) : notesCreationFragment.A0L;
                            }
                            String str10 = ((C81443qI) c0k4.getValue()).A02;
                            if (str10 != null) {
                                C62R c62r2 = (C62R) c0m4.get();
                                if (notesCreationFragment.A05 != null) {
                                    C273418w.A0C(c62r2.A04).markerAnnotate(913375233, "session_id", str10);
                                    notesSettingsCreationController = notesCreationFragment.A0G;
                                    str = "notesSettingsCreationController";
                                    if (notesSettingsCreationController != null) {
                                        NotesAudienceControlType notesAudienceControlTypeA012 = ((C126815yE) C273418w.A0D(notesSettingsCreationController.A07)).A01();
                                        NotesSettingsCreationController notesSettingsCreationController4 = notesCreationFragment.A0G;
                                        if (notesSettingsCreationController4 != null) {
                                            NotesAudienceListType notesAudienceListTypeA02 = notesSettingsCreationController4.A02();
                                            C62R c62r3 = (C62R) c0m4.get();
                                            if (notesCreationFragment.A05 != null) {
                                                C273418w.A0C(c62r3.A04).markerAnnotate(913375233, "note_type", noteTypeEnum.value);
                                                C273418w.A0C(((C62R) c0m4.get()).A04).markerAnnotate(913375233, "audience_type", notesAudienceControlTypeA012.value);
                                                C62R c62r4 = (C62R) c0m4.get();
                                                String str11 = strA0b;
                                                if (strA0b == null) {
                                                    str11 = "";
                                                }
                                                c62r4.A00 = str11;
                                                NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
                                                str2 = "mentionsController";
                                                if (notesMentionsController != null) {
                                                    String strA0e = notesCreationFragment.A0L;
                                                    MusicData musicData4 = notesCreationFragment.A0F;
                                                    if (noteTypeEnum.ordinal() == 1) {
                                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                                        sbA0k.append("\u1f3b5 ");
                                                        sbA0k.append(musicData4 != null ? musicData4.A0C : null);
                                                        sbA0k.append('\n');
                                                        sbA0k.append(musicData4 != null ? musicData4.A0B : null);
                                                        sbA0k.append('\n');
                                                        strA0e = AnonymousClass001.A0e(strA0e, sbA0k);
                                                    }
                                                    List listA0m = AbstractC12100Xa.A0m(notesMentionsController.A03);
                                                    AbstractC272018e.A05(148102);
                                                    String str12 = notesCreationFragment.A0L;
                                                    if (str12 == null) {
                                                        str12 = "";
                                                    }
                                                    MusicData musicData5 = notesCreationFragment.A0F;
                                                    long j3 = musicData5 != null ? musicData5.A01 : 0L;
                                                    Long l2 = notesCreationFragment.A0K;
                                                    long jLongValue = l2 != null ? l2.longValue() : 0L;
                                                    GIFMetadata gIFMetadata = notesCreationFragment.A08;
                                                    String strValueOf = String.valueOf(gIFMetadata != null ? gIFMetadata.A00().get("gif_url") : null);
                                                    Note note = notesCreationFragment.A09;
                                                    if (note == null) {
                                                        note = null;
                                                    }
                                                    C0K4 c0k42 = notesCreationFragment.A0Z;
                                                    NotesSavedDraft notesSavedDraft = ((C81453qJ) c0k42.getValue()).A00;
                                                    C1DG c1dg = Capabilities.A01;
                                                    Capabilities capabilitiesA01 = Capabilities.A02;
                                                    if (note != null) {
                                                        capabilitiesA01 = C1DG.A01(capabilitiesA01, c1dg.A02(2));
                                                        if (str12.equals(note.A0M) && j3 == note.A02 && jLongValue == note.A08) {
                                                            GIFMetadata gIFMetadata2 = note.A0A;
                                                            if (!C24750yX.areEqual(strValueOf, String.valueOf(gIFMetadata2 != null ? gIFMetadata2.A00().get("gif_url") : null))) {
                                                            }
                                                        } else {
                                                            capabilitiesA01 = C1DG.A01(capabilitiesA01, c1dg.A02(3));
                                                        }
                                                    }
                                                    if (notesSavedDraft != null) {
                                                        MusicNoteDraftMetadata musicNoteDraftMetadata = notesSavedDraft.A02;
                                                        long j4 = 0;
                                                        if (musicNoteDraftMetadata == null || (musicData = musicNoteDraftMetadata.A02) == null) {
                                                            j = 0;
                                                            if (musicNoteDraftMetadata != null) {
                                                            }
                                                            if (C24750yX.areEqual(notesSavedDraft.A03, str12)) {
                                                                GIFMetadata gIFMetadata3 = notesSavedDraft.A01;
                                                                if (C24750yX.areEqual(String.valueOf(gIFMetadata3 != null ? gIFMetadata3.A00().get("gif_url") : null), strValueOf) && j == j3) {
                                                                    i = 4;
                                                                    if (j4 != jLongValue) {
                                                                    }
                                                                    capabilitiesA01 = C1DG.A01(capabilitiesA01, c1dg.A02(i));
                                                                }
                                                            } else {
                                                                i = 5;
                                                                capabilitiesA01 = C1DG.A01(capabilitiesA01, c1dg.A02(i));
                                                            }
                                                        } else {
                                                            j = musicData.A01;
                                                        }
                                                        j4 = musicNoteDraftMetadata.A00;
                                                        if (C24750yX.areEqual(notesSavedDraft.A03, str12)) {
                                                        }
                                                    }
                                                    if (notesCreationFragment.A0C != null) {
                                                        long j5 = r0.A02.A00 * 3600000;
                                                        MusicData musicData6 = notesCreationFragment.A0F;
                                                        if (musicData6 != null) {
                                                            lValueOf = Long.valueOf(musicData6.A01);
                                                            str3 = musicData6.A05;
                                                            boolValueOf = Boolean.valueOf(musicData6.A0F);
                                                            str4 = musicData6.A0C;
                                                            str5 = musicData6.A0B;
                                                            str6 = musicData6.A0A;
                                                        } else {
                                                            lValueOf = null;
                                                            str3 = null;
                                                            boolValueOf = null;
                                                            str4 = null;
                                                            str5 = null;
                                                            str6 = null;
                                                        }
                                                        Long l3 = notesCreationFragment.A0K;
                                                        String str13 = musicData6 != null ? musicData6.A07 : null;
                                                        Integer numValueOf = notesAudienceListTypeA02 != null ? Integer.valueOf(notesAudienceListTypeA02.value) : null;
                                                        boolean zA1S = AnonymousClass001.A1S(notesCreationFragment.A0D);
                                                        GIFMetadata gIFMetadata4 = notesCreationFragment.A08;
                                                        BT2 bt2 = notesCreationFragment.A06;
                                                        if (bt2 != null) {
                                                            lValueOf2 = Long.valueOf(bt2.A00);
                                                            notePresentation = (NotePresentation) bt2.A01;
                                                        } else {
                                                            lValueOf2 = null;
                                                            notePresentation = null;
                                                        }
                                                        NotesSettingsCreationController notesSettingsCreationController5 = notesCreationFragment.A0G;
                                                        if (notesSettingsCreationController5 != null) {
                                                            List list = notesSettingsCreationController5.A08;
                                                            C24750yX.A0G(capabilitiesA01, 19);
                                                            C31740Erf c31740Erf = new C31740Erf();
                                                            c31740Erf.A0F = strA0b;
                                                            c31740Erf.A00 = j5;
                                                            c31740Erf.A02 = noteTypeEnum;
                                                            c31740Erf.A07 = lValueOf;
                                                            c31740Erf.A0A = str3;
                                                            c31740Erf.A05 = boolValueOf;
                                                            c31740Erf.A0E = str4;
                                                            c31740Erf.A0C = str5;
                                                            c31740Erf.A0D = str6;
                                                            c31740Erf.A09 = l3;
                                                            c31740Erf.A0B = str13;
                                                            c31740Erf.A06 = numValueOf;
                                                            c31740Erf.A0I = zA1S;
                                                            c31740Erf.A0H = listA0m;
                                                            c31740Erf.A01 = gIFMetadata4;
                                                            c31740Erf.A08 = lValueOf2;
                                                            c31740Erf.A03 = notePresentation;
                                                            c31740Erf.A0G = list;
                                                            c31740Erf.A04 = capabilitiesA01;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            AbstractC42681u7.A02(null, new C0221x57808605(CoroutineExceptionHandler.Key), new NotesCreationFragment$createNote$2(noteTypeEnum, c31740Erf, notesAudienceControlTypeA012, notesCreationFragment, str10, strA0e, listA0m, null), AbstractC93754aD.A10(), 2);
                                                            notesCreationFragment.getParentFragmentManager().A1P("creation_result_key", C18N.A0G());
                                                            if (notesCreationFragment.A09 == null) {
                                                                C81453qJ c81453qJ = (C81453qJ) c0k42.getValue();
                                                                C81453qJ.A00(c81453qJ);
                                                                c81453qJ.A01 = true;
                                                            }
                                                            NotesCreationFragment.A0D(notesCreationFragment);
                                                            C62R c62r5 = (C62R) c0m4.get();
                                                            c62r5.A02 = true;
                                                            C273418w.A0C(c62r5.A04).markerPoint(913375233, "creation_screen_closed");
                                                            C1BN.A09();
                                                            C62R.A00(c62r5);
                                                            return;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                notesSettingsCreationController = notesCreationFragment.A0G;
                                str = "notesSettingsCreationController";
                                if (notesSettingsCreationController != null) {
                                }
                            }
                        }
                        C24750yX.A0O(str2);
                    }
                }
                throw C0RU.createAndThrow();
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EBA
    public void CZH(String str) {
        NotesCreationFragment notesCreationFragment = this.A01;
        if (notesCreationFragment.A0O) {
            notesCreationFragment.A0O = false;
        } else {
            NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
            if (notesCreationScreenInfoManager == null) {
                C24750yX.A0O("notesCreationScreenInfoManager");
                throw C0RU.createAndThrow();
            }
            notesCreationScreenInfoManager.A02();
        }
        notesCreationFragment.A0L = str;
        BSc bSc = this.A00;
        if (!bSc.A09 || str.length() <= 0) {
            return;
        }
        NotesCreationFragment.A06(BSc.A00(null, bSc, null, 1983, false, false, false, false), notesCreationFragment);
    }

    @Override // p000X.EBA
    public void CZR(int i, int i2) {
        NotesCreationFragment notesCreationFragment = this.A01;
        DEc dEc = notesCreationFragment.A0H;
        if (dEc == null) {
            C24750yX.A0O("textWatcher");
            throw C0RU.createAndThrow();
        }
        String str = notesCreationFragment.A0L;
        AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C29024Dlm(dEc, str, null, i, i2, 3), dEc.A07, 2);
    }

    @Override // p000X.EBA
    public void Cd6(String str, String str2) throws NumberFormatException {
        String str3;
        C24750yX.A0G(str2, 1);
        NotesCreationFragment notesCreationFragment = this.A01;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
        if (notesMentionsController == null) {
            str3 = "mentionsController";
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
                C57162hE c57162hE = notesCreationFragment.A0T;
                C22663ApP c22663ApPA01 = C22663ApP.A01(notesCreationFragment, 36);
                C24750yX.A0G(c57162hE, 1);
                C03R c03r = notesMentionsController.A04;
                if (c03r != null) {
                    int iA04 = AbstractC22357AkI.A04(c03r);
                    int i = iA04 + 1;
                    int length = (((String) c03r.second).length() + i) - 1;
                    MentionData mentionData = new MentionData(str, str2, iA04);
                    List list = notesMentionsController.A03;
                    list.add(mentionData);
                    c22663ApPA01.invoke(list);
                    String strA0M = AbstractC10760Rg.A0M(AbstractC93734aB.A18(str2, 1), ' ');
                    C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6A0O, -122250828, c57162hE);
                    if (eventTrigger != null) {
                        C207609tD c207609tD = new C207609tD();
                        c207609tD.A02 = strA0M;
                        c207609tD.A01 = i;
                        c207609tD.A00 = length;
                        c207609tD.A03 = true;
                        AbstractC22352AkD.A1J(eventTrigger, c207609tD);
                    }
                    int length2 = i + strA0M.length();
                    C169037vG.A0B(c41681s6A0O, c57162hE, 0, 0);
                    C169037vG.A0B(c41681s6A0O, c57162hE, length2, length2);
                    return;
                }
                return;
            }
            str3 = "lithoView";
        }
        C24750yX.A0O(str3);
        throw C0RU.createAndThrow();
    }
}
