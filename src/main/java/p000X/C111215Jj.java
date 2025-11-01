package p000X;

import com.facebook.stash.core.Stash;
import com.facebook.video.analytics.cache.data.CacheItemTrackingData;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.5Jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111215Jj {
    public int A00;
    public C0M4 A01;
    public final C273418w A05 = C273318u.A00(16419);
    public final C273418w A04 = C273318u.A00(98420);
    public final C273418w A06 = C273518x.A00(67578);
    public final AtomicBoolean A07 = new AtomicBoolean(false);
    public final C273418w A03 = C273518x.A00(16437);
    public final C273418w A02 = C273518x.A00(147528);

    public static final CacheItemTrackingData A00(C111215Jj c111215Jj, String str) {
        Stash stash;
        InputStream inputStream;
        C0M4 c0m4 = c111215Jj.A01;
        if (c0m4 != null && (stash = (Stash) c0m4.get()) != null && (inputStream = stash.read(str)) != null) {
            try {
                return (CacheItemTrackingData) ((C47P) C273418w.A0D(c111215Jj.A04)).A0P(inputStream, CacheItemTrackingData.class);
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static final String A01(C111215Jj c111215Jj, C54708RJn c54708RJn) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        long j = c54708RJn.mPosition;
        sbA0k.append(j);
        sbA0k.append('-');
        sbA0k.append(j + c54708RJn.mLength);
        sbA0k.append('-');
        String strA1A = AbstractC93734aB.A1A(sbA0k, c54708RJn.mKey.hashCode());
        int i = c111215Jj.A00;
        if (i <= 0 || strA1A.hashCode() % i != 0) {
            return null;
        }
        return strA1A;
    }
}
