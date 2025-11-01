package p000X;

import com.facebook.device.DeviceConditionHelper;
import com.facebook.tigon.TigonErrorException;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class L8N implements InterfaceC162827jS {
    public final C54642c5 A00;
    public final /* synthetic */ C1I5 A01;

    public L8N(C54642c5 c54642c5, C1I5 c1i5) {
        this.A01 = c1i5;
        this.A00 = c54642c5;
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c6  */
    @Override // p000X.InterfaceC162827jS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object BQp(InputStream inputStream, Integer num, long j) throws IOException {
        String strA0Z;
        File fileBUH;
        InterfaceC50455OTl interfaceC50455OTl;
        FileOutputStream fileOutputStreamA0b;
        BufferedOutputStream bufferedOutputStream;
        boolean zAreEqual;
        C24750yX.A0G(inputStream, 0);
        C1I5 c1i5 = this.A01;
        C54642c5 c54642c5 = this.A00;
        C4E9 c4e9 = c1i5.A01;
        String str = c54642c5.A00;
        boolean z = c54642c5.A03;
        C4EH c4eh = (C4EH) c4e9;
        C4G3 c4g3A06 = c4eh.A06();
        File fileBUH2 = null;
        if (c4g3A06 != null && (fileBUH = c4g3A06.BUH((strA0Z = AbstractC10760Rg.A0Z(c4eh.A07(), ".tmp")))) != null) {
            try {
                fileOutputStreamA0b = AbstractC44810L6p.A0b(fileBUH);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStreamA0b);
                } finally {
                }
            } catch (IOException e) {
                Throwable cause = e;
                while (true) {
                    if (cause instanceof TigonErrorException) {
                        break;
                    }
                    cause = cause.getCause();
                    if (cause == null) {
                        C18960nH.A07(C4EH.class, "Unable to copy stream to temp file", e);
                        break;
                    }
                }
            }
            try {
                AbstractC112445Ot.A00(inputStream, bufferedOutputStream);
                bufferedOutputStream.flush();
                fileOutputStreamA0b.getFD().sync();
                bufferedOutputStream.close();
                fileOutputStreamA0b.close();
                String strA07 = c4eh.A07();
                fileBUH2 = c4g3A06.BUH(strA07);
                if (fileBUH2 == null) {
                    fileBUH2 = null;
                } else if (z) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(fileBUH);
                        try {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i <= 0) {
                                        break;
                                    }
                                    messageDigest.update(bArr, 0, i);
                                }
                                byte[] bArrDigest = messageDigest.digest();
                                C24750yX.A0F(bArrDigest);
                                zAreEqual = C24750yX.areEqual(C0DI.A02(bArrDigest), str);
                                fileInputStream.close();
                            } catch (UnsupportedEncodingException e2) {
                                throw AnonymousClass001.A0U(e2);
                            } catch (NoSuchAlgorithmException e3) {
                                throw AnonymousClass001.A0U(e3);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (zAreEqual) {
                        if (fileBUH.renameTo(fileBUH2)) {
                            C1I3 c1i3A04 = c4eh.A04();
                            C48c c48cA0A = C273418w.A0A(c1i3A04.A02);
                            C28051Cd c28051CdA00 = c1i3A04.A01;
                            if (c28051CdA00 == null) {
                                c28051CdA00 = c1i3A04.A00("md5");
                                c1i3A04.A01 = c28051CdA00;
                                if (c28051CdA00 == null) {
                                    C24750yX.A08();
                                    throw C0RU.createAndThrow();
                                }
                            }
                            c48cA0A.CkF(c28051CdA00, str);
                            c48cA0A.commit();
                            c1i3A04.A01(fileBUH2);
                        } else {
                            C18960nH.A04(C4EH.class, "Unable to copy temp file to new location");
                            c4g3A06.Co3(strA07);
                        }
                    }
                }
                c4g3A06.Co3(strA0Z);
                if (fileBUH2 != null && fileBUH2.isFile()) {
                    L79 l79 = c1i5.A03;
                    if (l79 != null) {
                        Object objAIN = l79.A01.A05().AIN(fileBUH2);
                        AtomicReference atomicReference = l79.A02;
                        synchronized (atomicReference) {
                            atomicReference.set(objAIN);
                            l79.A05 = 2;
                        }
                        C1I4 c1i4 = (C1I4) l79;
                        ((DeviceConditionHelper) C273418w.A0D(c1i4.A00)).A02.remove(c1i4);
                        if (objAIN != null && (interfaceC50455OTl = l79.A00) != null) {
                            interfaceC50455OTl.C5Z(objAIN);
                        }
                    }
                    c4e9.A00(-2147483638);
                    return new C54912ca(fileBUH2, c54642c5.A01, str, false);
                }
            } finally {
            }
        }
        c4e9.A00(-2147483639);
        return null;
    }
}
