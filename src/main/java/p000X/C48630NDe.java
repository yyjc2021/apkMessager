package p000X;

import android.net.Uri;
import android.text.TextUtils;

/* renamed from: X.NDe */
/* loaded from: classes9.dex */
public final class C48630NDe {
    public AbstractC38141kx A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;

    /* JADX WARN: Removed duplicated region for block: B:100:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00bb A[PHI: r3
      0x00bb: PHI (r3v2 X.1kx) = (r3v1 X.1kx), (r3v6 X.1kx) binds: [B:106:0x00b8, B:89:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00c6 A[PHI: r3
      0x00c6: PHI (r3v3 X.1kx) = (r3v2 X.1kx), (r3v5 X.1kx) binds: [B:109:0x00c3, B:94:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C48630NDe A00(Uri uri) {
        AbstractC38141kx abstractC38141kxA0G;
        String queryParameter;
        String queryParameter2 = uri.getQueryParameter("extra_applink_key");
        if (queryParameter2 == null) {
            queryParameter2 = "applink_data";
        }
        String queryParameter3 = uri.getQueryParameter(queryParameter2);
        AbstractC38141kx abstractC38141kxA0G2 = null;
        if (TextUtils.isEmpty(queryParameter3)) {
            abstractC38141kxA0G = null;
        } else {
            try {
                abstractC38141kxA0G = C37991kY.A00().A0G(queryParameter3.getBytes());
            } catch (Exception e) {
                C18960nH.A05(C48630NDe.class, "Error parsing applink", e);
            }
        }
        C48630NDe c48630NDe = new C48630NDe();
        c48630NDe.A00 = abstractC38141kxA0G;
        if (abstractC38141kxA0G == null || !abstractC38141kxA0G.A0d("target_url")) {
            c48630NDe.A05 = uri.getQueryParameter("target_url");
        } else {
            AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0G.A0G("target_url");
            if (abstractC38141kxA0G3 != null) {
                c48630NDe.A05 = abstractC38141kxA0G3.A0L();
            }
        }
        String queryParameter4 = uri.getQueryParameter("referer_data_key");
        if (TextUtils.isEmpty(queryParameter4)) {
            queryParameter4 = "referer_data";
        }
        if (abstractC38141kxA0G == null || (abstractC38141kxA0G2 = abstractC38141kxA0G.A0G(queryParameter4)) == null || !abstractC38141kxA0G2.A0d("fb_app_id")) {
            c48630NDe.A02 = uri.getQueryParameter("app_id");
            if (abstractC38141kxA0G2 == null) {
                c48630NDe.A01 = uri.getQueryParameter("access_token");
                if (abstractC38141kxA0G2 != null) {
                    if (abstractC38141kxA0G2.A0d("fb_expires_in")) {
                        c48630NDe.A03 = uri.getQueryParameter("expires_in");
                        if (abstractC38141kxA0G2 == null) {
                            queryParameter = uri.getQueryParameter("ref");
                            c48630NDe.A04 = queryParameter;
                        }
                    } else {
                        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0G2.A0G("fb_expires_in");
                        if (abstractC38141kxA0G4 != null) {
                            c48630NDe.A03 = abstractC38141kxA0G4.A0L();
                        }
                    }
                    if (!abstractC38141kxA0G2.A0d("fb_ref")) {
                        AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0G2.A0G("fb_ref");
                        if (abstractC38141kxA0G5 != null) {
                            queryParameter = abstractC38141kxA0G5.A0L();
                        }
                    }
                    c48630NDe.A04 = queryParameter;
                }
            }
            return c48630NDe;
        }
        AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0G2.A0G("fb_app_id");
        if (abstractC38141kxA0G6 != null) {
            c48630NDe.A02 = abstractC38141kxA0G6.A0L();
        }
        if (abstractC38141kxA0G2.A0d("fb_access_token")) {
            AbstractC38141kx abstractC38141kxA0G7 = abstractC38141kxA0G2.A0G("fb_access_token");
            if (abstractC38141kxA0G7 != null) {
                c48630NDe.A01 = abstractC38141kxA0G7.A0L();
            }
        }
        if (abstractC38141kxA0G2.A0d("fb_expires_in")) {
        }
        if (!abstractC38141kxA0G2.A0d("fb_ref")) {
        }
        c48630NDe.A04 = queryParameter;
        return c48630NDe;
    }
}
