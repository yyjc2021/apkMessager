package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.note.settings.audiencepicker.C0212x42f1cdf4;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.B4z, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23353B4z extends C62082rd implements C4AH {
    public static final int A0H = View.generateViewId();
    public static final String __redex_internal_original_name = "NotesAudiencePickerFragment";
    public Context A00;
    public InputMethodManager A01;
    public FbUserSession A02;
    public LithoView A03;
    public C30601EVp A04;
    public MigColorScheme A05;
    public C81443qI A06;
    public EB7 A07;
    public C23141Axs A08;
    public NotesAudienceControlType A09;
    public C126815yE A0A;
    public Function1 A0B;
    public Function1 A0C;
    public InterfaceC875145m A0D;
    public final InterfaceC44298KuJ A0G = new C35238Gnx(this, 3);
    public final View.OnClickListener A0F = new ViewOnClickListenerC27913DEm(this, 0);
    public final C27044Cnv A0E = new C27044Cnv(this);

    public static final void A01(C23353B4z c23353B4z) {
        String str;
        InputMethodManager inputMethodManager = c23353B4z.A01;
        if (inputMethodManager == null) {
            str = "inputMethodManager";
        } else {
            LithoView lithoView = c23353B4z.A03;
            inputMethodManager.hideSoftInputFromWindow(lithoView != null ? lithoView.getWindowToken() : null, 0);
            C23141Axs c23141Axs = c23353B4z.A08;
            if (c23141Axs == null) {
                str = "viewModel";
            } else {
                AbstractC22357AkI.A0G(c23141Axs.A04).A00(c23141Axs.A03, ImmutableList.m410of());
                AbstractC22357AkI.A0G(c23141Axs.A04).A00(c23141Axs.A01, false);
                InterfaceC875145m interfaceC875145m = c23353B4z.A0D;
                str = "contentViewManager";
                if (interfaceC875145m != null) {
                    if (!interfaceC875145m.Baj()) {
                        return;
                    }
                    InterfaceC875145m interfaceC875145m2 = c23353B4z.A0D;
                    if (interfaceC875145m2 != null) {
                        interfaceC875145m2.Coh(__redex_internal_original_name);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C23353B4z c23353B4z, ImmutableList immutableList) {
        String str;
        AbstractC272018e.A05(68418);
        C23141Axs c23141Axs = c23353B4z.A08;
        if (c23141Axs == null) {
            str = "viewModel";
        } else {
            if (immutableList != null) {
                AbstractC22357AkI.A0G(c23141Axs.A04).A00(c23141Axs.A02, immutableList);
            }
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(c23353B4z);
            if (c23353B4z.A02 != null) {
                C30601EVp c30601EVpA02 = C30601EVp.A02(AbstractC33222Fly.A00(C18N.A1X(C1CO.A03(), 72340576548886019L) ? FL0.NOTES_TOP_FRIENDS : FL0.NOTES, immutableList, true, false, true, true, false));
                c23353B4z.A04 = c30601EVpA02;
                C0A7 c0a7 = new C0A7(c0x0A0C);
                c0a7.A0O(c30601EVpA02, A0H);
                c0a7.A07();
                C30601EVp c30601EVp = c23353B4z.A04;
                if (c30601EVp != null) {
                    c30601EVp.A0G = c23353B4z.A0G;
                    c30601EVp.A01 = c23353B4z.A0F;
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A0A = (C126815yE) C1C7.A05(fbUserSessionA0L, 83208);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                this.A06 = (C81443qI) C1C7.A05(fbUserSession, 83213);
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 != null) {
                    this.A07 = (EB7) C1C7.A05(fbUserSession2, 65623);
                    Context context = this.A00;
                    if (context != null) {
                        this.A01 = AbstractC22361AkM.A07(context);
                        return;
                    }
                    str = "context";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    @Override // p000X.C4AH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        String str;
        int i;
        C23141Axs c23141Axs;
        NotesAudienceControlType notesAudienceControlType = this.A09;
        if (notesAudienceControlType == null) {
            str = "selectedOptionTag";
        } else {
            NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.A03;
            str = "notesCreationLogger";
            C81443qI c81443qI = this.A06;
            if (notesAudienceControlType == notesAudienceControlType2) {
                if (c81443qI != null) {
                    i = 8;
                    c81443qI.A07(i);
                    c23141Axs = this.A08;
                    if (c23141Axs != null) {
                        str = "viewModel";
                    } else {
                        if (!C18O.A1Y(c23141Axs.A00.getValue(), true)) {
                            A01(this);
                            return true;
                        }
                        AbstractC272018e.A05(68401);
                        Context context = this.A00;
                        if (context == null) {
                            str = "context";
                        } else {
                            MigColorScheme migColorScheme = this.A05;
                            if (migColorScheme != null) {
                                C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
                                c23061AwO.A0M(2132034933);
                                c23061AwO.A05(2132029271);
                                DDF.A03(c23061AwO, this, 131, 2132029269);
                                DDF.A04(c23061AwO, this, 132, 2132029270);
                                AbstractC22355AkG.A17(c23061AwO);
                                return true;
                            }
                            str = "userColorScheme";
                        }
                    }
                }
            } else if (c81443qI != null) {
                i = 16;
                c81443qI.A07(i);
                c23141Axs = this.A08;
                if (c23141Axs != null) {
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1853831451);
        Context context = this.A00;
        if (context != null) {
            LithoView lithoView = new LithoView(AbstractC22352AkD.A0L(context));
            lithoView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            this.A03 = lithoView;
            Context context2 = this.A00;
            if (context2 != null) {
                FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context2);
                frameLayoutA08.setId(A0H);
                AbstractC22356AkH.A15(frameLayoutA08, -1);
                Context context3 = this.A00;
                if (context3 != null) {
                    LinearLayout linearLayout = new LinearLayout(context3);
                    linearLayout.setOrientation(1);
                    linearLayout.addView(this.A03);
                    linearLayout.addView(frameLayoutA08);
                    this.A08 = (C23141Axs) new ViewModelProvider(this, new C27964DGm()).get(AbstractC93734aB.A1G(C23141Axs.class));
                    AbstractC42681u7.A02(null, new C0212x42f1cdf4(CoroutineExceptionHandler.Key, this), new C22689App(this, null, 15), AbstractC22355AkG.A0E(this), 2);
                    C0DX.A08(-1594701930, iA02);
                    return linearLayout;
                }
            }
        }
        C24750yX.A0O("context");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(130930585);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(-304571373, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0D = AbstractC44921yC.A00(view);
        Context context = this.A00;
        if (context == null) {
            str = "context";
        } else {
            this.A05 = AbstractC22354AkF.A0h(context, 66203);
            C23141Axs c23141Axs = this.A08;
            if (c23141Axs != null) {
                DGL.A00(getViewLifecycleOwner(), c23141Axs.A00, new C29977E3s(this, 46), 122);
                return;
            }
            str = "viewModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
