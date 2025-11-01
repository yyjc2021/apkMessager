package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.note.models.NoteViewerDataModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4q, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23345B4q extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "NotePromptResponseCreationFragment";
    public FbUserSession A00;
    public LithoView A01;
    public MigColorScheme A02;
    public NotePrompt A03;
    public DEc A04;
    public C27368CtZ A05;
    public HU6 A06;
    public boolean A07;
    public Context A08;
    public InputMethodManager A09;
    public InterfaceC875145m A0A;
    public NoteViewerDataModel A0B;
    public final C57162hE A0C = AbstractC22352AkD.A0Q();
    public final C0K4 A0D;
    public final C0K4 A0E;

    public C23345B4q() {
        Integer num = C0RG.A0C;
        this.A0E = AnonymousClass016.A00(num, new C22464Am4(this, 15));
        this.A0D = AnonymousClass016.A00(num, new C22464Am4(this, 14));
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        this.A08 = requireContext();
        this.A00 = C18P.A0L(this);
        Context context = this.A08;
        if (context == null) {
            C24750yX.A0O("context");
            throw C0RU.createAndThrow();
        }
        this.A02 = AbstractC22354AkF.A0h(context, 66203);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Object objA0r = AbstractC22355AkG.A0r(NotePrompt.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(NotePrompt.class);
            }
            NotePrompt notePrompt = (NotePrompt) AbstractC22358AkJ.A0I(bundle2, creator, NotePrompt.class, "note_prompt");
            if (notePrompt != null) {
                this.A03 = notePrompt;
                Bundle bundle3 = this.mArguments;
                if (bundle3 != null) {
                    Object objA0r2 = AbstractC22355AkG.A0r(NoteViewerDataModel.class);
                    if (!(objA0r2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r2) == null) {
                        throw AbstractC22361AkM.A0i(NoteViewerDataModel.class);
                    }
                    NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) AbstractC22358AkJ.A0I(bundle3, creator2, NoteViewerDataModel.class, "note_viewer_data_model");
                    if (noteViewerDataModel != null) {
                        this.A0B = noteViewerDataModel;
                        Bundle bundle4 = this.mArguments;
                        this.A07 = bundle4 != null ? bundle4.getBoolean("is_prompt_owner") : false;
                        return;
                    }
                }
                throw AnonymousClass001.A0P("Note viewer data model required");
            }
        }
        throw AnonymousClass001.A0P("Note Prompt required");
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C27368CtZ c27368CtZ = this.A05;
        if (c27368CtZ == null) {
            C24750yX.A0O("notePromptResponseCreationController");
            throw C0RU.createAndThrow();
        }
        c27368CtZ.A08.Bvr();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1107644986);
        this.A09 = AbstractC22361AkM.A07(requireContext());
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        this.A06 = new HU6(lithoViewA0Q);
        C0DX.A08(835704818, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-433468769);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-1858291798, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        LithoView lithoView;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0A = AbstractC44921yC.A00(view);
        AbstractC272018e.A05(148103);
        Context context = this.A08;
        if (context == null) {
            str = "context";
        } else {
            MigColorScheme migColorScheme = this.A02;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    InterfaceC875145m interfaceC875145m = this.A0A;
                    if (interfaceC875145m == null) {
                        str = "contentViewManager";
                    } else {
                        InputMethodManager inputMethodManager = this.A09;
                        if (inputMethodManager == null) {
                            str = "inputMethodManager";
                        } else {
                            NotePrompt notePrompt = this.A03;
                            if (notePrompt != null) {
                                C27368CtZ c27368CtZ = new C27368CtZ();
                                c27368CtZ.A00 = context;
                                c27368CtZ.A06 = migColorScheme;
                                c27368CtZ.A03 = fbUserSession;
                                c27368CtZ.A02 = this;
                                c27368CtZ.A04 = interfaceC875145m;
                                c27368CtZ.A01 = inputMethodManager;
                                c27368CtZ.A07 = notePrompt;
                                c27368CtZ.A05 = C273318u.A00(82684);
                                c27368CtZ.A0A = AnonymousClass016.A00(C0RG.A0C, C29557Dua.A00);
                                c27368CtZ.A08 = new DUN(c27368CtZ);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A05 = c27368CtZ;
                                str = "fbUserSession";
                                if (this.A04 != null) {
                                    lithoView = this.A01;
                                    if (lithoView != null) {
                                        return;
                                    }
                                    FbUserSession fbUserSession2 = this.A00;
                                    if (fbUserSession2 != null) {
                                        MigColorScheme migColorScheme2 = this.A02;
                                        if (migColorScheme2 != null) {
                                            NotePrompt notePrompt2 = this.A03;
                                            if (notePrompt2 != null) {
                                                boolean z = this.A07;
                                                C27368CtZ c27368CtZ2 = this.A05;
                                                if (c27368CtZ2 == null) {
                                                    str = "notePromptResponseCreationController";
                                                } else {
                                                    DUN dun = c27368CtZ2.A08;
                                                    C57162hE c57162hE = this.A0C;
                                                    DEU deu = (DEU) this.A0E.getValue();
                                                    DEc dEc = this.A04;
                                                    if (dEc == null) {
                                                        str = "textWatcher";
                                                    } else {
                                                        HU6 hu6 = this.A06;
                                                        if (hu6 != null) {
                                                            C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(this.A0D.getValue());
                                                            AbstractC22361AkM.A0z(5, dun, c57162hE, deu);
                                                            C24750yX.A0G(c81433qH, 12);
                                                            C24825Bm2 c24825Bm2 = new C24825Bm2();
                                                            c24825Bm2.A04 = fbUserSession2;
                                                            c24825Bm2.A06 = migColorScheme2;
                                                            c24825Bm2.A07 = notePrompt2;
                                                            c24825Bm2.A0B = z;
                                                            c24825Bm2.A09 = dun;
                                                            c24825Bm2.A01 = 60;
                                                            c24825Bm2.A05 = c57162hE;
                                                            c24825Bm2.A02 = deu;
                                                            c24825Bm2.A03 = dEc;
                                                            c24825Bm2.A00 = 1.0f;
                                                            c24825Bm2.A0A = hu6;
                                                            c24825Bm2.A08 = c81433qH;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            lithoView.A11(c24825Bm2);
                                                            return;
                                                        }
                                                        str = "softInputStateHelper";
                                                    }
                                                }
                                            } else {
                                                str = "notePrompt";
                                            }
                                        }
                                    }
                                } else {
                                    FbUserSession fbUserSession3 = this.A00;
                                    if (fbUserSession3 != null) {
                                        this.A04 = new DEc(AbstractC22355AkG.A0E(this), fbUserSession3, false);
                                        lithoView = this.A01;
                                        if (lithoView != null) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
