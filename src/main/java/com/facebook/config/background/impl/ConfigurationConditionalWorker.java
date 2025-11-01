package com.facebook.config.background.impl;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1E6;
import p000X.C1ER;
import p000X.C1EZ;
import p000X.C1FZ;
import p000X.C1GO;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C51K;
import p000X.C65022x0;
import p000X.InterfaceC162087iA;

/* loaded from: classes4.dex */
public final class ConfigurationConditionalWorker implements InterfaceC162087iA {
    public final C0M4 A05 = C271818c.A00(65723);
    public final C0M4 A06 = C271918d.A00(65947);
    public final C0M4 A02 = AbstractC93744aC.A0H();
    public final ConfigurationConditionalWorkerInfo A01 = (ConfigurationConditionalWorkerInfo) C272118f.A01(49237);
    public final C0M4 A04 = AbstractC93744aC.A0F();
    public final C1GO A00 = (C1GO) C272118f.A01(65725);
    public final C0M4 A03 = C271918d.A00(32918);

    public static C1EZ A00(FbUserSession fbUserSession, ConfigurationConditionalWorker configurationConditionalWorker, String str) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("forceFetch", false);
        C1EZ c1ezA00 = C1ER.A00(((BlueServiceOperationFactory) configurationConditionalWorker.A06.get()).newInstance("configuration", bundleA0G, fbUserSession), true);
        C1E6.A0D(new C65022x0(str, configurationConditionalWorker, 0), c1ezA00);
        return c1ezA00;
    }

    @Override // p000X.InterfaceC162087iA
    public boolean CtB(C51K c51k) {
        if (!c51k.A01()) {
            return false;
        }
        try {
            C1FZ.A00(A00(c51k.A00(), this, "cw"));
            return true;
        } catch (ExecutionException unused) {
            return false;
        }
    }
}
