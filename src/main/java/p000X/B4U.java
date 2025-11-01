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
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptPaginationInfo;
import com.facebook.presence.note.loader.NotePromptResponsesLoader;
import com.facebook.presence.note.loader.NotePromptsLoader;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.presence.note.p096ui.consumption.prompts.C0218x9d87014a;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4U extends C62082rd {
    public static final String __redex_internal_original_name = "NotePromptConsumptionFragment";
    public FbUserSession A00;
    public NotePrompt A01;
    public NotePromptPaginationInfo A02;
    public NotePromptResponsesLoader A03;
    public C27365CtU A04;
    public boolean A05;
    public InterfaceC875145m A06;
    public LithoView A07;
    public MigColorScheme A08;
    public NotePromptsLoader A09;
    public BS3 A0A;
    public NoteViewerDataModel A0B;
    public final Function0 A0E = C29685Dwe.A01(this, 28);
    public final List A0C = AnonymousClass001.A0t();
    public final C0K4 A0D = AnonymousClass016.A01(C29685Dwe.A01(this, 27));

    public static final void A01(B4U b4u) {
        String str;
        LithoView lithoView = b4u.A07;
        if (lithoView != null) {
            FbUserSession fbUserSession = b4u.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                NotePrompt notePrompt = b4u.A01;
                if (notePrompt == null) {
                    str = "notePrompt";
                } else {
                    List list = b4u.A0C;
                    BS3 bs3 = b4u.A0A;
                    if (bs3 == null) {
                        str = "consumptionViewDataModel";
                    } else {
                        C27365CtU c27365CtU = b4u.A04;
                        if (c27365CtU == null) {
                            str = "consumptionController";
                        } else {
                            EB2 eb2 = c27365CtU.A08;
                            MigColorScheme migColorScheme = b4u.A08;
                            if (migColorScheme != null) {
                                C81433qH c81433qH = (C81433qH) AbstractC165617oR.A0o(b4u.A0D.getValue());
                                Function0 function0 = b4u.A0E;
                                AbstractC22361AkM.A0z(5, eb2, c81433qH, function0);
                                C24743Bki c24743Bki = new C24743Bki();
                                c24743Bki.A00 = fbUserSession;
                                c24743Bki.A02 = notePrompt;
                                c24743Bki.A06 = list;
                                c24743Bki.A04 = bs3;
                                c24743Bki.A05 = eb2;
                                c24743Bki.A01 = migColorScheme;
                                c24743Bki.A03 = c81433qH;
                                c24743Bki.A07 = function0;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24743Bki);
                                return;
                            }
                            str = "colorScheme";
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A02(B4U b4u, String str) {
        if (str == null) {
            b4u.A0C.clear();
        }
        AbstractC42681u7.A02(null, new C0218x9d87014a(CoroutineExceptionHandler.Key), new C22550AnU(b4u, str, null, 42), AbstractC22355AkG.A0E(b4u), 2);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Parcelable.Creator creator;
        NotePrompt notePrompt;
        Parcelable.Creator creator2;
        NoteViewerDataModel noteViewerDataModel;
        this.A00 = C18P.A0L(this);
        this.A08 = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            this.A09 = (NotePromptsLoader) C1C7.A02(null, fbUserSession, 83312);
            Bundle bundleRequireArguments = requireArguments();
            Object objA0r = AbstractC22355AkG.A0r(NotePrompt.class);
            if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                throw AbstractC22361AkM.A0i(NotePrompt.class);
            }
            Parcelable parcelableA0I = AbstractC22358AkJ.A0I(bundleRequireArguments, creator, NotePrompt.class, "note_prompt_metadata");
            if (!(parcelableA0I instanceof NotePrompt) || (notePrompt = (NotePrompt) parcelableA0I) == null) {
                throw AnonymousClass001.A0P("NotePrompt required");
            }
            this.A01 = notePrompt;
            Bundle bundleRequireArguments2 = requireArguments();
            Object objA0r2 = AbstractC22355AkG.A0r(NoteViewerDataModel.class);
            if (!(objA0r2 instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r2) == null) {
                throw AbstractC22361AkM.A0i(NoteViewerDataModel.class);
            }
            Parcelable parcelableA0I2 = AbstractC22358AkJ.A0I(bundleRequireArguments2, creator2, NoteViewerDataModel.class, "note_viewer_data_model");
            if (!(parcelableA0I2 instanceof NoteViewerDataModel) || (noteViewerDataModel = (NoteViewerDataModel) parcelableA0I2) == null) {
                throw AnonymousClass001.A0P("NoteViewerDataModel required");
            }
            this.A0B = noteViewerDataModel;
            Context contextRequireContext = requireContext();
            NoteViewerDataModel noteViewerDataModel2 = this.A0B;
            if (noteViewerDataModel2 == null) {
                C24750yX.A0O("noteViewerDataModel");
            } else {
                EnumC131656Hr enumC131656Hr = noteViewerDataModel2.A01;
                EnumC56827SXp enumC56827SXp = noteViewerDataModel2.A02;
                NotePrompt notePrompt2 = this.A01;
                if (notePrompt2 == null) {
                    str = "notePrompt";
                } else {
                    this.A0A = new BS3(contextRequireContext, enumC131656Hr, enumC56827SXp, null, null, noteViewerDataModel2.A03, notePrompt2.A06, noteViewerDataModel2.A04, noteViewerDataModel2.A00, false, noteViewerDataModel2.A05);
                    Context contextA02 = AbstractC22354AkF.A02(this, 83313);
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        NotePromptResponsesLoader notePromptResponsesLoader = new NotePromptResponsesLoader();
                        notePromptResponsesLoader.A00 = contextA02;
                        notePromptResponsesLoader.A01 = fbUserSession2;
                        notePromptResponsesLoader.A02 = new AtomicBoolean(false);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A03 = notePromptResponsesLoader;
                        Iterator it = AbstractC165617oR.A0y("PromptResponseCreationFragment", "PromptResponseSelfConsumptionFragment").iterator();
                        while (it.hasNext()) {
                            getParentFragmentManager().A1M(new DG6(this, 15), this, AnonymousClass001.A0h(it));
                        }
                        Iterator it2 = C24750yX.A07("NotePromptActionSheetFragment").iterator();
                        while (it2.hasNext()) {
                            getChildFragmentManager().A1M(new DG6(this, 16), this, AnonymousClass001.A0h(it2));
                        }
                        A02(this, null);
                        return;
                    }
                }
                C24750yX.A0O(str);
            }
        } else {
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2137166634);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A07 = lithoViewA0Q;
        C0DX.A08(662800247, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1488520886);
        super.onDestroyView();
        this.A0C.clear();
        this.A02 = null;
        this.A07 = null;
        if (this.A05) {
            NotePromptsLoader notePromptsLoader = this.A09;
            if (notePromptsLoader == null) {
                C24750yX.A0O("promptLoader");
                throw C0RU.createAndThrow();
            }
            requireContext();
            NotePromptsLoader.A01(notePromptsLoader.A01, notePromptsLoader);
        }
        C0DX.A08(2057750896, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A06 = AbstractC44921yC.A00(view);
        Context contextA02 = AbstractC22354AkF.A02(this, 164161);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            InterfaceC875145m interfaceC875145m = this.A06;
            if (interfaceC875145m == null) {
                str = "contentViewManager";
            } else {
                NotePrompt notePrompt = this.A01;
                str = "notePrompt";
                if (notePrompt != null) {
                    NoteViewerDataModel noteViewerDataModel = this.A0B;
                    if (noteViewerDataModel != null) {
                        boolean zA1Y = AbstractC22356AkH.A1Y(fbUserSession, notePrompt.A06.A17);
                        LifecycleCoroutineScope lifecycleCoroutineScopeA0E = AbstractC22355AkG.A0E(this);
                        C0X0 childFragmentManager = getChildFragmentManager();
                        C24750yX.A0G(childFragmentManager, 8);
                        C27365CtU c27365CtU = new C27365CtU();
                        c27365CtU.A00 = contextA02;
                        c27365CtU.A03 = fbUserSession;
                        c27365CtU.A04 = interfaceC875145m;
                        c27365CtU.A06 = notePrompt;
                        c27365CtU.A07 = noteViewerDataModel;
                        c27365CtU.A09 = zA1Y;
                        c27365CtU.A02 = lifecycleCoroutineScopeA0E;
                        c27365CtU.A01 = childFragmentManager;
                        c27365CtU.A05 = AbstractC29061Hl.A02(fbUserSession, 83211);
                        c27365CtU.A08 = new DUK(c27365CtU, 2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A04 = c27365CtU;
                        A01(this);
                        return;
                    }
                    str = "noteViewerDataModel";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
