package p000X;

import android.os.Bundle;

/* renamed from: X.Cc1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26349Cc1 {
    public static final void A00(InterfaceC875145m interfaceC875145m, EnumC28011By enumC28011By, String str, long j, long j2, boolean z) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145m, 0);
        bundleA0C.putLong("thread_key", j2);
        bundleA0C.putSerializable("folder_name", enumC28011By);
        bundleA0C.putLong("community_id", j);
        bundleA0C.putString("entry_point", str);
        bundleA0C.putBoolean("data_reset", z);
        B4G b4g = new B4G();
        b4g.setArguments(bundleA0C);
        interfaceC875145m.DA5(b4g, "SuggestedChatsRequestFragment");
    }
}
