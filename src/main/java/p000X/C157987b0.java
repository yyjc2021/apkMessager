package p000X;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7b0 */
/* loaded from: classes4.dex */
public final class C157987b0 {
    public static final boolean A00(QXX qxx) {
        for (AbstractC54000QlN abstractC54000QlN : qxx.A0D) {
            C53607QRo c53607QRo = abstractC54000QlN.A04;
            if (C0CU.A02(c53607QRo != null ? AbstractC93744aC.A07(c53607QRo, abstractC54000QlN) : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x0092, code lost:
    
        if (r10 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x00a1, code lost:
    
        if (A00(r8) != false) goto L171;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(String str) throws Throwable {
        String str2;
        String str3;
        if (AbstractC18130li.A0Q(str)) {
            return true;
        }
        PM5 pm5 = new PM5();
        ByteArrayInputStream byteArrayInputStream = null;
        QXX qxx = null;
        byteArrayInputStream = null;
        try {
            try {
                try {
                    Charset charsetForName = Charset.forName("UTF-8");
                    C24750yX.A0C(charsetForName);
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(AbstractC93744aC.A1Z(str, charsetForName));
                    try {
                        C6NL c6nlCgQ = pm5.CgQ(AbstractC93734aB.A0H(""), byteArrayInputStream2);
                        if (c6nlCgQ.A0P.size() > 0) {
                            List listA01 = C6NL.A01(c6nlCgQ, 0);
                            if (!listA01.isEmpty()) {
                                Iterator it = listA01.iterator();
                                QXX qxx2 = null;
                                while (true) {
                                    if (it.hasNext()) {
                                        QXX qxx3 = (QXX) it.next();
                                        List list = qxx3.A0D;
                                        if (qxx == null && !list.isEmpty() && (str3 = ((AbstractC54000QlN) list.get(0)).A03.A0X) != null && C24750yX.A0W("video/", 1, str3)) {
                                            qxx = qxx3;
                                        } else if (qxx2 == null) {
                                            if (!list.isEmpty() && (str2 = ((AbstractC54000QlN) list.get(0)).A03.A0X) != null && C24750yX.A0W("audio/", 1, str2)) {
                                                qxx2 = qxx3;
                                            }
                                        } else if (qxx != null) {
                                            break;
                                        }
                                    }
                                }
                                if (!A00(qxx)) {
                                    if (qxx2 != null) {
                                    }
                                }
                                try {
                                    byteArrayInputStream2.close();
                                    return true;
                                } catch (IOException e) {
                                    C18960nH.A06(C157987b0.class, "Failed to close manifestContent input stream", e);
                                    return true;
                                }
                            }
                        }
                        byteArrayInputStream2.close();
                        return false;
                    } catch (IOException e2) {
                        e = e2;
                        byteArrayInputStream = byteArrayInputStream2;
                        C18960nH.A06(C157987b0.class, "Exception is thrown", e);
                        if (byteArrayInputStream == null) {
                            return false;
                        }
                        byteArrayInputStream.close();
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        byteArrayInputStream = byteArrayInputStream2;
                        try {
                            byteArrayInputStream.close();
                            throw th;
                        } catch (IOException e3) {
                            C18960nH.A06(C157987b0.class, "Failed to close manifestContent input stream", e3);
                            throw th;
                        }
                    }
                } catch (IOException e4) {
                    e = e4;
                }
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream != null) {
                }
                throw th;
            }
        } catch (IOException e5) {
            C18960nH.A06(C157987b0.class, "Failed to close manifestContent input stream", e5);
            return false;
        }
    }
}
