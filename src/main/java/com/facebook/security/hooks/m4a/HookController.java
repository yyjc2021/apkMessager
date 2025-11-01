package com.facebook.security.hooks.m4a;

import com.facebook.security.hooks.DistractHooks;
import p000X.AbstractC93734aB;
import p000X.C02P;
import p000X.C18O;
import p000X.C1CO;
import p000X.EnumC114995b1;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class HookController {
    public final InterfaceC90164Io A00;
    public final DistractHooks A01;

    public HookController() {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        this.A00 = interfaceC90164IoA08;
        int iOrdinal = ((C02P) AbstractC93734aB.A11()).ordinal();
        this.A01 = new DistractHooks((iOrdinal == 0 || iOrdinal != 1) ? EnumC114995b1.A03 : EnumC114995b1.A02, C18O.A0k(interfaceC90164IoA08, 36886042426672794L));
    }
}
