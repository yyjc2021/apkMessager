package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import dalvik.system.VMRuntime;
import java.io.File;

/* renamed from: X.5Xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C114185Xm {
    public long A00 = -1;
    public final Context A01;
    public final PackageManager A02;
    public final InterfaceC17960lN A03;
    public final File A04;
    public final File A05;
    public final File A06;
    public final File A07;
    public final File A08;
    public final File A09;
    public final C0K4 A0A;

    public C114185Xm(Context context, PackageManager packageManager, InterfaceC17960lN interfaceC17960lN) {
        this.A01 = context;
        this.A02 = packageManager;
        this.A03 = interfaceC17960lN;
        String str = context.getApplicationInfo().sourceDir;
        File parentFile = str != null ? AnonymousClass001.A0G(str).getParentFile() : null;
        this.A05 = parentFile;
        File fileA01 = parentFile != null ? AbstractC10760Rg.A01("oat/", VMRuntime.getRuntime().vmInstructionSet(), parentFile) : null;
        this.A07 = fileA01;
        this.A04 = fileA01 != null ? AnonymousClass001.A0F(fileA01, "base.art") : null;
        this.A08 = fileA01 != null ? AnonymousClass001.A0F(fileA01, "base.odex") : null;
        this.A09 = fileA01 != null ? AnonymousClass001.A0F(fileA01, "base.vdex") : null;
        this.A06 = parentFile != null ? AnonymousClass001.A0F(parentFile, "base.dm") : null;
        this.A0A = AnonymousClass016.A00(C0RG.A0C, new L72(this, 13));
    }

    public static final Long A00() {
        if (Build.VERSION.SDK_INT >= 33) {
            return Long.valueOf(Process.getStartUptimeMillis() - Process.getStartRequestedUptimeMillis());
        }
        return null;
    }

    public final String A01() {
        try {
            return Build.VERSION.SDK_INT >= 30 ? this.A02.getInstallSourceInfo(this.A01.getPackageName()).getInstallingPackageName() : this.A02.getInstallerPackageName(this.A01.getPackageName());
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}
