package p000X;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.ReceiverCallNotAllowedException;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rtc.activities.HeadlessDialogActivity;

/* loaded from: classes9.dex */
public final class LB5 implements Runnable {
    public static final String __redex_internal_original_name = "RtcUnableToCallDialogHelperImpl$showUnableToCallDialog$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C125325v6 A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public LB5(Context context, FbUserSession fbUserSession, C125325v6 c125325v6, String str, String str2, boolean z) {
        this.A05 = z;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A03 = str;
        this.A04 = str2;
        this.A02 = c125325v6;
    }

    public static final void A00(Context context, String str, String str2) {
        Intent intentPutExtra = C18N.A0E(context, HeadlessDialogActivity.class).setAction("com.facebook.rtc.activities.intent.action.ACTION_DIALOG").putExtra("MESSAGE", str).putExtra("TITLE", str2);
        C24750yX.A0C(intentPutExtra);
        Intent flags = intentPutExtra.setFlags(268435456);
        C24750yX.A0C(flags);
        AbstractC10200Or.A09(context, flags);
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.A05) {
            A00(this.A00, this.A03, this.A04);
            return;
        }
        C125325v6 c125325v6 = this.A02;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        String str = this.A03;
        String str2 = this.A04;
        C23061AwO c23061AwOA0b = AbstractC165637oT.A0b(context);
        c23061AwOA0b.A0P(str2);
        c23061AwOA0b.A0J(str);
        c23061AwOA0b.A0G(new NQZ(c125325v6, fbUserSession, 12), context.getString(2132021612));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA0b.A0L();
        c125325v6.A00 = dialogInterfaceC37358HogA0L;
        dialogInterfaceC37358HogA0L.setOnDismissListener(new DialogInterfaceOnDismissListenerC48751NQx(c125325v6, 4));
        try {
            Dialog dialog = c125325v6.A00;
            if (dialog != null) {
                dialog.show();
            }
        } catch (ReceiverCallNotAllowedException | WindowManager.BadTokenException | SecurityException unused) {
            c125325v6.A00 = null;
            A00(context, str, str2);
        }
    }
}
