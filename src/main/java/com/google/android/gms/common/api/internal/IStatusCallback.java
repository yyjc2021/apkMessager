package com.google.android.gms.common.api.internal;

import android.os.IInterface;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.base.zab;
import p000X.C0DX;

/* loaded from: classes9.dex */
public interface IStatusCallback extends IInterface {

    public abstract class Stub extends zab implements IStatusCallback {
        public Stub() {
            super("com.google.android.gms.common.api.internal.IStatusCallback");
            C0DX.A09(1257834874, C0DX.A03(718259093));
        }
    }

    void CQP(Status status);
}
