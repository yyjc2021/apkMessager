package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.JrG */
/* loaded from: classes8.dex */
public final class C41895JrG {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;

    public static final C41895JrG A00(Object obj) {
        Context context = (Context) obj;
        C41895JrG c41895JrG = new C41895JrG();
        c41895JrG.A00 = C271818c.A00(99704);
        c41895JrG.A03 = ECF.A0U(context, 68269);
        c41895JrG.A02 = ECF.A0U(context, 65901);
        c41895JrG.A01 = ECF.A0U(context, 99703);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41895JrG;
    }

    public static ThreadKey A01(C41895JrG c41895JrG, String str) {
        return ((C51S) c41895JrG.A02.get()).A02(Long.parseLong(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(ThreadKey threadKey, Boolean bool, Long l, String str) {
        long jLongValue;
        if (AbstractC29281Ij.A0A(str) || !C18N.A1X(C1CO.A03(), 72339416907121944L) || threadKey == null) {
            return;
        }
        User user = (User) AbstractC272018e.A05(66265);
        FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
        String str2 = user.A17;
        C28051Cd c28051Cd = C1DM.A2T;
        C28061Ce c28061CeA0A = C5S3.A0A(threadKey, str2);
        C28061Ce c28061CeA0B = C5S3.A0B(threadKey, str2);
        long jA0B = C18N.A0B(C1CO.A03(), 72620891883700442L) * 86400000;
        if (bool.booleanValue()) {
            String strBGI = fbSharedPreferencesA0W.BGI(c28061CeA0A, "");
            long jA06 = C18O.A06(fbSharedPreferencesA0W, c28061CeA0B);
            jLongValue = (strBGI.isEmpty() || jA06 < l.longValue()) ? jA0B + l.longValue() : jA06;
        }
        Long lValueOf = Long.valueOf(jLongValue);
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkF(c28061CeA0A, str);
        c48cEdit.commit();
        C48c c48cEdit2 = fbSharedPreferencesA0W.edit();
        c48cEdit2.CkB(c28061CeA0B, lValueOf.longValue());
        c48cEdit2.commit();
    }

    public ThreadKey A03(Uri uri) {
        String queryParameter = uri.getQueryParameter("page_id");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        return A01(this, queryParameter);
    }

    public void A04(FbUserSession fbUserSession, String str, String str2, String str3, int i, boolean z, boolean z2) {
        this.A00.get();
        AbstractC93764aE.A13(fbUserSession, str, str2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1695));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("ad_id", C18O.A0c(str));
            c62112rgA0A.A6X("page_id", C18O.A0c(str2));
            c62112rgA0A.A6X("post_id", -1L);
            c62112rgA0A.Beo();
        }
        String str4 = z ? "inbox_ctm_ads_cta" : "inbox_ctm_ads_cta_bypass_landing_page";
        ((C32898FeI) this.A01.get()).A00(fbUserSession, str, str2, null, str3, i, z2);
        ((C1289265n) this.A03.get()).A06(A01(this, str2), str4);
    }
}
