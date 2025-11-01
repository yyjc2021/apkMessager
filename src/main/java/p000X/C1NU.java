package p000X;

import com.facebook.fbservice.service.OperationResult;

/* renamed from: X.1NU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1NU implements C4G0 {
    @Override // p000X.C4G0
    public /* bridge */ /* synthetic */ OperationResult BQf(C1NL c1nl) {
        StringBuilder sb = new StringBuilder();
        sb.append("Unhandled type: ");
        sb.append(c1nl.A06);
        sb.append(". Caller: ");
        sb.append(c1nl.A02);
        throw new IllegalStateException(sb.toString());
    }
}
