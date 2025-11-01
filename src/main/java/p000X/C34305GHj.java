package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GHj */
/* loaded from: classes7.dex */
public final class C34305GHj {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(ThreadKey threadKey, C34305GHj c34305GHj, String str) {
        String strName;
        String str2;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34305GHj.A00), C18M.A00(1734));
        if (c62112rgA0A.isSampled()) {
            if (threadKey != null) {
                ECH.A1G(c62112rgA0A, "logging_level", "thread", C18O.A0g(threadKey));
                strName = threadKey.A06.name();
                str2 = "thread_type";
            } else {
                strName = "app";
                str2 = "logging_level";
            }
            c62112rgA0A.A7f(str2, strName);
            c62112rgA0A.A7f("sound_setting_event", str);
            c62112rgA0A.Beo();
        }
    }
}
