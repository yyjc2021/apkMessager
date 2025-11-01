package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.5zS */
/* loaded from: classes4.dex */
public final class C127445zS implements OWP {
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public String A05;
    public boolean A06;

    @Override // p000X.OWP
    public String AYw() {
        return "SonyLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        boolean z;
        C24750yX.A0G(fbUserSession, 0);
        if (!this.A06) {
            if (((PackageManager) this.A04.A00.get()).resolveContentProvider("com.sonymobile.home.resourceprovider", 0) == null) {
                z = true;
                try {
                    Intent intentPutExtra = new Intent("com.sonyericsson.home.action.UPDATE_BADGE").setFlags(16).putExtra("com.sonyericsson.home.intent.extra.badge.ACTIVITY_NAME", this.A05).putExtra("com.sonyericsson.home.intent.extra.badge.SHOW_MESSAGE", i != 0).putExtra("com.sonyericsson.home.intent.extra.badge.MESSAGE", String.valueOf(i));
                    Context context = this.A00;
                    Intent intentPutExtra2 = intentPutExtra.putExtra("com.sonyericsson.home.intent.extra.badge.PACKAGE_NAME", context.getPackageName());
                    C24750yX.A0C(intentPutExtra2);
                    context.sendBroadcast(intentPutExtra2);
                    return TriState.UNSET;
                } catch (Exception e) {
                    C273418w.A06(this.A03).softReport(C127445zS.class.getName(), "unexpected exception", e);
                }
            } else {
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                C18N.A1B(contentValuesA0A, "badge_count", i);
                contentValuesA0A.put("package_name", this.A00.getPackageName());
                contentValuesA0A.put(AnonymousClass000.A00(MinidumpReader.MODULE_FULL_SIZE), this.A05);
                z = true;
                try {
                    return TriState.valueOf(AnonymousClass001.A1S(((ContentResolver) C273418w.A0D(this.A02)).insert(C0C4.A04("content://com.sonymobile.home.resourceprovider/badge"), contentValuesA0A)));
                } catch (Exception e2) {
                    C273418w.A06(this.A03).softReport("sony_badging", "An error occurred while trying to set the badge count using the new system.", e2);
                }
            }
            this.A06 = z;
        }
        return TriState.NO;
    }
}
