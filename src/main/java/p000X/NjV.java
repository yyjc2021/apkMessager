package p000X;

import android.os.Debug;

/* loaded from: classes9.dex */
public final class NjV implements InterfaceC161997i1 {
    public Debug.MemoryInfo A00;

    @Override // p000X.InterfaceC161997i1
    public /* bridge */ /* synthetic */ C7N1 B0N() {
        LWP lwp = new LWP();
        Debug.MemoryInfo memoryInfo = this.A00;
        if (memoryInfo == null) {
            memoryInfo = new Debug.MemoryInfo();
            this.A00 = memoryInfo;
        }
        Debug.getMemoryInfo(memoryInfo);
        Debug.MemoryInfo memoryInfo2 = this.A00;
        lwp.A09 = Integer.valueOf(memoryInfo2.getTotalPrivateDirty());
        lwp.A0A = Integer.valueOf(memoryInfo2.getTotalPss());
        memoryInfo2.getTotalSharedDirty();
        lwp.A00 = Integer.valueOf(memoryInfo2.dalvikPss);
        lwp.A01 = Integer.valueOf(memoryInfo2.dalvikSharedDirty);
        lwp.A02 = Integer.valueOf(memoryInfo2.nativePrivateDirty);
        lwp.A03 = Integer.valueOf(memoryInfo2.nativePss);
        lwp.A04 = Integer.valueOf(memoryInfo2.nativeSharedDirty);
        lwp.A05 = Integer.valueOf(memoryInfo2.otherPrivateDirty);
        lwp.A06 = Integer.valueOf(memoryInfo2.otherPss);
        lwp.A07 = Integer.valueOf(memoryInfo2.otherSharedDirty);
        lwp.A08 = Integer.valueOf(memoryInfo2.getTotalPrivateClean());
        lwp.A0B = Integer.valueOf(memoryInfo2.getTotalSharedClean());
        lwp.A0C = Integer.valueOf(memoryInfo2.getTotalSwappablePss());
        return lwp;
    }
}
