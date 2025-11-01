package p000X;

import android.content.pm.ApplicationInfo;
import android.util.Log;

/* renamed from: X.0gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16020gM implements InterfaceC17550kb {
    public int A00;
    public C15V A01;
    public C17650km A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // p000X.InterfaceC17550kb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Cld(UnsatisfiedLinkError unsatisfiedLinkError, C15G[] c15gArr) {
        boolean z;
        int i;
        ApplicationInfo applicationInfoAVw = this.A01.AVw();
        String str = applicationInfoAVw.sourceDir;
        if (AnonymousClass001.A1V(str)) {
            z = this.A02.A01(str);
        }
        if (z) {
            for (int i2 = 0; i2 < c15gArr.length; i2++) {
                Object[] objArr = c15gArr[i2];
                if (objArr instanceof C15E) {
                    c15gArr[i2] = ((C15E) objArr).Clc(applicationInfoAVw);
                }
            }
            return true;
        }
        int i3 = this.A00;
        C17650km c17650km = this.A02;
        synchronized (c17650km) {
            i = c17650km.A00;
        }
        if (i3 == i) {
            return false;
        }
        Log.w("soloader.recovery.DetectDataAppMove", "Context was updated (perhaps by another thread)");
        return true;
    }
}
