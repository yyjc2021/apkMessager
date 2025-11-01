package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.vcl.RemoveUserInterstitialDialogFragment;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.Future;

/* loaded from: classes5.dex */
public final class AON implements C4LW {

    /* renamed from: $t */
    public final int f830$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    @NeverInline
    public AON(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f830$t = i;
        this.A03 = obj2;
        this.A00 = obj3;
        this.A02 = obj;
        this.A01 = obj4;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws NumberFormatException {
        if (this.f830$t == 0) {
            ((C8JM) ((C0M4) this.A02).get()).A0E("link_creator_name_fetch_failed", AbstractC10760Rg.A0k("GraphQL query for link creator of ", ((UserKey) this.A01).f3830id, AnonymousClass000.A00(154)), null, "messenger_guest_removal_sheet");
            return;
        }
        C24750yX.A0G(th, 0);
        InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("Downloading audio failed!", 794503196);
        interfaceC09250JqACl.CxF(th);
        interfaceC09250JqACl.A8c("remoteURI", this.A02.toString());
        interfaceC09250JqACl.report();
        AnonymousClass825.A01(EnumC198419Yw.ERROR, (AnonymousClass825) this.A03, (C6BT) this.A01, null, "audio uri download error", true);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        if (this.f830$t != 0) {
            Uri uri = (Uri) obj;
            AnonymousClass825 anonymousClass825 = (AnonymousClass825) this.A03;
            if (uri == null) {
                AnonymousClass825.A01(EnumC198419Yw.ERROR, anonymousClass825, (C6BT) this.A00, null, "audio uri download error", true);
                return;
            } else {
                AnonymousClass825.A00(uri, anonymousClass825, (C6BT) this.A00);
                return;
            }
        }
        RemoveUserInterstitialDialogFragment removeUserInterstitialDialogFragment = ((C201179gc) this.A03).A05;
        if (removeUserInterstitialDialogFragment != null) {
            String str = (String) AbstractC85763z2.A00((Future) this.A00);
            if (!removeUserInterstitialDialogFragment.A1N() || removeUserInterstitialDialogFragment.A01 == null) {
                return;
            }
            Bundle bundleRequireArguments = removeUserInterstitialDialogFragment.requireArguments();
            bundleRequireArguments.putString("link_creator_name", str);
            UserKey userKey = (UserKey) bundleRequireArguments.getParcelable("user_key_to_remove");
            if (userKey == null) {
                throw AnonymousClass001.A0O();
            }
            String string = bundleRequireArguments.getString("user_name_to_remove");
            if (string == null) {
                throw AnonymousClass001.A0O();
            }
            boolean z = bundleRequireArguments.getBoolean("is_meetup_link", false);
            C41681s6 c41681s6 = new C41681s6(removeUserInterstitialDialogFragment.requireContext());
            LithoView lithoView = removeUserInterstitialDialogFragment.A01;
            if (lithoView != null) {
                lithoView.A10(RemoveUserInterstitialDialogFragment.A06(c41681s6, removeUserInterstitialDialogFragment, userKey, string, str, z));
            }
        }
    }
}
