package p000X;

import android.os.Bundle;
import com.facebook.account.login.encryption.protocol.PasswordEncryptionKeyFetchMethod$Params;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.cryptopub.CryptoPubNative;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOB {
    public static int A04 = 2;
    public static volatile NOB A08;
    public Nj4 A00;
    public N20 A01;
    public Integer A02;
    public boolean A03;
    public static final C48120Mu5 A07 = new C48120Mu5(41, "-----BEGIN PUBLIC KEY-----\nMIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAvcu1KMDR1vzuBr9iYKW8\nKWmhT8CVUBRkchiO8861H7zIOYRwkQrkeHA+0mkBo3Ly1PiLXDkbKQZyeqZbspke\n4e7WgFNwT23jHfRMV/cNPxjPEy4kxNEbzLET6GlWepGdXFhzHfnS1PinGQzj0ZOU\nZM3pQjgGRL9fAf8brt1ewhQ5XtpvKFdPyQq5BkeFEDKoInDsC/yKDWRAx2twgPFr\nCYUzAB8/yXuL30ErTHT79bt3yTnv1fRtE19tROIlBuqruwSBk9gGq/LuvSECgsl5\nz4VcpHXhgZt6MhrAj6y9vAAxO2RVrt0Mq4OY4HgyYz9Wlr1vAxXXGAAYIvrhAYLP\n7QIDAQAB\n-----END PUBLIC KEY-----\n", 0);
    public static final CryptoPubNative A05 = new CryptoPubNative();
    public static final AtomicBoolean A06 = AbstractC93744aC.A10();

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "#PWD_FB4A";
            case 2:
                return "#PWD_TALK";
            case 3:
                return "#PWD_INSTAGRAM";
            case 4:
                return "#PWD_WORKPLACE";
            case 5:
                return "#PWD_MSGR";
            default:
                return "#PWD_ENC";
        }
    }

    public static NOB A01(Nj4 nj4, N20 n20, Integer num, boolean z) {
        String str;
        if (A08 == null) {
            synchronized (NOB.class) {
                if (A08 == null) {
                    NOB nob = new NOB();
                    nob.A01 = n20;
                    nob.A00 = nj4;
                    nob.A02 = num;
                    nob.A03 = z;
                    A08 = nob;
                    NOB nob2 = A08;
                    MHU mhu = MHU.A03;
                    C48120Mu5 c48120Mu5A00 = nob2.A01.A00();
                    if ((c48120Mu5A00 == null || (c48120Mu5A00.A02 == C0RG.A00 && (c48120Mu5A00.A00 < 0 || (str = c48120Mu5A00.A03) == null || str.length() == 0 || Calendar.getInstance().getTimeInMillis() > c48120Mu5A00.A01))) && A06.compareAndSet(false, true)) {
                        Nj4 nj42 = nob2.A00;
                        int i = A04;
                        C47877Mpm c47877Mpm = new C47877Mpm(nob2);
                        if (((C48242Mxj) C273418w.A0D(nj42.A02)).A00()) {
                            PasswordEncryptionKeyFetchMethod$Params passwordEncryptionKeyFetchMethod$Params = new PasswordEncryptionKeyFetchMethod$Params();
                            passwordEncryptionKeyFetchMethod$Params.A01 = mhu;
                            passwordEncryptionKeyFetchMethod$Params.A00 = i;
                            Bundle bundleA07 = ECG.A07();
                            bundleA07.putParcelable("pwd_key_fetch_params", passwordEncryptionKeyFetchMethod$Params);
                            C1E6.A0E(new C45218La2(c47877Mpm, 0), C1ER.A00(C1EO.A01(bundleA07, C19p.A07, CallerContext.A09(Nj4.class, "MAGIC_LOGOUT_TAG"), ECH.A0A(nj42.A00), "pwd_key_fetch", 0, 941136312), true), ECH.A18(nj42.A01));
                        }
                    }
                }
            }
        }
        return A08;
    }

    private C47997Mrn A02(String str, String str2) {
        if (this.A03) {
            EnumC46565MFs enumC46565MFs = EnumC46565MFs.A03;
            Exception exc = new Exception("");
            C46695MLz c46695MLz = new C46695MLz(exc);
            c46695MLz.f2792ex = exc;
            c46695MLz.exceptionType = enumC46565MFs;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C47997Mrn(str, c46695MLz);
        }
        try {
            CryptoPubNative cryptoPubNative = A05;
            C48120Mu5 c48120Mu5 = A07;
            int i = c48120Mu5.A00;
            String str3 = c48120Mu5.A03;
            Preconditions.checkNotNull(str3);
            String strA0l = AbstractC44811L6q.A0l(cryptoPubNative.encrypt(i, str3, str, str2));
            EnumC46565MFs enumC46565MFs2 = EnumC46565MFs.A02;
            Exception exc2 = new Exception("Default key used.");
            C46695MLz c46695MLz2 = new C46695MLz(exc2);
            c46695MLz2.f2792ex = exc2;
            c46695MLz2.exceptionType = enumC46565MFs2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C47997Mrn(strA0l, c46695MLz2);
        } catch (Exception e) {
            EnumC46565MFs enumC46565MFs3 = EnumC46565MFs.A03;
            C46695MLz c46695MLz3 = new C46695MLz(e);
            c46695MLz3.f2792ex = e;
            c46695MLz3.exceptionType = enumC46565MFs3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C47997Mrn(str, c46695MLz3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x007e, code lost:
    
        if (r1 == 2779005) goto L128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C47997Mrn A03(String str, NOB nob, NDD ndd) {
        C46695MLz c46695MLz;
        C47997Mrn c47997MrnA02;
        String str2;
        int i;
        Integer numA10 = AbstractC93734aB.A10();
        if (str != null && !str.isEmpty()) {
            String str3 = String.format(Locale.US, "%d", C18N.A1a(AbstractC93734aB.A07(Calendar.getInstance().getTimeInMillis())));
            C48120Mu5 c48120Mu5A00 = nob.A01.A00();
            if (c48120Mu5A00 == null || (str2 = c48120Mu5A00.A03) == null || (i = c48120Mu5A00.A00) < 0 || str2.length() == 0) {
                c47997MrnA02 = nob.A02(str, str3);
            } else {
                try {
                    c47997MrnA02 = new C47997Mrn(AbstractC44811L6q.A0l(A05.encrypt(i, str2, str, str3)), null);
                } catch (Exception unused) {
                    c47997MrnA02 = nob.A02(str, str3);
                }
            }
            C48120Mu5 c48120Mu5A002 = nob.A01.A00();
            if (ndd != null) {
                int i2 = ndd.A00;
                if (i2 == 2779004) {
                    str = String.format(Locale.US, "%s:%s:%s:%s", A00(nob.A02), numA10, str3, str);
                }
                c46695MLz = c47997MrnA02.A01;
            }
            if (c48120Mu5A002 != null && c48120Mu5A002.A02 == C0RG.A01) {
                return new C47997Mrn(String.format(Locale.US, "%s:%s:%s:%s", "#PWD_TRANSIENT", numA10, str3, str), c47997MrnA02.A01);
            }
            int i3 = A04;
            C46695MLz c46695MLz2 = c47997MrnA02.A01;
            if (c46695MLz2 != null) {
                EnumC46565MFs enumC46565MFs = c46695MLz2.exceptionType;
                if (enumC46565MFs == EnumC46565MFs.A02) {
                    i3 = 1;
                } else if (enumC46565MFs == EnumC46565MFs.A03) {
                    i3 = 0;
                }
            }
            return new C47997Mrn(String.format(Locale.US, "%s:%s:%s:%s", (nob.A03 || c46695MLz2 == null || c46695MLz2.exceptionType != EnumC46565MFs.A03) ? A00(nob.A02) : "#PWD_TRANSIENT", Integer.valueOf(i3), str3, c47997MrnA02.A00), c46695MLz2);
        }
        EnumC46565MFs enumC46565MFs2 = EnumC46565MFs.A03;
        Exception exc = new Exception("Empty password passed in");
        c46695MLz = new C46695MLz(exc);
        c46695MLz.f2792ex = exc;
        c46695MLz.exceptionType = enumC46565MFs2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C47997Mrn(str, c46695MLz);
    }

    @NeverInline
    public synchronized C47997Mrn A04(String str, NDD ndd) {
        C47997Mrn c47997MrnA03;
        int i = ndd.A00;
        if (i == 2779004 || i == 2779005) {
            c47997MrnA03 = A03(str, this, ndd);
        } else {
            this.A01.A01(ndd.A01);
            c47997MrnA03 = A03(str, this, null);
        }
        return c47997MrnA03;
    }
}
