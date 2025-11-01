package p000X;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.Preference;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity;

/* renamed from: X.NQd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnClickListenerC48740NQd implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2799$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public DialogInterfaceOnClickListenerC48740NQd(int i, Object obj, Object obj2, boolean z) {
        this.f2799$t = i;
        this.A02 = z;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        C1ER c1erA00;
        StringBuilder sbA0k;
        String str;
        if (this.f2799$t != 0) {
            if (i != 0) {
                return;
            }
            boolean z = this.A02;
            MessengerInternalBasePreferenceActivity messengerInternalBasePreferenceActivity = (MessengerInternalBasePreferenceActivity) this.A01;
            Preference preference = (Preference) this.A00;
            if (z) {
                String strA05 = MessengerInternalBasePreferenceActivity.A05(preference);
                if (strA05 != null) {
                    ((SharedPreferences) messengerInternalBasePreferenceActivity.A01.getValue()).edit().remove(strA05).apply();
                }
                sbA0k = AnonymousClass001.A0k();
                str = "Unpinned: ";
            } else {
                String strA052 = MessengerInternalBasePreferenceActivity.A05(preference);
                if (strA052 != null) {
                    ((SharedPreferences) messengerInternalBasePreferenceActivity.A01.getValue()).edit().putBoolean(strA052, true).apply();
                }
                sbA0k = AnonymousClass001.A0k();
                str = "Pinned: ";
            }
            sbA0k.append(str);
            AbstractC165607oQ.A1G(messengerInternalBasePreferenceActivity, AnonymousClass001.A0b(preference.getTitle(), sbA0k), 0);
            MessengerInternalBasePreferenceActivity.A07(messengerInternalBasePreferenceActivity);
            return;
        }
        C24750yX.A0G(dialogInterface, 0);
        if (this.A02) {
            F4O f4o = (F4O) this.A01;
            CallerContext callerContext = F4O.A14;
            BlueServiceOperationFactory blueServiceOperationFactory = f4o.A04;
            if (blueServiceOperationFactory == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Bundle bundleA0G = C18N.A0G();
            CallerContext callerContext2 = F4O.A14;
            FbUserSession fbUserSession = f4o.A03;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c1erA00 = C1EO.A00(bundleA0G, fbUserSession, callerContext2, blueServiceOperationFactory, "get_dbl_nonce", -1765247684);
        } else {
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putString("account_id", ((MessengerAccountInfo) this.A00).A0A);
            F4O f4o2 = (F4O) this.A01;
            CallerContext callerContext3 = F4O.A14;
            BlueServiceOperationFactory blueServiceOperationFactory2 = f4o2.A04;
            if (blueServiceOperationFactory2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            CallerContext callerContext4 = F4O.A14;
            FbUserSession fbUserSession2 = f4o2.A03;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c1erA00 = C1EO.A00(bundleA0G2, fbUserSession2, callerContext4, blueServiceOperationFactory2, C18M.A00(181), -24177477);
        }
        c1erA00.A0A = true;
        C1ER.A00(c1erA00, true);
        dialogInterface.dismiss();
    }
}
