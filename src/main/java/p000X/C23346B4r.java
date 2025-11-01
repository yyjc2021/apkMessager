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
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.reaction.MontageViewerReactionsOverlayView;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.models.NoteViewerDataModel;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4r, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23346B4r extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "NotePromptResponseConsumptionFragment";
    public FbUserSession A00;
    public LithoView A01;
    public MigColorScheme A02;
    public NotePromptResponse A03;
    public BS3 A04;
    public C27617Cyh A05;
    public InputMethodManager A06;
    public FrameLayout A07;
    public LinearLayout A08;
    public InterfaceC875145m A09;
    public LithoView A0A;
    public MontageViewerReactionsOverlayView A0B;
    public C27607CyU A0C;
    public final C1071651o A0D = new C1071651o(C0RG.A00);

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        C1071651o c1071651o;
        Integer num;
        super.A1P(z, z2);
        C27607CyU c27607CyU = this.A0C;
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

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        ThreadKey threadKey;
        NoteViewerDataModel noteViewerDataModel;
        EnumC131656Hr enumC131656Hr;
        Parcelable.Creator creator;
        Parcelable.Creator creator2;
        this.A00 = C18P.A0L(this);
        this.A02 = AbstractC22361AkM.A0V(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable.Creator creatorA0F = AbstractC22360AkL.A0F(NotePromptResponse.class.getDeclaredField("CREATOR"));
            if (creatorA0F == null) {
                throw AbstractC22361AkM.A0i(NotePromptResponse.class);
            }
            NotePromptResponse notePromptResponse = (NotePromptResponse) AbstractC22358AkJ.A0I(bundle2, creatorA0F, NotePromptResponse.class, "note_prompt_response");
            if (notePromptResponse != null) {
                this.A03 = notePromptResponse;
                Bundle bundle3 = this.mArguments;
                if (bundle3 != null) {
                    Object objA0r = AbstractC22355AkG.A0r(ThreadKey.class);
                    if (!(objA0r instanceof Parcelable.Creator) || (creator2 = (Parcelable.Creator) objA0r) == null) {
                        throw AbstractC22361AkM.A0i(ThreadKey.class);
                    }
                    threadKey = (ThreadKey) AbstractC22358AkJ.A0I(bundle3, creator2, ThreadKey.class, "thread_key");
                } else {
                    threadKey = null;
                }
                Bundle bundle4 = this.mArguments;
                if (bundle4 != null) {
                    Object objA0r2 = AbstractC22355AkG.A0r(NoteViewerDataModel.class);
                    if (!(objA0r2 instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r2) == null) {
                        throw AbstractC22361AkM.A0i(NoteViewerDataModel.class);
                    }
                    noteViewerDataModel = (NoteViewerDataModel) AbstractC22358AkJ.A0I(bundle4, creator, NoteViewerDataModel.class, "note_viewer_data_model");
                } else {
                    noteViewerDataModel = null;
                }
                Context contextRequireContext = requireContext();
                if (noteViewerDataModel == null || (enumC131656Hr = noteViewerDataModel.A01) == null) {
                    throw AnonymousClass001.A0P("Entry point required");
                }
                EnumC56827SXp enumC56827SXp = noteViewerDataModel.A02;
                NotePromptResponse notePromptResponse2 = this.A03;
                if (notePromptResponse2 == null) {
                    C24750yX.A0O("response");
                } else {
                    User user = notePromptResponse2.A03;
                    EnumC51172Oe enumC51172Oe = noteViewerDataModel.A04;
                    NavigationTrigger navigationTrigger = noteViewerDataModel.A03;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0P("Thread key required");
                    }
                    this.A04 = new BS3(contextRequireContext, enumC131656Hr, enumC56827SXp, null, threadKey, navigationTrigger, user, enumC51172Oe, noteViewerDataModel.A00, false, noteViewerDataModel.A05);
                    AbstractC272018e.A05(148097);
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        Context contextRequireContext2 = requireContext();
                        View view = this.mView;
                        FragmentActivity activity = getActivity();
                        Window window = activity != null ? activity.getWindow() : null;
                        C1071651o c1071651o = this.A0D;
                        C24750yX.A0G(c1071651o, 5);
                        C27607CyU c27607CyU = new C27607CyU();
                        c27607CyU.A03 = fbUserSession;
                        c27607CyU.A00 = contextRequireContext2;
                        c27607CyU.A01 = view;
                        c27607CyU.A02 = window;
                        c27607CyU.A05 = c1071651o;
                        c27607CyU.A04 = AbstractC22352AkD.A0L(contextRequireContext2);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0C = c27607CyU;
                        return;
                    }
                    C18N.A1A();
                }
                throw C0RU.createAndThrow();
            }
        }
        throw AnonymousClass001.A0P("Prompt response required");
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C27617Cyh c27617Cyh = this.A05;
        if (c27617Cyh == null) {
            C24750yX.A0O("responseConsumptionController");
            throw C0RU.createAndThrow();
        }
        if (!c27617Cyh.A0I) {
            return false;
        }
        c27617Cyh.A02();
        c27617Cyh.A01();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1959168638);
        C27607CyU c27607CyU = this.A0C;
        String str = "consumptionViewController";
        if (c27607CyU != null) {
            LithoView lithoView = new LithoView(c27607CyU.A04);
            AnonymousClass209 anonymousClass209A0a = AbstractC22354AkF.A0a(lithoView);
            anonymousClass209A0a.A05 = c27607CyU.A05;
            AbstractC22354AkF.A1L(anonymousClass209A0a, lithoView);
            lithoView.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
            this.A01 = lithoView;
            C27607CyU c27607CyU2 = this.A0C;
            if (c27607CyU2 != null) {
                this.A0A = c27607CyU2.A01();
                FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 80;
                frameLayoutA0K.setLayoutParams(layoutParams);
                this.A07 = frameLayoutA0K;
                LinearLayout linearLayout = new LinearLayout(requireContext());
                linearLayout.setOrientation(1);
                linearLayout.addView(this.A01);
                linearLayout.addView(this.A0A);
                this.A08 = linearLayout;
                C27607CyU c27607CyU3 = this.A0C;
                if (c27607CyU3 != null) {
                    MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = new MontageViewerReactionsOverlayView(c27607CyU3.A00, null, 0);
                    AbstractC22355AkG.A15(montageViewerReactionsOverlayView, -1);
                    this.A0B = montageViewerReactionsOverlayView;
                    C27607CyU c27607CyU4 = this.A0C;
                    if (c27607CyU4 != null) {
                        FbFrameLayout fbFrameLayout = new FbFrameLayout(c27607CyU4.A00);
                        AbstractC22355AkG.A15(fbFrameLayout, -1);
                        fbFrameLayout.addView(this.A08);
                        fbFrameLayout.addView(this.A0B);
                        fbFrameLayout.addView(this.A07);
                        C27607CyU c27607CyU5 = this.A0C;
                        if (c27607CyU5 != null) {
                            c27607CyU5.A02(16);
                            FragmentActivity activity = getActivity();
                            if (activity != null) {
                                activity.setRequestedOrientation(1);
                            }
                            InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(requireContext());
                            this.A06 = inputMethodManagerA07;
                            if (inputMethodManagerA07 != null) {
                                inputMethodManagerA07.showSoftInput(fbFrameLayout, 0);
                                C0DX.A08(1212551086, iA02);
                                return fbFrameLayout;
                            }
                            str = "inputMethodManager";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1885539866);
        super.onDestroy();
        AbstractC22362AkN.A17(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.setRequestedOrientation(-1);
        }
        C0DX.A08(526997235, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1428992360);
        super.onDestroyView();
        this.A01 = null;
        this.A0A = null;
        this.A0B = null;
        this.A07 = null;
        this.A08 = null;
        this.A0D.Bki(C0RG.A0C);
        C0DX.A08(-1532475904, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1392468703);
        super.onPause();
        if (AbstractC31971Xk.A00(requireContext())) {
            C27617Cyh c27617Cyh = this.A05;
            if (c27617Cyh != null) {
                c27617Cyh.A02();
                C27617Cyh c27617Cyh2 = this.A05;
                if (c27617Cyh2 != null) {
                    c27617Cyh2.A01();
                }
            }
            C24750yX.A0O("responseConsumptionController");
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-1149861025, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(-899756377);
        super.onResume();
        C27617Cyh c27617Cyh = this.A05;
        if (c27617Cyh != null) {
            if (!c27617Cyh.A0I) {
                C27607CyU c27607CyU = this.A0C;
                if (c27607CyU == null) {
                    str = "consumptionViewController";
                } else {
                    c27607CyU.A02(16);
                }
            }
            C0DX.A08(-1921994596, iA02);
            return;
        }
        str = "responseConsumptionController";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        C27617Cyh c27617Cyh;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A09 = AbstractC44921yC.A00(view);
        Context contextA02 = AbstractC22354AkF.A02(this, 164162);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession == null) {
            C24750yX.A0O(str);
        } else {
            InterfaceC875145m interfaceC875145m = this.A09;
            if (interfaceC875145m == null) {
                str = "contentViewManager";
            } else {
                NotePromptResponse notePromptResponse = this.A03;
                if (notePromptResponse == null) {
                    str = "response";
                } else {
                    BS3 bs3 = this.A04;
                    String str2 = "consumptionViewDataModel";
                    if (bs3 != null) {
                        InputMethodManager inputMethodManager = this.A06;
                        if (inputMethodManager == null) {
                            str = "inputMethodManager";
                        } else {
                            C27607CyU c27607CyU = this.A0C;
                            if (c27607CyU == null) {
                                str = "consumptionViewController";
                            } else {
                                LithoView lithoView = this.A0A;
                                MontageViewerReactionsOverlayView montageViewerReactionsOverlayView = this.A0B;
                                LinearLayout linearLayout = this.A08;
                                FrameLayout frameLayout = this.A07;
                                C27617Cyh c27617Cyh2 = new C27617Cyh();
                                c27617Cyh2.A00 = contextA02;
                                c27617Cyh2.A06 = fbUserSession;
                                c27617Cyh2.A05 = this;
                                c27617Cyh2.A07 = interfaceC875145m;
                                c27617Cyh2.A0B = notePromptResponse;
                                c27617Cyh2.A0C = bs3;
                                c27617Cyh2.A01 = view;
                                c27617Cyh2.A02 = inputMethodManager;
                                c27617Cyh2.A0D = c27607CyU;
                                c27617Cyh2.A09 = lithoView;
                                c27617Cyh2.A0A = montageViewerReactionsOverlayView;
                                c27617Cyh2.A04 = linearLayout;
                                c27617Cyh2.A03 = frameLayout;
                                c27617Cyh2.A0H = C29685Dwe.A00(C0RG.A0C, c27617Cyh2, 31);
                                c27617Cyh2.A08 = C273518x.A00(67500);
                                c27617Cyh2.A0G = new DUR(c27617Cyh2);
                                DUK duk = new DUK(c27617Cyh2, 3);
                                c27617Cyh2.A0E = duk;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A05 = c27617Cyh2;
                                LithoView lithoView2 = this.A01;
                                if (lithoView2 == null) {
                                    c27617Cyh = this.A05;
                                    if (c27617Cyh != null) {
                                        str = "responseConsumptionController";
                                    } else {
                                        AbstractC272018e.A05(148100);
                                        Context context = c27617Cyh.A00;
                                        C137236bs c137236bs = new C137236bs(context);
                                        LithoView lithoView3 = c27617Cyh.A09;
                                        if (lithoView3 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        FrameLayout frameLayout2 = c27617Cyh.A03;
                                        if (frameLayout2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        EB0 eb0 = c27617Cyh.A0G;
                                        FbUserSession fbUserSession2 = c27617Cyh.A06;
                                        C18O.A1O(context, 1, fbUserSession2);
                                        C27332Csq c27332Csq = new C27332Csq();
                                        c27332Csq.A05 = c137236bs;
                                        c27332Csq.A03 = lithoView3;
                                        c27332Csq.A00 = frameLayout2;
                                        c27332Csq.A04 = eb0;
                                        c27332Csq.A01 = fbUserSession2;
                                        c27332Csq.A02 = AbstractC22352AkD.A0L(context);
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c27617Cyh.A0F = c27332Csq;
                                        Fragment fragment = c27617Cyh.A05;
                                        BS3 bs32 = c27617Cyh.A0C;
                                        Context context2 = bs32.A01;
                                        NavigationTrigger navigationTrigger = bs32.A06;
                                        User user = bs32.A07;
                                        boolean z = bs32.A0A;
                                        ThreadKey threadKey = bs32.A05;
                                        EnumC53342Zk enumC53342ZkA01 = bs32.A01();
                                        boolean z2 = bs32.A09;
                                        C27332Csq.A00(fragment, null, c27617Cyh.A0B, new BRQ(context2, bs32.A02, bs32.A03, fbUserSession2, threadKey, navigationTrigger, enumC53342ZkA01, user, bs32.A00, z, z2, false), null, c27332Csq);
                                        BS3 bs33 = this.A04;
                                        if (bs33 != null) {
                                            ThreadKey threadKey2 = bs33.A05;
                                            if (threadKey2 == null) {
                                                return;
                                            }
                                            FbUserSession fbUserSession3 = this.A00;
                                            if (fbUserSession3 != null) {
                                                new GA7(fbUserSession3, requireContext()).A00(threadKey2);
                                                return;
                                            }
                                        }
                                    }
                                } else {
                                    FbUserSession fbUserSession4 = this.A00;
                                    if (fbUserSession4 == null) {
                                        str2 = "fbUserSession";
                                    } else {
                                        MigColorScheme migColorScheme = this.A02;
                                        if (migColorScheme == null) {
                                            str2 = "colorScheme";
                                        } else {
                                            NotePromptResponse notePromptResponse2 = this.A03;
                                            if (notePromptResponse2 == null) {
                                                str2 = "response";
                                            } else {
                                                BS3 bs34 = this.A04;
                                                if (bs34 != null) {
                                                    C24560Bhl c24560Bhl = new C24560Bhl();
                                                    c24560Bhl.A00 = fbUserSession4;
                                                    c24560Bhl.A01 = migColorScheme;
                                                    c24560Bhl.A02 = notePromptResponse2;
                                                    c24560Bhl.A03 = bs34;
                                                    c24560Bhl.A04 = duk;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    lithoView2.A11(c24560Bhl);
                                                    c27617Cyh = this.A05;
                                                    if (c27617Cyh != null) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }
}
