package p000X;

import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.RcS, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55204RcS extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setLenient(false);
        simpleDateFormat.setTimeZone(AbstractC54088QoN.A02);
        return simpleDateFormat;
    }
}
