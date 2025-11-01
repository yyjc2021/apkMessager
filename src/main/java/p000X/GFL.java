package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class GFL {
    public static final void A00(ThreadKey threadKey, String str, String str2, String str3, int i) {
        C30593ETu c30593ETu = new C30593ETu();
        if (threadKey != null) {
            String strA0g = C18O.A0g(threadKey);
            EnumC77263iL enumC77263iL = ThreadKey.A0q(threadKey) ? EnumC77263iL.A0G : EnumC77263iL.A0C;
            AbstractC93764aE.A0s(c30593ETu, threadKey, strA0g);
            AbstractC22352AkD.A1A(enumC77263iL, c30593ETu);
        }
        C30592ETt c30592ETt = new C30592ETt();
        int i2 = threadKey == null ? 4 : 1;
        int i3 = i != 1 ? 2 : 1;
        AbstractC165607oQ.A1I(c30592ETt, "surface", i2);
        AbstractC165607oQ.A1I(c30592ETt, "type", i3);
        c30592ETt.A07("previous_sound", str);
        c30592ETt.A07("current_sound", str2);
        c30592ETt.A07("default_sound", str3);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(2010));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7h(c30592ETt, "notif");
            AbstractC93744aC.A19(c30593ETu, c62112rgA0A);
        }
    }
}
