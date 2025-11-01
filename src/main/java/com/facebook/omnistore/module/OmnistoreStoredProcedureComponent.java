package com.facebook.omnistore.module;

import java.nio.ByteBuffer;
import p000X.InterfaceC75393cy;

/* loaded from: classes2.dex */
public interface OmnistoreStoredProcedureComponent {
    void onSenderAvailable(InterfaceC75393cy interfaceC75393cy);

    void onSenderInvalidated();

    void onStoredProcedureResult(ByteBuffer byteBuffer, String str);

    int provideStoredProcedureId();
}
