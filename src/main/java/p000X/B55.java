package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.models.ParcelableNoteWithUserListWrapper;
import com.facebook.presence.note.p096ui.consumption.C0215xbfffcfde;
import com.facebook.presence.note.p096ui.consumption.C0216x455cf679;
import com.facebook.presence.note.p096ui.nux.controller.NotesNuxController;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.collapse.event.DeactivatePluginsAndSoftInputEvent;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B55 extends C62082rd implements C4AH, E8Z {
    public static final String __redex_internal_original_name = "NoteViewerConsumptionFragment";
    public int A00;
    public Context A01;
    public InputMethodManager A02;
    public FrameLayout A03;
    public LinearLayout A04;
    public FbUserSession A05;
    public LithoView A06;
    public LithoView A07;
    public MontageViewerReactionsOverlayView A08;
    public MigColorScheme A09;
    public Note A0A;
    public C81433qH A0B;
    public BS3 A0C;
    public C27507CwN A0D;
    public C27770D3f A0E;
    public C27607CyU A0F;
    public NotesNuxController A0G;
    public C27332Csq A0H;
    public Function0 A0I;
    public Function0 A0J;
    public Function2 A0K = C29987E4c.A00;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public View.OnLayoutChangeListener A0Q;
    public InterfaceC875145m A0R;
    public C145146q2 A0S;
    public C81343q8 A0T;
    public Float A0U;
    public List A0V;
    public boolean A0W;
    public final DUK A0X;
    public final C0K4 A0Y;
    public final C0K4 A0Z;
    public final C1071651o A0a;
    public final C27046Cnx A0b;
    public final DUQ A0c;

    public B55() {
        Integer num = C0RG.A00;
        this.A00 = AbstractC26555Cfd.A00(num);
        this.A0a = new C1071651o(num);
        Integer num2 = C0RG.A0C;
        this.A0Z = C29681Dwa.A00(num2, this, 47);
        this.A0Y = C29681Dwa.A00(num2, this, 46);
        this.A0c = new DUQ(this);
        this.A0X = new DUK(this, 1);
        this.A0b = new C27046Cnx(this);
    }

    public static final BS3 A01(ThreadKey threadKey, NoteViewerDataModel noteViewerDataModel, B55 b55, User user) {
        String str;
        Context context = b55.A01;
        if (context == null) {
            str = "context";
        } else {
            EnumC131656Hr enumC131656Hr = noteViewerDataModel.A01;
            EnumC56827SXp enumC56827SXp = noteViewerDataModel.A02;
            EnumC51172Oe enumC51172Oe = noteViewerDataModel.A04;
            NavigationTrigger navigationTrigger = noteViewerDataModel.A03;
            boolean z = noteViewerDataModel.A05;
            int i = noteViewerDataModel.A00;
            C81343q8 c81343q8 = b55.A0T;
            if (c81343q8 == null) {
                str = "easterEggManager";
            } else {
                Note note = b55.A0A;
                if (note != null) {
                    return new BS3(context, enumC131656Hr, enumC56827SXp, c81343q8.A00(note), threadKey, navigationTrigger, user, enumC51172Oe, i, false, z);
                }
                str = "note";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final BRQ A02(B55 b55) {
        String str;
        FbUserSession fbUserSession = b55.A05;
        if (fbUserSession != null) {
            BS3 bs3 = b55.A0C;
            str = "consumptionViewDataModel";
            if (bs3 != null) {
                Context context = bs3.A01;
                NavigationTrigger navigationTrigger = bs3.A06;
                User user = bs3.A07;
                boolean z = bs3.A0A;
                ThreadKey threadKey = bs3.A05;
                EnumC53342Zk enumC53342ZkA01 = bs3.A01();
                boolean z2 = bs3.A09;
                int i = bs3.A00;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                AbstractC272018e.A05(68418);
                if (b55.A05 != null) {
                    return new BRQ(context, enumC131656Hr, enumC56827SXp, fbUserSession, threadKey, navigationTrigger, enumC53342ZkA01, user, i, z, z2, C18N.A1X(C1CO.A03(), 72340576557012531L) || (b55.A0M && b55.A00 == AbstractC26555Cfd.A00(C0RG.A01)));
                }
                str = "fbUserSession";
            }
        } else {
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A03(NoteViewerDataModel noteViewerDataModel) {
        if (noteViewerDataModel == null) {
            throw AnonymousClass001.A0P("NoteViewerDataModel required");
        }
        if (noteViewerDataModel.A01 == null) {
            throw AnonymousClass001.A0P("entryPoint required");
        }
        if (noteViewerDataModel.A04 == null) {
            throw AnonymousClass001.A0P("tileBadge required");
        }
        if (noteViewerDataModel.A03 == null) {
            throw AnonymousClass001.A0P("navigationTrigger required");
        }
    }

    public static final void A04(EnumC25957CLd enumC25957CLd, B55 b55) {
        AbstractC42681u7.A02(null, new C0216x455cf679(CoroutineExceptionHandler.Key), new C22416AlG(enumC25957CLd, b55, null, 4), AbstractC93754aD.A10(), 2);
    }

    public static final void A05(B55 b55) {
        String str;
        C27332Csq c27332Csq = b55.A0H;
        if (c27332Csq != null) {
            AbstractC167517se.A02(c27332Csq.A05, DeactivatePluginsAndSoftInputEvent.A03);
            View view = b55.mView;
            if (view != null) {
                InputMethodManager inputMethodManager = b55.A02;
                if (inputMethodManager == null) {
                    str = "inputMethodManager";
                } else {
                    AbstractC22359AkK.A1A(view, inputMethodManager);
                }
            }
            if (b55.A0N || b55.A00 != AbstractC26555Cfd.A00(C0RG.A01)) {
                return;
            }
            b55.A0P = b55.A0M;
            A07(b55);
            return;
        }
        str = "replyComposerController";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A06(B55 b55) {
        b55.A0N = false;
        C27607CyU c27607CyU = b55.A0F;
        if (c27607CyU == null) {
            C24750yX.A0O("consumptionViewController");
            throw C0RU.createAndThrow();
        }
        c27607CyU.A02(16);
        LinearLayout linearLayout = b55.A04;
        if (linearLayout != null) {
            linearLayout.setPadding(0, 0, 0, 0);
        }
        FrameLayout frameLayout = b55.A03;
        if (frameLayout != null) {
            frameLayout.setVisibility(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x010a A[PHI: r15
      0x010a: PHI (r15v3 X.Dwe) = (r15v2 X.Dwe), (r15v7 X.Dwe) binds: [B:109:0x0107, B:101:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x010e A[PHI: r1 r15
      0x010e: PHI (r1v3 X.ApP) = (r1v2 X.ApP), (r1v6 X.ApP) binds: [B:112:0x010b, B:104:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x010e: PHI (r15v4 X.Dwe) = (r15v3 X.Dwe), (r15v6 X.Dwe) binds: [B:112:0x010b, B:104:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0110 A[PHI: r3
      0x0110: PHI (r3v2 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:91:0x0078, B:89:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A07(B55 b55) {
        C29685Dwe c29685DweA01;
        C22663ApP c22663ApPA01;
        C22663ApP c22663ApPA012;
        LithoView lithoView = b55.A06;
        if (lithoView != null) {
            FbUserSession fbUserSession = b55.A05;
            String str = "fbUserSession";
            if (fbUserSession == null) {
                C24750yX.A0O(str);
            } else {
                MigColorScheme migColorScheme = b55.A09;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    Note note = b55.A0A;
                    if (note == null) {
                        str = "note";
                    } else {
                        BS3 bs3 = b55.A0C;
                        if (bs3 == null) {
                            str = "consumptionViewDataModel";
                        } else {
                            DUK duk = b55.A0X;
                            FragmentActivity activity = b55.getActivity();
                            C81433qH c81433qH = b55.A0B;
                            if (c81433qH == null) {
                                str = "notesLogger";
                            } else {
                                C35791gc c35791gc = (C35791gc) AbstractC272018e.A05(68418);
                                C27507CwN c27507CwN = b55.A0D;
                                if (c27507CwN == null) {
                                    C24750yX.A0O("notesMusicPlayerController");
                                } else {
                                    boolean z = c27507CwN.A01;
                                    boolean z2 = c27507CwN.A00;
                                    boolean z3 = b55.A0O;
                                    boolean z4 = b55.A0M;
                                    boolean z5 = b55.A0P;
                                    Float f = b55.A0U;
                                    Integer numValueOf = f != null ? Integer.valueOf((int) f.floatValue()) : null;
                                    C27046Cnx c27046Cnx = b55.A0b;
                                    C27770D3f c27770D3f = b55.A0E;
                                    if (c27770D3f != null) {
                                        boolean z6 = true;
                                        if (!c27770D3f.A0C) {
                                            z6 = false;
                                            int size = c27770D3f == null ? 0 : c27770D3f.A06.size();
                                            AbstractC272018e.A05(68418);
                                            if (b55.A05 != null) {
                                                long jA0B = C18N.A0B(C1CO.A08(), 36601552387643188L);
                                                C27770D3f c27770D3f2 = b55.A0E;
                                                if (c27770D3f2 == null || !c27770D3f2.A0C) {
                                                    c29685DweA01 = null;
                                                    if (c27770D3f2 == null) {
                                                        c22663ApPA01 = null;
                                                        if (c27770D3f2 != null) {
                                                            c22663ApPA012 = !c27770D3f2.A0C ? C22663ApP.A01(b55, 4) : null;
                                                        }
                                                    }
                                                    C29527Du4 c29527Du4 = C29527Du4.A00;
                                                    AbstractC165617oR.A1U(duk, 5, c35791gc);
                                                    C25145BrC c25145BrC = new C25145BrC();
                                                    c25145BrC.A04 = fbUserSession;
                                                    c25145BrC.A06 = migColorScheme;
                                                    c25145BrC.A07 = note;
                                                    c25145BrC.A0A = bs3;
                                                    c25145BrC.A0C = duk;
                                                    c25145BrC.A03 = activity;
                                                    c25145BrC.A09 = c81433qH;
                                                    c25145BrC.A08 = c35791gc;
                                                    c25145BrC.A0M = z;
                                                    c25145BrC.A0L = z2;
                                                    c25145BrC.A0O = z3;
                                                    c25145BrC.A0J = z4;
                                                    c25145BrC.A0N = z5;
                                                    c25145BrC.A0E = numValueOf;
                                                    c25145BrC.A0D = null;
                                                    c25145BrC.A05 = null;
                                                    c25145BrC.A02 = null;
                                                    c25145BrC.A0F = c29527Du4;
                                                    c25145BrC.A0B = c27046Cnx;
                                                    c25145BrC.A0K = z6;
                                                    c25145BrC.A00 = size;
                                                    c25145BrC.A01 = jA0B;
                                                    c25145BrC.A0G = c29685DweA01;
                                                    c25145BrC.A0H = c22663ApPA01;
                                                    c25145BrC.A0I = c22663ApPA012;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView.A11(c25145BrC);
                                                    return;
                                                }
                                                c29685DweA01 = C29685Dwe.A01(b55, 9);
                                                if (c27770D3f2.A0C) {
                                                    c22663ApPA01 = C22663ApP.A01(b55, 3);
                                                }
                                                if (!c27770D3f2.A0C) {
                                                }
                                                C29527Du4 c29527Du42 = C29527Du4.A00;
                                                AbstractC165617oR.A1U(duk, 5, c35791gc);
                                                C25145BrC c25145BrC2 = new C25145BrC();
                                                c25145BrC2.A04 = fbUserSession;
                                                c25145BrC2.A06 = migColorScheme;
                                                c25145BrC2.A07 = note;
                                                c25145BrC2.A0A = bs3;
                                                c25145BrC2.A0C = duk;
                                                c25145BrC2.A03 = activity;
                                                c25145BrC2.A09 = c81433qH;
                                                c25145BrC2.A08 = c35791gc;
                                                c25145BrC2.A0M = z;
                                                c25145BrC2.A0L = z2;
                                                c25145BrC2.A0O = z3;
                                                c25145BrC2.A0J = z4;
                                                c25145BrC2.A0N = z5;
                                                c25145BrC2.A0E = numValueOf;
                                                c25145BrC2.A0D = null;
                                                c25145BrC2.A05 = null;
                                                c25145BrC2.A02 = null;
                                                c25145BrC2.A0F = c29527Du42;
                                                c25145BrC2.A0B = c27046Cnx;
                                                c25145BrC2.A0K = z6;
                                                c25145BrC2.A00 = size;
                                                c25145BrC2.A01 = jA0B;
                                                c25145BrC2.A0G = c29685DweA01;
                                                c25145BrC2.A0H = c22663ApPA01;
                                                c25145BrC2.A0I = c22663ApPA012;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.A11(c25145BrC2);
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
            }
            throw C0RU.createAndThrow();
        }
    }

    public static final boolean A08(B55 b55) {
        FbUserSession fbUserSession = b55.A05;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            EB7 eb7 = (EB7) C1C7.A05(fbUserSession, 65623);
            FbUserSession fbUserSession2 = b55.A05;
            if (fbUserSession2 != null) {
                boolean zA1S = AnonymousClass001.A1S(eb7.B2P(AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A00)));
                BS3 bs3 = b55.A0C;
                if (bs3 != null) {
                    return (bs3.A0A || zA1S || b55.A00 == AbstractC26555Cfd.A00(C0RG.A00)) ? false : true;
                }
                str = "consumptionViewDataModel";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        C1071651o c1071651o;
        Integer num;
        super.A1P(z, z2);
        C27607CyU c27607CyU = this.A0F;
        if (c27607CyU == null) {
            C24750yX.A0O("consumptionViewController");
            throw C0RU.createAndThrow();
        }
        if (z) {
            c1071651o = c27607CyU.A05;
            num = C0RG.A00;
        } else {
            if (!z2) {
                return;
            }
            c1071651o = c27607CyU.A05;
            num = C0RG.A01;
        }
        c1071651o.Bki(num);
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x011d A[PHI: r11
      0x011d: PHI (r11v1 java.lang.String) = 
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v0 java.lang.String)
      (r11v2 java.lang.String)
      (r11v3 java.lang.String)
     binds: [B:130:0x0029, B:132:0x0038, B:134:0x0047, B:136:0x0056, B:197:0x0154, B:204:0x018d, B:221:0x01e4, B:225:0x01f7, B:214:0x01c4, B:193:0x0135, B:187:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x025e  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        User user;
        ThreadKey threadKey;
        NoteViewerDataModel noteViewerDataModel;
        Note note;
        Parcelable.Creator creator2;
        Parcelable.Creator creator3;
        Parcelable.Creator creator4;
        Parcelable.Creator creator5;
        this.A05 = C18P.A0L(this);
        this.A01 = requireContext();
        C273418w.A0C(((C27041Cns) AbstractC272018e.A05(83216)).A00).markerStart(91365879);
        FbUserSession fbUserSession = this.A05;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            this.A0B = (C81433qH) C1C7.A02(null, fbUserSession, 83211);
            FbUserSession fbUserSession2 = this.A05;
            if (fbUserSession2 != null) {
                this.A0S = (C145146q2) C1C7.A02(null, fbUserSession2, 67411);
                FbUserSession fbUserSession3 = this.A05;
                if (fbUserSession3 != null) {
                    this.A0G = (NotesNuxController) C1C7.A02(null, fbUserSession3, 148331);
                    FbUserSession fbUserSession4 = this.A05;
                    if (fbUserSession4 != null) {
                        this.A0T = (C81343q8) C1C7.A02(null, fbUserSession4, 82481);
                        Context context = this.A01;
                        if (context != null) {
                            this.A09 = AbstractC22354AkF.A0h(context, 66203);
                            Bundle bundle2 = this.mArguments;
                            if (bundle2 != null) {
                                Object objA0r = AbstractC22355AkG.A0r(Note.class);
                                if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                                    throw AbstractC22361AkM.A0i(Note.class);
                                }
                                Note note2 = (Note) AbstractC22358AkJ.A0I(bundle2, creator, Note.class, "note");
                                if (note2 != null) {
                                    this.A0A = note2;
                                    Bundle bundle3 = this.mArguments;
                                    if (bundle3 != null) {
                                        Object objA0r2 = AbstractC22355AkG.A0r(User.class);
                                        if (!(objA0r2 instanceof Parcelable.Creator) || (creator5 = (Parcelable.Creator) objA0r2) == null) {
                                            throw AbstractC22361AkM.A0i(User.class);
                                        }
                                        user = (User) AbstractC22358AkJ.A0I(bundle3, creator5, User.class, "user");
                                    } else {
                                        user = null;
                                    }
                                    Bundle bundle4 = this.mArguments;
                                    if (bundle4 != null) {
                                        Object objA0r3 = AbstractC22355AkG.A0r(ThreadKey.class);
                                        if (!(objA0r3 instanceof Parcelable.Creator) || (creator4 = (Parcelable.Creator) objA0r3) == null) {
                                            throw AbstractC22361AkM.A0i(ThreadKey.class);
                                        }
                                        threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle4, creator4, ThreadKey.class, "thread_key");
                                    } else {
                                        threadKey = null;
                                    }
                                    Bundle bundle5 = this.mArguments;
                                    if (bundle5 != null) {
                                        Object objA0r4 = AbstractC22355AkG.A0r(NoteViewerDataModel.class);
                                        if (!(objA0r4 instanceof Parcelable.Creator) || (creator3 = (Parcelable.Creator) objA0r4) == null) {
                                            throw AbstractC22361AkM.A0i(NoteViewerDataModel.class);
                                        }
                                        noteViewerDataModel = (NoteViewerDataModel) AbstractC22358AkJ.A0I(bundle5, creator3, NoteViewerDataModel.class, "note_viewer_data_model");
                                    } else {
                                        noteViewerDataModel = null;
                                    }
                                    Bundle bundle6 = this.mArguments;
                                    if (bundle6 != null) {
                                        Object objA0r5 = AbstractC22355AkG.A0r(ParcelableNoteWithUserListWrapper.class);
                                        if (!(objA0r5 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r5) == null) {
                                            throw AbstractC22361AkM.A0i(ParcelableNoteWithUserListWrapper.class);
                                        }
                                        ParcelableNoteWithUserListWrapper parcelableNoteWithUserListWrapper = (ParcelableNoteWithUserListWrapper) AbstractC22358AkJ.A0I(bundle6, creator2, ParcelableNoteWithUserListWrapper.class, "notesWithUserInfoList");
                                        List list = parcelableNoteWithUserListWrapper != null ? parcelableNoteWithUserListWrapper.A00 : null;
                                        this.A0V = list;
                                        boolean zA1Z = false;
                                        if (list != null) {
                                            boolean z = list.isEmpty();
                                            this.A0W = !z;
                                            if (user == null) {
                                                throw AnonymousClass001.A0P("User required");
                                            }
                                            if (threadKey == null) {
                                                throw AnonymousClass001.A0P("threadKey required");
                                            }
                                            A03(noteViewerDataModel);
                                            BS3 bs3A01 = A01(threadKey, noteViewerDataModel, this, user);
                                            this.A0C = bs3A01;
                                            C145146q2 c145146q2 = this.A0S;
                                            if (c145146q2 == null) {
                                                str = "activeNowConversionLogger";
                                            } else {
                                                ThreadKey threadKey2 = bs3A01.A05;
                                                c145146q2.A02 = false;
                                                c145146q2.A00 = null;
                                                c145146q2.A01 = null;
                                                c145146q2.A00 = threadKey2;
                                                if (this.A0G == null) {
                                                    str = "notesNuxController";
                                                } else {
                                                    NotesNuxController.A00(this);
                                                    AbstractC272018e.A05(148096);
                                                    Note note3 = this.A0A;
                                                    if (note3 != null) {
                                                        this.A0D = new C27507CwN(note3);
                                                        AbstractC272018e.A05(148097);
                                                        FbUserSession fbUserSession5 = this.A05;
                                                        if (fbUserSession5 != null) {
                                                            Context context2 = this.A01;
                                                            if (context2 != null) {
                                                                View view = this.mView;
                                                                FragmentActivity activity = getActivity();
                                                                Window window = activity != null ? activity.getWindow() : null;
                                                                C1071651o c1071651o = this.A0a;
                                                                C24750yX.A0G(c1071651o, 5);
                                                                C27607CyU c27607CyU = new C27607CyU();
                                                                c27607CyU.A03 = fbUserSession5;
                                                                c27607CyU.A00 = context2;
                                                                c27607CyU.A01 = view;
                                                                c27607CyU.A02 = window;
                                                                c27607CyU.A05 = c1071651o;
                                                                c27607CyU.A04 = AbstractC22352AkD.A0L(context2);
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                this.A0F = c27607CyU;
                                                                AbstractC272018e.A05(68418);
                                                                if (this.A05 != null) {
                                                                    this.A00 = C18N.A08(C1CO.A03(), 72622051532473275L);
                                                                    boolean zA08 = A08(this);
                                                                    this.A0M = zA08;
                                                                    this.A0P = zA08;
                                                                    BS3 bs3 = this.A0C;
                                                                    if (bs3 == null) {
                                                                        C24750yX.A0O("consumptionViewDataModel");
                                                                    } else if (bs3.A0A || (zA08 && this.A00 == AbstractC26555Cfd.A00(C0RG.A0C))) {
                                                                        this.A0O = zA1Z;
                                                                        note = this.A0A;
                                                                        if (note != null) {
                                                                            if (!AbstractC22359AkK.A1W(note)) {
                                                                                return;
                                                                            }
                                                                            AbstractC272018e.A05(68418);
                                                                            FbUserSession fbUserSession6 = this.A05;
                                                                            if (fbUserSession6 != null) {
                                                                                if (!C18N.A1X(C1CO.A0A(fbUserSession6), 36320077410877438L)) {
                                                                                    return;
                                                                                }
                                                                                FbUserSession fbUserSession7 = this.A05;
                                                                                if (fbUserSession7 != null) {
                                                                                    Context context3 = this.A01;
                                                                                    if (context3 != null) {
                                                                                        C27770D3f c27770D3f = new C27770D3f();
                                                                                        c27770D3f.A02 = fbUserSession7;
                                                                                        c27770D3f.A01 = context3;
                                                                                        c27770D3f.A03 = AbstractC22354AkF.A0A();
                                                                                        c27770D3f.A04 = C273318u.A01(context3, 82912);
                                                                                        c27770D3f.A05 = C27791Ba.A00(context3, 65901);
                                                                                        c27770D3f.A06 = C17700kr.A00;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        this.A0E = c27770D3f;
                                                                                        E52 e52 = new E52(this, 2);
                                                                                        C29681Dwa c29681DwaA01 = C29681Dwa.A01(this, 48);
                                                                                        C22663ApP c22663ApPA01 = C22663ApP.A01(this, 2);
                                                                                        C29681Dwa c29681DwaA012 = C29681Dwa.A01(this, 49);
                                                                                        C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 0);
                                                                                        c27770D3f.A0B = e52;
                                                                                        c27770D3f.A07 = c29681DwaA01;
                                                                                        c27770D3f.A0A = c22663ApPA01;
                                                                                        c27770D3f.A08 = c29681DwaA012;
                                                                                        c27770D3f.A09 = c29685DweA01;
                                                                                        return;
                                                                                    }
                                                                                    C24750yX.A0O("context");
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O("note");
                                                                    } else {
                                                                        AbstractC272018e.A05(68418);
                                                                        if (this.A05 != null) {
                                                                            zA1Z = AbstractC93754aD.A1Z(C1CO.A03(), 72340576552424975L);
                                                                            this.A0O = zA1Z;
                                                                            note = this.A0A;
                                                                            if (note != null) {
                                                                            }
                                                                            C24750yX.A0O("note");
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                C24750yX.A0O("context");
                                                            }
                                                        }
                                                    } else {
                                                        C24750yX.A0O("note");
                                                    }
                                                }
                                            }
                                            C24750yX.A0O(str);
                                        }
                                    }
                                }
                            }
                            throw AnonymousClass001.A0P("Note required");
                        }
                    } else {
                        C24750yX.A0O(str);
                    }
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public final void A1X() {
        InterfaceC875145m interfaceC875145m = this.A0R;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            A05(this);
            InterfaceC875145m interfaceC875145m2 = this.A0R;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (!this.A0N) {
            return false;
        }
        A06(this);
        A05(this);
        return true;
    }

    @Override // p000X.E8Z
    public void CI8(CLO clo, CJC cjc) {
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c6 A[PHI: r8
      0x00c6: PHI (r8v1 java.lang.String) = 
      (r8v0 java.lang.String)
      (r8v0 java.lang.String)
      (r8v0 java.lang.String)
      (r8v0 java.lang.String)
      (r8v0 java.lang.String)
      (r8v2 java.lang.String)
     binds: [B:33:0x000b, B:35:0x002f, B:41:0x006a, B:43:0x007b, B:45:0x0098, B:53:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-221818799);
        C27607CyU c27607CyU = this.A0F;
        String str = "consumptionViewController";
        if (c27607CyU != null) {
            LithoView lithoView = new LithoView(c27607CyU.A04);
            AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoView);
            anonymousClass209A0a.A05 = c27607CyU.A05;
            AbstractC22354AkF.A1L(anonymousClass209A0a, lithoView);
            lithoView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.A06 = lithoView;
            C27607CyU c27607CyU2 = this.A0F;
            if (c27607CyU2 != null) {
                this.A07 = c27607CyU2.A01();
                Context context = this.A01;
                if (context != null) {
                    FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 80;
                    frameLayoutA08.setLayoutParams(layoutParams);
                    this.A03 = frameLayoutA08;
                    Context context2 = this.A01;
                    if (context2 != null) {
                        LinearLayout linearLayout = new LinearLayout(context2);
                        linearLayout.setOrientation(1);
                        linearLayout.addView(this.A06);
                        linearLayout.addView(this.A07);
                        this.A04 = linearLayout;
                        C27607CyU c27607CyU3 = this.A0F;
                        if (c27607CyU3 != null) {
                            MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(c27607CyU3.A00, null, 0);
                            AbstractC22355AkG.A15(montageViewerReactionsOverlayView, -1);
                            this.A08 = montageViewerReactionsOverlayView;
                            C27607CyU c27607CyU4 = this.A0F;
                            if (c27607CyU4 != null) {
                                FbFrameLayout fbFrameLayout = new FbFrameLayout(c27607CyU4.A00);
                                AbstractC22355AkG.A15(fbFrameLayout, -1);
                                fbFrameLayout.addView(this.A04);
                                fbFrameLayout.addView(this.A08);
                                fbFrameLayout.addView(this.A03);
                                C27607CyU c27607CyU5 = this.A0F;
                                if (c27607CyU5 != null) {
                                    c27607CyU5.A02(16);
                                    FragmentActivity activity = getActivity();
                                    if (activity != null) {
                                        activity.setRequestedOrientation(1);
                                    }
                                    Context context3 = this.A01;
                                    if (context3 != null) {
                                        this.A02 = AbstractC22361AkM.A07(context3);
                                        ((C34911ev) C272118f.A01(67673)).A01(fbFrameLayout, this, "notes_consumption");
                                        InputMethodManager inputMethodManager = this.A02;
                                        if (inputMethodManager != null) {
                                            inputMethodManager.showSoftInput(fbFrameLayout, 0);
                                            C0DX.A08(1082886411, iA02);
                                            return fbFrameLayout;
                                        }
                                        str = "inputMethodManager";
                                    }
                                }
                            }
                        }
                        C24750yX.A0O(str);
                    }
                }
                C24750yX.A0O("context");
            } else {
                C24750yX.A0O(str);
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0045  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDestroy() {
        C81433qH c81433qH;
        String str;
        int iA02 = C0DX.A02(671385839);
        super.onDestroy();
        C27770D3f c27770D3f = this.A0E;
        if (c27770D3f != null) {
            c27770D3f.A06 = C17700kr.A00;
            c27770D3f.A0C = false;
            c27770D3f.A00 = 0;
            c27770D3f.A0D = false;
            c27770D3f.A0B = null;
            c27770D3f.A07 = null;
            c27770D3f.A0A = null;
        }
        this.A0K = C29988E4d.A00;
        if (this.A0L) {
            c81433qH = this.A0B;
            if (c81433qH != null) {
                str = "notesLogger";
            } else {
                c81433qH.A08();
                C27041Cns c27041Cns = (C27041Cns) AbstractC272018e.A05(83216);
                if (this.A05 != null) {
                    C273418w.A0C(c27041Cns.A00).markerEnd(91365879, (short) 4);
                    AbstractC22362AkN.A17(this);
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        activity.setRequestedOrientation(-1);
                    }
                    C0DX.A08(-1512980834, iA02);
                    return;
                }
                str = "fbUserSession";
            }
        } else {
            C145146q2 c145146q2 = this.A0S;
            if (c145146q2 == null) {
                str = "activeNowConversionLogger";
            } else {
                c145146q2.A02 = false;
                c145146q2.A00 = null;
                c145146q2.A01 = null;
                c81433qH = this.A0B;
                if (c81433qH != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-922377016);
        super.onDestroyView();
        LithoView lithoView = this.A06;
        if (lithoView != null) {
            lithoView.removeOnLayoutChangeListener(this.A0Q);
        }
        this.A06 = null;
        this.A07 = null;
        this.A08 = null;
        this.A03 = null;
        this.A04 = null;
        this.A0a.Bki(C0RG.A0C);
        C0DX.A08(1400896143, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        String str;
        int iA02 = C0DX.A02(-705946318);
        super.onPause();
        Context context = this.A01;
        if (context == null) {
            str = "context";
        } else {
            if (AbstractC31971Xk.A00(context)) {
                A06(this);
                A05(this);
            }
            C27507CwN c27507CwN = this.A0D;
            str = "notesMusicPlayerController";
            if (c27507CwN != null) {
                if (c27507CwN.A01) {
                    Note note = this.A0A;
                    if (note == null) {
                        str = "note";
                    } else {
                        c27507CwN.A00(String.valueOf(note.A09));
                        A07(this);
                    }
                }
                C0DX.A08(-13489273, iA02);
                return;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1441388677);
        super.onResume();
        if (!this.A0N) {
            C27607CyU c27607CyU = this.A0F;
            if (c27607CyU == null) {
                C24750yX.A0O("consumptionViewController");
                throw C0RU.createAndThrow();
            }
            c27607CyU.A02(16);
        }
        C0DX.A08(-1791810049, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x012b A[PHI: r10
      0x012b: PHI (r10v1 java.lang.String) = 
      (r10v0 java.lang.String)
      (r10v0 java.lang.String)
      (r10v0 java.lang.String)
      (r10v2 java.lang.String)
      (r10v3 java.lang.String)
      (r10v0 java.lang.String)
     binds: [B:84:0x0011, B:86:0x0020, B:149:0x015b, B:143:0x014e, B:137:0x0129, B:100:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0180  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C27332Csq c27332Csq;
        Function1 function1;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Context context = this.A01;
        String str = "context";
        if (context != null) {
            C137236bs c137236bs = new C137236bs(context);
            AbstractC272018e.A05(148100);
            Context context2 = this.A01;
            if (context2 == null) {
                C24750yX.A0O(str);
            } else {
                LithoView lithoView = this.A07;
                if (lithoView == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FrameLayout frameLayout = this.A03;
                if (frameLayout == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                DUQ duq = this.A0c;
                FbUserSession fbUserSession = this.A05;
                if (fbUserSession != null) {
                    C27332Csq c27332Csq2 = new C27332Csq();
                    c27332Csq2.A05 = c137236bs;
                    c27332Csq2.A03 = lithoView;
                    c27332Csq2.A00 = frameLayout;
                    c27332Csq2.A04 = duq;
                    c27332Csq2.A01 = fbUserSession;
                    c27332Csq2.A02 = AbstractC22352AkD.A0L(context2);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0H = c27332Csq2;
                    this.A0R = AbstractC44921yC.A00(view);
                    LithoView lithoView2 = this.A06;
                    if (lithoView2 == null) {
                        c27332Csq = this.A0H;
                        if (c27332Csq != null) {
                            str = "replyComposerController";
                        } else {
                            BRQ brqA02 = A02(this);
                            C27186CqH c27186CqH = (C27186CqH) this.A0Y.getValue();
                            Note note = this.A0A;
                            if (note != null) {
                                C27332Csq.A00(this, note, null, brqA02, c27186CqH, c27332Csq);
                                A04(EnumC25957CLd.A03, this);
                                BS3 bs3 = this.A0C;
                                if (bs3 != null) {
                                    ThreadKey threadKey = bs3.A05;
                                    if (threadKey != null) {
                                        FbUserSession fbUserSession2 = this.A05;
                                        if (fbUserSession2 != null) {
                                            Context context3 = this.A01;
                                            if (context3 != null) {
                                                new GA7(fbUserSession2, context3).A00(threadKey);
                                            }
                                        }
                                        C24750yX.A0O("fbUserSession");
                                    }
                                    AbstractC42681u7.A02(null, new C0215xbfffcfde(CoroutineExceptionHandler.Key), new C22689App(this, null, 16), AbstractC22355AkG.A0E(this), 2);
                                    return;
                                }
                                str = "consumptionViewDataModel";
                            }
                            C24750yX.A0O("note");
                        }
                        C24750yX.A0O(str);
                    } else {
                        Note note2 = this.A0A;
                        if (note2 == null) {
                            C24750yX.A0O("note");
                        } else {
                            if (note2.A0C == NoteTypeEnum.A02) {
                                Context context4 = this.A01;
                                if (context4 != null) {
                                    int i = C18O.A08(context4).heightPixels;
                                    this.A0U = Float.valueOf(i * (i < 1400 ? 0.35f : 0.5f));
                                    DFN dfn = new DFN(this, 3);
                                    this.A0Q = dfn;
                                    lithoView2.addOnLayoutChangeListener(dfn);
                                }
                                C24750yX.A0O(str);
                            }
                            List list = this.A0V;
                            if (list != null && this.A0W) {
                                Note note3 = this.A0A;
                                if (note3 != null) {
                                    String strValueOf = String.valueOf(note3.A05);
                                    C27770D3f c27770D3f = this.A0E;
                                    if (c27770D3f != null) {
                                        c27770D3f.A06 = list;
                                        boolean zA1W = AbstractC165627oS.A1W(list.size(), 1);
                                        c27770D3f.A0C = zA1W;
                                        if (zA1W) {
                                            if (strValueOf != null) {
                                                int i2 = 0;
                                                for (Object obj : c27770D3f.A06) {
                                                    int i3 = i2 + 1;
                                                    if (i2 < 0) {
                                                        AbstractC16250gj.A1L();
                                                        break;
                                                    } else if (C24750yX.areEqual(String.valueOf(((NoteWithUserInfo) obj).A00.A05), strValueOf)) {
                                                        break;
                                                    } else {
                                                        i2 = i3;
                                                    }
                                                }
                                                i2 = 0;
                                                c27770D3f.A00 = i2;
                                                function1 = c27770D3f.A0A;
                                                if (function1 != null) {
                                                    AbstractC165617oR.A1Z(function1, true);
                                                }
                                            } else {
                                                i2 = 0;
                                                c27770D3f.A00 = i2;
                                                function1 = c27770D3f.A0A;
                                                if (function1 != null) {
                                                }
                                            }
                                        }
                                    }
                                    LithoView lithoView3 = this.A06;
                                    if (lithoView3 != null) {
                                        C29685Dwe c29685DweA01 = C29685Dwe.A01(this, 5);
                                        C29685Dwe c29685DweA012 = C29685Dwe.A01(this, 6);
                                        C29685Dwe c29685DweA013 = C29685Dwe.A01(this, 7);
                                        C29685Dwe c29685DweA014 = C29685Dwe.A01(this, 8);
                                        C26170CVs c26170CVs = new C26170CVs();
                                        c26170CVs.A07 = c29685DweA01;
                                        c26170CVs.A06 = c29685DweA012;
                                        c26170CVs.A04 = c29685DweA013;
                                        c26170CVs.A05 = c29685DweA014;
                                        c26170CVs.A02 = AnonymousClass001.A09();
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        lithoView3.setOnTouchListener(new DFR(lithoView3, c26170CVs, 1));
                                    }
                                }
                            }
                            A07(this);
                            c27332Csq = this.A0H;
                            if (c27332Csq != null) {
                            }
                            C24750yX.A0O(str);
                        }
                    }
                } else {
                    C24750yX.A0O("fbUserSession");
                }
            }
        }
        throw C0RU.createAndThrow();
    }
}
