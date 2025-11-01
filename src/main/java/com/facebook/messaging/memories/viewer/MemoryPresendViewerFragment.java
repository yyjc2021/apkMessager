package com.facebook.messaging.memories.viewer;

import android.content.Context;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.model.MemoryPresendMessageModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import p000X.AbstractC08260Ek;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC209829yd;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22364AkP;
import p000X.AbstractC26694Ci2;
import p000X.AbstractC43401vU;
import p000X.AbstractC44921yC;
import p000X.AbstractC48312Ay;
import p000X.AbstractC62092re;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass209;
import p000X.AnonymousClass469;
import p000X.BG8;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C120065lK;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BC;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C1O9;
import p000X.C23144Axv;
import p000X.C24111BaW;
import p000X.C24750yX;
import p000X.C24911BnQ;
import p000X.C25056Bpl;
import p000X.C25151BrI;
import p000X.C272118f;
import p000X.C27282Crv;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C28009DIg;
import p000X.C28016DIn;
import p000X.C28071DKq;
import p000X.C28287DTh;
import p000X.C29680DwZ;
import p000X.C29691Dwk;
import p000X.C36341hb;
import p000X.C37035HhU;
import p000X.C43411vV;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CHO;
import p000X.CTP;
import p000X.D9D;
import p000X.DOF;
import p000X.DOG;
import p000X.DOI;
import p000X.EnumC198219Yb;
import p000X.InterfaceC875145m;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MemoryPresendViewerFragment extends AbstractC48312Ay implements C0LR {
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public LithoView A03;
    public LithoView A04;
    public C37035HhU A05;
    public MemoryViewModel A06;
    public MontageProgressIndicatorView A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public LithoView A0B;
    public final C0K4 A0M;
    public final C273418w A0D = AbstractC22354AkF.A0W(this);
    public final C273418w A0F = C273318u.A02(this, 66205);
    public final C273418w A0C = AbstractC22354AkF.A0V(this);
    public final AnonymousClass469 A0L = (AnonymousClass469) C272118f.A01(16434);
    public final C273418w A0E = C273518x.A00(16458);
    public final C273418w A0H = C273318u.A00(69108);
    public final C36341hb A0N = AbstractC22358AkJ.A0g();
    public final C273418w A0J = AbstractC165607oQ.A0P();
    public final C273418w A0I = C273318u.A00(82883);
    public final C273418w A0K = AbstractC165607oQ.A0J();
    public final C273418w A0G = C27791Ba.A01(this, 82946);

    public MemoryPresendViewerFragment() {
        C08O c08oA1G = AbstractC93734aB.A1G(C23144Axv.class);
        this.A0M = AbstractC22352AkD.A0C(new C29680DwZ(this, 32), new C29680DwZ(this, 33), C29691Dwk.A01(this, null, 22), c08oA1G);
    }

    private final void A06() {
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            lithoView.setRenderEffect(RenderEffect.createBlurEffect(100.0f, 100.0f, Shader.TileMode.MIRROR));
        }
    }

    private final void A08() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        C43411vV.A02(window, 0);
        AbstractC43401vU.A03(window, Color.argb(1, 0, 0, 0));
        LithoView lithoView = this.A02;
        if (lithoView != null) {
            AbstractC43401vU.A02(lithoView, window, true);
        }
        LithoView lithoView2 = this.A04;
        if (lithoView2 != null) {
            AbstractC43401vU.A02(lithoView2, window, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(Context context, MemoryPresendViewerFragment memoryPresendViewerFragment) {
        LithoView lithoView;
        LithoView lithoView2;
        long j;
        LithoView lithoView3 = memoryPresendViewerFragment.A02;
        if (lithoView3 != null) {
            MemoryViewModel memoryViewModel = memoryPresendViewerFragment.A06;
            C1GB c25151BrI = null;
            if (memoryViewModel != null) {
                EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(memoryViewModel.A03);
                if (memoryPresendViewerFragment.A00 != null) {
                    if (!AbstractC22361AkM.A1U() || enumC198219YbA00 == null) {
                        FbUserSession fbUserSession = memoryPresendViewerFragment.A00;
                        if (fbUserSession != null) {
                            c25151BrI = new C25151BrI(fbUserSession, AbstractC22357AkI.A1W(Build.VERSION.SDK_INT, 31), memoryViewModel.A0B);
                        }
                    } else {
                        C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(memoryPresendViewerFragment.A0H);
                        EnumC198219Yb enumC198219YbA002 = AbstractC209829yd.A00(memoryViewModel.A03);
                        if (enumC198219YbA002 != null) {
                            int iOrdinal = enumC198219YbA002.ordinal();
                            if (iOrdinal == 0) {
                                j = 12;
                            } else if (iOrdinal == 2) {
                                j = 10;
                            } else {
                                if (iOrdinal != 1) {
                                    throw C18N.A16();
                                }
                                j = 11;
                            }
                            C120065lK.A02(c120065lKA0i, memoryViewModel, Long.valueOf(j), 104L, false);
                        }
                        FbUserSession fbUserSession2 = memoryPresendViewerFragment.A00;
                        if (fbUserSession2 != null) {
                            c25151BrI = new C24911BnQ(fbUserSession2, enumC198219YbA00, memoryViewModel.A0B);
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
            }
            lithoView3.A11(c25151BrI);
            if (Build.VERSION.SDK_INT >= 31) {
                memoryPresendViewerFragment.A06();
            }
            lithoView = memoryPresendViewerFragment.A03;
            if (lithoView != null) {
                AbstractC165627oS.A1J(new AnonymousClass209(AbstractC22352AkD.A0L(context)), lithoView, false);
            }
            lithoView2 = memoryPresendViewerFragment.A03;
            C25056Bpl c25056Bpl = null;
            if (lithoView2 == null) {
                if (memoryPresendViewerFragment.A00 != null) {
                    if (!C18N.A1X(C1CO.A08(), 36322525539355699L)) {
                        A0C(memoryPresendViewerFragment);
                    }
                    memoryPresendViewerFragment.A08();
                    return;
                }
                C24750yX.A0O("fbUserSession");
            } else {
                MemoryViewModel memoryViewModel2 = memoryPresendViewerFragment.A06;
                if (memoryViewModel2 != null) {
                    FbUserSession fbUserSession3 = memoryPresendViewerFragment.A00;
                    if (fbUserSession3 != null) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(memoryPresendViewerFragment.A0D);
                        boolean z = memoryPresendViewerFragment.A08;
                        D9D d9d = (D9D) C273418w.A0D(memoryPresendViewerFragment.A0G);
                        C120065lK c120065lKA0i2 = AbstractC22358AkJ.A0i(memoryPresendViewerFragment.A0H);
                        DOI doi = new DOI(memoryPresendViewerFragment);
                        C24750yX.A0G(migColorSchemeA0o, 2);
                        AbstractC93754aD.A1M(d9d, c120065lKA0i2);
                        c25056Bpl = new C25056Bpl();
                        c25056Bpl.A00 = fbUserSession3;
                        c25056Bpl.A05 = migColorSchemeA0o;
                        c25056Bpl.A02 = memoryViewModel2;
                        c25056Bpl.A06 = z;
                        c25056Bpl.A04 = d9d;
                        c25056Bpl.A01 = c120065lKA0i2;
                        c25056Bpl.A03 = doi;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    C24750yX.A0O("fbUserSession");
                }
                lithoView2.A11(c25056Bpl);
                if (memoryPresendViewerFragment.A00 != null) {
                }
                C24750yX.A0O("fbUserSession");
            }
        } else {
            if (Build.VERSION.SDK_INT >= 31) {
            }
            lithoView = memoryPresendViewerFragment.A03;
            if (lithoView != null) {
            }
            lithoView2 = memoryPresendViewerFragment.A03;
            C25056Bpl c25056Bpl2 = null;
            if (lithoView2 == null) {
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final void A0A(EnumC198219Yb enumC198219Yb, MemoryPresendViewerFragment memoryPresendViewerFragment, List list) {
        MemoryViewModel memoryViewModel;
        EnumC198219Yb enumC198219Yb2 = enumC198219Yb;
        if (enumC198219Yb2 == EnumC198219Yb.A02 && list.isEmpty()) {
            enumC198219Yb2 = EnumC198219Yb.A04;
        }
        MemoryViewModel memoryViewModel2 = memoryPresendViewerFragment.A06;
        if (memoryViewModel2 != null) {
            int i = enumC198219Yb2.modeId;
            String str = memoryViewModel2.A0C;
            String str2 = memoryViewModel2.A0D;
            ThreadKey threadKey = memoryViewModel2.A07;
            String str3 = memoryViewModel2.A0E;
            long j = memoryViewModel2.A05;
            String str4 = memoryViewModel2.A0B;
            int i2 = memoryViewModel2.A02;
            int i3 = memoryViewModel2.A01;
            List list2 = memoryViewModel2.A0I;
            List list3 = memoryViewModel2.A0J;
            long j2 = memoryViewModel2.A06;
            String str5 = memoryViewModel2.A0F;
            String str6 = memoryViewModel2.A0G;
            boolean z = memoryViewModel2.A0L;
            String str7 = memoryViewModel2.A0H;
            long j3 = memoryViewModel2.A04;
            Long l = memoryViewModel2.A0A;
            Integer num = memoryViewModel2.A08;
            Long l2 = memoryViewModel2.A09;
            boolean z2 = memoryViewModel2.A0O;
            boolean z3 = memoryViewModel2.A0M;
            C24750yX.A0I(str, str2);
            C24750yX.A0G(str4, 5);
            AbstractC165637oT.A1O(list2, list3);
            C24750yX.A0G(str6, 12);
            memoryViewModel = new MemoryViewModel(threadKey, num, l, l2, str, str2, str3, str4, str5, str6, str7, list2, list3, list, i2, i3, i, j, j2, j3, z, z2, z3);
        } else {
            memoryViewModel = null;
        }
        memoryPresendViewerFragment.A06 = memoryViewModel;
        if (memoryViewModel != null) {
            C0K4 c0k4 = memoryPresendViewerFragment.A0M;
            C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(c0k4);
            C24750yX.A0G(enumC198219Yb2, 0);
            c23144AxvA0d.A00 = enumC198219Yb2;
            C23144Axv c23144AxvA0d2 = AbstractC22353AkE.A0d(c0k4);
            EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(memoryViewModel.A03);
            if (enumC198219YbA00 == null) {
                throw AnonymousClass001.A0O();
            }
            c23144AxvA0d2.A00(enumC198219YbA00);
            AbstractC22353AkE.A0d(c0k4).A01(memoryViewModel.A0K);
        }
    }

    public static final void A0B(MemoryPresendViewerFragment memoryPresendViewerFragment) {
        Context context = memoryPresendViewerFragment.getContext();
        View view = memoryPresendViewerFragment.mView;
        if (context == null || view == null || view.getParent() == null) {
            return;
        }
        AbstractC22359AkK.A0g(context).A01(null, view, AbstractC165627oS.A0o(memoryPresendViewerFragment.A0C), new CHO(memoryPresendViewerFragment, 2), C18N.A0t(context, 2132022762), null, -1);
    }

    public static final void A0C(MemoryPresendViewerFragment memoryPresendViewerFragment) {
        LithoView lithoView;
        C0K4 c0k4 = memoryPresendViewerFragment.A0M;
        if ((AbstractC22353AkE.A0d(c0k4).A00 != EnumC198219Yb.A02 || AbstractC22359AkK.A1Y(AbstractC22353AkE.A0d(c0k4).A01.getValue())) && (lithoView = memoryPresendViewerFragment.A0B) != null) {
            lithoView.setVisibility(8);
            lithoView.A12(null);
        }
    }

    public static final void A0D(MemoryPresendViewerFragment memoryPresendViewerFragment) {
        C37035HhU c37035HhU;
        MemoryViewModel memoryViewModel = memoryPresendViewerFragment.A06;
        if (memoryViewModel == null || !memoryViewModel.A0L || (c37035HhU = memoryPresendViewerFragment.A05) == null) {
            return;
        }
        try {
            AbstractC22364AkP.A0m(c37035HhU, memoryPresendViewerFragment);
        } catch (Throwable th) {
            C18960nH.A0Q("memory_pre_send_viewer_fragment", th, "Failed to unregister screenshot content observer");
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(577548541);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-428543452, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-974512180);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03ff, viewGroup, false);
        this.A02 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcc);
        this.A0B = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcf);
        this.A04 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dce);
        this.A03 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcd);
        this.A07 = (MontageProgressIndicatorView) viewInflate.findViewById(R.id._name_removed__res_0x7f0b122e);
        C0DX.A08(1568240533, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2052511018);
        super.onDestroyView();
        C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(this.A0M);
        c23144AxvA0d.A00 = EnumC198219Yb.A04;
        MutableLiveData mutableLiveData = c23144AxvA0d.A04;
        C24750yX.A0G(mutableLiveData, 0);
        C273418w c273418w = AbstractC26694Ci2.A00;
        AbstractC22360AkL.A13(mutableLiveData, c273418w, null);
        MutableLiveData mutableLiveData2 = c23144AxvA0d.A03;
        C24750yX.A0G(mutableLiveData2, 0);
        AbstractC22360AkL.A13(mutableLiveData2, c273418w, null);
        this.A07 = null;
        this.A02 = null;
        this.A04 = null;
        this.A03 = null;
        this.A0B = null;
        C0DX.A08(1866155545, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-672210738);
        super.onPause();
        A0D(this);
        MontageProgressIndicatorView montageProgressIndicatorView = this.A07;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A02();
        }
        C0DX.A08(-1149626706, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        MemoryViewModel memoryViewModel;
        int iA02 = C0DX.A02(-1057437324);
        super.onResume();
        A08();
        MontageProgressIndicatorView montageProgressIndicatorView = this.A07;
        if (montageProgressIndicatorView != null) {
            montageProgressIndicatorView.A03();
        }
        if (!this.A0A && (memoryViewModel = this.A06) != null && memoryViewModel.A0L) {
            HandlerThread handlerThreadA01 = ((C1BC) C273418w.A0D(this.A0E)).A01("memories_screenshot_content_observer");
            C24750yX.A0C(handlerThreadA01);
            C37035HhU c37035HhU = new C37035HhU(requireContext(), AnonymousClass001.A0A(handlerThreadA01), new C28071DKq(this, 1));
            this.A05 = c37035HhU;
            requireContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c37035HhU);
        }
        C0DX.A08(1838603185, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        int iA02 = C0DX.A02(407419338);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            LithoView lithoView = this.A02;
            if (lithoView != null) {
                AbstractC43401vU.A02(lithoView, window, false);
            }
            LithoView lithoView2 = this.A04;
            if (lithoView2 != null) {
                AbstractC43401vU.A02(lithoView2, window, false);
            }
        }
        super.onStop();
        C0DX.A08(1843129626, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A0B;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0F);
            boolean zA1Z = AbstractC22357AkI.A1Z(migColorSchemeA0o);
            C24111BaW c24111BaW = new C24111BaW();
            c24111BaW.A01 = zA1Z;
            c24111BaW.A00 = migColorSchemeA0o;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24111BaW);
        }
        this.A01 = AbstractC44921yC.A00(view);
        D9D d9d = (D9D) C273418w.A0D(this.A0G);
        C0X0 c0x0BH4 = requireActivity().BH4();
        C24750yX.A0C(c0x0BH4);
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            MontageProgressIndicatorView montageProgressIndicatorView = this.A07;
            d9d.A01 = view;
            d9d.A09 = "memory_pre_send_viewer_fragment";
            d9d.A02 = c0x0BH4;
            d9d.A03 = interfaceC875145m;
            d9d.A08 = montageProgressIndicatorView;
            Bundle bundle2 = this.mArguments;
            MemoryPresendMessageModel memoryPresendMessageModel = (MemoryPresendMessageModel) ((Parcelable) AbstractC08260Ek.A01(MemoryPresendMessageModel.A02, bundle2 != null ? bundle2.getParcelable("arg_memory_message_model") : null, MemoryPresendMessageModel.class));
            if (memoryPresendMessageModel == null) {
                throw C18N.A0j();
            }
            C29691Dwk c29691DwkA01 = C29691Dwk.A01(this, view, 21);
            long j = memoryPresendMessageModel.A00;
            if (j != 0) {
                Bundle bundle3 = this.mArguments;
                long j2 = bundle3 != null ? bundle3.getLong("arg_memory_entrypoint") : 6L;
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    CTP ctp = (CTP) C1C7.A05(fbUserSession, 82944);
                    DOF dof = new DOF(this, c29691DwkA01);
                    MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(ctp.A01);
                    long jA01 = AbstractC76803hP.A01(ctp.A00);
                    C28287DTh c28287DTh = new C28287DTh(2, j, j2, dof, ctp);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
                    MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c28287DTh);
                    if (interfaceExecutorC879147rA0P.CtE(new C28287DTh(1, jA01, j, mailboxFeatureA0Z, mailboxFutureImplA06))) {
                        return;
                    }
                    mailboxFutureImplA06.cancel(false);
                    return;
                }
            } else {
                String str2 = memoryPresendMessageModel.A01;
                Bundle bundle4 = this.mArguments;
                long j3 = bundle4 != null ? bundle4.getLong("arg_memory_entrypoint") : 6L;
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    C27282Crv c27282Crv = (C27282Crv) C1C7.A02(null, fbUserSession2, 82945);
                    requireContext();
                    DOG dog = new DOG(this, c29691DwkA01);
                    C24750yX.A0G(str2, 1);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A06("memory_server_id", str2);
                    C273418w.A0G(c27282Crv.A02);
                    FbUserSession fbUserSession3 = c27282Crv.A01;
                    graphQlQueryParamSetA0U.A05("preview_image_side_constraint", AbstractC22359AkK.A0v(C1CO.A0B(fbUserSession3, 0), 36604000517692451L));
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BG8.class, null, "FetchMemory", null, "fbandroid", null, -643710917, 0, 2917164921L, 2917164921L, false, true));
                    C273418w.A0G(c27282Crv.A02);
                    long jA0B = C18N.A0B(C1CO.A0B(c27282Crv.A01, 0), 36604000515791903L);
                    if (jA0B < 1000) {
                        jA0B = 1000;
                    }
                    c84793wtA0F.A0A((int) (jA0B / 1000));
                    C1O9.A02(fbUserSession3).ASb(new C28009DIg(c27282Crv, dog, str2, j3), new C28016DIn(c27282Crv, dog, str2, j3), c84793wtA0F);
                    return;
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
