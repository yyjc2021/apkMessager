package p000X;

import android.content.DialogInterface;
import com.facebook.messaging.encryptedbackups.passkey.p046ui.setup.EbPasskeySetupFragment;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;

/* loaded from: classes6.dex */
public final class DBP implements DialogInterface.OnCancelListener {

    /* renamed from: $t */
    public final int f1151$t;
    public final Object A00;

    public DBP(Object obj, int i) {
        this.f1151$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        switch (this.f1151$t) {
            case 0:
                AbstractC27651CzM abstractC27651CzM = ((B5G) this.A00).A01;
                if (abstractC27651CzM == null) {
                    throw AnonymousClass001.A0O();
                }
                abstractC27651CzM.A0A();
                return;
            case 1:
                C23373B5u c23373B5u = (C23373B5u) this.A00;
                c23373B5u.A01 = null;
                C23373B5u.A01(c23373B5u);
                return;
            case 2:
                EbPasskeySetupFragment.A07((EbPasskeySetupFragment) this.A00);
                return;
            default:
                C93814aK c93814aK = ((M4MessageReactionsReactorsFragment) this.A00).A05;
                if (c93814aK != null) {
                    c93814aK.A05(-1);
                    return;
                }
                return;
        }
    }
}
