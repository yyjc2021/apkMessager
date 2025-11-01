package p000X;

import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes9.dex */
public final class NLC {
    public final C6UO A00 = AbstractC36440HSv.A0Q();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static MLA A00(C58462jc c58462jc) {
        String strA1M;
        if (c58462jc != null && (strA1M = c58462jc.A1M()) != null) {
            switch (strA1M.hashCode()) {
                case -508139301:
                    if (strA1M.equals("SETUP_COMPLETE")) {
                        return MLA.A0b;
                    }
                    break;
                case 72347:
                    if (strA1M.equals("IDV")) {
                        return MLA.A0E;
                    }
                    break;
                case 466386380:
                    if (strA1M.equals("PSD_AGREEMENT")) {
                        return MLA.A0P;
                    }
                    break;
                case 1855593394:
                    if (strA1M.equals("CREATE_PIN")) {
                        return MLA.A09;
                    }
                    break;
            }
        }
        return null;
    }

    public static boolean A01(FbFragmentActivity fbFragmentActivity) {
        String stringExtra = fbFragmentActivity.getIntent().getStringExtra("origin_key");
        return "RECEIVE_BUBBLE".equals(stringExtra) || "RECEIVE_NOTIFICATION".equals(stringExtra);
    }

    public void A02(C58462jc c58462jc) {
        MLA mlaA00 = A00(c58462jc);
        if (mlaA00 != null) {
            AbstractC93764aE.A0g();
            C6UO c6uo = this.A00;
            MZp mZpA04 = C45074LNr.A04("success");
            mZpA04.A01(mlaA00);
            c6uo.A06(mZpA04);
        }
    }
}
