package p000X;

import java.security.GeneralSecurityException;

/* renamed from: X.OKf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50284OKf extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        try {
            return C48616NCk.A01.A00.Ato("AES/GCM/NoPadding");
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
