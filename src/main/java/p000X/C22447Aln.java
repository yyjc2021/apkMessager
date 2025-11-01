package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: X.Aln */
/* loaded from: classes6.dex */
public final class C22447Aln {
    public boolean A00;
    public boolean A01;
    public final Context A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C1Ed A05;

    public C22447Aln() {
        Context contextA0H = C18P.A0H();
        C24750yX.A0C(contextA0H);
        this.A02 = contextA0H;
        this.A04 = C18N.A0L();
        this.A05 = C1CO.A06();
        this.A03 = C273318u.A00(131826);
    }

    public static final boolean A00(C22447Aln c22447Aln) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        if (!c22447Aln.A05.Ac4(2324154005279758695L)) {
            return false;
        }
        Context context = c22447Aln.A02;
        boolean zContainsKey = false;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            C24750yX.A0C(applicationInfo);
            bundle = ((PackageItemInfo) applicationInfo).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            return false;
        }
        zContainsKey = bundle.containsKey(C18M.A00(370));
        if (!zContainsKey) {
            return false;
        }
        int iA04 = GoogleApiAvailability.A00.A04(context);
        return iA04 == 0 || iA04 == 2;
    }

    public final C22I A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C1Ed c1Ed = this.A05;
        if (!c1Ed.Ac4(2324154005280020842L) || !c1Ed.Ac4(2324154005279824232L) || this.A00 || Build.VERSION.SDK_INT < 29 || this.A01) {
            return null;
        }
        this.A01 = true;
        C068708h c068708hA00 = AbstractC067307s.A00(this.A02);
        C22I c22iA00 = C22I.A00();
        c068708hA00.A0B(COF.A02, "").A04(new C27984DHg(0, fbUserSession, c22iA00, this));
        return c22iA00;
    }
}
