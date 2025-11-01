package p000X;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.Ghy */
/* loaded from: classes7.dex */
public final class C34945Ghy implements OWP {
    public static final Uri A07 = AbstractC93734aB.A0F("content://com.android.launcher3.cornermark.unreadbadge");
    public Context A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public boolean A05;
    public String A06;

    @Override // p000X.OWP
    public String AYw() {
        return "ZteLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        Intent launchIntentForPackage;
        ComponentName component;
        boolean zA1S = this.A05;
        if (zA1S) {
            if (this.A06 == null && (launchIntentForPackage = ((PackageManager) C273418w.A0D(this.A04)).getLaunchIntentForPackage(this.A00.getPackageName())) != null && (component = launchIntentForPackage.getComponent()) != null) {
                this.A06 = component.flattenToString();
            }
            zA1S = AnonymousClass001.A1S(this.A06);
            this.A05 = zA1S;
        }
        if (!zA1S) {
            return TriState.NO;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(AbstractC93724aA.A00(954), i);
        bundleA0G.putString("app_badge_component_name", this.A06);
        try {
            return TriState.valueOf(((ContentResolver) C273418w.A0D(this.A02)).call(A07, "setAppUnreadCount", (String) null, bundleA0G) != null);
        } catch (Exception e) {
            C273418w.A06(this.A03).softReport("zte_badging", "An error occurred while trying to set the badge count.", e);
            this.A05 = false;
            return TriState.NO;
        }
    }
}
