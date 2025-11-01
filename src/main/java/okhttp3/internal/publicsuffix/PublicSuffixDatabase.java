package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.net.IDN;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C53944QjW;
import p000X.C55133Rao;
import p000X.C5MS;
import p000X.C5MW;

/* loaded from: classes10.dex */
public final class PublicSuffixDatabase {
    public static final byte EXCEPTION_MARKER = 33;
    public static final String PUBLIC_SUFFIX_RESOURCE = "publicsuffixes.gz";
    public byte[] publicSuffixExceptionListBytes;
    public byte[] publicSuffixListBytes;
    public static final byte[] WILDCARD_LABEL = {42};
    public static final String[] EMPTY_RULE = new String[0];
    public static final String[] PREVAILING_RULE = {"*"};
    public static final PublicSuffixDatabase instance = new PublicSuffixDatabase();
    public final AtomicBoolean listRead = AbstractC93744aC.A10();
    public final CountDownLatch readCompleteLatch = AbstractC50863Ofy.A17();

    public static String binarySearchBytes(byte[] bArr, byte[][] bArr2, int i) {
        int i2;
        int length = bArr.length;
        int i3 = 0;
        while (i3 < length) {
            int i4 = (i3 + length) / 2;
            while (i4 > -1 && bArr[i4] != 10) {
                i4--;
            }
            int i5 = i4 + 1;
            int i6 = 1;
            do {
                i2 = i5 + i6;
                i6++;
            } while (bArr[i2] != 10);
            int i7 = i2 - i5;
            int i8 = i;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int i11 = bArr2[i8][i9] & 255;
                while (true) {
                    int i12 = i11 - (bArr[i5 + i10] & 255);
                    if (i12 == 0) {
                        i10++;
                        i9++;
                        if (i10 != i7) {
                            if (bArr2[i8].length == i9) {
                                if (i8 == bArr2.length - 1) {
                                    break;
                                }
                                i8++;
                                i9 = -1;
                                i11 = 46;
                            }
                        } else {
                            break;
                        }
                    } else if (i12 < 0) {
                    }
                }
            }
            int i13 = i7 - i10;
            int length2 = bArr2[i8].length - i9;
            while (true) {
                i8++;
                if (i8 >= bArr2.length) {
                    break;
                }
                length2 += bArr2[i8].length;
            }
            if (length2 >= i13) {
                if (length2 <= i13) {
                    return AbstractC50863Ofy.A0v(StandardCharsets.UTF_8, bArr, i5, i7);
                }
                i3 = i2 + 1;
            } else {
                length = i5 - 1;
            }
        }
        return null;
    }

    private String[] findMatchingRule(String[] strArr) throws InterruptedException {
        String str;
        String strBinarySearchBytes;
        String strBinarySearchBytes2;
        int i = 0;
        if (this.listRead.get() || !this.listRead.compareAndSet(false, true)) {
            try {
                this.readCompleteLatch.await();
            } catch (InterruptedException unused) {
                AnonymousClass001.A16();
            }
        } else {
            readTheListUninterruptibly();
        }
        synchronized (this) {
            if (this.publicSuffixListBytes == null) {
                throw AnonymousClass001.A0P("Unable to load publicsuffixes.gz resource from the classpath.");
            }
        }
        int length = strArr.length;
        byte[][] bArr = new byte[length][];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = AbstractC50863Ofy.A1W(strArr[i2]);
        }
        int i3 = 0;
        while (true) {
            str = null;
            if (i3 >= length) {
                strBinarySearchBytes = null;
                break;
            }
            strBinarySearchBytes = binarySearchBytes(this.publicSuffixListBytes, bArr, i3);
            if (strBinarySearchBytes != null) {
                break;
            }
            i3++;
        }
        if (length > 1) {
            byte[][] bArr2 = (byte[][]) bArr.clone();
            for (int i4 = 0; i4 < bArr2.length - 1; i4++) {
                bArr2[i4] = WILDCARD_LABEL;
                strBinarySearchBytes2 = binarySearchBytes(this.publicSuffixListBytes, bArr2, i4);
                if (strBinarySearchBytes2 != null) {
                    break;
                }
            }
            strBinarySearchBytes2 = null;
        } else {
            strBinarySearchBytes2 = null;
        }
        if (strBinarySearchBytes2 != null) {
            while (true) {
                if (i >= length - 1) {
                    break;
                }
                String strBinarySearchBytes3 = binarySearchBytes(this.publicSuffixExceptionListBytes, bArr, i);
                if (strBinarySearchBytes3 != null) {
                    str = strBinarySearchBytes3;
                    break;
                }
                i++;
            }
        }
        if (str != null) {
            return AbstractC10760Rg.A0Z("!", str).split("\\.");
        }
        if (strBinarySearchBytes == null && strBinarySearchBytes2 == null) {
            return PREVAILING_RULE;
        }
        String[] strArrSplit = strBinarySearchBytes != null ? strBinarySearchBytes.split("\\.") : EMPTY_RULE;
        String[] strArrSplit2 = strBinarySearchBytes2 != null ? strBinarySearchBytes2.split("\\.") : EMPTY_RULE;
        return strArrSplit.length > strArrSplit2.length ? strArrSplit : strArrSplit2;
    }

    public static PublicSuffixDatabase get() {
        return instance;
    }

    private void readTheList() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream(PUBLIC_SUFFIX_RESOURCE);
        if (resourceAsStream != null) {
            C5MW c5mw = new C5MW(new C55133Rao(C5MS.A02(resourceAsStream)));
            try {
                byte[] bArr = new byte[c5mw.readInt()];
                c5mw.A02(bArr);
                byte[] bArr2 = new byte[c5mw.readInt()];
                c5mw.A02(bArr2);
                c5mw.close();
                synchronized (this) {
                    this.publicSuffixListBytes = bArr;
                    this.publicSuffixExceptionListBytes = bArr2;
                }
                this.readCompleteLatch.countDown();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        c5mw.close();
                        throw th2;
                    } catch (Throwable th3) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        throw th2;
                    }
                }
            }
        }
    }

    private void readTheListUninterruptibly() {
        boolean z = false;
        while (true) {
            try {
                try {
                    readTheList();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z = true;
                } catch (IOException e) {
                    C53944QjW.A01.A03("Failed to read public suffix list", e, 5);
                }
            } finally {
                if (z) {
                    AnonymousClass001.A16();
                }
            }
        }
    }

    public String getEffectiveTldPlusOne(String str) throws InterruptedException {
        if (str == null) {
            throw AnonymousClass001.A0R("domain == null");
        }
        String[] strArrSplit = IDN.toUnicode(str).split("\\.");
        String[] strArrFindMatchingRule = findMatchingRule(strArrSplit);
        int length = strArrSplit.length;
        int length2 = strArrFindMatchingRule.length;
        if (length == length2 && strArrFindMatchingRule[0].charAt(0) != '!') {
            return null;
        }
        int i = length2 + 1;
        if (strArrFindMatchingRule[0].charAt(0) == '!') {
            i = length2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String[] strArrSplit2 = str.split("\\.");
        for (int i2 = length - i; i2 < strArrSplit2.length; i2++) {
            sbA0k.append(strArrSplit2[i2]);
            sbA0k.append('.');
        }
        sbA0k.deleteCharAt(sbA0k.length() - 1);
        return sbA0k.toString();
    }

    public void setListBytes(byte[] bArr, byte[] bArr2) {
        this.publicSuffixListBytes = bArr;
        this.publicSuffixExceptionListBytes = bArr2;
        this.listRead.set(true);
        this.readCompleteLatch.countDown();
    }
}
