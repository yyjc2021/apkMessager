package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O5H implements InterfaceC55750Rnu {

    /* renamed from: $t */
    public final int f3010$t;

    public O5H(int i) {
        this.f3010$t = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55750Rnu
    public final Object AHr(PlJ plJ) throws IllegalStateException, GeneralSecurityException {
        O57 o57;
        O56 o56;
        switch (this.f3010$t) {
            case 0:
                C51938POz c51938POz = (C51938POz) plJ;
                ThreadLocal threadLocal = NDQ.A04;
                byte[] bArrA02 = c51938POz.A02.A02();
                PPA ppa = c51938POz.A00;
                int i = ppa.A02;
                NDQ ndq = new NDQ();
                if (!NDQ.A03.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
                }
                AbstractC53837Qh2.A01(bArrA02.length);
                ndq.A02 = AbstractC44810L6p.A11(bArrA02);
                int blockSize = ((Cipher) NDQ.A04.get()).getBlockSize();
                ndq.A00 = blockSize;
                if (i < 12 || i > blockSize) {
                    throw AbstractC44810L6p.A0w("invalid IV size");
                }
                ndq.A01 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MF8 mf8 = O5J.A04;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("HMAC");
                O5J o5j = new O5J(AnonymousClass001.A0b(ppa.A04, sbA0k), new SecretKeySpec(c51938POz.A03.A02(), "HMAC"));
                int i2 = ppa.A03;
                O5G o5g = new O5G();
                o5g.A01 = o5j;
                o5g.A00 = i2;
                o5g.A02 = new byte[0];
                o5g.A03 = new byte[0];
                if (i2 < 10) {
                    throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
                }
                o5j.AHJ(new byte[0], i2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                byte[] bArrA01 = c51938POz.A01.A01();
                O58 o58 = new O58();
                o58.A02 = ndq;
                o58.A01 = o5g;
                o58.A00 = i2;
                o58.A03 = bArrA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return o58;
            case 1:
                C51935POw c51935POw = (C51935POw) plJ;
                MF8 mf82 = O5E.A05;
                if (!mf82.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use AES-EAX in FIPS-mode.");
                }
                PP7 pp7 = c51935POw.A00;
                int i3 = pp7.A02;
                if (i3 != 16) {
                    throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0V("AesEaxJce only supports 16 byte tag size, not ", i3));
                }
                byte[] bArrA022 = c51935POw.A02.A02();
                int i4 = pp7.A00;
                byte[] bArrA012 = c51935POw.A01.A01();
                O5E o5e = new O5E();
                if (!mf82.A00()) {
                    throw AbstractC44810L6p.A0w("Can not use AES-EAX in FIPS-mode.");
                }
                if (i4 != 12 && i4 != 16) {
                    throw AnonymousClass001.A0L("IV size should be either 12 or 16 bytes");
                }
                o5e.A00 = i4;
                AbstractC53837Qh2.A01(bArrA022.length);
                SecretKeySpec secretKeySpecA11 = AbstractC44810L6p.A11(bArrA022);
                o5e.A01 = secretKeySpecA11;
                Cipher cipher = (Cipher) O5E.A07.get();
                cipher.init(1, secretKeySpecA11);
                byte[] bArrA013 = O5E.A01(cipher.doFinal(new byte[16]));
                o5e.A02 = bArrA013;
                o5e.A04 = O5E.A01(bArrA013);
                o5e.A03 = bArrA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return o5e;
            case 2:
                PP2 pp2 = (PP2) plJ;
                QJ8 qj8 = QDA.A02;
                ThreadLocal threadLocal2 = O5A.A03;
                Object obj = threadLocal2.get();
                QYJ qyj = pp2.A02;
                if (obj != null) {
                    byte[] bArrA023 = qyj.A02();
                    byte[] bArrA014 = pp2.A01.A01();
                    O5A o5a = new O5A();
                    if (!O5A.A02.A00()) {
                        throw AbstractC44810L6p.A0w("Can not use ChaCha20Poly1305 in FIPS-mode.");
                    }
                    if (threadLocal2.get() == null) {
                        throw AbstractC44810L6p.A0w("JCE does not support algorithm: ChaCha20-Poly1305");
                    }
                    if (bArrA023.length != 32) {
                        throw new InvalidKeyException("The key length in bytes must be 32.");
                    }
                    o5a.A00 = new SecretKeySpec(bArrA023, "ChaCha20");
                    o5a.A01 = bArrA014;
                    o56 = o5a;
                } else {
                    byte[] bArrA024 = qyj.A02();
                    byte[] bArrA015 = pp2.A01.A01();
                    O56 o562 = new O56();
                    o562.A00 = new ME7(bArrA024);
                    o562.A01 = bArrA015;
                    o56 = o562;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return o56;
            case 3:
                PP3 pp3 = (PP3) plJ;
                InterfaceC55576Rkj interfaceC55576Rkj = QDO.A01;
                MF8 mf83 = O5D.A02;
                ThreadLocal threadLocal3 = O5A.A03;
                Object obj2 = threadLocal3.get();
                QYJ qyj2 = pp3.A02;
                if (obj2 != null) {
                    byte[] bArrA025 = qyj2.A02();
                    byte[] bArrA016 = pp3.A01.A01();
                    O5D o5d = new O5D();
                    if (!O5D.A02.A00()) {
                        throw AbstractC44810L6p.A0w("Can not use ChaCha20Poly1305 in FIPS-mode.");
                    }
                    if (threadLocal3.get() == null) {
                        throw AbstractC44810L6p.A0w("JCE does not support algorithm: ChaCha20-Poly1305");
                    }
                    if (bArrA025.length != 32) {
                        throw new InvalidKeyException("The key length in bytes must be 32.");
                    }
                    o5d.A00 = bArrA025;
                    o5d.A01 = bArrA016;
                    o57 = o5d;
                } else {
                    byte[] bArrA026 = qyj2.A02();
                    byte[] bArrA017 = pp3.A01.A01();
                    O57 o572 = new O57();
                    o572.A00 = new ME8(bArrA026);
                    o572.A01 = bArrA017;
                    o57 = o572;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return o57;
            default:
                return null;
        }
    }
}
