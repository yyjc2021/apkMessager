package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.PermissionInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;

/* renamed from: X.Ghz */
/* loaded from: classes7.dex */
public final class C34946Ghz implements OWP {
    public static final Uri A08 = AbstractC93734aB.A0F("content://com.transsion.hilauncher.unreadprovider");
    public static final Uri A09 = AbstractC93734aB.A0F("content://com.transsion.XOSLauncher.unreadprovider");
    public Context A00;
    public C127425zQ A01;
    public TriState A02;
    public C02P A03;
    public C1Ae A04;
    public C273418w A05;
    public String A06;
    public String A07;

    @Override // p000X.OWP
    public String AYw() {
        return "TranssionLauncherBadgesInterface";
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c0 A[EDGE_INSN: B:122:0x00c0->B:102:0x00c0 BREAK  A[LOOP:0: B:81:0x0061->B:124:?], EDGE_INSN: B:87:0x007f->B:102:0x00c0 BREAK  A[LOOP:0: B:81:0x0061->B:124:?]] */
    @Override // p000X.OWP
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        ResolveInfo resolveInfoResolveActivity;
        TriState triStateValueOf = this.A02;
        if (triStateValueOf == TriState.UNSET) {
            C127425zQ c127425zQ = this.A01;
            if (C127425zQ.A00(c127425zQ).getPackageName().equals("com.transsion.hilauncher") || C127425zQ.A00(c127425zQ).getPackageName().equals("com.transsion.XOSLauncher")) {
                PackageManager packageManager = this.A00.getPackageManager();
                if (packageManager == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Intent intentA08 = AnonymousClass001.A08(AnonymousClass000.A00(12));
                intentA08.addCategory(AbstractC93724aA.A00(11));
                try {
                    resolveInfoResolveActivity = packageManager.resolveActivity(intentA08, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (resolveInfoResolveActivity == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
                if (activityInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                PermissionInfo[] permissionInfoArr = packageManager.getPackageInfo(((PackageItemInfo) activityInfo).packageName, 4096).permissions;
                if (permissionInfoArr != null) {
                    C09U c09u = new C09U(permissionInfoArr);
                    while (c09u.hasNext()) {
                        String str = ((PackageItemInfo) c09u.next()).name;
                        if ("com.transsion.hilauncher.permission.CHANGE_BADGE".equals(str) || "com.transsion.XOSLauncher.permission.CHANGE_BADGE".equals(str)) {
                            break;
                        }
                    }
                    C02P c02p = this.A03;
                    boolean z = c02p != C02P.A0D || c02p == C02P.A0Q;
                    triStateValueOf = TriState.valueOf(z);
                    this.A02 = triStateValueOf;
                } else {
                    C02P c02p2 = this.A03;
                    if (c02p2 != C02P.A0D) {
                    }
                    triStateValueOf = TriState.valueOf(z);
                    this.A02 = triStateValueOf;
                }
            }
        }
        TriState triState = TriState.NO;
        if (triStateValueOf == triState) {
            return triState;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString(AnonymousClass000.A00(255), this.A07);
        bundleA0G.putString("class", this.A06);
        bundleA0G.putInt("badgenumber", i);
        try {
            C127425zQ c127425zQ2 = this.A01;
            if (C127425zQ.A00(c127425zQ2).getPackageName().equals("com.transsion.hilauncher")) {
                this.A00.getContentResolver().call(A08, "change_badge", (String) null, bundleA0G);
            } else if (C127425zQ.A00(c127425zQ2).getPackageName().equals("com.transsion.XOSLauncher")) {
                this.A00.getContentResolver().call(A09, "change_badge", (String) null, bundleA0G);
            }
            return TriState.YES;
        } catch (IllegalArgumentException unused2) {
            this.A02 = triState;
            return triState;
        } catch (Exception e) {
            C273418w.A06(this.A05).softReport("transsion_badging", AbstractC93724aA.A00(693), e);
            this.A02 = triState;
            return triState;
        }
    }
}
