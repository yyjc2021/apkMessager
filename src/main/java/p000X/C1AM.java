package p000X;

import android.content.Context;
import com.facebook.common.build.BuildConstants;
import com.facebook.reliability.fssync.NoSync;

/* renamed from: X.1AM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1AM extends AbstractC23570vN {
    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "NoSyncFixer";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        C0K2 c0k2 = (C0K2) A05(C19Z.class);
        if (c0k2 == null || BuildConstants.A03() || BuildConstants.A03() || "videoplayer".equals(C17890lF.A00().A04())) {
            return;
        }
        Context context = c0k2.A01;
        C24750yX.A0G(context, 0);
        if (C16320gt.A01(context).A9r) {
            C18960nH.A0F("Fixie/NoSyncFixer", "Enable NoSync");
            C20050pB.loadLibrary("fssync");
            NoSync.disableFSSync(true);
        }
    }
}
