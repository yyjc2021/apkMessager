package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes6.dex */
public final class B4O extends C62082rd {
    public static final String __redex_internal_original_name = "CommunityInviteLinkFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public C22724AqU A03;
    public ThreadKey A04;
    public final C273418w A07 = AbstractC165607oQ.A0J();
    public final C273418w A05 = AbstractC22354AkF.A0V(this);
    public final C273418w A06 = AbstractC165607oQ.A0L();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(B4O b4o, String str) {
        String str2;
        switch (str.hashCode()) {
            case -989830105:
                if (!str.equals("reset_link_button")) {
                    str2 = null;
                    break;
                } else {
                    str2 = "render_community_reset_invite_link_confirmation";
                    break;
                }
            case -410501449:
                if (str.equals("share_link_button")) {
                    str2 = "render_invite_link_share_sheet";
                    break;
                }
                break;
            case 1505434244:
                if (str.equals("copy_link")) {
                    str2 = "thread_user_copy_invite_link";
                    break;
                }
                break;
            case 1875355944:
                if (str.equals("invite_button")) {
                    str2 = "render_community_invite_sheet";
                    break;
                }
                break;
        }
        C22724AqU c22724AqU = b4o.A03;
        if (c22724AqU == null) {
            C24750yX.A0O("cmLogger");
            throw C0RU.createAndThrow();
        }
        c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, str, "invite_link_settings", str2, "channel_list_menu", null, null));
    }

    public static final boolean A02(B4O b4o, String str, boolean z) {
        FbUserSession fbUserSession = b4o.A00;
        if (fbUserSession != null) {
            return z && ((C52712Wn) AbstractC93734aB.A0L(fbUserSession, 67855).get()).A00(9, Long.parseLong(str));
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1573908389);
        this.A00 = C18P.A0L(this);
        Parcelable parcelable = requireArguments().getParcelable("THREAD_KEY");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(107723363, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A04 = (ThreadKey) parcelable;
        this.A02 = AbstractC22360AkL.A0Q(this);
        this.A03 = AbstractC165627oS.A0a();
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        C0DX.A08(-1483433597, iA02);
        return lithoView;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C30392ELa c30392ELa = (C30392ELa) C1C7.A05(fbUserSession, 100309);
            ThreadKey threadKey = this.A04;
            if (threadKey != null) {
                DGL.A00(getViewLifecycleOwner(), c30392ELa.A01(threadKey), C29968E3j.A00(this, 33), 27);
                return;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
