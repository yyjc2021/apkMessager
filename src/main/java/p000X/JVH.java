package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.params.ComposerInitParamsSpec$ComposerLaunchSource;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes8.dex */
public final class JVH {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(FbUserSession fbUserSession, ComposerInitParamsSpec$ComposerLaunchSource composerInitParamsSpec$ComposerLaunchSource, ThreadKey threadKey, String str, String str2, boolean z) {
        int iA04 = AbstractC93754aD.A04(fbUserSession, str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(503));
        if (c62112rgA0A.isSampled()) {
            AbstractC36435HSq.A1T(c62112rgA0A, str);
            int iOrdinal = composerInitParamsSpec$ComposerLaunchSource.ordinal();
            int i = 1;
            if (iOrdinal == 0) {
                i = 5;
            } else if (iOrdinal != iA04) {
                i = 3;
                if (iOrdinal != 1) {
                    i = 999;
                }
            }
            C62112rg.A07(c62112rgA0A, "major_entry_point", i);
            C62112rg.A07(c62112rgA0A, "minor_entry_point", str2 == null ? 0 : 2);
            c62112rgA0A.A5N("is_chathead", Boolean.valueOf(z));
            c62112rgA0A.A6X("thread_id", Long.valueOf((threadKey == null || threadKey.A15()) ? 0L : threadKey.A0w()));
            c62112rgA0A.Beo();
        }
    }
}
