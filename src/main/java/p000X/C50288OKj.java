package p000X;

import java.security.GeneralSecurityException;

/* renamed from: X.OKj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50288OKj extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        try {
            return C48616NCk.A01.A00.Ato("AES/ECB/NOPADDING");
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
