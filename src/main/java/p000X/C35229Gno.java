package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.xapp.messaging.feature.threadpreview.params.ThreadPreviewParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Gno */
/* loaded from: classes7.dex */
public final class C35229Gno implements InterfaceC76553fX {
    public static final ThreadViewParams A00(ThreadKey threadKey, NavigationTrigger navigationTrigger, Boolean bool, String str, String str2, boolean z) {
        C141006ie c141006ieA0c;
        EnumC28021Bz enumC28021Bz;
        Pj8 pj8;
        String str3 = navigationTrigger.A05;
        C24750yX.A0C(str3);
        if (threadKey.A18()) {
            FKV fkv = threadKey.A1J() ? FKV.A02 : FKV.A03;
            if (str3.equals("highlights_tab_recommended_public_channels_trigger") || str3.equals(AbstractC22351AkC.A00(545))) {
                enumC28021Bz = EnumC28021Bz.A17;
                pj8 = Pj8.A0e;
            } else {
                enumC28021Bz = EnumC28021Bz.A0j;
                pj8 = Pj8.A0n;
            }
            c141006ieA0c = ECG.A0c(threadKey);
            ECm eCm = new ECm();
            eCm.A0N = true;
            c141006ieA0c.A0C = eCm.A00();
            c141006ieA0c.A0E = enumC28021Bz;
            c141006ieA0c.A09 = navigationTrigger;
            c141006ieA0c.A0D = fkv;
            if (str2 != null) {
                c141006ieA0c.A0A = ECJ.A0P(str2);
            }
            if (!z) {
                boolean zEquals = str3.equals(AbstractC93724aA.A00(48));
                Parcelable.Creator creator = ThreadPreviewParams.CREATOR;
                ECI.A1G(pj8, c141006ieA0c, C2TH.A00(fkv, zEquals), zEquals);
            }
            if (str != null) {
                c141006ieA0c.A0G = str;
                c141006ieA0c.A0W = bool != null ? bool.booleanValue() : false;
            }
        } else {
            c141006ieA0c = ECG.A0c(threadKey);
            c141006ieA0c.A09 = navigationTrigger;
            c141006ieA0c.A02(EnumC28021Bz.A0j);
        }
        return new ThreadViewParams(c141006ieA0c);
    }

    @Override // p000X.InterfaceC76553fX
    public /* bridge */ /* synthetic */ void AAV(Context context, Fragment fragment, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o) {
        FriendsTabFragment friendsTabFragment = (FriendsTabFragment) fragment;
        C18Q.A0W(friendsTabFragment, interfaceC883249o, fbUserSession);
        friendsTabFragment.mListener = new C35050Gjh(context, fbUserSession, this, interfaceC883249o);
    }

    @Override // p000X.InterfaceC76553fX
    public /* bridge */ /* synthetic */ Fragment AJo() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AbstractC93724aA.A00(208), EDT.A00(C0RG.A0N));
        Fragment fragment = (Fragment) AbstractC93754aD.A0l(49318);
        fragment.setArguments(bundleA0G);
        return fragment;
    }

    @Override // p000X.InterfaceC76553fX
    public Class AgO() {
        return FriendsTabFragment.class;
    }

    @Override // p000X.InterfaceC76553fX
    public C45901zy BHc(Context context) {
        Drawable drawable = context.getDrawable(AbstractC93754aD.A0O().A06(EnumC34131dQ.A3T, EnumC45771zl.SIZE_32));
        if (drawable != null) {
            return AbstractC45891zx.A00(drawable, 22, -1, 28, -1);
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC76553fX
    public String BHd(Context context) {
        return C18N.A0t(context, 2132021578);
    }

    @Override // p000X.InterfaceC76553fX
    public String BK0(Context context) {
        C24750yX.A0G(context, 0);
        return C18N.A0t(context, 2132034617);
    }

    @Override // p000X.InterfaceC76553fX
    public ImmutableList BKF() {
        AbstractC272018e.A05(99599);
        return GPH.A00();
    }

    @Override // p000X.InterfaceC76553fX
    public boolean Bay(Fragment fragment) {
        if (fragment instanceof FriendsTabFragment) {
            return ((FriendsTabFragment) fragment).A1Z();
        }
        return false;
    }

    @Override // p000X.InterfaceC76553fX
    public boolean Bb0(Fragment fragment) {
        if (fragment instanceof FriendsTabFragment) {
            return ((FriendsTabFragment) fragment).Baz();
        }
        return false;
    }

    @Override // p000X.InterfaceC76553fX
    public void BvZ(FbUserSession fbUserSession, boolean z) {
    }

    @Override // p000X.InterfaceC76553fX
    public void CuG(Fragment fragment) {
        if (fragment instanceof FriendsTabFragment) {
            ((FriendsTabFragment) fragment).CuF();
        }
    }

    @Override // p000X.InterfaceC76553fX
    public void D59(Fragment fragment, C33931d2 c33931d2) {
        C24750yX.A0G(c33931d2, 1);
        if (fragment instanceof FriendsTabFragment) {
            ((FriendsTabFragment) fragment).A0M = new C35052Gjj(c33931d2);
        }
    }
}
