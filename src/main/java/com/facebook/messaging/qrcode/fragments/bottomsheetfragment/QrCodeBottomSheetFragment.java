package com.facebook.messaging.qrcode.fragments.bottomsheetfragment;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22364AkP;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BB5;
import p000X.BB6;
import p000X.BB8;
import p000X.BBA;
import p000X.BSf;
import p000X.C09370Kj;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0MD;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0XS;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BC;
import p000X.C22724AqU;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28071DKq;
import p000X.C29004Dku;
import p000X.C36571hz;
import p000X.C37035HhU;
import p000X.C93834aM;
import p000X.D09;
import p000X.D3U;
import p000X.DGJ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44429KwX;
import p000X.InterfaceC78183kB;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class QrCodeBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C22724AqU A00;
    public ThreadSummary A01;
    public D3U A02;
    public String A03;
    public Window A05;
    public C37035HhU A06;
    public String A07;
    public boolean A08;
    public final CallerContext A09 = CallerContext.A0B("QrCodeBottomSheetFragment");
    public final C273418w A0C = C273318u.A00(99091);
    public final C273418w A0A = AbstractC22354AkF.A0S();
    public final C273418w A0B = C273518x.A00(16458);
    public String A04 = XplatRemoteAsset.UNKNOWN;

    public static final C09370Kj A06(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        LiveData liveData;
        BSf bSf;
        Bitmap bitmap;
        D3U d3u = qrCodeBottomSheetFragment.A02;
        if (d3u == null || (liveData = d3u.A01) == null || (bSf = (BSf) liveData.getValue()) == null || (bitmap = bSf.A00) == null) {
            return null;
        }
        C0MD c0md = new C0MD();
        C0MD.A06(qrCodeBottomSheetFragment.requireContext(), c0md, C0XS.A03, "messenger_qr_temp", "png");
        C09370Kj c09370KjA0A = c0md.A0A();
        ((InterfaceC44429KwX) C272118f.A01(131291)).AHF(bitmap, c09370KjA0A);
        return c09370KjA0A;
    }

    public static final String A0B(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
        if (ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
            if (threadSummary == null || (threadKey = threadSummary.A0g) == null) {
                return null;
            }
        } else if (threadSummary == null || (threadKey = threadSummary.A0i) == null) {
            return null;
        }
        return C18O.A0g(threadKey);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0040 A[PHI: r2
      0x0040: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v3 java.lang.String), (r2v3 java.lang.String) binds: [B:40:0x0033, B:44:0x003e, B:32:0x001e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A0C(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        String str;
        String str2 = qrCodeBottomSheetFragment.A04;
        int iHashCode = str2.hashCode();
        if (iHashCode == -1592068801) {
            str = "direct_invite_sheet";
            if (str2.equals("direct_invite_sheet")) {
                ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
                if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                    return "community_direct_invite_sheet";
                }
            }
            return null;
        }
        str = "invite_link_sheet";
        if (iHashCode == -1583681644 ? !str2.equals("channel_invite_link_sheet") : !(iHashCode == 1075836154 && str2.equals("community_invite_link_sheet"))) {
            return null;
        }
        return str;
    }

    public static final String A0D(QrCodeBottomSheetFragment qrCodeBottomSheetFragment) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = qrCodeBottomSheetFragment.A01;
        Long lA12 = null;
        if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
            return null;
        }
        if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
            lA12 = AbstractC165607oQ.A12(threadKey);
        }
        return String.valueOf(lA12);
    }

    private final void A0E(float f) {
        WindowManager.LayoutParams attributes;
        if (AbstractC31971Xk.A00(requireContext())) {
            return;
        }
        Window window = this.A05;
        if (window != null) {
            attributes = window.getAttributes();
            if (attributes != null) {
                attributes.screenBrightness = f;
            }
        } else {
            attributes = null;
        }
        Window window2 = this.A05;
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
    }

    public static final void A0F(QrCodeBottomSheetFragment qrCodeBottomSheetFragment, String str) {
        C22724AqU c22724AqU = qrCodeBottomSheetFragment.A00;
        if (c22724AqU == null) {
            C24750yX.A0O("communityMessagingLogger");
            throw C0RU.createAndThrow();
        }
        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, A0B(qrCodeBottomSheetFragment), null, A0D(qrCodeBottomSheetFragment), null, null, qrCodeBottomSheetFragment.A1f(), str, A0C(qrCodeBottomSheetFragment), null, null));
    }

    @Override // p000X.C4C1
    public void A17() throws Resources.NotFoundException {
        LiveData liveData;
        Context contextRequireContext = requireContext();
        MigColorScheme migColorSchemeA1U = A1U();
        String str = this.A07;
        if (str == null) {
            C24750yX.A0O("inviteLink");
            throw C0RU.createAndThrow();
        }
        boolean z = this.A08;
        ThreadSummary threadSummary = this.A01;
        FbUserSession fbUserSession = this.fbUserSession;
        C18O.A1O(migColorSchemeA1U, 2, fbUserSession);
        D3U d3u = new D3U();
        d3u.A00 = contextRequireContext;
        d3u.A06 = migColorSchemeA1U;
        d3u.A07 = str;
        d3u.A05 = threadSummary;
        d3u.A03 = fbUserSession;
        d3u.A04 = AbstractC22354AkF.A0F();
        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
        d3u.A02 = mutableLiveDataA0A;
        d3u.A01 = mutableLiveDataA0A;
        AbstractC22357AkI.A0G(d3u.A04).A00(mutableLiveDataA0A, new BSf(null, null, null, C0RG.A01, null, null, null, null, null, true, z, false, true));
        ThreadSummary threadSummary2 = d3u.A05;
        if (threadSummary2 != null) {
            C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(d3u.A03, 16670);
            ThreadKey threadKey = threadSummary2.A0i;
            InterfaceC78183kB interfaceC78183kBA04 = threadKey.A17() ? C36571hz.A04(threadSummary2, c36571hz, 0, false, false) : c36571hz.A0H(threadSummary2, null, XplatRemoteAsset.UNKNOWN, 0, false, false, false);
            String str2 = threadSummary2.A1s;
            String strA11 = AbstractC22359AkK.A11(d3u.A00.getResources(), str2, 2132031246);
            String str3 = ThreadKey.A0a(threadKey) ? threadSummary2.A1u : null;
            MutableLiveData mutableLiveData = d3u.A02;
            BSf bSf = (BSf) mutableLiveData.getValue();
            if (bSf == null) {
                bSf = new BSf(null, null, null, null, null, null, null, null, null, true, true, true, false);
            }
            AbstractC22357AkI.A0G(d3u.A04).A00(mutableLiveData, new BSf(bSf.A00, bSf.A01, interfaceC78183kBA04, bSf.A03, bSf.A06, bSf.A05, str2, str3, strA11, bSf.A09, bSf.A0A, bSf.A0C, bSf.A0B));
        }
        List<String> pathSegments = AbstractC93734aB.A0F(d3u.A07).getPathSegments();
        String str4 = pathSegments.size() > 2 ? (String) AbstractC93744aC.A0g(pathSegments, 2) : "communityInviteLinkNoHash";
        Bitmap bitmapA00 = D3U.A00(d3u, str);
        BSf bSf2 = (BSf) mutableLiveDataA0A.getValue();
        if (bSf2 == null) {
            bSf2 = new BSf(null, null, null, null, null, null, null, null, null, true, true, true, false);
        }
        AbstractC22357AkI.A0G(d3u.A04).A00(mutableLiveDataA0A, new BSf(bitmapA00, bSf2.A01, bSf2.A02, bSf2.A03, str, str4, bSf2.A07, bSf2.A08, bSf2.A04, false, bSf2.A0A, bSf2.A0C, bSf2.A0B));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = d3u;
        this.A00 = AbstractC165627oS.A0a();
        D3U d3u2 = this.A02;
        if (d3u2 != null && (liveData = d3u2.A01) != null) {
            DGJ.A01(getViewLifecycleOwner(), liveData, this, 28);
        }
        HandlerThread handlerThreadA01 = ((C1BC) C273418w.A0D(this.A0B)).A01("content_observer");
        C24750yX.A0C(handlerThreadA01);
        this.A06 = new C37035HhU(requireContext(), AnonymousClass001.A0A(handlerThreadA01), new C28071DKq(this, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x002a  */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.Dku, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A1e(InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        ?? A00;
        MigBottomSheetDialogFragment migBottomSheetDialogFragment;
        D3U d3u;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        D3U d3u2;
        HT4 ht42;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        if (C29004Dku.A02(28, interfaceC09350Kg)) {
            C29004Dku c29004Dku = (C29004Dku) interfaceC09350Kg;
            int i = c29004Dku.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004Dku.A00 = i - Integer.MIN_VALUE;
                A00 = c29004Dku;
            } else {
                A00 = C29004Dku.A00(this, interfaceC09350Kg, 28);
            }
        }
        Object objA0g = A00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = A00.A00;
        if (i2 == 0) {
            C0AX.A01(objA0g);
            try {
            } catch (InterruptedException | ExecutionException | TimeoutException e) {
                C18960nH.A0Q(2, e, A00);
                objA0g = C18N.A0g();
            }
            if (z) {
                String str = this.A03;
                if (str != null && (d3u2 = this.A02) != null) {
                    FbUserSession fbUserSession = this.fbUserSession;
                    A00.A01 = this;
                    A00.A00 = 1;
                    D3U.A01(d3u2);
                    String strA0t = null;
                    AbstractC1519679d abstractC1519679d = (AbstractC1519679d) D09.A01(d3u2.A00, fbUserSession, str).get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                    if (abstractC1519679d != null && (ht42 = (HT4) abstractC1519679d.A03) != null && (ht4A0J3 = C18N.A0J(ht42, BBA.class, 1297160512, -255988595)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, BB8.class, -1480249367, 582858481)) != null) {
                        strA0t = ht4A0J4.A0t(-1788203942);
                    }
                    if (strA0t != null) {
                        MutableLiveData mutableLiveData = d3u2.A02;
                        BSf bSfA0T = AbstractC22364AkP.A0T(mutableLiveData);
                        AbstractC22357AkI.A0G(d3u2.A04).A00(mutableLiveData, BSf.A00(D3U.A00(d3u2, strA0t), bSfA0T, strA0t, bSfA0T.A05));
                    }
                    objA0g = true;
                    if (objA0g != c0ay) {
                        return c0ay;
                    }
                    migBottomSheetDialogFragment = this;
                }
                migBottomSheetDialogFragment = this;
                objA0g = null;
            } else {
                ThreadSummary threadSummary = this.A01;
                if (threadSummary != null && (d3u = this.A02) != null) {
                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
                    FbUserSession fbUserSession2 = this.fbUserSession;
                    A00.A01 = this;
                    A00.A00 = 2;
                    D3U.A01(d3u);
                    String strA0t2 = null;
                    AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) D09.A00(d3u.A00, fbUserSession2, threadKeyA0b).get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                    if (abstractC1519679d2 != null && (ht4 = (HT4) abstractC1519679d2.A03) != null && (ht4A0J = C18N.A0J(ht4, BB6.class, 1832975701, -1652619266)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, BB5.class, -874443254, -1544117189)) != null) {
                        strA0t2 = ht4A0J2.A0t(-1788203942);
                    }
                    if (strA0t2 != null) {
                        MutableLiveData mutableLiveData2 = d3u.A02;
                        BSf bSfA0T2 = AbstractC22364AkP.A0T(mutableLiveData2);
                        AbstractC22357AkI.A0G(d3u.A04).A00(mutableLiveData2, BSf.A00(D3U.A00(d3u, strA0t2), bSfA0T2, strA0t2, bSfA0T2.A05));
                    }
                    objA0g = true;
                    if (objA0g != c0ay) {
                    }
                }
                migBottomSheetDialogFragment = this;
                objA0g = null;
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            migBottomSheetDialogFragment = (MigBottomSheetDialogFragment) A00.A01;
            C0AX.A01(objA0g);
        }
        if (C18O.A1Y(objA0g, true)) {
            Context contextRequireContext = migBottomSheetDialogFragment.requireContext();
            C93834aM c93834aMA0g = AbstractC22359AkK.A0g(contextRequireContext);
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
            View rootView = migBottomSheetDialogFragment.A1d().getRootView();
            if (rootView != null) {
                AbstractC22359AkK.A17(contextRequireContext, rootView, migColorSchemeA0Y, c93834aMA0g, 2132031260);
            }
        }
        return C0Es.A00;
    }

    public final String A1f() {
        ThreadSummary threadSummary = this.A01;
        return ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null) ? "chat_qr_code" : "community_qr_code";
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(273920915);
        super.onCreate(bundle);
        Parcelable parcelable = requireArguments().getParcelable("THREAD_SUMMARY");
        if (parcelable != null) {
            this.A01 = (ThreadSummary) parcelable;
            String string = requireArguments().getString("INVITE_LINK");
            if (string != null) {
                this.A07 = string;
                String string2 = requireArguments().getString("ENTRY_POINT");
                C24750yX.A0K(string2, "null cannot be cast to non-null type @[EntryPoint] kotlin.String");
                this.A04 = string2;
                this.A03 = requireArguments().getString("COMMUNITY_ID");
                this.A08 = requireArguments().getBoolean("IS_RESET_ENABLED");
                FragmentActivity activity = getActivity();
                this.A05 = activity != null ? activity.getWindow() : null;
                A0E(1.0f);
                C0DX.A08(854457853, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -611051642;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -964879881;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-373438166);
        super.onPause();
        C37035HhU c37035HhU = this.A06;
        if (c37035HhU != null) {
            try {
                AbstractC22364AkP.A0m(c37035HhU, this);
            } catch (Throwable th) {
                C18960nH.A0Q("QrCodeBottomSheetFragment", th, "Failed to unregister screenshot content observer");
            }
        }
        A0E(-1.0f);
        C0DX.A08(1755757036, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1438047038);
        super.onResume();
        C37035HhU c37035HhU = this.A06;
        if (c37035HhU != null) {
            requireContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c37035HhU);
        }
        A0E(1.0f);
        C0DX.A08(45209266, iA02);
    }
}
