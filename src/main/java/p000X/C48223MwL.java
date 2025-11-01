package p000X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.MwL */
/* loaded from: classes9.dex */
public final class C48223MwL {
    public void A00(Context context, FbUserSession fbUserSession, String str, String str2, C08Q c08q, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, str, str2);
        C271918d c271918dA00 = C271918d.A00(131714);
        C0X0 c0x0BH4 = ((FragmentActivity) context).BH4();
        C24750yX.A0C(c0x0BH4);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66205);
        N3I n3i = new N3I("com.bloks.www.bloks.gaming.sandbox.sharing.preferences.bottom.sheet");
        n3i.A02(AbstractC22351AkC.A00(732), str2);
        n3i.A02(AbstractC22351AkC.A00(731), String.valueOf(j));
        n3i.A01 = migColorScheme;
        n3i.A01(new C36871Heg(new HV6(c08q, 41)), "on_close");
        ((C44827L7j) c271918dA00.get()).A0A(context, c0x0BH4, new MSGBloksBottomSheetBehavior(true, true, true), null, n3i.A00(), 80, 80);
    }
}
