package p000X;

import java.util.Arrays;

/* renamed from: X.REf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54623REf implements InterfaceC55752Rnw {
    @Override // p000X.InterfaceC55752Rnw
    public byte[] AIf(byte[] bytes, int offset, int size) {
        return Arrays.copyOfRange(bytes, offset, size + offset);
    }
}
