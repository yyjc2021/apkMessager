package com.facebook.messaging.media.viewer.gridview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC08260Ek;
import p000X.AbstractC105624xc;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC209819yc;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC41818JoB;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass177;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C137366cA;
import p000X.C149496xo;
import p000X.C186188pa;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C22494AmY;
import p000X.C22554AnZ;
import p000X.C23927BRe;
import p000X.C24750yX;
import p000X.C26144CTz;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27406CuT;
import p000X.C29680DwZ;
import p000X.C2A7;
import p000X.C40900JXd;
import p000X.C41971Jsi;
import p000X.C41996JtR;
import p000X.C93774aF;
import p000X.C93814aK;
import p000X.C9Um;
import p000X.CAh;
import p000X.DDJ;
import p000X.DEj;
import p000X.DO7;
import p000X.DOB;
import p000X.DOD;
import p000X.EAD;
import p000X.EnumC84593wU;
import p000X.HTL;
import p000X.InterfaceC165107nL;
import p000X.InterfaceC22192AhL;

/* loaded from: classes6.dex */
public final class MediaGridViewFragment extends AbstractC48312Ay {
    public static final C27406CuT A0M = new C27406CuT();
    public View A00;
    public FbUserSession A01;
    public C93814aK A02;
    public LithoView A03;
    public EAD A04;
    public C41971Jsi A05;
    public MediaViewerTheme A06;
    public Message A07;
    public ThreadKey A08;
    public InterfaceC22192AhL A09;
    public List A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public ArrayList A0E;
    public final C273418w A0F = AbstractC22354AkF.A0V(this);
    public final C273418w A0G = C273518x.A00(66230);
    public final C273418w A0I = C273318u.A00(65538);
    public final C273418w A0H = C273318u.A00(83242);
    public final C0K4 A0K = C29680DwZ.A01(C0RG.A0C, this, 17);
    public final C0K4 A0L = AnonymousClass016.A01(new C29680DwZ(this, 18));
    public final DO7 A0J = new DO7(this, 0);

