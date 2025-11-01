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
import com.facebook.litho.LithoView;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.model.MemoryPostsendMessageModel;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC08260Ek;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC209829yd;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22364AkP;
import p000X.AbstractC22555Ana;
import p000X.AbstractC26694Ci2;
import p000X.AbstractC272018e;
import p000X.AbstractC43401vU;
import p000X.AbstractC44921yC;
import p000X.AbstractC48312Ay;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.AnonymousClass209;
import p000X.AnonymousClass469;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0LR;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C119675ka;
import p000X.C120065lK;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BC;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C22383Akj;
import p000X.C22549AnT;
import p000X.C23144Axv;
import p000X.C24111BaW;
import p000X.C24750yX;
import p000X.C24911BnQ;
import p000X.C25055Bpk;
import p000X.C25151BrI;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27363CtS;
import p000X.C27791Ba;
import p000X.C28071DKq;
import p000X.C28271DSr;
import p000X.C28286DTg;
import p000X.C29680DwZ;
import p000X.C29691Dwk;
import p000X.C30265EFs;
import p000X.C36341hb;
import p000X.C37035HhU;
import p000X.C43411vV;
import p000X.C478128n;
import p000X.C478328p;
import p000X.D9D;
import p000X.DGL;
import p000X.DOH;
import p000X.EnumC198219Yb;
import p000X.InterfaceC875145m;
import p000X.InterfaceExecutorC879147r;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MemoryPostSendViewerFragment extends AbstractC48312Ay implements C0LR {
    public FbUserSession A00;
    public LithoView A01;
    public LithoView A02;
    public LithoView A03;
    public LithoView A04;
    public C37035HhU A05;
    public MemoryViewModel A06;
    public boolean A07;
    public boolean A08;
    public InterfaceC875145m A09;
    public MemoryPostsendMessageModel A0A;
    public final C0K4 A0I;
    public final C273418w A0C = AbstractC22354AkF.A0W(this);
    public final C273418w A0E = C273318u.A02(this, 66205);
    public final C273418w A0B = AbstractC22354AkF.A0V(this);
    public final AnonymousClass469 A0H = (AnonymousClass469) C272118f.A01(16434);
    public final C273418w A0D = C273518x.A00(16458);
    public final C273418w A0G = C273318u.A00(69108);
    public final C36341hb A0J = AbstractC22358AkJ.A0g();
    public final C273418w A0F = C27791Ba.A01(this, 82946);

    public MemoryPostSendViewerFragment() {
        C08O c08oA1G = AbstractC93734aB.A1G(C23144Axv.class);
        this.A0I = AbstractC22352AkD.A0C(new C29680DwZ(this, 30), new C29680DwZ(this, 31), C29691Dwk.A01(this, null, 20), c08oA1G);
    }

    private final void A06() {
        LithoView lithoView = this.A01;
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
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            AbstractC43401vU.A02(lithoView, window, true);
        }
        LithoView lithoView2 = this.A03;
        if (lithoView2 != null) {
            AbstractC43401vU.A02(lithoView2, window, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A09(Context context, MemoryPostSendViewerFragment memoryPostSendViewerFragment) {
        LithoView lithoView;
        LithoView lithoView2;
        long j;
        LithoView lithoView3;
        C25055Bpk c25055Bpk;
        LithoView lithoView4 = memoryPostSendViewerFragment.A01;
        if (lithoView4 != null) {
            MemoryViewModel memoryViewModel = memoryPostSendViewerFragment.A06;
            C1GB c25151BrI = null;
            if (memoryViewModel != null) {
                EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(memoryViewModel.A03);
                if (memoryPostSendViewerFragment.A00 != null) {
                    if (!AbstractC22361AkM.A1U() || enumC198219YbA00 == null) {
                        FbUserSession fbUserSession = memoryPostSendViewerFragment.A00;
                        if (fbUserSession != null) {
                            c25151BrI = new C25151BrI(fbUserSession, AbstractC22357AkI.A1W(Build.VERSION.SDK_INT, 31), memoryViewModel.A0B);
                        }
                    } else {
                        FbUserSession fbUserSession2 = memoryPostSendViewerFragment.A00;
                        if (fbUserSession2 != null) {
                            c25151BrI = new C24911BnQ(fbUserSession2, enumC198219YbA00, memoryViewModel.A0B);
                        }
                    }
                }
                C24750yX.A0O("fbUserSession");
            }
            lithoView4.A11(c25151BrI);
            if (Build.VERSION.SDK_INT >= 31) {
                memoryPostSendViewerFragment.A06();
            }
            lithoView = memoryPostSendViewerFragment.A02;
            if (lithoView != null) {
                AbstractC165627oS.A1J(new AnonymousClass209(AbstractC22352AkD.A0L(context)), lithoView, false);
            }
            lithoView2 = memoryPostSendViewerFragment.A02;
            if (lithoView2 == null) {
                if (memoryPostSendViewerFragment.A00 != null) {
                    if (!C18N.A1X(C1CO.A08(), 36322525539355699L) && (lithoView3 = memoryPostSendViewerFragment.A04) != null) {
                        lithoView3.setVisibility(8);
                        lithoView3.A12(null);
                    }
                    memoryPostSendViewerFragment.A08();
                    MemoryViewModel memoryViewModel2 = memoryPostSendViewerFragment.A06;
                    if (memoryViewModel2 != null) {
                        C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(memoryPostSendViewerFragment.A0G);
                        EnumC198219Yb enumC198219YbA002 = AbstractC209829yd.A00(memoryViewModel2.A03);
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
                            C120065lK.A02(c120065lKA0i, memoryViewModel2, Long.valueOf(j), 103L, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C24750yX.A0O("fbUserSession");
            } else {
                MemoryViewModel memoryViewModel3 = memoryPostSendViewerFragment.A06;
                if (memoryViewModel3 != null) {
                    FbUserSession fbUserSession3 = memoryPostSendViewerFragment.A00;
                    if (fbUserSession3 != null) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(memoryPostSendViewerFragment.A0C);
                        D9D d9d = (D9D) C273418w.A0D(memoryPostSendViewerFragment.A0F);
                        C120065lK c120065lKA0i2 = AbstractC22358AkJ.A0i(memoryPostSendViewerFragment.A0G);
                        DOH doh = new DOH(memoryPostSendViewerFragment);
                        C24750yX.A0G(migColorSchemeA0o, 3);
                        AbstractC93754aD.A1M(d9d, c120065lKA0i2);
                        c25055Bpk = new C25055Bpk();
                        c25055Bpk.A00 = fbUserSession3;
                        c25055Bpk.A01 = lithoView2;
                        c25055Bpk.A06 = migColorSchemeA0o;
                        c25055Bpk.A03 = memoryViewModel3;
                        c25055Bpk.A05 = d9d;
                        c25055Bpk.A02 = c120065lKA0i2;
                        c25055Bpk.A04 = doh;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    c25055Bpk = null;
                }
                lithoView2.A11(c25055Bpk);
                if (memoryPostSendViewerFragment.A00 != null) {
                }
                C24750yX.A0O("fbUserSession");
            }
        } else {
            if (Build.VERSION.SDK_INT >= 31) {
            }
            lithoView = memoryPostSendViewerFragment.A02;
            if (lithoView != null) {
            }
            lithoView2 = memoryPostSendViewerFragment.A02;
            if (lithoView2 == null) {
            }
        }
        throw C0RU.createAndThrow();
    }

    public static final void A0A(MemoryPostSendViewerFragment memoryPostSendViewerFragment) {
        C37035HhU c37035HhU;
        MemoryViewModel memoryViewModel = memoryPostSendViewerFragment.A06;
        if (memoryViewModel == null || !memoryViewModel.A0L || (c37035HhU = memoryPostSendViewerFragment.A05) == null) {
            return;
        }
        try {
            AbstractC22364AkP.A0m(c37035HhU, memoryPostSendViewerFragment);
        } catch (Throwable th) {
            C18960nH.A0Q("memory_post_send_viewer_fragment", th, "Failed to unregister screenshot content observer");
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(121490530);
        super.onCreate(bundle);
        this.A00 = C18P.A0L(this);
        C0DX.A08(1551375865, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(333979022);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03ff, viewGroup, false);
        this.A01 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcc);
        this.A04 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcf);
        this.A03 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dce);
        this.A02 = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b0dcd);
        C0DX.A08(-1385386912, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1959198354);
        super.onDestroyView();
        C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(this.A0I);
        c23144AxvA0d.A00 = EnumC198219Yb.A04;
        MutableLiveData mutableLiveData = c23144AxvA0d.A04;
        C24750yX.A0G(mutableLiveData, 0);
        C273418w c273418w = AbstractC26694Ci2.A00;
        AbstractC22360AkL.A13(mutableLiveData, c273418w, null);
        MutableLiveData mutableLiveData2 = c23144AxvA0d.A03;
        C24750yX.A0G(mutableLiveData2, 0);
        AbstractC22360AkL.A13(mutableLiveData2, c273418w, null);
        this.A01 = null;
        this.A03 = null;
        this.A02 = null;
        this.A04 = null;
        C0DX.A08(1239704481, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1766804725);
        super.onPause();
        A0A(this);
        C0DX.A08(-957926212, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        MemoryViewModel memoryViewModel;
        int iA02 = C0DX.A02(1461400040);
        super.onResume();
        A08();
        if (!this.A08 && (memoryViewModel = this.A06) != null && memoryViewModel.A0L) {
            HandlerThread handlerThreadA01 = ((C1BC) C273418w.A0D(this.A0D)).A01("memories_screenshot_content_observer");
            C24750yX.A0C(handlerThreadA01);
            C37035HhU c37035HhU = new C37035HhU(requireContext(), AnonymousClass001.A0A(handlerThreadA01), new C28071DKq(this, 0));
            this.A05 = c37035HhU;
            requireContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c37035HhU);
        }
        C0DX.A08(1401126458, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        int iA02 = C0DX.A02(1828766987);
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            LithoView lithoView = this.A01;
            if (lithoView != null) {
                AbstractC43401vU.A02(lithoView, window, false);
            }
            LithoView lithoView2 = this.A03;
            if (lithoView2 != null) {
                AbstractC43401vU.A02(lithoView2, window, false);
            }
        }
        super.onStop();
        C0DX.A08(252853525, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        MemoryViewModel memoryViewModel;
        Parcelable.Creator creator;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0E);
            boolean zA1Z = AbstractC22357AkI.A1Z(migColorSchemeA0o);
            C24111BaW c24111BaW = new C24111BaW();
            c24111BaW.A01 = zA1Z;
            c24111BaW.A00 = migColorSchemeA0o;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24111BaW);
        }
        this.A09 = AbstractC44921yC.A00(view);
        D9D d9d = (D9D) C273418w.A0D(this.A0F);
        C0X0 c0x0BH4 = requireActivity().BH4();
        C24750yX.A0C(c0x0BH4);
        InterfaceC875145m interfaceC875145m = this.A09;
        if (interfaceC875145m == null) {
            str = "contentViewManager";
        } else {
            d9d.A01 = view;
            d9d.A09 = "memory_post_send_viewer_fragment";
            d9d.A02 = c0x0BH4;
            d9d.A03 = interfaceC875145m;
            d9d.A08 = null;
            Bundle bundle2 = this.mArguments;
            MemoryPostsendMessageModel memoryPostsendMessageModel = (MemoryPostsendMessageModel) ((Parcelable) AbstractC08260Ek.A01(MemoryPostsendMessageModel.A01, bundle2 != null ? bundle2.getParcelable("arg_memory_message_model") : null, MemoryPostsendMessageModel.class));
            this.A0A = memoryPostsendMessageModel;
            if (memoryPostsendMessageModel != null) {
                C29691Dwk c29691DwkA01 = C29691Dwk.A01(this, view, 18);
                C27363CtS c27363CtS = (C27363CtS) AbstractC272018e.A05(82671);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    String str2 = memoryPostsendMessageModel.A00;
                    C24750yX.A0G(str2, 1);
                    if (!c27363CtS.A00) {
                        c27363CtS.A00 = true;
                        C119675ka c119675ka = (C119675ka) C1C7.A02(null, fbUserSession, 82000);
                        C28271DSr c28271DSr = new C28271DSr(str2, c27363CtS, 3);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c119675ka, 0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c28271DSr);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, new C28286DTg(c119675ka, mailboxFutureImplA06, str2, 2), false);
                    }
                    DGL.A00(this, c27363CtS.A03, new C22549AnT(24, memoryPostsendMessageModel, c29691DwkA01, this), 86);
                    return;
                }
            } else {
                C29691Dwk c29691DwkA012 = C29691Dwk.A01(this, view, 19);
                Bundle bundle3 = this.mArguments;
                if (bundle3 != null) {
                    Object objA0r = AbstractC22355AkG.A0r(MemoryViewModel.class);
                    if (!(objA0r instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) objA0r) == null) {
                        throw AbstractC22361AkM.A0i(MemoryViewModel.class);
                    }
                    memoryViewModel = (MemoryViewModel) AbstractC22358AkJ.A0I(bundle3, creator, MemoryViewModel.class, "arg_memory_view_model");
                } else {
                    memoryViewModel = null;
                }
                this.A06 = memoryViewModel;
                if (memoryViewModel == null) {
                    AbstractC22555Ana.A01(AbstractC22358AkJ.A0i(this.A0G).A00, 20L, null, null, null, 3L, 32L);
                }
                MemoryViewModel memoryViewModel2 = this.A06;
                if (memoryViewModel2 == null || memoryViewModel2.A03 != EnumC198219Yb.A02.modeId || !memoryViewModel2.A0O) {
                    c29691DwkA012.invoke();
                    return;
                }
                List list = memoryViewModel2.A0K;
                if (list == null) {
                    list = C17700kr.A00;
                }
                Object objA05 = AbstractC272018e.A05(82671);
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    requireContext();
                    C22383Akj c22383AkjA0B = C22383Akj.A0B(c29691DwkA012, this, 43);
                    C24750yX.A0G(list, 2);
                    if (list.isEmpty()) {
                        c22383AkjA0B.invoke(list);
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C18N.A1R(arrayListA1R, ((MemoryMessageContext) it.next()).A00);
                    }
                    List listA0i = AbstractC12100Xa.A0i(arrayListA1R);
                    C478128n c478128n = (C478128n) C1C7.A02(null, fbUserSession2, 65703);
                    ImmutableList immutableListM410of = ImmutableList.m410of();
                    ImmutableList immutableListM410of2 = ImmutableList.m410of();
                    C30265EFs c30265EFs = new C30265EFs(5, list, c22383AkjA0B, fbUserSession2, objA05);
                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c478128n, 0);
                    MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P2, c30265EFs);
                    if (interfaceExecutorC879147rA0P2.CtE(new C478328p(mailboxFutureImplA062, c478128n, null, null, null, null, immutableListM410of, immutableListM410of2, listA0i, 0, 0, 3, true, false, false, false, false, false, false))) {
                        return;
                    }
                    mailboxFutureImplA062.cancel(false);
                    return;
                }
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
