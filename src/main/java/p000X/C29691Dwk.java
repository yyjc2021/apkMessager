package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.friending.seemore.bottomsheet.PeopleYouMayKnowOptionsBottomSheetFragment;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.interop.plugins.hintcard.xacreadonly.XacReadOnlyImplementation;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.nux.MemoriesNuxFragment;
import com.facebook.messaging.memories.plugins.receiver.xma.GenericXmaMemoryMedia;
import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerPickerUiState;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dwk */
/* loaded from: classes6.dex */
public final class C29691Dwk extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f1521$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29691Dwk(int i, Object obj, Object obj2) {
        super(0);
        this.f1521$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static Object A00(C479229a c479229a, Object obj, Object[] objArr, int i) {
        return C2J4.A00(c479229a, new C29691Dwk(i, obj, c479229a), objArr);
    }

    public static C29691Dwk A01(Object obj, Object obj2, int i) {
        return new C29691Dwk(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws NumberFormatException {
        AbstractC188088tg abstractC188088tg;
        Object objInvoke;
        C24506Bgt c24506Bgt;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        ViewModelProvider.Factory defaultViewModelProviderFactory;
        String strA08;
        C0DK c0dkA0D;
        Object objA0h;
        String str;
        String strA0n;
        Integer numValueOf;
        long j;
        Object value;
        Function0 function0;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory2;
        Object objInvoke2;
        switch (this.f1521$t) {
            case 0:
                Integer num = C0RG.A00;
                C24750yX.A0G(num, 0);
                return new C178458aD(null, num, AbstractC165627oS.A1Y((C2JG) this.A00) ? ((C9NW) this.A01).A00 : Integer.MAX_VALUE, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false);
            case 1:
                throw AnonymousClass001.A0R("scrollToTopObservable");
            case 2:
                throw AnonymousClass001.A0R("scrollToTopObservable");
            case 3:
                CHG chg = MigBottomSheetDialogFragment.A00;
                DND dnd = (DND) this.A00;
                CK9 ck9 = CK9.A05;
                C24750yX.A0G(dnd, 0);
                PeopleYouMayKnowOptionsBottomSheetFragment peopleYouMayKnowOptionsBottomSheetFragment = new PeopleYouMayKnowOptionsBottomSheetFragment();
                peopleYouMayKnowOptionsBottomSheetFragment.A00 = dnd;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putSerializable("surface_key", ck9);
                peopleYouMayKnowOptionsBottomSheetFragment.setArguments(bundleA0G);
                peopleYouMayKnowOptionsBottomSheetFragment.A0x(((C24677Bje) this.A01).A02, "PeopleYouMayKnowOptionsBottomSheetFragment");
                return C0Es.A00;
            case 4:
                B4V b4v = (B4V) this.A01;
                C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(b4v.A0I);
                if (b4v.A01 == null) {
                    str = "fbUserSession";
                } else {
                    long j2 = Long.parseLong(((C22614AoY) this.A00).A06);
                    C21D c21d = b4v.A04;
                    if (c21d != null) {
                        c22833AsRA0R.A09("PYMK_MESSENGER_JEWEL", AbstractC22355AkG.A0s(c21d), j2);
                        return C0Es.A00;
                    }
                    str = "inboxPymkRepository";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
            case 16:
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case 44:
            case 47:
            default:
                Function0 function02 = (Function0) this.A00;
                if (function02 != null && (objInvoke2 = function02.invoke()) != null) {
                    return objInvoke2;
                }
                ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory2 = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory2.getDefaultViewModelCreationExtras();
            case 6:
                InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation = (InboxSubtabsItemViewBinderImplementation) this.A01;
                EnumC28201Db enumC28201Db = (EnumC28201Db) this.A00;
                inboxSubtabsItemViewBinderImplementation.A01 = enumC28201Db;
                int iA00 = InboxSubtabsItemViewBinderImplementation.A00(inboxSubtabsItemViewBinderImplementation, enumC28201Db);
                C25498Bxa.A06(inboxSubtabsItemViewBinderImplementation.A0E, inboxSubtabsItemViewBinderImplementation.A0F, iA00);
                E8T e8t = inboxSubtabsItemViewBinderImplementation.A02;
                if (e8t != null) {
                    e8t.CZ9(iA00);
                    return C0Es.A00;
                }
                str = "tabSelectedListener";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
                C9MG c9mg = (C9MG) this.A01;
                c9mg.A02.A01 = new C22554AnZ(this.A00, 1);
                return AbstractC22352AkD.A0K(new C21742AZd(c9mg, 17));
            case 8:
                AbstractC22355AkG.A13(((XacReadOnlyImplementation) this.A01).A00, (FbUserSession) this.A00, AbstractC22359AkK.A0W(), "https://www.facebook.com/help/messenger-app/619453488713104?ref=learn_more");
                return C0Es.A00;
            case 9:
                return new C184748mW(AbstractC165617oR.A09(this.A00), new C37216HkY(this.A01, 4));
            case 10:
                C24848BmP c24848BmP = (C24848BmP) this.A01;
                MediaMessageItem mediaMessageItem = c24848BmP.A07;
                if (mediaMessageItem == null || (abstractC188088tg = c24848BmP.A0B) == null) {
                    return null;
                }
                return abstractC188088tg.A00(AbstractC165617oR.A09(this.A00), C0RG.A0C, mediaMessageItem);
            case 11:
                C41681s6 c41681s6 = ((C479229a) this.A00).A06;
                C24862Bmd c24862Bmd = (C24862Bmd) this.A01;
                return new C142466lV(c41681s6, c24862Bmd.A03, c24862Bmd.A04);
            case 12:
                C39195Iiq c39195Iiq = (C39195Iiq) this.A01;
                C0X0 c0x0 = c39195Iiq.A01;
                if (c0x0 != null) {
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    AbstractC26587CgC.A00(c0x0, new DYR((FbUserSession) this.A00, c39195Iiq));
                }
                return C0Es.A00;
            case 13:
                MediaViewFragment.A0L((MediaViewFragment) this.A01, (MediaMessageItem) this.A00);
                return C0Es.A00;
            case 14:
                MediaViewFragment mediaViewFragment = (MediaViewFragment) this.A01;
                C26181CWp c26181CWp = (C26181CWp) C273418w.A0D(mediaViewFragment.A1L);
                C0X0 c0x0A0C = AbstractC22355AkG.A0C(mediaViewFragment);
                ThreadKey threadKey = mediaViewFragment.A0X;
                if (threadKey != null) {
                    c26181CWp.A00((Parcelable) this.A00, c0x0A0C, threadKey, C18P.A0i(), "MEDIA_VIEWER");
                    return C0Es.A00;
                }
                str = "threadKey";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 15:
                KCP kcp = (KCP) this.A01;
                C93834aM c93834aM = (C93834aM) C273418w.A0D(kcp.A09);
                View view = kcp.A03;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(kcp.A06);
                Context context = kcp.A02;
                AbstractC22359AkK.A17(context, view, migColorSchemeA0o, c93834aM, 2132033049);
                kcp.A0G.invoke();
                ((A28) C273418w.A0D(kcp.A0A)).A02((FbUserSession) this.A00, context);
                return C0Es.A00;
            case 17:
                C181488gO c181488gO = ((GenericXmaMemoryMedia) this.A01).A02;
                AbstractC165607oQ.A1O((C41681s6) this.A00);
                C120065lK c120065lKA0h = AbstractC22358AkJ.A0h();
                Message message = c181488gO.A03;
                String str2 = message.A1f;
                ThreadKey threadKey2 = message.A0V;
                if (threadKey2 != null) {
                    strA0n = AbstractC93744aC.A0n(threadKey2);
                    numValueOf = Integer.valueOf(ThreadKey.A00(threadKey2.A06));
                } else {
                    strA0n = null;
                    numValueOf = null;
                }
                AbstractC22555Ana.A01(c120065lKA0h.A00, null, numValueOf != null ? C18O.A0b(numValueOf) : null, str2, strA0n, 3L, 8L);
                return C0Es.A00;
            case 18:
            case 19:
                MemoryPostSendViewerFragment.A09(AbstractC93734aB.A0B((View) this.A00), (MemoryPostSendViewerFragment) this.A01);
                return C0Es.A00;
            case 20:
            case 22:
            case 23:
                Function0 function03 = (Function0) this.A00;
                return (function03 == null || (objInvoke = function03.invoke()) == null) ? AbstractC22359AkK.A0H(this.A01) : objInvoke;
            case 21:
                MemoryPresendViewerFragment memoryPresendViewerFragment = (MemoryPresendViewerFragment) this.A01;
                Bundle bundle = memoryPresendViewerFragment.mArguments;
                if (bundle != null) {
                    long j3 = bundle.getLong("arg_memory_entrypoint");
                    if (Long.valueOf(j3) != null && j3 == 10) {
                        memoryPresendViewerFragment.A08 = true;
                        MontageProgressIndicatorView montageProgressIndicatorView = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView != null) {
                            montageProgressIndicatorView.setPosition(0, 1);
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView2 = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView2 != null) {
                            montageProgressIndicatorView2.setVisibility(0);
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView3 = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView3 != null) {
                            montageProgressIndicatorView3.A06(10000L);
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView4 = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView4 != null) {
                            montageProgressIndicatorView4.A07(10000L);
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView5 = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView5 != null) {
                            long j4 = montageProgressIndicatorView5.A01;
                            if (j4 < 0) {
                                throw AnonymousClass001.A0P("Must call setTotalDuration(long) first");
                            }
                            MontageProgressIndicatorView.A00(montageProgressIndicatorView5, j4);
                        }
                        MontageProgressIndicatorView montageProgressIndicatorView6 = memoryPresendViewerFragment.A07;
                        if (montageProgressIndicatorView6 != null) {
                            montageProgressIndicatorView6.A04 = new C28151DOb(memoryPresendViewerFragment, 2);
                        }
                        LithoView lithoView = memoryPresendViewerFragment.A03;
                        C0BN c0bn = new C0BN();
                        C10700Qz c10700Qz = new C10700Qz();
                        C0BN c0bn2 = new C0BN();
                        if (lithoView != null) {
                            lithoView.setOnTouchListener(new DFT(lithoView, memoryPresendViewerFragment, c0bn, c0bn2, c10700Qz));
                        }
                    }
                }
                Context contextA0B = AbstractC93734aB.A0B((View) this.A00);
                MemoryPresendViewerFragment.A09(contextA0B, memoryPresendViewerFragment);
                FbUserSession fbUserSession = memoryPresendViewerFragment.A00;
                str = "fbUserSession";
                if (fbUserSession != null) {
                    InterfaceC875145m interfaceC875145m = memoryPresendViewerFragment.A01;
                    if (interfaceC875145m != null) {
                        C271918d c271918dA00 = C271918d.A00(82882);
                        if (interfaceC875145m.Baj()) {
                            D8K d8k = (D8K) C273418w.A0D(((C27142CpZ) c271918dA00.get()).A00);
                            String str3 = ((FbUserSessionImpl) fbUserSession).A00;
                            C28061Ce c28061Ce = D8K.A06;
                            if (C273418w.A0B(d8k.A00).Atr(C28061Ce.A01.A03(D8K.A03, str3), 0) < 2) {
                                MemoriesNuxFragment.A03 = true;
                                AbstractC22352AkD.A19(new MemoriesNuxFragment(), interfaceC875145m, "MemoriesNuxFragment");
                                memoryPresendViewerFragment.requireActivity().BH4().A1M(new DG6(memoryPresendViewerFragment, 11), memoryPresendViewerFragment.getViewLifecycleOwner(), "memory_nux_dismissed_result");
                                MontageProgressIndicatorView montageProgressIndicatorView7 = memoryPresendViewerFragment.A07;
                                if (montageProgressIndicatorView7 != null) {
                                    montageProgressIndicatorView7.A01();
                                }
                            }
                        }
                        MemoryViewModel memoryViewModel = memoryPresendViewerFragment.A06;
                        if (memoryViewModel != null) {
                            FbUserSession fbUserSession2 = memoryPresendViewerFragment.A00;
                            if (fbUserSession2 != null) {
                                if (MemoriesNuxFragment.A03) {
                                    MemoriesNuxFragment.A03 = false;
                                    D8K d8k2 = (D8K) C273418w.A0D(((C27142CpZ) AbstractC272018e.A05(82882)).A00);
                                    String str4 = ((FbUserSessionImpl) fbUserSession2).A00;
                                    C28061Ce c28061Ce2 = D8K.A06;
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(d8k2.A00);
                                    C28081Cg c28081Cg = C28061Ce.A01;
                                    C28061Ce c28061Ce3 = D8K.A03;
                                    C18O.A1H(C273418w.A0B(d8k2.A00).edit(), c28081Cg.A03(c28061Ce3, str4), fbSharedPreferencesA0B.Atr(c28081Cg.A03(c28061Ce3, str4), 0));
                                    C120065lK c120065lKA0h2 = AbstractC22358AkJ.A0h();
                                    C120065lK.A02(c120065lKA0h2, memoryViewModel, null, 14L, false);
                                    C120065lK.A02(c120065lKA0h2, memoryViewModel, null, 15L, false);
                                }
                            }
                        }
                        if (memoryPresendViewerFragment.A00 != null) {
                            if (AbstractC22361AkM.A1U()) {
                                DGL.A00(memoryPresendViewerFragment, memoryPresendViewerFragment.mViewLifecycleOwnerLiveData, C22383Akj.A0B(contextA0B, memoryPresendViewerFragment, 45), 87);
                                AbstractC22353AkE.A0d(memoryPresendViewerFragment.A0M).A01.observe(memoryPresendViewerFragment, new DGJ(memoryPresendViewerFragment, 22));
                            }
                            return C0Es.A00;
                        }
                    } else {
                        str = "contentViewManager";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 24:
                C24681Bji c24681Bji = (C24681Bji) this.A01;
                boolean z = c24681Bji.A06;
                FbUserSession fbUserSession3 = c24681Bji.A00;
                if (z) {
                    MigColorScheme migColorScheme = c24681Bji.A04;
                    D9D d9d = c24681Bji.A03;
                    MemoryViewModel memoryViewModel2 = c24681Bji.A01;
                    AbstractC22363AkO.A1U(fbUserSession3, migColorScheme, d9d, memoryViewModel2);
                    C24383Beu c24383Beu = new C24383Beu();
                    c24383Beu.A00 = fbUserSession3;
                    c24383Beu.A03 = migColorScheme;
                    c24383Beu.A02 = d9d;
                    c24383Beu.A01 = memoryViewModel2;
                    c24506Bgt = c24383Beu;
                } else {
                    MigColorScheme migColorScheme2 = c24681Bji.A04;
                    D9D d9d2 = c24681Bji.A03;
                    MemoryViewModel memoryViewModel3 = c24681Bji.A01;
                    String strA082 = AbstractC480029j.A08((C479229a) this.A00, 2132025547);
                    AbstractC22363AkO.A1U(fbUserSession3, migColorScheme2, d9d2, memoryViewModel3);
                    C24506Bgt c24506Bgt2 = new C24506Bgt();
                    c24506Bgt2.A00 = fbUserSession3;
                    c24506Bgt2.A03 = migColorScheme2;
                    c24506Bgt2.A02 = d9d2;
                    c24506Bgt2.A01 = memoryViewModel3;
                    c24506Bgt2.A04 = strA082;
                    c24506Bgt = c24506Bgt2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24506Bgt;
            case 25:
                C120065lK c120065lKA0h3 = AbstractC22358AkJ.A0h();
                MemoryViewModel memoryViewModel4 = (MemoryViewModel) this.A01;
                C24750yX.A0G(memoryViewModel4, 0);
                C120065lK.A02(c120065lKA0h3, memoryViewModel4, null, 102L, false);
                D9D d9d3 = (D9D) this.A00;
                MontageProgressIndicatorView montageProgressIndicatorView8 = d9d3.A08;
                if (montageProgressIndicatorView8 != null) {
                    montageProgressIndicatorView8.A01();
                }
                MontageProgressIndicatorView montageProgressIndicatorView9 = d9d3.A08;
                if (montageProgressIndicatorView9 != null) {
                    montageProgressIndicatorView9.A02();
                }
                AbstractC93754aD.A14(d9d3.A00);
                InterfaceC875145m interfaceC875145m2 = d9d3.A03;
                if (interfaceC875145m2 != null) {
                    B4S b4s = new B4S();
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putParcelable("arg_memory_view_model", new OpaqueParcelable(memoryViewModel4));
                    b4s.setArguments(bundleA0G2);
                    if (interfaceC875145m2.Baj()) {
                        interfaceC875145m2.DA6(b4s, C0RG.A0N, B4S.__redex_internal_original_name);
                    }
                    return C0Es.A00;
                }
                str = "contentViewManager";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 26:
                C24384Bev c24384Bev = (C24384Bev) this.A01;
                C26153CUi c26153CUi = c24384Bev.A02;
                Object obj = this.A00;
                EnumC198219Yb enumC198219Yb = c24384Bev.A01;
                boolean zA0Q = C24750yX.A0Q(0, obj, enumC198219Yb);
                c26153CUi.A04.A00(enumC198219Yb);
                C120065lK c120065lKA0i = AbstractC22358AkJ.A0i(c26153CUi.A01);
                MemoryViewModel memoryViewModel5 = c26153CUi.A03;
                C24750yX.A0G(memoryViewModel5, 0);
                int iOrdinal = enumC198219Yb.ordinal();
                if (iOrdinal == 0) {
                    j = 90;
                } else if (iOrdinal == 2) {
                    j = 89;
                } else {
                    if (iOrdinal != zA0Q) {
                        throw C18N.A16();
                    }
                    j = 88;
                }
                C120065lK.A02(c120065lKA0i, memoryViewModel5, null, j, false);
                D8K d8k3 = (D8K) C273418w.A0D(c26153CUi.A02);
                int i = enumC198219Yb.modeId;
                C28061Ce c28061Ce4 = D8K.A06;
                C48c c48cEdit = C273418w.A0B(d8k3.A00).edit();
                c48cEdit.Ck8(D8K.A04, i);
                c48cEdit.commit();
                AbstractC272018e.A05(67996);
                AnonymousClass001.A09().postDelayed(new RunnableC28611Ddm(c26153CUi), C18N.A0B(C1CO.A08(), 36604000517823524L));
                return C0Es.A00;
            case 27:
                AbstractC272018e.A05(82670);
                C27819D5u.A00((FbUserSession) this.A00, String.valueOf(((MemoryViewModel) this.A01).A05));
                return C0Es.A00;
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ViewModelStoreOwner viewModelStoreOwnerA0E2 = AbstractC22356AkH.A0E(this.A00);
                return (!(viewModelStoreOwnerA0E2 instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E2) == null || (defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory()) == null) ? ((Fragment) this.A01).getDefaultViewModelProviderFactory() : defaultViewModelProviderFactory;
            case 30:
                C25066Bpv c25066Bpv = (C25066Bpv) this.A01;
                C479229a c479229a = (C479229a) this.A00;
                FbUserSession fbUserSession4 = c25066Bpv.A01;
                String strA083 = AbstractC480029j.A08(c479229a, 2132030889);
                strA08 = AbstractC480029j.A08(c479229a, 2132030724);
                EFW efwA0p = AbstractC165627oS.A0p();
                c0dkA0D = AbstractC22361AkM.A0D(c479229a.A06.A0C, strA083);
                objA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(c479229a), DFI.A01(fbUserSession4, c479229a, 40), c25066Bpv.A03, efwA0p);
                return AbstractC22360AkL.A0G(c0dkA0D, objA0h, strA08);
            case 31:
                Object objA01 = C272118f.A01(100027);
                C24387Bey c24387Bey = (C24387Bey) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                FbUserSession fbUserSession5 = c24387Bey.A00;
                MigColorScheme migColorScheme3 = c24387Bey.A02;
                String strA084 = AbstractC480029j.A08(c479229a2, 2132030890);
                strA08 = AbstractC480029j.A08(c479229a2, 2132030724);
                c0dkA0D = AbstractC22361AkM.A0D(c479229a2.A06.A0C, strA084);
                objA0h = new C22897AtV(4, objA01, fbUserSession5, c479229a2, migColorScheme3);
                return AbstractC22360AkL.A0G(c0dkA0D, objA0h, strA08);
            case 32:
                Object objA012 = C272118f.A01(100027);
                C24766Bl5 c24766Bl5 = (C24766Bl5) this.A01;
                C479229a c479229a3 = (C479229a) this.A00;
                FbUserSession fbUserSession6 = c24766Bl5.A00;
                MigColorScheme migColorScheme4 = c24766Bl5.A04;
                String strA085 = AbstractC480029j.A08(c479229a3, 2132030891);
                strA08 = AbstractC480029j.A08(c479229a3, 2132030724);
                EFW efwA0p2 = AbstractC165627oS.A0p();
                c0dkA0D = AbstractC22361AkM.A0D(c479229a3.A06.A0C, strA085);
                objA0h = AbstractC22352AkD.A0h(AbstractC480329m.A00(c479229a3), DFJ.A01(fbUserSession6, objA012, c479229a3, 24), migColorScheme4, efwA0p2);
                return AbstractC22360AkL.A0G(c0dkA0D, objA0h, strA08);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C27233Cr7) this.A01).A00.remove(this.A00);
                return C0Es.A00;
            case 34:
                return Integer.valueOf(AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDimensionPixelSize(C01882._name_removed__res_0x7f19004c) + (((C25007Boy) this.A01).A01.A01 == EnumC25919CJr.A02 ? AbstractC22353AkE.A00() : 0));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new C64X(AbstractC165607oQ.A09(((C479229a) this.A00).A06).getDimension(C01882._name_removed__res_0x7f19001b), ((C25007Boy) this.A01).A03.AbE());
            case 36:
                C25120Bqn c25120Bqn = (C25120Bqn) this.A01;
                C24750yX.A0C(((C479229a) this.A00).A06.A0E);
                float[] fArr = new float[8];
                int i2 = 0;
                do {
                    fArr[i2] = 20.0f;
                    i2++;
                } while (i2 < 8);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable.setShape(0);
                gradientDrawable.setColor(c25120Bqn.A01.AeB());
                return gradientDrawable;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                MontageMagicModBackdropFragment montageMagicModBackdropFragment = (MontageMagicModBackdropFragment) this.A01;
                C25687C4h c25687C4h = montageMagicModBackdropFragment.A04;
                if (c25687C4h == null) {
                    str = "viewDataBridge";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                C0WC c0wc = c25687C4h.A02.A0L;
                Integer num2 = ((C22379Akf) c0wc.getValue()).A07;
                if (num2 == null) {
                    num2 = ((C22379Akf) c0wc.getValue()).A06;
                }
                do {
                    value = c0wc.getValue();
                } while (!c0wc.AH4(value, C22379Akf.A01(null, null, null, null, (C22379Akf) value, null, num2, null, null, 1278, false, false)));
                if (((C22379Akf) this.A00).A09) {
                    Dialog dialog = montageMagicModBackdropFragment.mDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    function0 = montageMagicModBackdropFragment.A06;
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C25687C4h c25687C4h2 = (C25687C4h) this.A01;
                C273418w.A0C(((C26934Clx) C273418w.A0D(c25687C4h2.A00)).A00).markerEnd(457256751, (short) 2);
                KDA kda = c25687C4h2.A01;
                if (kda != null) {
                    kda.A01();
                }
                function0 = c25687C4h2.A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                F1S f1s = (F1S) this.A01;
                C273418w.A0E(f1s.A09).execute(new HCH(f1s, (ThreadViewParams) this.A00));
                return C0Es.A00;
            case 46:
                C25020BpB c25020BpB = (C25020BpB) this.A01;
                C25686C4b c25686C4b = c25020BpB.A01;
                String strAaJ = c25020BpB.A03.AaJ();
                IFB ifb = c25020BpB.A04;
                C24750yX.A0G(ifb, 1);
                List list = ifb.A06;
                if (list.isEmpty() && strAaJ != null) {
                    list.add(C18N.A0a(strAaJ));
                }
                InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c25686C4b.A01, ifb);
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                FbUserSession fbUserSession7 = c25020BpB.A00;
                C24750yX.A0G(fbUserSession7, 1);
                AbstractC42681u7.A02(null, null, new C22378Ake(contextA09, fbUserSession7, c25686C4b, interfaceC09350KgA0z, 33), (C4D0) AbstractC26649ChI.A00.getValue(), 3);
                return AbstractC165627oS.A0S(16);
            case 49:
                Context contextA0A = AbstractC22353AkE.A0A(this.A01);
                MusicStickerPickerUiState musicStickerPickerUiState = (MusicStickerPickerUiState) this.A00;
                return new C27547CxE(contextA0A, musicStickerPickerUiState.A04.A00, musicStickerPickerUiState.A01, musicStickerPickerUiState.A00);
        }
    }
}
