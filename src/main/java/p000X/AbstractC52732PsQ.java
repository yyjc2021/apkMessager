package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.PsQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52732PsQ {
    public ByteBuffer A00(int i) {
        return ByteBuffer.allocate(i).order(ByteOrder.LITTLE_ENDIAN);
    }
}
