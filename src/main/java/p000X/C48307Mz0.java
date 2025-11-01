package p000X;

import java.util.HashMap;

/* renamed from: X.Mz0, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48307Mz0 {
    public final HashMap A01 = AnonymousClass001.A0w();
    public boolean A00 = false;

    public synchronized boolean A00(String str) {
        if (AbstractC29281Ij.A0A(str)) {
            return false;
        }
        return this.A01.containsKey(str);
    }
}
