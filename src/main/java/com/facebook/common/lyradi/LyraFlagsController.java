package com.facebook.common.lyradi;

import android.content.Context;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC93764aE;
import p000X.C0w6;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C46a;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class LyraFlagsController implements C46a {
    public Context A00;
    public InterfaceC76673fl A01;

    @Override // p000X.C46a
    public int Afn() {
        return 14606;
    }

    @Override // p000X.C46a
    public void Bwy(int i) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        AbstractC93764aE.A0i();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36312020047499665L);
        Context context = this.A00;
        C0w6.A01(context, "android_crash_lyra_hook_cxa_throw", zAcD ? 1 : 0);
        C0w6.A01(context, "android_crash_lyra_enable_backtraces", mobileConfigUnsafeContext.AcD(c1do, 36312020047434128L) ? 1 : 0);
    }
}
