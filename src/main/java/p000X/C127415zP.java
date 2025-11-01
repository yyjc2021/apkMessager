package p000X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;

/* renamed from: X.5zP */
/* loaded from: classes4.dex */
public final class C127415zP implements OWP {
    public Context A00;
    public C127425zQ A01;
    public TriState A02;
    public C1Ae A03;
    public C273418w A04;
    public String A05;
    public String A06;

    public static final boolean A00(C127415zP c127415zP) {
        C127425zQ c127425zQ = c127415zP.A01;
        return C127425zQ.A00(c127425zQ).getPackageName().equals("com.sec.android.app.twlauncher") || C127425zQ.A00(c127425zQ).getPackageName().equals("com.sec.android.app.launcher");
    }

    @Override // p000X.OWP
    public String AYw() {
        return "SamsungLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        TriState triState = this.A02;
        if (triState == TriState.UNSET) {
            triState = A00(this) ? TriState.YES : TriState.NO;
            this.A02 = triState;
        }
        TriState triState2 = TriState.NO;
        if (triState != triState2) {
            try {
                ContentResolver contentResolver = this.A00.getContentResolver();
                Uri uriA0F = AbstractC93734aB.A0F("content://com.sec.badge/apps");
                ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                String str = this.A06;
                contentValuesA0A.put("package", str);
                String str2 = this.A05;
                contentValuesA0A.put("class", str2);
                C18N.A1B(contentValuesA0A, "badgecount", i);
                if (contentResolver.update(uriA0F, contentValuesA0A, StringFormatUtil.formatStrLocaleSafe("%s=? AND %s=?", "package", "class"), new String[]{str, str2}) != 0) {
                    return TriState.YES;
                }
                contentResolver.insert(uriA0F, contentValuesA0A);
                return TriState.YES;
            } catch (IllegalArgumentException e) {
                AbstractC19000nL.A04("SamsungLauncherBadgesInterface", "Failed to update Samsung launcher badge count", e);
                this.A02 = triState2;
                return triState2;
            } catch (Exception e2) {
                C273418w.A06(this.A04).softReport(C127415zP.class.getName(), "unexpected exception", e2);
                this.A02 = triState2;
                return triState2;
            }
        }
        return triState2;
    }
}
