package p000X;

import android.os.Bundle;

/* renamed from: X.CeC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26477CeC {
    public static final void A00(InterfaceC875145m interfaceC875145m, CJW cjw, EnumC34121dP enumC34121dP, boolean z) {
        AbstractC93754aD.A1K(interfaceC875145m, cjw);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("for_public_broadcast_chat", z);
        bundleA0G.putSerializable("arg_entrypoint", cjw);
        bundleA0G.putSerializable("arg_navbutton", enumC34121dP);
        B4Y b4y = new B4Y();
        b4y.setArguments(bundleA0G);
        AbstractC22352AkD.A18(b4y, interfaceC875145m, "NEW_GROUP_CHAT_CREATION_FRAGMENT");
    }
}
