package com.facebook.presence.note.p096ui.creation;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.presence.api.model.GIFMetadata;
import com.facebook.presence.api.model.LightweightInteractions;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.draft.MusicNoteDraftMetadata;
import com.facebook.presence.note.draft.NotesSavedDraft;
import com.facebook.presence.note.mentions.NotesMentionsController;
import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.MusicPickerBottomSheetFragment;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.p096ui.nux.controller.NotesNuxController;
import com.facebook.presence.note.p096ui.shared.C0228x2d3df25e;
import com.facebook.presence.note.p096ui.shared.NotesCreationScreenInfoManager;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.p095ui.NotesSettingsCreationController;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC18180ln;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC22363AkO;
import p000X.AbstractC26549CfX;
import p000X.AbstractC26551CfZ;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC44921yC;
import p000X.AbstractC56632gB;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass209;
import p000X.B52;
import p000X.BSc;
import p000X.BT2;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CQ;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C1071551n;
import p000X.C126815yE;
import p000X.C169037vG;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C22471AmB;
import p000X.C22663ApP;
import p000X.C22689App;
import p000X.C23061AwO;
import p000X.C23943BRu;
import p000X.C24750yX;
import p000X.C25228Bsf;
import p000X.C27184CqF;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27421Cun;
import p000X.C27423Cuq;
import p000X.C27587Cy8;
import p000X.C28061Ce;
import p000X.C28995Dkl;
import p000X.C28997Dkn;
import p000X.C29057DmO;
import p000X.C29496DtZ;
import p000X.C29517Dtu;
import p000X.C29542DuL;
import p000X.C29543DuM;
import p000X.C29544DuN;
import p000X.C29545DuO;
import p000X.C29685Dwe;
import p000X.C2KO;
import p000X.C30006E4v;
import p000X.C30008E4x;
import p000X.C33331bj;
import p000X.C34911ev;
import p000X.C35791gc;
import p000X.C47R;
import p000X.C4AH;
import p000X.C57162hE;
import p000X.C62082rd;
import p000X.C81443qI;
import p000X.C81453qJ;
import p000X.CJB;
import p000X.CJC;
import p000X.CLO;
import p000X.D4K;
import p000X.DDC;
import p000X.DDE;
import p000X.DDF;
import p000X.DEU;
import p000X.DEc;
import p000X.DG6;
import p000X.DUO;
import p000X.E8Z;
import p000X.EB7;
import p000X.EnumC131656Hr;
import p000X.EnumC81683qh;
import p000X.EnumC81693qi;
import p000X.HTL;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC875145m;
import p000X.InterfaceC880948m;
import p000X.RunnableC28656Def;
import p000X.RunnableC28657Deg;
import p000X.RunnableC28768DgT;
import p000X.RunnableC28769DgU;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NotesCreationFragment extends C62082rd implements C4AH, E8Z {
    public static final C27423Cuq A0f = new C27423Cuq();
    public Context A00;
    public InputMethodManager A01;
    public EnumC81693qi A02;
    public EnumC131656Hr A03;
    public EnumC81683qh A04;
    public FbUserSession A05;
    public BT2 A06;
    public LithoView A07;
    public GIFMetadata A08;
    public Note A09;
    public NotesSavedDraft A0A;
    public NotesMentionsController A0B;
    public BSc A0C;
    public LyricsEntry A0D;
    public MusicData A0E;
    public MusicData A0F;
    public NotesSettingsCreationController A0G;
    public DEc A0H;
    public NotesCreationScreenInfoManager A0I;
    public Long A0J;
    public Long A0K;
    public String A0L;
    public boolean A0N;
    public boolean A0O;
    public InterfaceC875145m A0P;
    public C126815yE A0Q;
    public Boolean A0R;
    public final C273418w A0S;
    public final C0K4 A0U;
    public final C0K4 A0V;
    public final C0K4 A0W;
    public final C0K4 A0X;
    public final C0K4 A0Y;
    public final C0K4 A0Z;
    public final C0K4 A0a;
    public final C0K4 A0b;
    public final C0K4 A0c;
    public final C0K4 A0d;
    public final C0K4 A0e;
    public List A0M = C17700kr.A00;
    public final C57162hE A0T = AbstractC22352AkD.A0Q();

    public NotesCreationFragment() {
        Integer num = C0RG.A0C;
        this.A0c = C29685Dwe.A00(num, this, 47);
        this.A0W = AnonymousClass016.A00(num, C29543DuM.A00);
        this.A0V = C29685Dwe.A00(num, this, 43);
        this.A0U = AnonymousClass016.A00(num, C29542DuL.A00);
        this.A0d = C29685Dwe.A00(num, this, 48);
        this.A0X = C29685Dwe.A00(num, this, 44);
        this.A0Y = AnonymousClass016.A00(num, C29544DuN.A00);
        this.A0a = AnonymousClass016.A00(num, C29545DuO.A00);
        this.A0S = C273518x.A00(83214);
        this.A0e = C29685Dwe.A00(num, this, 49);
        this.A0b = C29685Dwe.A00(num, this, 46);
        this.A0Z = C29685Dwe.A00(num, this, 45);
    }

    private final MigColorScheme A01() {
        Context context = this.A00;
        if (context != null) {
            return AbstractC22354AkF.A0h(context, 66203);
        }
        C24750yX.A0O("context");
        throw C0RU.createAndThrow();
    }

    private final NotesSavedDraft A02() {
        MusicNoteDraftMetadata musicNoteDraftMetadata;
        C81453qJ c81453qJ = (C81453qJ) this.A0Z.getValue();
        String str = this.A0L;
        GIFMetadata gIFMetadata = this.A08;
        MusicData musicData = this.A0F;
        long jA0A = AbstractC93754aD.A0A(this.A0K);
        LyricsEntry lyricsEntry = this.A0D;
        NotesMentionsController notesMentionsController = this.A0B;
        if (notesMentionsController == null) {
            C24750yX.A0O("mentionsController");
            throw C0RU.createAndThrow();
        }
        List listA0m = AbstractC12100Xa.A0m(notesMentionsController.A03);
        C47R[] c47rArr = NotesSavedDraft.A05;
        long jA00 = C273418w.A00(c81453qJ.A03);
        if (musicData != null) {
            musicNoteDraftMetadata = new MusicNoteDraftMetadata();
            musicNoteDraftMetadata.A02 = musicData;
            musicNoteDraftMetadata.A00 = jA0A;
            musicNoteDraftMetadata.A01 = lyricsEntry;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            musicNoteDraftMetadata = null;
        }
        NotesSavedDraft notesSavedDraft = new NotesSavedDraft();
        notesSavedDraft.A00 = jA00;
        notesSavedDraft.A03 = str;
        notesSavedDraft.A01 = gIFMetadata;
        notesSavedDraft.A02 = musicNoteDraftMetadata;
        notesSavedDraft.A04 = listA0m;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return notesSavedDraft;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x007f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(NotesAudienceControlType notesAudienceControlType, NotesCreationFragment notesCreationFragment, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        String str;
        if (C28997Dkn.A00(9, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(notesCreationFragment, interfaceC09350Kg, 9);
            }
        }
        Object obj = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            notesCreationFragment.A0a.getValue();
            if (notesCreationFragment.A05 == null) {
                str = "fbUserSession";
            } else {
                if (!C18N.A1X(C1CO.A03(), 72340576553932313L)) {
                    c28997Dkn.A00 = 3;
                    if (A04(notesCreationFragment, list, c28997Dkn) == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                NotesCreationScreenInfoManager notesCreationScreenInfoManager = notesCreationFragment.A0I;
                if (notesCreationScreenInfoManager == null) {
                    str = "notesCreationScreenInfoManager";
                } else {
                    c28997Dkn.A01 = notesCreationFragment;
                    c28997Dkn.A02 = list;
                    c28997Dkn.A00 = 1;
                    if (notesAudienceControlType != null) {
                        notesCreationScreenInfoManager.A03.A02(notesAudienceControlType);
                    } else {
                        C126815yE c126815yE = notesCreationScreenInfoManager.A03;
                        C28061Ce c28061Ce = C126815yE.A05;
                        if (!C273418w.A0B(c126815yE.A01).BRj(AbstractC22356AkH.A0a(C28061Ce.A01, C126815yE.A04, c126815yE.A00))) {
                            notesCreationScreenInfoManager.A03(NotesAudienceControlType.A04);
                        }
                    }
                    c28997Dkn.A01 = notesCreationFragment;
                    c28997Dkn.A02 = null;
                    c28997Dkn.A00 = 2;
                    if (A04(notesCreationFragment, list, c28997Dkn) == c0ay) {
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i2 == 1) {
            list = (List) c28997Dkn.A02;
            notesCreationFragment = (NotesCreationFragment) c28997Dkn.A01;
            C0AX.A01(obj);
            c28997Dkn.A01 = notesCreationFragment;
            c28997Dkn.A02 = null;
            c28997Dkn.A00 = 2;
            if (A04(notesCreationFragment, list, c28997Dkn) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            }
            notesCreationFragment = (NotesCreationFragment) c28997Dkn.A01;
            C0AX.A01(obj);
        }
        A0F(notesCreationFragment);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(NotesCreationFragment notesCreationFragment, List list, InterfaceC09350Kg interfaceC09350Kg) {
        C28995Dkl c28995Dkl;
        boolean z;
        NotesCreationFragment notesCreationFragment2 = notesCreationFragment;
        if (C28995Dkl.A00(42, interfaceC09350Kg)) {
            c28995Dkl = (C28995Dkl) interfaceC09350Kg;
            int i = c28995Dkl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28995Dkl.A00 = i - Integer.MIN_VALUE;
            } else {
                c28995Dkl = new C28995Dkl(notesCreationFragment, interfaceC09350Kg, 42);
            }
        }
        Object objA01 = c28995Dkl.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c28995Dkl.A00;
        if (i2 == 0) {
            C0AX.A01(objA01);
            if (notesCreationFragment.A09 == null) {
                NotesNuxController notesNuxController = (NotesNuxController) notesCreationFragment.A0b.getValue();
                CJB cjb = CJB.A03;
                C22663ApP c22663ApPA01 = C22663ApP.A01(notesCreationFragment, 35);
                c28995Dkl.A01 = notesCreationFragment2;
                c28995Dkl.A00 = 1;
                objA01 = notesNuxController.A01(notesCreationFragment2, cjb, list, c28995Dkl, c22663ApPA01);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            }
            String str = "viewDataModel";
            if (z) {
                A0E(notesCreationFragment2);
                BSc bSc = notesCreationFragment2.A0C;
                if (bSc != null) {
                    A06(BSc.A00(null, bSc, null, 1023, false, false, false, true), notesCreationFragment2);
                    return C0Es.A00;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            BSc bSc2 = notesCreationFragment2.A0C;
            if (bSc2 != null) {
                if (!bSc2.A09 && !bSc2.A0A) {
                    InputMethodManager inputMethodManager = notesCreationFragment2.A01;
                    if (inputMethodManager == null) {
                        str = "inputMethodManager";
                    } else {
                        LithoView lithoView = notesCreationFragment2.A07;
                        if (lithoView == null) {
                            str = "lithoView";
                        } else {
                            inputMethodManager.hideSoftInputFromWindow(lithoView.getWindowToken(), 0);
                        }
                    }
                }
                return C0Es.A00;
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        notesCreationFragment2 = (NotesCreationFragment) c28995Dkl.A01;
        C0AX.A01(objA01);
        z = AnonymousClass001.A1U(objA01);
        String str2 = "viewDataModel";
        if (z) {
        }
    }

    private final void A05() {
        String str = this.A0L;
        if (str == null || str.length() == 0) {
            return;
        }
        LithoView lithoView = this.A07;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        lithoView.post(new RunnableC28657Deg(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0089 A[PHI: r4
      0x0089: PHI (r4v2 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:70:0x0083, B:72:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(BSc bSc, NotesCreationFragment notesCreationFragment) {
        String str;
        boolean z;
        notesCreationFragment.A0C = bSc;
        if (notesCreationFragment.A0H == null) {
            notesCreationFragment.A0L(true);
        }
        DEc dEc = notesCreationFragment.A0H;
        if (dEc != null) {
            dEc.A01 = new C27587Cy8(bSc, notesCreationFragment);
            DUO duo = new DUO(bSc, notesCreationFragment);
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                FbUserSession fbUserSession = notesCreationFragment.A05;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    MigColorScheme migColorSchemeA01 = notesCreationFragment.A01();
                    LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(notesCreationFragment);
                    MusicData musicData = notesCreationFragment.A0F;
                    LyricsEntry lyricsEntry = notesCreationFragment.A0D;
                    GIFMetadata gIFMetadata = notesCreationFragment.A08;
                    List list = notesCreationFragment.A0M;
                    boolean z2 = notesCreationFragment.A0N;
                    String str2 = notesCreationFragment.A0L;
                    String str3 = str2;
                    if (str2 == null) {
                        str2 = "";
                    }
                    EnumC81683qh enumC81683qh = notesCreationFragment.A04;
                    str = "entrypoint";
                    if (enumC81683qh != null) {
                        EnumC81683qh enumC81683qh2 = EnumC81683qh.RESHARE;
                        if (enumC81683qh != enumC81683qh2) {
                            NotesSavedDraft notesSavedDraft = notesCreationFragment.A0A;
                            str3 = notesSavedDraft != null ? notesSavedDraft.A03 : null;
                        }
                        C57162hE c57162hE = notesCreationFragment.A0T;
                        DEU deu = (DEU) notesCreationFragment.A0e.getValue();
                        DEc dEc2 = notesCreationFragment.A0H;
                        if (dEc2 != null) {
                            C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment);
                            EnumC81683qh enumC81683qh3 = notesCreationFragment.A04;
                            if (enumC81683qh3 != null) {
                                boolean z3 = true;
                                if (enumC81683qh3 != EnumC81683qh.NOTE_CONSUMPTION_MIMICRY) {
                                    z3 = false;
                                    z = enumC81683qh3 == enumC81683qh2;
                                }
                                EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                                EnumC81693qi enumC81693qi = notesCreationFragment.A02;
                                C18O.A1N(migColorSchemeA01, 2, bSc);
                                C24750yX.A0G(list, 9);
                                AbstractC165617oR.A1X(c57162hE, 14, deu);
                                C24750yX.A0G(c81443qIA0a, 18);
                                C25228Bsf c25228Bsf = new C25228Bsf();
                                c25228Bsf.A07 = fbUserSession;
                                c25228Bsf.A09 = migColorSchemeA01;
                                c25228Bsf.A04 = lifecycleCoroutineScopeA0E;
                                c25228Bsf.A0F = duo;
                                c25228Bsf.A0C = bSc;
                                c25228Bsf.A0E = musicData;
                                c25228Bsf.A0D = lyricsEntry;
                                c25228Bsf.A0A = gIFMetadata;
                                c25228Bsf.A0I = list;
                                c25228Bsf.A0K = z2;
                                c25228Bsf.A01 = 60;
                                c25228Bsf.A0H = str2;
                                c25228Bsf.A0G = str3;
                                c25228Bsf.A08 = c57162hE;
                                c25228Bsf.A02 = deu;
                                c25228Bsf.A03 = dEc2;
                                c25228Bsf.A0L = z3;
                                c25228Bsf.A0B = c81443qIA0a;
                                c25228Bsf.A00 = 1.0f;
                                c25228Bsf.A0J = z;
                                c25228Bsf.A06 = enumC131656Hr;
                                c25228Bsf.A05 = enumC81693qi;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c25228Bsf);
                                return;
                            }
                        }
                        C24750yX.A0O("textWatcher");
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("textWatcher");
        }
        throw C0RU.createAndThrow();
    }

    private final void A07(LyricsEntry lyricsEntry) {
        A0C(this);
        LithoView lithoView = this.A07;
        String str = "lithoView";
        if (lithoView != null) {
            C169037vG.A0D(lithoView.A0A, this.A0T, "");
            this.A0L = C0CQ.A02(lyricsEntry.A02, MapboxConstants.ANIMATION_DURATION);
            InputMethodManager inputMethodManager = this.A01;
            if (inputMethodManager == null) {
                str = "inputMethodManager";
            } else {
                LithoView lithoView2 = this.A07;
                if (lithoView2 != null) {
                    AbstractC22359AkK.A1A(lithoView2, inputMethodManager);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(LyricsEntry lyricsEntry, MusicData musicData, NotesCreationFragment notesCreationFragment, long j) {
        String str;
        notesCreationFragment.A0F = musicData;
        notesCreationFragment.A0K = Long.valueOf(j);
        notesCreationFragment.A0D = lyricsEntry;
        if (lyricsEntry != null) {
            notesCreationFragment.A07(lyricsEntry);
        }
        DEc dEc = notesCreationFragment.A0H;
        if (dEc == null) {
            str = "textWatcher";
        } else {
            dEc.A05 = false;
            DEc.A00(dEc.A00, dEc);
            BSc bSc = notesCreationFragment.A0C;
            if (bSc != null) {
                A06(BSc.A00(null, bSc, null, 1983, false, false, false, false), notesCreationFragment);
                return;
            }
            str = "viewDataModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A09(LyricsEntry lyricsEntry, MusicData musicData, NotesCreationFragment notesCreationFragment, Long l, boolean z) {
        String str;
        if (musicData == null || l == null) {
            return;
        }
        InputMethodManager inputMethodManager = notesCreationFragment.A01;
        if (inputMethodManager == null) {
            str = "inputMethodManager";
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                AbstractC22359AkK.A1A(lithoView, inputMethodManager);
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                EnumC81693qi enumC81693qi = notesCreationFragment.A02;
                C30008E4x c30008E4x = C30008E4x.A00;
                AbstractC93734aB.A1F(16421).execute(new RunnableC28768DgT(AbstractC26551CfZ.A00(enumC81693qi, enumC131656Hr, lyricsEntry, musicData, C0RG.A01, l, C29517Dtu.A00, c30008E4x, LocationComponentOptions.STALE_STATE_DELAY_MS, true, z), notesCreationFragment));
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0A(NotesCreationFragment notesCreationFragment) {
        FbUserSession fbUserSession = notesCreationFragment.A05;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            C27184CqF c27184CqF = (C27184CqF) C1C7.A02(null, fbUserSession, 83217);
            FbUserSession fbUserSession2 = notesCreationFragment.A05;
            if (fbUserSession2 != null) {
                String str2 = ((FbUserSessionImpl) fbUserSession2).A02;
                ReentrantReadWriteLock.ReadLock lock = c27184CqF.A01.readLock();
                lock.lock();
                try {
                    NotePrompt notePrompt = (NotePrompt) c27184CqF.A00.get(str2);
                    if (notePrompt != null) {
                        notesCreationFragment.A0U.getValue();
                        Context context = notesCreationFragment.A00;
                        if (context == null) {
                            str = "context";
                        } else {
                            MigColorScheme migColorSchemeA01 = notesCreationFragment.A01();
                            C24750yX.A0I(context, migColorSchemeA01);
                            C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA01);
                            c23061AwO.A0M(2132029239);
                            c23061AwO.A05(2132029238);
                            c23061AwO.A0B(DDC.A00, 2132029293);
                            DDE.A01(c23061AwO, notePrompt, notesCreationFragment, 31, 2132029205);
                            AbstractC22355AkG.A17(c23061AwO);
                        }
                    } else {
                        A0K(notesCreationFragment);
                    }
                    C81443qI c81443qIA0a = AbstractC22355AkG.A0a(notesCreationFragment);
                    C2KO c2ko = C2KO.A0k;
                    EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                    EnumC81693qi enumC81693qi = EnumC81693qi.A0A;
                    FbUserSession fbUserSession3 = notesCreationFragment.A05;
                    if (fbUserSession3 != null) {
                        C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qIA0a, C18O.A0c(((FbUserSessionImpl) fbUserSession3).A00), notesCreationFragment.A0J, null, null);
                        return;
                    }
                } finally {
                    lock.unlock();
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0B(NotesCreationFragment notesCreationFragment) {
        String str;
        notesCreationFragment.A0F = null;
        notesCreationFragment.A08 = null;
        notesCreationFragment.A0M = C17700kr.A00;
        if (notesCreationFragment.A0D != null) {
            notesCreationFragment.A0D = null;
            notesCreationFragment.A0L = "";
        }
        notesCreationFragment.A0K = null;
        if (notesCreationFragment.A0N) {
            notesCreationFragment.A0N = false;
            notesCreationFragment.A0L(true);
        }
        DEc dEc = notesCreationFragment.A0H;
        if (dEc == null) {
            str = "textWatcher";
        } else {
            dEc.A05 = true;
            DEc.A00(dEc.A00, dEc);
            BSc bSc = notesCreationFragment.A0C;
            if (bSc != null) {
                A06(BSc.A00(null, bSc, null, 2031, false, false, false, false), notesCreationFragment);
                return;
            }
            str = "viewDataModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0C(NotesCreationFragment notesCreationFragment) {
        String str;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
        if (notesMentionsController == null) {
            str = "mentionsController";
        } else {
            List list = notesMentionsController.A03;
            if (list.isEmpty()) {
                return;
            }
            list.clear();
            DEc dEc = notesCreationFragment.A0H;
            if (dEc != null) {
                C17700kr c17700kr = C17700kr.A00;
                dEc.A01(c17700kr);
                DEU deu = (DEU) notesCreationFragment.A0e.getValue();
                C24750yX.A0G(c17700kr, 0);
                List list2 = deu.A00;
                list2.clear();
                list2.addAll(c17700kr);
                return;
            }
            str = "textWatcher";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0D(NotesCreationFragment notesCreationFragment) {
        String str;
        InputMethodManager inputMethodManager = notesCreationFragment.A01;
        if (inputMethodManager == null) {
            str = "inputMethodManager";
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                AbstractC22359AkK.A1A(lithoView, inputMethodManager);
                C81443qI.A00(AbstractC22355AkG.A0a(notesCreationFragment)).A08();
                InterfaceC875145m interfaceC875145m = notesCreationFragment.A0P;
                str = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    InterfaceC875145m interfaceC875145m2 = notesCreationFragment.A0P;
                    if (interfaceC875145m2 != null) {
                        interfaceC875145m2.Coh("NotesCreationFragment");
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0E(NotesCreationFragment notesCreationFragment) {
        LithoView lithoView = notesCreationFragment.A07;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C169037vG.A0A(lithoView.A0A, notesCreationFragment.A0T);
    }

    public static final void A0F(NotesCreationFragment notesCreationFragment) {
        AbstractC42681u7.A02(null, new C0223x16684b93(CoroutineExceptionHandler.Key, notesCreationFragment), new C22689App(notesCreationFragment, null, 19), LifecycleOwnerKt.getLifecycleScope(notesCreationFragment), 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0G(NotesCreationFragment notesCreationFragment) {
        Long lValueOf;
        C0K4 c0k4;
        Object value;
        C23061AwO c23061AwO;
        int i;
        int i2;
        String str;
        FbUserSession fbUserSession;
        if (notesCreationFragment.A09 == null && !notesCreationFragment.A0N) {
            C0K4 c0k42 = notesCreationFragment.A0Z;
            boolean zA02 = ((C81453qJ) c0k42.getValue()).A02(notesCreationFragment.A02(), false);
            notesCreationFragment.A0a.getValue();
            if (notesCreationFragment.A05 == null) {
                str = "fbUserSession";
            } else {
                int iA00 = C35791gc.A00(zA02);
                if (iA00 == AbstractC26549CfX.A00(C0RG.A01)) {
                    NotesSavedDraft notesSavedDraftA02 = notesCreationFragment.A02();
                    boolean zA022 = ((C81453qJ) c0k42.getValue()).A02(notesSavedDraftA02, true);
                    str = "fbUserSession";
                    C0K4 c0k43 = notesCreationFragment.A0X;
                    C81443qI c81443qI = (C81443qI) c0k43.getValue();
                    if (zA022) {
                        C2KO c2ko = C2KO.A0k;
                        EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                        EnumC81693qi enumC81693qi = EnumC81693qi.A1Z;
                        FbUserSession fbUserSession2 = notesCreationFragment.A05;
                        if (fbUserSession2 != null) {
                            Long lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession2).A00);
                            MusicData musicData = notesCreationFragment.A0F;
                            C81443qI.A04(enumC81693qi, notesCreationFragment.A02, enumC131656Hr, c2ko, c81443qI, lA0c, null, musicData != null ? Long.valueOf(musicData.A01) : null, null);
                            C81453qJ c81453qJ = (C81453qJ) c0k42.getValue();
                            Context context = notesCreationFragment.A00;
                            if (context == null) {
                                str = "context";
                            } else {
                                c81453qJ.A01(context, notesSavedDraftA02, true);
                                ((C81443qI) c0k43.getValue()).A06();
                                D4K.A00(notesCreationFragment);
                            }
                        }
                    } else {
                        C2KO c2ko2 = C2KO.A0l;
                        EnumC131656Hr enumC131656Hr2 = notesCreationFragment.A03;
                        EnumC81693qi enumC81693qi2 = EnumC81693qi.A0Q;
                        FbUserSession fbUserSession3 = notesCreationFragment.A05;
                        if (fbUserSession3 != null) {
                            Long lA0c2 = C18O.A0c(((FbUserSessionImpl) fbUserSession3).A00);
                            MusicData musicData2 = notesCreationFragment.A0F;
                            C81443qI.A04(enumC81693qi2, notesCreationFragment.A02, enumC131656Hr2, c2ko2, c81443qI, lA0c2, null, musicData2 != null ? Long.valueOf(musicData2.A01) : null, null);
                            ((C81443qI) c0k43.getValue()).A06();
                            D4K.A00(notesCreationFragment);
                        }
                    }
                    A0D(notesCreationFragment);
                    notesCreationFragment.getParentFragmentManager().A1P("cancel_result_key", C18N.A0G());
                    return;
                }
                if (iA00 == AbstractC26549CfX.A00(C0RG.A0C)) {
                    NotesSavedDraft notesSavedDraftA022 = notesCreationFragment.A02();
                    lValueOf = null;
                    boolean zA023 = ((C81453qJ) c0k42.getValue()).A02(notesSavedDraftA022, true);
                    c0k4 = notesCreationFragment.A0X;
                    value = c0k4.getValue();
                    if (zA023) {
                        ((C81443qI) value).A09(EnumC81693qi.A1Z, notesCreationFragment.A02, notesCreationFragment.A03, C2KO.A0k, null);
                        notesCreationFragment.A0U.getValue();
                        LithoView lithoView = notesCreationFragment.A07;
                        if (lithoView != null) {
                            Context contextA0B = AbstractC93734aB.A0B(lithoView);
                            MigColorScheme migColorSchemeA01 = notesCreationFragment.A01();
                            C24750yX.A0I(contextA0B, migColorSchemeA01);
                            c23061AwO = new C23061AwO(contextA0B, migColorSchemeA01);
                            c23061AwO.A0M(2132034934);
                            c23061AwO.A05(2132029295);
                            c23061AwO.A0B(new DDE(notesSavedDraftA022, notesCreationFragment, 30), 2132029296);
                            i = 2132029294;
                            i2 = 138;
                            DDF.A04(c23061AwO, notesCreationFragment, i2, i);
                            AbstractC22355AkG.A17(c23061AwO);
                            notesCreationFragment.getParentFragmentManager().A1P("cancel_result_key", C18N.A0G());
                            return;
                        }
                        str = "lithoView";
                    }
                    ((C81443qI) value).A06();
                    D4K.A00(notesCreationFragment);
                    C81443qI c81443qI2 = (C81443qI) c0k4.getValue();
                    C2KO c2ko3 = C2KO.A0l;
                    EnumC131656Hr enumC131656Hr3 = notesCreationFragment.A03;
                    EnumC81693qi enumC81693qi3 = EnumC81693qi.A0Q;
                    fbUserSession = notesCreationFragment.A05;
                    if (fbUserSession != null) {
                        Long lA0c3 = C18O.A0c(((FbUserSessionImpl) fbUserSession).A00);
                        MusicData musicData3 = notesCreationFragment.A0F;
                        if (musicData3 != null) {
                            lValueOf = Long.valueOf(musicData3.A01);
                        }
                        C81443qI.A04(enumC81693qi3, notesCreationFragment.A02, enumC131656Hr3, c2ko3, c81443qI2, lA0c3, null, lValueOf, null);
                        A0D(notesCreationFragment);
                        notesCreationFragment.getParentFragmentManager().A1P("cancel_result_key", C18N.A0G());
                        return;
                    }
                    str = "fbUserSession";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        String str2 = notesCreationFragment.A0L;
        lValueOf = null;
        if ((str2 == null || str2.length() == 0) && notesCreationFragment.A0F == null && notesCreationFragment.A08 == null) {
            c0k4 = notesCreationFragment.A0X;
            value = c0k4.getValue();
            ((C81443qI) value).A06();
            D4K.A00(notesCreationFragment);
            C81443qI c81443qI22 = (C81443qI) c0k4.getValue();
            C2KO c2ko32 = C2KO.A0l;
            EnumC131656Hr enumC131656Hr32 = notesCreationFragment.A03;
            EnumC81693qi enumC81693qi32 = EnumC81693qi.A0Q;
            fbUserSession = notesCreationFragment.A05;
            if (fbUserSession != null) {
            }
            str = "fbUserSession";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        notesCreationFragment.A0U.getValue();
        LithoView lithoView2 = notesCreationFragment.A07;
        if (lithoView2 != null) {
            Context contextA0B2 = AbstractC93734aB.A0B(lithoView2);
            MigColorScheme migColorSchemeA012 = notesCreationFragment.A01();
            C24750yX.A0I(contextA0B2, migColorSchemeA012);
            c23061AwO = new C23061AwO(contextA0B2, migColorSchemeA012);
            c23061AwO.A0M(2132034934);
            c23061AwO.A05(2132029295);
            DDF.A03(c23061AwO, notesCreationFragment, 136, 2132029293);
            i = 2132029294;
            i2 = 137;
            DDF.A04(c23061AwO, notesCreationFragment, i2, i);
            AbstractC22355AkG.A17(c23061AwO);
            notesCreationFragment.getParentFragmentManager().A1P("cancel_result_key", C18N.A0G());
            return;
        }
        str = "lithoView";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0H(NotesCreationFragment notesCreationFragment) {
        String str;
        InputMethodManager inputMethodManager = notesCreationFragment.A01;
        if (inputMethodManager == null) {
            str = "inputMethodManager";
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                AbstractC22359AkK.A1A(lithoView, inputMethodManager);
                AbstractC93734aB.A1F(16421).execute(new RunnableC28656Def(notesCreationFragment));
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0I(NotesCreationFragment notesCreationFragment) {
        String str;
        InputMethodManager inputMethodManager = notesCreationFragment.A01;
        if (inputMethodManager == null) {
            str = "inputMethodManager";
        } else {
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView != null) {
                AbstractC22359AkK.A1A(lithoView, inputMethodManager);
                C27421Cun c27421Cun = MusicPickerBottomSheetFragment.A0K;
                EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                AbstractC93734aB.A1F(16421).execute(new RunnableC28769DgU(c27421Cun.A00(notesCreationFragment.A02, enumC131656Hr, C0RG.A01, C29496DtZ.A00, C30006E4v.A00, LocationComponentOptions.STALE_STATE_DELAY_MS), notesCreationFragment));
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A0J(NotesCreationFragment notesCreationFragment) {
        IBinder windowToken;
        String str;
        BSc bSc = notesCreationFragment.A0C;
        if (bSc == null) {
            str = "viewDataModel";
        } else {
            A06(BSc.A00(null, bSc, null, 1023, false, false, false, false), notesCreationFragment);
            NotesSettingsCreationController notesSettingsCreationController = notesCreationFragment.A0G;
            if (notesSettingsCreationController != null) {
                EnumC131656Hr enumC131656Hr = notesCreationFragment.A03;
                EnumC81693qi enumC81693qi = notesCreationFragment.A02;
                Long l = notesCreationFragment.A0J;
                View view = notesSettingsCreationController.A01.mView;
                if (view == null || (windowToken = view.getWindowToken()) == null) {
                    return;
                }
                notesSettingsCreationController.A00.hideSoftInputFromWindow(windowToken, 0);
                ((C81443qI) C273418w.A0D(notesSettingsCreationController.A04)).A07(0);
                ((C81443qI) C273418w.A0D(notesSettingsCreationController.A04)).A07(23);
                InterfaceC875145m interfaceC875145m = notesSettingsCreationController.A03;
                if (interfaceC875145m.Baj()) {
                    B52 b52 = new B52();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putSerializable("original_entrypoint_key", enumC131656Hr);
                    bundleA0G.putSerializable("action_context_button_entrypoint_key", enumC81693qi);
                    bundleA0G.putSerializable("previous_note_id_key", l);
                    b52.setArguments(bundleA0G);
                    AbstractC22352AkD.A19(b52, interfaceC875145m, "NotesPreferenceFragment");
                    return;
                }
                return;
            }
            str = "notesSettingsCreationController";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0K(NotesCreationFragment notesCreationFragment) {
        BSc bSc;
        String str;
        notesCreationFragment.A0N = true;
        NotesMentionsController notesMentionsController = notesCreationFragment.A0B;
        if (notesMentionsController == null) {
            str = "mentionsController";
        } else if (AbstractC165607oQ.A1b(notesMentionsController.A03)) {
            A0C(notesCreationFragment);
            LithoView lithoView = notesCreationFragment.A07;
            if (lithoView == null) {
                str = "lithoView";
            } else {
                C169037vG.A0D(lithoView.A0A, notesCreationFragment.A0T, "");
                notesCreationFragment.A0L(false);
                bSc = notesCreationFragment.A0C;
                if (bSc == null) {
                    A06(BSc.A00(null, bSc, null, 1935, false, false, false, false), notesCreationFragment);
                    A0E(notesCreationFragment);
                    return;
                }
                str = "viewDataModel";
            }
        } else {
            notesCreationFragment.A0L(false);
            bSc = notesCreationFragment.A0C;
            if (bSc == null) {
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final void A0L(boolean z) {
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A0H = new DEc(AbstractC22355AkG.A0E(this), fbUserSession, z);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        this.A05 = C18P.A0L(this);
        this.A00 = requireContext();
        AbstractC272018e.A05(100430);
        FbUserSession fbUserSession = this.A05;
        if (fbUserSession != null) {
            NotesMentionsController notesMentionsController = new NotesMentionsController();
            notesMentionsController.A00 = fbUserSession;
            notesMentionsController.A02 = AbstractC29061Hl.A02(fbUserSession, 83208);
            notesMentionsController.A01 = AbstractC29061Hl.A02(fbUserSession, 100428);
            notesMentionsController.A03 = AnonymousClass001.A0t();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0B = notesMentionsController;
            FbUserSession fbUserSession2 = this.A05;
            if (fbUserSession2 != null) {
                EB7 eb7 = (EB7) C1C7.A02(null, fbUserSession2, 65623);
                FbUserSession fbUserSession3 = this.A05;
                if (fbUserSession3 != null) {
                    Note noteB2P = eb7.B2P(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession3).A02));
                    this.A0J = noteB2P != null ? Long.valueOf(noteB2P.A05) : null;
                    Bundle bundle2 = this.mArguments;
                    Serializable serializable = bundle2 != null ? bundle2.getSerializable("entrypoint_key") : null;
                    C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint");
                    this.A04 = (EnumC81683qh) serializable;
                    Bundle bundle3 = this.mArguments;
                    this.A03 = (EnumC131656Hr) (bundle3 != null ? bundle3.getSerializable("original_entrypoint_key") : null);
                    Bundle bundle4 = this.mArguments;
                    this.A02 = (EnumC81693qi) (bundle4 != null ? bundle4.getSerializable("action_context_entrypoint_key") : null);
                    Bundle bundle5 = this.mArguments;
                    this.A0R = Boolean.valueOf(AbstractC22359AkK.A1Y(bundle5 != null ? AbstractC22355AkG.A0m(bundle5, "is_moods_note_entrypoint_key") : null));
                    Bundle bundle6 = this.mArguments;
                    if (bundle6 != null) {
                        Object objA0r = AbstractC22355AkG.A0r(Note.class);
                        if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                            throw AbstractC22361AkM.A0i(Note.class);
                        }
                        Note note = (Note) AbstractC22358AkJ.A0I(bundle6, creator, Note.class, "copied_note_key");
                        if (note != null) {
                            this.A09 = note;
                        }
                    }
                    AbstractC42681u7.A02(null, new C0224x35fc0f08(CoroutineExceptionHandler.Key), new C22689App(this, null, 20), AbstractC22355AkG.A0E(this), 2);
                    this.A0b.getValue();
                    NotesNuxController.A00(this);
                    String[] strArr = {"NotesGIFSearchFragment", "NotesPreferenceFragment", "music_notes_snippet_editor_result_key"};
                    int i = 0;
                    do {
                        getParentFragmentManager().A1M(new DG6(this, 19), this, strArr[i]);
                        i++;
                    } while (i < 3);
                    return;
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        A0G(this);
        return true;
    }

    @Override // p000X.E8Z
    public void CI8(CLO clo, CJC cjc) {
        C24750yX.A0I(clo, cjc);
        BSc bSc = this.A0C;
        if (bSc == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        A06(BSc.A00(null, bSc, null, 1023, false, false, false, true), this);
        if (cjc == CJC.A03) {
            switch (clo.ordinal()) {
                case 0:
                case 1:
                case 2:
                case 6:
                    return;
                case 3:
                    A0H(this);
                    return;
                case 4:
                    A0I(this);
                    return;
                case 5:
                    A0J(this);
                    return;
                case 7:
                    A0A(this);
                    return;
                case 8:
                    C22689App.A01(this, AbstractC22355AkG.A0E(this), 21);
                    A0F(this);
                    break;
                default:
                    throw C18N.A16();
            }
        }
        A0E(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1315222917);
        D4K d4k = (D4K) this.A0Y.getValue();
        if (this.A05 == null) {
            str = "fbUserSession";
        } else {
            C273418w.A0C(d4k.A00).markerStart(91363306);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.setRequestedOrientation(1);
            }
            AbstractC22363AkO.A14(this);
            this.A01 = AbstractC22361AkM.A07(requireContext());
            LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
            this.A07 = lithoViewA0Q;
            str = "lithoView";
            AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoViewA0Q);
            anonymousClass209A0a.A05 = new C1071551n(this);
            anonymousClass209A0a.A02 = this;
            AbstractC22354AkF.A1L(anonymousClass209A0a, lithoViewA0Q);
            C34911ev c34911ev = (C34911ev) C272118f.A01(67673);
            LithoView lithoView = this.A07;
            if (lithoView != null) {
                c34911ev.A01(lithoView, this, "notes_creation");
                LithoView lithoView2 = this.A07;
                if (lithoView2 != null) {
                    C0DX.A08(-939856445, iA02);
                    return lithoView2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1752720127);
        super.onDestroy();
        if (this.A09 == null && !this.A0N) {
            C81453qJ c81453qJ = (C81453qJ) this.A0Z.getValue();
            NotesSavedDraft notesSavedDraftA02 = A02();
            if (!c81453qJ.A01 && c81453qJ.A02(notesSavedDraftA02, true)) {
                C273418w.A0G(c81453qJ.A04);
                if (C35791gc.A00(true) == AbstractC26549CfX.A00(C0RG.A01)) {
                    c81453qJ.A01(null, notesSavedDraftA02, false);
                }
            }
            c81453qJ.A01 = false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        AbstractC22362AkN.A17(this);
        C0DX.A08(-730142811, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Window window;
        int i;
        int iA02 = C0DX.A02(1757620604);
        super.onResume();
        BSc bSc = this.A0C;
        if (bSc == null) {
            C24750yX.A0O("viewDataModel");
            throw C0RU.createAndThrow();
        }
        boolean z = bSc.A08;
        FragmentActivity activity = getActivity();
        if (z) {
            if (activity != null && (window = activity.getWindow()) != null) {
                i = 48;
                window.setSoftInputMode(i);
            }
        } else if (activity != null && (window = activity.getWindow()) != null) {
            i = 16;
            window.setSoftInputMode(i);
        }
        C0DX.A08(-1068367277, iA02);
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x01bb, code lost:
    
        if (r5.A0F.A00(1) == false) goto L201;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0453  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        DEc dEc;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0P = AbstractC44921yC.A00(view);
        AbstractC272018e.A05(148101);
        FbUserSession fbUserSession = this.A05;
        String str2 = "fbUserSession";
        if (fbUserSession == null) {
            C24750yX.A0O(str2);
        } else {
            InputMethodManager inputMethodManager = this.A01;
            if (inputMethodManager == null) {
                str2 = "inputMethodManager";
            } else {
                InterfaceC875145m interfaceC875145m = this.A0P;
                if (interfaceC875145m == null) {
                    str2 = "contentViewManager";
                } else {
                    NotesSettingsCreationController notesSettingsCreationController = new NotesSettingsCreationController();
                    notesSettingsCreationController.A02 = fbUserSession;
                    notesSettingsCreationController.A00 = inputMethodManager;
                    notesSettingsCreationController.A03 = interfaceC875145m;
                    notesSettingsCreationController.A01 = this;
                    notesSettingsCreationController.A06 = AbstractC22354AkF.A0P();
                    notesSettingsCreationController.A04 = AbstractC29061Hl.A02(fbUserSession, 83213);
                    notesSettingsCreationController.A07 = AbstractC29061Hl.A02(fbUserSession, 83208);
                    notesSettingsCreationController.A05 = C273318u.A00(82622);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0G = notesSettingsCreationController;
                    FbUserSession fbUserSession2 = this.A05;
                    if (fbUserSession2 != null) {
                        this.A0Q = (C126815yE) C1C7.A02(null, fbUserSession2, 83208);
                        HTL htlA0H = AbstractC22355AkG.A0H(627);
                        FbUserSession fbUserSession3 = this.A05;
                        if (fbUserSession3 != null) {
                            Context context = this.A00;
                            if (context != null) {
                                this.A0I = htlA0H.A1G(context, fbUserSession3);
                                NotesSettingsCreationController notesSettingsCreationController2 = this.A0G;
                                if (notesSettingsCreationController2 == null) {
                                    str2 = "notesSettingsCreationController";
                                } else {
                                    Context context2 = this.A00;
                                    if (context2 != null) {
                                        C0K4 c0k4 = this.A0a;
                                        c0k4.getValue();
                                        FbUserSession fbUserSession4 = this.A05;
                                        if (fbUserSession4 != null) {
                                            C23943BRu c23943BRuA01 = notesSettingsCreationController2.A01(context2, C18N.A1X(C1CO.A0A(fbUserSession4), 36320077410680829L));
                                            c0k4.getValue();
                                            FbUserSession fbUserSession5 = this.A05;
                                            if (fbUserSession5 != null) {
                                                boolean zA03 = C35791gc.A03(fbUserSession5);
                                                c0k4.getValue();
                                                FbUserSession fbUserSession6 = this.A05;
                                                if (fbUserSession6 != null) {
                                                    boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession6), 72340576553145875L);
                                                    c0k4.getValue();
                                                    if (this.A05 != null) {
                                                        boolean zA1X2 = C18N.A1X(C1CO.A03(), 72340576555111970L);
                                                        boolean zA1Y = C18O.A1Y(this.A0R, true);
                                                        EnumC131656Hr enumC131656Hr = this.A03;
                                                        EnumC81693qi enumC81693qi = this.A02;
                                                        C24750yX.A0G(c23943BRuA01, 1);
                                                        BSc bSc = new BSc();
                                                        bSc.A02 = c23943BRuA01;
                                                        bSc.A05 = zA03;
                                                        bSc.A06 = zA1X;
                                                        bSc.A04 = zA1X2;
                                                        bSc.A08 = zA1Y;
                                                        bSc.A03 = null;
                                                        bSc.A09 = false;
                                                        bSc.A0A = false;
                                                        bSc.A01 = enumC131656Hr;
                                                        bSc.A00 = enumC81693qi;
                                                        bSc.A07 = false;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        if (this.A0H == null) {
                                                            A0L(true);
                                                        }
                                                        c0k4.getValue();
                                                        if (this.A05 != null) {
                                                            C35791gc.A00(true);
                                                            Note note = this.A09;
                                                            if (note != null) {
                                                                str = "copiedNote";
                                                                MusicData musicData = AbstractC56632gB.A00(note.A0C) ? new MusicData(null, null, null, note.A0L, note.A0J, "", null, note.A0H, "", null, null, note.A02, 0L, note.A0S, false, false) : null;
                                                                this.A0E = musicData;
                                                                Note note2 = this.A09;
                                                                if (note2 != null) {
                                                                    NoteTypeEnum noteTypeEnum = note2.A0C;
                                                                    int iOrdinal = noteTypeEnum.ordinal();
                                                                    if (iOrdinal == 0) {
                                                                        this.A0L = note2.A0M;
                                                                        dEc = this.A0H;
                                                                        if (dEc == null) {
                                                                            str = "textWatcher";
                                                                        } else if (note2 != null) {
                                                                            dEc.A05 = note2.A0C == NoteTypeEnum.A07;
                                                                            DEc.A00(dEc.A00, dEc);
                                                                            A05();
                                                                            A06(bSc, this);
                                                                            boolean z = this.A09 == null;
                                                                            c0k4.getValue();
                                                                            if (this.A05 != null) {
                                                                                if (C18N.A1X(C1CO.A03(), 72340576553932313L) || z) {
                                                                                    NotesCreationScreenInfoManager notesCreationScreenInfoManager = this.A0I;
                                                                                    if (notesCreationScreenInfoManager == null) {
                                                                                        str = "notesCreationScreenInfoManager";
                                                                                    } else {
                                                                                        List listA02 = ((NotesNuxController) this.A0b.getValue()).A02(CJB.A03);
                                                                                        CLO clo = CLO.A06;
                                                                                        BSc bSc2 = this.A0C;
                                                                                        if (bSc2 == null) {
                                                                                            str = "viewDataModel";
                                                                                        } else {
                                                                                            ArrayList arrayListA0e = AbstractC12100Xa.A0e(AbstractC93734aB.A1E(new CLO[]{clo, bSc2.A04 ? CLO.A07 : null}), listA02);
                                                                                            LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(this);
                                                                                            C29057DmO c29057DmO = new C29057DmO((InterfaceC09350Kg) null, this, 15);
                                                                                            C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 42);
                                                                                            InterfaceC880948m interfaceC880948m = notesCreationScreenInfoManager.A04;
                                                                                            if (interfaceC880948m != null) {
                                                                                                interfaceC880948m.ADv(null);
                                                                                            }
                                                                                            notesCreationScreenInfoManager.A04 = AbstractC42681u7.A02(null, new C0228x2d3df25e(CoroutineExceptionHandler.Key, c29685DweA01), new C22471AmB(c29057DmO, arrayListA0e, notesCreationScreenInfoManager, null, 25), lifecycleCoroutineScopeA0E, 2);
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    A06(BSc.A00(null, bSc, null, 1023, false, false, false, true), this);
                                                                                }
                                                                                A0F(this);
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (iOrdinal == 2) {
                                                                            this.A0F = musicData;
                                                                            long j = note2.A08;
                                                                            this.A0K = Long.valueOf(j);
                                                                            long j2 = note2.A05;
                                                                            long j3 = note2.A06;
                                                                            Emoji emoji = note2.A0E;
                                                                            Long l = note2.A0G;
                                                                            long j4 = note2.A04;
                                                                            float f = note2.A01;
                                                                            long j5 = note2.A03;
                                                                            boolean z2 = note2.A0P;
                                                                            boolean z3 = note2.A0Q;
                                                                            double d = note2.A00;
                                                                            String str3 = note2.A0I;
                                                                            long j6 = note2.A02;
                                                                            String str4 = note2.A0L;
                                                                            String str5 = note2.A0J;
                                                                            String str6 = note2.A0K;
                                                                            String str7 = note2.A0H;
                                                                            long j7 = note2.A09;
                                                                            long j8 = note2.A07;
                                                                            boolean z4 = note2.A0S;
                                                                            List list = note2.A0N;
                                                                            LightweightInteractions lightweightInteractions = note2.A0B;
                                                                            boolean z5 = note2.A0R;
                                                                            Capabilities capabilities = note2.A0F;
                                                                            GIFMetadata gIFMetadata = note2.A0A;
                                                                            boolean z6 = note2.A0O;
                                                                            NotePresentation notePresentation = note2.A0D;
                                                                            AbstractC165617oR.A1V(emoji, 2, str3);
                                                                            AbstractC165617oR.A1X(str4, 14, str5);
                                                                            C24750yX.A0G(str6, 16);
                                                                            AbstractC22357AkI.A1S(str7, 18, list);
                                                                            C24750yX.A0G(capabilities, 25);
                                                                            note2 = new Note(gIFMetadata, lightweightInteractions, noteTypeEnum, notePresentation, emoji, capabilities, l, "", str3, str4, str5, str6, str7, list, d, f, j2, j3, j4, j5, j6, j, j7, j8, z2, z3, z4, z5, z6);
                                                                        } else if (iOrdinal != 1) {
                                                                            if (iOrdinal == 4) {
                                                                                this.A08 = note2.A0A;
                                                                            }
                                                                            dEc = this.A0H;
                                                                            if (dEc == null) {
                                                                            }
                                                                        } else {
                                                                            this.A0F = musicData;
                                                                            this.A0K = Long.valueOf(note2.A08);
                                                                            if (note2.A0N.isEmpty()) {
                                                                                note2 = this.A09;
                                                                                if (note2 != null) {
                                                                                }
                                                                            } else {
                                                                                Note note3 = this.A09;
                                                                                if (note3 != null) {
                                                                                    long j9 = note3.A05;
                                                                                    long j10 = note3.A06;
                                                                                    Emoji emoji2 = note3.A0E;
                                                                                    Long l2 = note3.A0G;
                                                                                    long j11 = note3.A04;
                                                                                    float f2 = note3.A01;
                                                                                    long j12 = note3.A03;
                                                                                    boolean z7 = note3.A0P;
                                                                                    boolean z8 = note3.A0Q;
                                                                                    double d2 = note3.A00;
                                                                                    String str8 = note3.A0I;
                                                                                    NoteTypeEnum noteTypeEnum2 = note3.A0C;
                                                                                    long j13 = note3.A02;
                                                                                    String str9 = note3.A0L;
                                                                                    String str10 = note3.A0J;
                                                                                    String str11 = note3.A0K;
                                                                                    long j14 = note3.A08;
                                                                                    String str12 = note3.A0H;
                                                                                    long j15 = note3.A09;
                                                                                    long j16 = note3.A07;
                                                                                    boolean z9 = note3.A0S;
                                                                                    List list2 = note3.A0N;
                                                                                    LightweightInteractions lightweightInteractions2 = note3.A0B;
                                                                                    boolean z10 = note3.A0R;
                                                                                    Capabilities capabilities2 = note3.A0F;
                                                                                    GIFMetadata gIFMetadata2 = note3.A0A;
                                                                                    boolean z11 = note3.A0O;
                                                                                    NotePresentation notePresentation2 = note3.A0D;
                                                                                    AbstractC165617oR.A1V(emoji2, 2, str8);
                                                                                    C24750yX.A0G(noteTypeEnum2, 12);
                                                                                    AbstractC165617oR.A1X(str9, 14, str10);
                                                                                    C24750yX.A0G(str11, 16);
                                                                                    AbstractC22357AkI.A1S(str12, 18, list2);
                                                                                    C24750yX.A0G(capabilities2, 25);
                                                                                    note2 = new Note(gIFMetadata2, lightweightInteractions2, noteTypeEnum2, notePresentation2, emoji2, capabilities2, l2, "", str8, str9, str10, str11, str12, list2, d2, f2, j9, j10, j11, j12, j13, j14, j15, j16, z7, z8, z9, z10, z11);
                                                                                }
                                                                            }
                                                                        }
                                                                        this.A09 = note2;
                                                                        dEc = this.A0H;
                                                                        if (dEc == null) {
                                                                        }
                                                                    }
                                                                }
                                                                C24750yX.A0O(str);
                                                            } else {
                                                                c0k4.getValue();
                                                                if (this.A05 != null) {
                                                                    if (C35791gc.A00(false) != AbstractC26549CfX.A00(C0RG.A00)) {
                                                                        NotesSavedDraft notesSavedDraft = ((C81453qJ) this.A0Z.getValue()).A00;
                                                                        this.A0A = notesSavedDraft;
                                                                        if (notesSavedDraft != null) {
                                                                            this.A0L = notesSavedDraft.A03;
                                                                            GIFMetadata gIFMetadata3 = notesSavedDraft.A01;
                                                                            this.A08 = gIFMetadata3;
                                                                            MusicNoteDraftMetadata musicNoteDraftMetadata = notesSavedDraft.A02;
                                                                            this.A0F = musicNoteDraftMetadata != null ? musicNoteDraftMetadata.A02 : null;
                                                                            this.A0K = musicNoteDraftMetadata != null ? Long.valueOf(musicNoteDraftMetadata.A00) : null;
                                                                            this.A0D = musicNoteDraftMetadata != null ? musicNoteDraftMetadata.A01 : null;
                                                                            DEc dEc2 = this.A0H;
                                                                            str = "textWatcher";
                                                                            if (dEc2 != null) {
                                                                                if (gIFMetadata3 == null) {
                                                                                    boolean z12 = musicNoteDraftMetadata == null;
                                                                                    dEc2.A05 = z12;
                                                                                    DEc.A00(dEc2.A00, dEc2);
                                                                                    List list3 = notesSavedDraft.A04;
                                                                                    if (list3 != null) {
                                                                                        NotesMentionsController notesMentionsController = this.A0B;
                                                                                        if (notesMentionsController == null) {
                                                                                            str = "mentionsController";
                                                                                        } else {
                                                                                            List list4 = notesMentionsController.A03;
                                                                                            list4.clear();
                                                                                            list4.addAll(list3);
                                                                                            DEc dEc3 = this.A0H;
                                                                                            if (dEc3 != null) {
                                                                                                dEc3.A01(list3);
                                                                                                List list5 = ((DEU) this.A0e.getValue()).A00;
                                                                                                list5.clear();
                                                                                                list5.addAll(list3);
                                                                                                A05();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    LyricsEntry lyricsEntry = this.A0D;
                                                                                    if (lyricsEntry != null) {
                                                                                        this.A0O = true;
                                                                                        A07(lyricsEntry);
                                                                                    }
                                                                                    A06(bSc, this);
                                                                                    if (this.A09 == null) {
                                                                                    }
                                                                                    c0k4.getValue();
                                                                                    if (this.A05 != null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O(str);
                                                                        } else {
                                                                            A06(bSc, this);
                                                                            if (this.A09 == null) {
                                                                            }
                                                                            c0k4.getValue();
                                                                            if (this.A05 != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        C24750yX.A0O("context");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str2);
        }
        throw C0RU.createAndThrow();
    }
}
