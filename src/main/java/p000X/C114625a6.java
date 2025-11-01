package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.5a6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114625a6 implements InterfaceC18900n2 {
    public static final C114625a6 A00 = new C114625a6();

    public static final boolean A00(Intent intent) {
        String str = intent.getPackage();
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        return iHashCode != 419128298 ? iHashCode == 714499313 && str.equals("com.facebook.katana") : str.equals("com.facebook.wakizashi");
    }

    @Override // p000X.InterfaceC18900n2
    public void A8u(Context context, Intent intent) {
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        boolean zA00 = A00(intent);
        C45651zZ c45651zZ = (C45651zZ) C272118f.A01(67777);
        String strA00 = C7Zk.A00(intent);
        C24750yX.A0G(fbUserSessionA08, 2);
        if (!C45651zZ.A05(c45651zZ)) {
            C45651zZ.A04(c45651zZ, strA00, "from_intent_plugin");
        }
        c45651zZ.A09(C0RG.A0u);
        C45651zZ.A03(c45651zZ, "is_fb_destination_app", String.valueOf(zA00));
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA08;
        String str = fbUserSessionImpl.A02;
        C45651zZ.A03(c45651zZ, "profile_id_messenger", str);
        String str2 = fbUserSessionImpl.A01;
        C45651zZ.A03(c45651zZ, "account_id_messenger", str2);
        if (zA00) {
            intent.putExtra("app_switch_source_user", str);
            C24750yX.A0F(intent.putExtra("app_switch_source_account", str2));
        } else {
            Uri data = intent.getData();
            intent.setData((data == null || (builderBuildUpon = data.buildUpon()) == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("log_join_id", C7Zk.A00(intent))) == null) ? null : builderAppendQueryParameter.build());
        }
    }

    @Override // p000X.InterfaceC18900n2
    public void A8v(Context context, Intent intent) {
        A8u(context, intent);
    }

    @Override // p000X.InterfaceC18900n2
    public boolean BWm(Intent intent) {
        return A00(intent) || C0CU.A03(intent.getData());
    }
}
