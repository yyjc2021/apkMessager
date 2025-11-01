package com.facebook.common.activitythreadhook;

import android.app.IApplicationThread;
import com.facebook.common.binderhooker.BinderHook;
import com.facebook.common.binderhooker.IWrappedBinderHook;
import p000X.C0DX;

/* loaded from: classes.dex */
public abstract class IApplicationThreadBinderHookWrapper extends BinderHook implements IApplicationThread, IWrappedBinderHook {
    public final BinderHook A00;

    @Override // com.facebook.common.binderhooker.IWrappedBinderHook
    public BinderHook getWrappedBinderHook() {
        int iA03 = C0DX.A03(-1110698793);
        BinderHook binderHook = this.A00;
        C0DX.A09(1305332004, iA03);
        return binderHook;
    }
}
