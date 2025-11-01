package com.google.repack.protobuf;

import java.io.OutputStream;
import p000X.AbstractC51238Oo2;
import p000X.InterfaceC55762Ro6;

/* loaded from: classes10.dex */
public interface MessageLite extends InterfaceC55762Ro6 {
    int getSerializedSize();

    AbstractC51238Oo2 newBuilderForType();

    byte[] toByteArray();

    void writeTo(CodedOutputStream output);

    void writeTo(OutputStream output);
}
