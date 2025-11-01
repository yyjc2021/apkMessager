package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.accountswitch.fragment.SwitchSavedAccountDialogFragment;

/* renamed from: X.Nqj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49568Nqj implements OTt {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ SwitchSavedAccountDialogFragment A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C49568Nqj(Context context, SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment, String str, String str2) {
        this.A01 = switchSavedAccountDialogFragment;
        this.A00 = context;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // p000X.OTt
    public void CWA() {
        SwitchSavedAccountDialogFragment switchSavedAccountDialogFragment = this.A01;
        G07 g07 = (G07) C273418w.A0D(switchSavedAccountDialogFragment.A09);
        FbUserSession fbUserSession = switchSavedAccountDialogFragment.A02;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = this.A00;
        String str = this.A03;
        String str2 = this.A02;
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                ((GTB) C273418w.A0D(g07.A00)).A0E(context, uriA04, fbUserSession, AbstractC33022Fia.A00(str2));
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
