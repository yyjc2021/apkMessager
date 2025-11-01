package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4R extends C62082rd {
    public static final C27422Cup A0B = new C27422Cup();
    public static final String __redex_internal_original_name = "NotePromptResponseSelfConsumptionFragment";
    public C27561Cxa A00;
    public FbUserSession A01;
    public InterfaceC875145m A02;
    public LithoView A03;
    public MigColorScheme A04;
    public NotePromptResponse A05;
    public BS3 A06;
    public NoteViewerDataModel A07;
    public boolean A08;
    public boolean A09;
    public final C273418w A0A = AbstractC22354AkF.A0P();

    public static final void A01(B4R b4r) {
        String str;
        LithoView lithoView = b4r.A03;
        if (lithoView != null) {
            FbUserSession fbUserSession = b4r.A01;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                NotePromptResponse notePromptResponse = b4r.A05;
                if (notePromptResponse == null) {
                    str = "notePromptResponse";
                } else {
                    boolean z = b4r.A09;
                    MigColorScheme migColorScheme = b4r.A04;
                    if (migColorScheme == null) {
                        str = "colorScheme";
                    } else {
                        C27561Cxa c27561Cxa = b4r.A00;
                        str = "notePromptResponseSelfConsumptionController";
                        if (c27561Cxa != null) {
                            EB5 eb5 = c27561Cxa.A0B;
                            BS3 bs3 = b4r.A06;
                            if (bs3 != null) {
                                List list = c27561Cxa.A0D;
                                boolean z2 = c27561Cxa.A0I;
                                C18O.A1P(eb5, 5, list);
                                C24744Bkj c24744Bkj = new C24744Bkj();
                                c24744Bkj.A00 = fbUserSession;
                                c24744Bkj.A02 = notePromptResponse;
                                c24744Bkj.A06 = z;
                                c24744Bkj.A01 = migColorScheme;
                                c24744Bkj.A04 = eb5;
                                c24744Bkj.A03 = bs3;
                                c24744Bkj.A05 = list;
                                c24744Bkj.A07 = z2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24744Bkj);
                                return;
                            }
                            str = "consumptionViewDataModel";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        this.A01 = C18P.A0L(this);
        this.A04 = AbstractC22361AkM.A0V(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(NotePromptResponse.class.getDeclaredField("CREATOR"));
            if (creatorA0F == null) {
                throw AbstractC22361AkM.A0i(NotePromptResponse.class);
            }
            NotePromptResponse notePromptResponse = (NotePromptResponse) AbstractC22358AkJ.A0I(bundle2, creatorA0F, NotePromptResponse.class, "note_prompt_response_metadata");
            if (notePromptResponse != null) {
                this.A05 = notePromptResponse;
                Bundle bundle3 = this.mArguments;
                if (bundle3 != null) {
                    Object objA0r = AbstractC22355AkG.A0r(NoteViewerDataModel.class);
                    if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                        throw AbstractC22361AkM.A0i(NoteViewerDataModel.class);
                    }
                    NoteViewerDataModel noteViewerDataModel = (NoteViewerDataModel) AbstractC22358AkJ.A0I(bundle3, creator, NoteViewerDataModel.class, "note_viewer_data_model");
                    if (noteViewerDataModel != null) {
                        this.A07 = noteViewerDataModel;
                        Bundle bundle4 = this.mArguments;
                        this.A09 = bundle4 != null ? bundle4.getBoolean("is_note_prompt_owner") : false;
                        NoteViewerDataModel noteViewerDataModel2 = this.A07;
                        String str = "noteViewerDataModel";
                        if (noteViewerDataModel2 != null) {
                            this.A08 = noteViewerDataModel2.A02 != null;
                            Context contextRequireContext = requireContext();
                            NoteViewerDataModel noteViewerDataModel3 = this.A07;
                            if (noteViewerDataModel3 != null) {
                                EnumC131656Hr enumC131656Hr = noteViewerDataModel3.A01;
                                EnumC56827SXp enumC56827SXp = noteViewerDataModel3.A02;
                                NotePromptResponse notePromptResponse2 = this.A05;
                                if (notePromptResponse2 != null) {
                                    this.A06 = new BS3(contextRequireContext, enumC131656Hr, enumC56827SXp, null, null, noteViewerDataModel3.A03, notePromptResponse2.A03, noteViewerDataModel3.A04, noteViewerDataModel3.A00, false, noteViewerDataModel3.A05);
                                    return;
                                }
                                str = "notePromptResponse";
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                throw AnonymousClass001.A0P("Note viewer data model required");
            }
        }
        throw AnonymousClass001.A0P("Prompt response metadata required");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1213199169);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A03 = lithoViewA0Q;
        C0DX.A08(104485328, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1863280927);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(-938527950, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x010a  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        Context contextA02 = AbstractC22354AkF.A02(this, 164163);
        FbUserSession fbUserSession = this.A01;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(this);
            InterfaceC875145m interfaceC875145m = this.A02;
            if (interfaceC875145m == null) {
                str = "contentViewManager";
            } else {
                MigColorScheme migColorScheme = this.A04;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    NotePromptResponse notePromptResponse = this.A05;
                    if (notePromptResponse == null) {
                        C24750yX.A0O("notePromptResponse");
                    } else {
                        NoteViewerDataModel noteViewerDataModel = this.A07;
                        if (noteViewerDataModel == null) {
                            str = "noteViewerDataModel";
                        } else {
                            boolean z = this.A09;
                            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(this, 118);
                            C27561Cxa c27561Cxa = new C27561Cxa();
                            c27561Cxa.A00 = contextA02;
                            c27561Cxa.A03 = fbUserSession;
                            c27561Cxa.A01 = this;
                            c27561Cxa.A02 = lifecycleCoroutineScopeA0E;
                            c27561Cxa.A05 = interfaceC875145m;
                            c27561Cxa.A08 = migColorScheme;
                            c27561Cxa.A09 = notePromptResponse;
                            c27561Cxa.A0A = noteViewerDataModel;
                            c27561Cxa.A0H = z;
                            c27561Cxa.A0G = c22615AoZA0w;
                            c27561Cxa.A06 = C273318u.A00(82684);
                            Integer num = C0RG.A0C;
                            c27561Cxa.A0F = C29685Dwe.A00(num, c27561Cxa, 33);
                            c27561Cxa.A0I = true;
                            c27561Cxa.A0D = C17700kr.A00;
                            c27561Cxa.A0E = C29685Dwe.A00(num, c27561Cxa, 32);
                            c27561Cxa.A04 = new C34631eO(500L);
                            c27561Cxa.A0C = new C22617Aoc(c27561Cxa, 1);
                            c27561Cxa.A0B = new DUL(c27561Cxa);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A00 = c27561Cxa;
                            NotePromptResponse notePromptResponse2 = this.A05;
                            if (notePromptResponse2 != null) {
                                AbstractC42681u7.A02(null, null, new C29053DmF(c27561Cxa, String.valueOf(notePromptResponse2.A01), null, 39), c27561Cxa.A02, 3);
                                C27561Cxa c27561Cxa2 = this.A00;
                                if (c27561Cxa2 != null) {
                                    if (this.A08) {
                                        C273418w.A0G(this.A0A);
                                        if (this.A01 != null) {
                                            boolean z2 = C18N.A1X(C1CO.A03(), 72340576555243044L) ? false : true;
                                            c27561Cxa2.A0I = z2;
                                            C27561Cxa c27561Cxa3 = this.A00;
                                            if (c27561Cxa3 != null) {
                                                c27561Cxa3.A07 = new C30296EHb(c27561Cxa3.A00, c27561Cxa3.A0C, false, true);
                                                getParentFragmentManager().A1M(new DG6(this, 17), this, "SelfConsumptionActionSheetFragment");
                                                A01(this);
                                                return;
                                            }
                                        }
                                    }
                                }
                                C24750yX.A0O("notePromptResponseSelfConsumptionController");
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}
