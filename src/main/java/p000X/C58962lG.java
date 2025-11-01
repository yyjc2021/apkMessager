package p000X;

import java.io.ByteArrayOutputStream;

/* renamed from: X.2lG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58962lG {
    public final InterfaceC36430HSk A00;

    public C58962lG(InterfaceC36430HSk interfaceC36430HSk) {
        this.A00 = interfaceC36430HSk;
    }

    public byte[] A00(InterfaceC36431HSl interfaceC36431HSl) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C58972lH c58972lH = new C58972lH();
        c58972lH.A00 = null;
        c58972lH.A01 = byteArrayOutputStream;
        interfaceC36431HSl.DM3(this.A00.B82(c58972lH));
        return byteArrayOutputStream.toByteArray();
    }

    public C58962lG() {
        this(new C72283Tu());
    }
}
