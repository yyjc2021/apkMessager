package p000X;

import android.content.SharedPreferences;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5gu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118065gu {
    public static final long A05 = TimeUnit.DAYS.toMillis(7);
    public SharedPreferences A00;
    public LightweightQuickPerformanceLogger A01;
    public C118055gt A02;
    public Map A03;
    public Executor A04;

    public static final String A00(C58398TDa c58398TDa, long j) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            String strValueOf = String.valueOf(j);
            Charset charset = AnonymousClass062.A05;
            messageDigest.update(AbstractC93744aC.A1Z(strValueOf, charset));
            messageDigest.update(AbstractC93744aC.A1Z(c58398TDa.A03, charset));
            messageDigest.update(AbstractC93744aC.A1Z(c58398TDa.A05, charset));
            messageDigest.update(AbstractC93744aC.A1Z(c58398TDa.A02, charset));
            byte[] bArrDigest = messageDigest.digest();
            C24750yX.A0F(bArrDigest);
            String strA0Z = "";
            for (byte b : bArrDigest) {
                strA0Z = AbstractC10760Rg.A0Z(strA0Z, AbstractC93744aC.A0v("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
            }
            return strA0Z;
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
