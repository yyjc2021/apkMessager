package p000X;

import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.keyboard.PermissionRequestKeyboardView;
import com.facebook.messaging.permissions.PermissionRequestIconView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.text.BetterTextView;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KHX implements InterfaceC76003eL {

    /* renamed from: $t */
    public final int f2425$t;
    public final Object A00;
    public final Object A01;

    public KHX(Object obj, Object obj2, int i) {
        this.f2425$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069  */
    @Override // p000X.InterfaceC76003eL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void C98(View view) {
        int i;
        String str;
        switch (this.f2425$t) {
            case 0:
                PermissionRequestKeyboardView permissionRequestKeyboardView = (PermissionRequestKeyboardView) view;
                C24750yX.A0G(permissionRequestKeyboardView, 0);
                C39195Iiq c39195Iiq = (C39195Iiq) this.A01;
                Resources resources = c39195Iiq.getResources();
                if (Build.VERSION.SDK_INT >= 33) {
                    i = c39195Iiq.getContext().getApplicationInfo().targetSdkVersion <= 33 ? 2132033815 : 2132033794;
                }
                String strA0l = AbstractC93744aC.A0l(resources, resources.getString(2132026101), i);
                C24750yX.A0C(strA0l);
                PermissionRequestIconView permissionRequestIconView = permissionRequestKeyboardView.A00;
                if (permissionRequestIconView == null) {
                    str = "permissionRequestIconView";
                } else {
                    BetterTextView betterTextView = permissionRequestIconView.A02;
                    if (betterTextView != null) {
                        betterTextView.setText(strA0l);
                    }
                    MigColorScheme migColorScheme = c39195Iiq.A0f;
                    str = "colorScheme";
                    if (migColorScheme != null) {
                        int iBHB = migColorScheme.BHB();
                        MigColorScheme migColorScheme2 = c39195Iiq.A0f;
                        if (migColorScheme2 != null) {
                            int iB7S = migColorScheme2.B7S();
                            PermissionRequestIconView permissionRequestIconView2 = permissionRequestKeyboardView.A00;
                            str = "permissionRequestIconView";
                            if (permissionRequestIconView2 != null) {
                                permissionRequestIconView2.setBackgroundColor(iBHB);
                                PermissionRequestIconView permissionRequestIconView3 = permissionRequestKeyboardView.A00;
                                if (permissionRequestIconView3 != null) {
                                    permissionRequestIconView3.setTextColor(iB7S);
                                    K0A k0a = new K0A(c39195Iiq, this.A00, 40);
                                    PermissionRequestIconView permissionRequestIconView4 = permissionRequestKeyboardView.A00;
                                    if (permissionRequestIconView4 != null) {
                                        BetterTextView betterTextView2 = permissionRequestIconView4.A01;
                                        if (betterTextView2 != null) {
                                            betterTextView2.setOnClickListener(k0a);
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                ImageView imageView = (ImageView) view;
                C24750yX.A0G(imageView, 0);
                K4X.A00(((MediaResource) this.A00).A0G, imageView, (K4X) this.A01);
                return;
            default:
                LithoView lithoView = (LithoView) view;
                C24750yX.A0G(lithoView, 0);
                C39193IiO c39193IiO = (C39193IiO) this.A01;
                MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(c39193IiO.getContext(), 66203);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                boolean z = c39193IiO.A03;
                ImmutableMap immutableMap = c39193IiO.A0H;
                String str2 = c39193IiO.A0I;
                C29674DwT c29674DwT = new C29674DwT(c39193IiO, 8);
                AbstractC165637oT.A1P(fbUserSession, migColorSchemeA0Z, immutableMap);
                C24625Bio c24625Bio = new C24625Bio();
                c24625Bio.A00 = fbUserSession;
                c24625Bio.A01 = migColorSchemeA0Z;
                c24625Bio.A05 = z;
                c24625Bio.A02 = immutableMap;
                c24625Bio.A03 = str2;
                c24625Bio.A04 = c29674DwT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A10(c24625Bio);
                return;
        }
    }
}