    public static final ListenableFuture A06(MediaGridViewFragment mediaGridViewFragment, MediaGridViewFragment mediaGridViewFragment2) {
        String str;
        if (mediaGridViewFragment.isAdded()) {
            InterfaceC165107nL interfaceC165107nLA01 = AbstractC22359AkK.A0p().A01(mediaGridViewFragment2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayList = mediaGridViewFragment.A0E;
            if (arrayList == null) {
                str = "mediaMessageItems";
            } else {
                ArrayList<MediaMessageItem> arrayListA0t3 = AnonymousClass001.A0t();
                Iterator it = arrayList.iterator();
                while (true) {
                    str = "fbUserSession";
                    if (it.hasNext()) {
                        Object next = it.next();
                        MediaMessageItem mediaMessageItem = (MediaMessageItem) next;
                        FbUserSession fbUserSession = mediaGridViewFragment.A01;
                        if (fbUserSession == null) {
                            break;
                        }
                        if (!AbstractC41818JoB.A01(fbUserSession, mediaMessageItem)) {
                            arrayListA0t3.add(next);
                        }
                    } else {
                        for (MediaMessageItem mediaMessageItem2 : arrayListA0t3) {
                            Message messageAzZ = mediaMessageItem2.AzZ();
                            ImmutableList immutableList = C2A7.A06;
                            if ((messageAzZ == null || !ThreadKey.A0v(messageAzZ.A0V)) && mediaMessageItem2.Ayd().A02() != null) {
                                C273418w.A0G(mediaGridViewFragment.A0G);
                                arrayListA0t2.add(C137366cA.A00(mediaMessageItem2));
                            } else {
                                arrayListA0t.add(mediaMessageItem2.Ayd().A0G);
                            }
                        }
                        CallerContext callerContextA0C = CallerContext.A0C("MediaGridViewFragment", "photo_save_grid_view");
                        if (!arrayListA0t.isEmpty()) {
                            C137366cA c137366cA = (C137366cA) C273418w.A0D(mediaGridViewFragment.A0G);
                            FbUserSession fbUserSession2 = mediaGridViewFragment.A01;
                            if (fbUserSession2 != null) {
                                C24750yX.A0F(callerContextA0C);
                                return c137366cA.A0A(mediaGridViewFragment.requireContext(), fbUserSession2, callerContextA0C, interfaceC165107nLA01, arrayListA0t, false);
                            }
                        } else if (!arrayListA0t2.isEmpty()) {
                            C137366cA c137366cA2 = (C137366cA) C273418w.A0D(mediaGridViewFragment.A0G);
                            if (mediaGridViewFragment.A01 != null) {
                                C24750yX.A0F(callerContextA0C);
                                Context contextRequireContext = mediaGridViewFragment.requireContext();
                                RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
                                DownloadPhotosParams downloadPhotosParams = new DownloadPhotosParams(ImmutableList.copyOf((Collection) arrayListA0t2), C0RG.A00, false, false);
                                String strA00 = AbstractC165597oP.A00(506);
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putParcelable(strA00, downloadPhotosParams);
                                FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextRequireContext);
                                ImmutableList immutableList2 = downloadPhotosParams.A00;
                                Integer numValueOf = immutableList2 != null ? Integer.valueOf(immutableList2.size()) : null;
                                Integer num = downloadPhotosParams.A01;
                                String strA002 = C18M.A00(230);
                                SettableFuture settableFutureA0f = C18N.A0f();
                                interfaceC165107nLA01.AHe(C137366cA.A05, new C9Um(contextRequireContext, bundleA0G, fbUserSessionA08, callerContextA0C, c137366cA2, settableFutureA0f, num, numValueOf, strA002, false), AbstractC105624xc.A00);
                                return settableFutureA0f;
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        return null;
    }

    private final void A08() {
        C93814aK c93814aK = this.A02;
        if (c93814aK != null) {
            if (this.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C93814aK.A00(c93814aK, 1);
        }
    }

    public static final void A09(MediaGridViewFragment mediaGridViewFragment, MediaGridViewFragment mediaGridViewFragment2, Function1 function1, boolean z) {
        String str;
        C41996JtR c41996JtR = (C41996JtR) AbstractC272018e.A05(115537);
        ArrayList arrayList = mediaGridViewFragment.A0E;
        if (arrayList != null) {
            ArrayList<MediaMessageItem> arrayListA0t = AnonymousClass001.A0t();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                MediaMessageItem mediaMessageItem = (MediaMessageItem) next;
                FbUserSession fbUserSession = mediaGridViewFragment.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else if (!AbstractC41818JoB.A01(fbUserSession, mediaMessageItem)) {
                    arrayListA0t.add(next);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            for (MediaMessageItem mediaMessageItem2 : arrayListA0t) {
                arrayListA1R.add(new C23927BRe(C24750yX.A03(mediaMessageItem2.AsZ()), mediaMessageItem2.Ayd().A0y, mediaMessageItem2.AyR()));
            }
            c41996JtR.A07(mediaGridViewFragment.requireContext(), mediaGridViewFragment2, arrayListA1R, function1, z);
            return;
        }
        str = "mediaMessageItems";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        A0q(2, R.style.Theme.NoTitleBar);
        Dialog dialogA0y = super.A0y(bundle);
        dialogA0y.setCanceledOnTouchOutside(false);
        dialogA0y.setOnKeyListener(new DDJ(this, 0));
        return dialogA0y;
    }

    @Override // p000X.C09Z
    public void A10() {
        if (this.mFragmentManager != null) {
            super.A10();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof MediaViewFragment) {
            A08();
            ((MediaViewFragment) fragment).A0O = this.A0J;
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        ArrayList arrayListA0t;
        ArrayList<String> stringArrayList;
        int iA02 = C0DX.A02(1903932985);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("media_viewer_theme_key");
        Parcelable.Creator creator = MediaViewerTheme.CREATOR;
        C24750yX.A0D(creator);
        Object objA01 = AbstractC08260Ek.A01(creator, parcelable, MediaViewerTheme.class);
        if (objA01 != null) {
            this.A06 = (MediaViewerTheme) objA01;
            ArrayList parcelableArrayList = requireArguments().getParcelableArrayList("media_message_items_key");
            if (parcelableArrayList != null) {
                this.A0E = parcelableArrayList;
                Object objA0x = AbstractC22359AkK.A0x(requireArguments().getParcelable("thread_key_key"));
                if (objA0x != null) {
                    this.A08 = (ThreadKey) objA0x;
                    if (requireArguments().getBoolean("has_consistent_thread_fbid")) {
                        requireArguments().getLong("consistent_thread_fbid");
                    }
                    try {
                        stringArrayList = requireArguments().getStringArrayList("restricted_features_theme_key");
                    } catch (IllegalArgumentException e) {
                        C18960nH.A0H("MediaGridViewFragment", "Invalid restricted features", e);
                        arrayListA0t = AnonymousClass001.A0t();
                    }
                    if (stringArrayList == null) {
                        IllegalArgumentException illegalArgumentExceptionA0L = AnonymousClass001.A0L("Invalid restricted features in MediaGridViewFragment");
                        C0DX.A08(-505812368, iA02);
                        throw illegalArgumentExceptionA0L;
                    }
                    ArrayList arrayListA1R = AnonymousClass177.A1R(stringArrayList);
                    Iterator<String> it = stringArrayList.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        C24750yX.A0F(strA0h);
                        arrayListA1R.add(EnumC84593wU.valueOf(strA0h));
                    }
                    arrayListA0t = AnonymousClass001.A0v(arrayListA1R);
                    this.A0A = arrayListA0t;
                    this.A0D = requireArguments().getBoolean("should_hide_forward_button_key", false);
                    this.A0C = requireArguments().getBoolean("should_hide_edit_button_key", false);
                    this.A0B = requireArguments().getBoolean("read_only_key", false);
                    Parcelable parcelable2 = requireArguments().getParcelable("message_key");
                    Parcelable.Creator creator2 = Message.CREATOR;
                    C24750yX.A0D(creator2);
                    this.A07 = (Message) AbstractC08260Ek.A01(creator2, parcelable2, Message.class);
                    this.A01 = C18P.A0L(this);
                    C26144CTz c26144CTz = (C26144CTz) this.A0L.getValue();
                    ThreadKey threadKey = this.A08;
                    String str = "threadKey";
                    if (threadKey != null) {
                        ArrayList arrayList = this.A0E;
                        if (arrayList == null) {
                            str = "mediaMessageItems";
                        } else {
                            c26144CTz.A01 = arrayList;
                            CAh cAh = c26144CTz.A00;
                            cAh.A00 = threadKey;
                            cAh.A01 = arrayList;
                            c26144CTz.A02.DG3(arrayList);
                            this.A02 = ((C186188pa) C273418w.A0D(this.A0I)).A00(getActivity());
                            AbstractC272018e.A05(66189);
                            ThreadKey threadKey2 = this.A08;
                            if (threadKey2 != null) {
                                FbUserSession fbUserSession = this.A01;
                                if (fbUserSession != null) {
                                    this.A09 = new C149496xo(fbUserSession, threadKey2);
                                    C0DX.A08(1393522198, iA02);
                                    return;
                                }
                                str = "fbUserSession";
                            }
                        }
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1793553103;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -1076726800;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1145997187;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-501817153);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e03d3, viewGroup, false);
        this.A00 = viewInflate.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0d74);
        this.A03 = AbstractC22352AkD.A0R(viewInflate, com.facebook.orca.R.id._name_removed__res_0x7f0b0d73);
        C0DX.A08(1305013004, iA02);
        return viewInflate;
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(737007131);
        super.onDestroyView();
        this.A00 = null;
        this.A03 = null;
        C0DX.A08(-989389436, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        Activity activityA1J;
        int iA02 = C0DX.A02(-1075062339);
        super.onPause();
        if (!AbstractC93744aC.A1S(this) && ((activityA1J = A1J()) == null || !activityA1J.isChangingConfigurations())) {
            A08();
        }
        C0DX.A08(1575004431, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1246044228);
        super.onResume();
        C93814aK c93814aK = this.A02;
        if (c93814aK != null) {
            if (this.A01 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            C93814aK.A00(c93814aK, -1);
        }
        C0DX.A08(-1744605157, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        int iA02 = C0DX.A02(-1062863485);
        super.onStart();
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            AbstractC272018e.A05(49152);
            MediaViewerTheme mediaViewerTheme = this.A06;
            if (mediaViewerTheme == null) {
                C24750yX.A0O("theme");
                throw C0RU.createAndThrow();
            }
            C93774aF.A01(window, mediaViewerTheme.A01, mediaViewerTheme.A00);
        }
        C26144CTz c26144CTz = (C26144CTz) this.A0L.getValue();
        c26144CTz.A00.A03(new C22554AnZ(c26144CTz, 43));
        C0DX.A08(783930391, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        Activity activityA1J;
        int iA02 = C0DX.A02(609290665);
        super.onStop();
        if (!AbstractC93744aC.A1S(this) && ((activityA1J = A1J()) == null || !activityA1J.isChangingConfigurations())) {
            C0M4 c0m4 = this.A0H.A00;
            if (C18N.A1X(AbstractC93744aC.A0L(((C40900JXd) c0m4.get()).A00), 36320846205174668L)) {
                A08();
            } else if (C18N.A1X(AbstractC93744aC.A0L(((C40900JXd) c0m4.get()).A00), 36320846205240205L)) {
                C93814aK c93814aK = this.A02;
                if (c93814aK != null) {
                    c93814aK.A03();
                }
            } else {
                C93814aK c93814aK2 = this.A02;
                if (c93814aK2 != null) {
                    if (this.A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    C93814aK.A00(c93814aK2, -1);
                }
            }
        }
        ((C26144CTz) this.A0L.getValue()).A00.A02();
        C0DX.A08(1038550792, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        MediaViewerTheme mediaViewerTheme = this.A06;
        String str = "theme";
        if (mediaViewerTheme != null) {
            int i = mediaViewerTheme.A01;
            int i2 = mediaViewerTheme.A00;
            View view2 = this.A00;
            if (view2 != null) {
                view2.setBackground(AbstractC22358AkJ.A0V(GradientDrawable.Orientation.TOP_BOTTOM, i, i2));
            }
            requireContext();
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A0F);
            ThreadKey threadKey = this.A08;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession != null) {
                    AbstractC209819yc.A01(fbUserSession, threadKey, migColorSchemeA0o, new C22554AnZ(this, 42));
                    C22494AmY.A02(this, AbstractC22355AkG.A0D(this), 33);
                    View viewA07 = AbstractC22352AkD.A07(this, com.facebook.orca.R.id._name_removed__res_0x7f0b0db0);
                    viewA07.setVisibility(0);
                    HTL htlA0H = AbstractC22355AkG.A0H(590);
                    Context contextRequireContext = requireContext();
                    FbUserSession fbUserSession2 = this.A01;
                    if (fbUserSession2 != null) {
                        C0X0 childFragmentManager = getChildFragmentManager();
                        ThreadKey threadKey2 = this.A08;
                        str = "threadKey";
                        if (threadKey2 != null) {
                            List list = this.A0A;
                            if (list == null) {
                                str = "restrictedFeatures";
                            } else {
                                ImmutableSet immutableSetA08 = ImmutableSet.A08(list);
                                MediaViewerTheme mediaViewerTheme2 = this.A06;
                                if (mediaViewerTheme2 == null) {
                                    str = "theme";
                                } else {
                                    boolean z = this.A0D;
                                    boolean z2 = this.A0B;
                                    if (this.A08 != null) {
                                        C41971Jsi c41971JsiA0i = htlA0H.A0i(contextRequireContext, viewA07, childFragmentManager, fbUserSession2, null, null, mediaViewerTheme2, threadKey2, immutableSetA08, C0RG.A00, null, true, z, true, true, z2, false, !r5.A1D(), false);
                                        this.A05 = c41971JsiA0i;
                                        str = "overlayController";
                                        c41971JsiA0i.A04();
                                        C41971Jsi c41971Jsi = this.A05;
                                        if (c41971Jsi != null) {
                                            c41971Jsi.A0j = new DOD(this, this);
                                            c41971Jsi.A0c = new DOB(this);
                                            if (Build.VERSION.SDK_INT >= 35 && requireContext().getApplicationInfo().targetSdkVersion >= 35) {
                                                view.setOnApplyWindowInsetsListener(DEj.A00);
                                            }
                                            EAD ead = this.A04;
                                            if (ead != null) {
                                                ead.CEX();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        str = "fbUserSession";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
