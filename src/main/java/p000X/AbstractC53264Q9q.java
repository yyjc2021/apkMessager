package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.Q9q, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC53264Q9q {
    public static long A00(InterfaceC55562RkV interfaceC55562RkV) {
        byte[] bArr = (byte[]) ((C51018Oic) interfaceC55562RkV).A01.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
