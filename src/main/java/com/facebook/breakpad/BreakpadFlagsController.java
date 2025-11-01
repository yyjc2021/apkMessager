package com.facebook.breakpad;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC93764aE;
import p000X.C0w6;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C46a;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class BreakpadFlagsController implements C46a {
    public Context A00;
    public InterfaceC76673fl A01;

    public static void A00(BreakpadFlagsController breakpadFlagsController) {
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C1DO c1do = C1DO.A07;
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36310327830380801L);
        Context context = breakpadFlagsController.A00;
        if (zAcD) {
            C0w6.A02(context, "breakpad_coredump_enabled", C18O.A1T((new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes() > 2147483648L ? 1 : (new StatFs(Environment.getDataDirectory().getPath()).getAvailableBytes() == 2147483648L ? 0 : -1))));
        } else {
            C0w6.A02(context, "breakpad_coredump_enabled", false);
            BreakpadManager.ensureLoadLibrary();
            BreakpadManager.disableCoreDumpingImpl();
        }
        C0w6.A02(context, "android_unified_custom_data", mobileConfigUnsafeContext.AcD(c1do, 36310327830446338L));
        C0w6.A02(context, "breakpad_write_only_crash_thread", mobileConfigUnsafeContext.AcD(c1do, 36310327830511875L));
        C0w6.A01(context, "breakpad_record_libs", (int) mobileConfigUnsafeContext.AxU(c1do, 36591802807484570L));
        C0w6.A01(context, "breakpad_dump_maps", 0);
        C0w6.A02(context, "breakpad_all_maps_interesting", mobileConfigUnsafeContext.AcD(c1do, 36310327830642948L));
        C0w6.A02(context, "breakpad_libunwindstack_enabled", mobileConfigUnsafeContext.AcD(c1do, 36310327830839557L));
        C0w6.A02(context, "breakpad_tombstone_sessionid_enabled", false);
        C0w6.A02(context, "breakpad_proc_smaps_enabled", mobileConfigUnsafeContext.AcD(c1do, 36310327831101702L));
        C0w6.A02(context, "breakpad_disable_custom_data", mobileConfigUnsafeContext.AcD(c1do, 36310327831232775L));
        C0w6.A02(context, "unifex_enable_async_stacks", mobileConfigUnsafeContext.AcD(c1do, 36310327831494920L));
    }

    @Override // p000X.C46a
    public int Afn() {
        return 409;
    }

    @Override // p000X.C46a
    public void Bwy(int i) {
        AbstractC93764aE.A0i();
        A00(this);
    }
}
