package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.permissions.AndroidTNotificationsPermissionDialogActivity;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class FDN extends AbstractC21295AGb {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AndroidTNotificationsPermissionDialogActivity A01;
    public final /* synthetic */ Integer A02;

    public FDN(AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity, Integer num, int i) {
        this.A01 = androidTNotificationsPermissionDialogActivity;
        this.A02 = num;
        this.A00 = i;
    }

    private final void A00(C28051Cd c28051Cd, String str, int i) {
        if (c28051Cd != null) {
            AbstractC22359AkK.A1Q(C273418w.A0B(this.A01.A01).edit(), c28051Cd);
        }
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("permission_granted", str);
        AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity = this.A01;
        androidTNotificationsPermissionDialogActivity.setResult(i, intentA03);
        androidTNotificationsPermissionDialogActivity.finish();
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity = this.A01;
        C471425l c471425lA1B = AndroidTNotificationsPermissionDialogActivity.A1B(androidTNotificationsPermissionDialogActivity);
        if (androidTNotificationsPermissionDialogActivity.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c471425lA1B.A01(C0RG.A00, this.A02, this.A00);
        C28051Cd c28051Cd = C471225j.A0D;
        A00(GR1.A02(), AbstractC44809L6o.A00(122), -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        C28051Cd c28051CdA03;
        C471425l c471425lA1B;
        FbUserSession fbUserSession;
        C18O.A1K(strArr, 0, strArr2);
        if (AnonymousClass001.A1O(strArr.length)) {
            int length = strArr2.length;
            AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity = this.A01;
            if (length == 0) {
                C471425l c471425lA1B2 = AndroidTNotificationsPermissionDialogActivity.A1B(androidTNotificationsPermissionDialogActivity);
                if (androidTNotificationsPermissionDialogActivity.A00 != null) {
                    c471425lA1B2.A01(C0RG.A0N, this.A02, this.A00);
                    A00(null, "canceled", 0);
                    return;
                }
            } else {
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(androidTNotificationsPermissionDialogActivity.A01);
                C28051Cd c28051Cd = C471225j.A0D;
                if (fbSharedPreferencesA0B.Ac7(GR1.A01(), false) || C273418w.A0B(androidTNotificationsPermissionDialogActivity.A01).Ac7(GR1.A02(), false)) {
                    C471425l c471425lA1B3 = AndroidTNotificationsPermissionDialogActivity.A1B(androidTNotificationsPermissionDialogActivity);
                    if (androidTNotificationsPermissionDialogActivity.A00 != null) {
                        c471425lA1B3.A01(C0RG.A01, this.A02, this.A00);
                        c28051CdA03 = GR1.A03();
                        A00(c28051CdA03, "denied", -1);
                        return;
                    }
                } else {
                    c471425lA1B = AndroidTNotificationsPermissionDialogActivity.A1B(androidTNotificationsPermissionDialogActivity);
                    fbUserSession = androidTNotificationsPermissionDialogActivity.A00;
                    if (fbUserSession != null) {
                    }
                }
            }
        } else {
            AndroidTNotificationsPermissionDialogActivity androidTNotificationsPermissionDialogActivity2 = this.A01;
            FbSharedPreferences fbSharedPreferencesA0B2 = C273418w.A0B(androidTNotificationsPermissionDialogActivity2.A01);
            C28051Cd c28051Cd2 = C471225j.A0D;
            boolean zAc7 = fbSharedPreferencesA0B2.Ac7(GR1.A01(), false);
            c471425lA1B = AndroidTNotificationsPermissionDialogActivity.A1B(androidTNotificationsPermissionDialogActivity2);
            fbUserSession = androidTNotificationsPermissionDialogActivity2.A00;
            if (zAc7) {
                if (fbUserSession != null) {
                    c471425lA1B.A01(C0RG.A0C, this.A02, this.A00);
                    A00(GR1.A00(), "canceled", -1);
                    return;
                }
            } else if (fbUserSession != null) {
                c471425lA1B.A01(C0RG.A01, this.A02, this.A00);
                c28051CdA03 = GR1.A01();
                A00(c28051CdA03, "denied", -1);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }
}
