package com.facebook.messaging.app.init;

import android.content.Context;
import com.facebook.inject.FbInjector;
import java.io.File;
import p000X.AbstractC272018e;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C117215f5;
import p000X.C271818c;

/* loaded from: classes4.dex */
public final class OrcaCrashLoopDrill {
    public File A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final Context A03;
    public final C117215f5 A04 = (C117215f5) AbstractC272018e.A05(164252);

    public OrcaCrashLoopDrill() {
        Context contextA00 = FbInjector.A00();
        this.A03 = contextA00;
        this.A02 = AbstractC93744aC.A0H();
        this.A01 = C271818c.A00(16424);
        this.A00 = new File(contextA00.getApplicationInfo().dataDir, "crash_loop_drill");
    }
}
