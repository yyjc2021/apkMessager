package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GHX {
    public final C273418w A00 = ECG.A0G();

    public static final void A00(EnumC32434FKb enumC32434FKb, GHX ghx, ThreadKey threadKey, Integer num, int i, long j) {
        String strA00;
        if (threadKey == null && j <= 0) {
            throw C18N.A0k();
        }
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(1196));
        switch (num.intValue()) {
            case 0:
                strA00 = "START";
                break;
            case 1:
                strA00 = AbstractC165597oP.A00(45);
                break;
            case 2:
                strA00 = "SUCCEEDED";
                break;
            default:
                strA00 = "FAILED";
                break;
        }
        c2r7A0H.A0E("create_thread_action", strA00);
        c2r7A0H.A0A(threadKey, "create_thread_key");
        c2r7A0H.A0D("create_thread_offline_id", j);
        c2r7A0H.A0A(enumC32434FKb, "create_thread_source");
        c2r7A0H.A0G("create_thread_waiting_for_media_uploads", false);
        if (i > 0) {
            c2r7A0H.A0C("create_thread_participant_count", i);
        }
        C35291fi c35291fiA08 = ECH.A08(ghx.A00);
        if (EPV.A00 == null) {
            synchronized (EPV.class) {
                if (EPV.A00 == null) {
                    EPV.A00 = new EPV(c35291fiA08);
                }
            }
        }
        EPV.A00.A03(c2r7A0H);
    }
}
