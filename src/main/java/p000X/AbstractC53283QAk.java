package p000X;

import java.util.ArrayList;

/* renamed from: X.QAk */
/* loaded from: classes10.dex */
public abstract class AbstractC53283QAk {
    public static ArrayList A00(byte[] bArr) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        arrayListA0u.add(bArr);
        AbstractC50867Og2.A17(arrayListA0u, (((bArr[10] & 255) | ((bArr[11] & 255) << 8)) * 1000000000) / 48000);
        AbstractC50867Og2.A17(arrayListA0u, 80000000L);
        return arrayListA0u;
    }
}
