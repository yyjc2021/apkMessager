package p000X;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* renamed from: X.LBa */
/* loaded from: classes9.dex */
public final class C44899LBa {
    public static final C44899LBa A01 = new C44899LBa();
    public final SecureRandom A00 = new SecureRandom();

    public static final String A00(InterfaceC50501OVs interfaceC50501OVs, C44899LBa c44899LBa) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        int length;
        SecretKey secretKey = AbstractC44901LBd.A00;
        C24750yX.A0C(C0RG.A01);
        if (!C24750yX.areEqual(interfaceC50501OVs.BBw(), "file")) {
            return null;
        }
        try {
            byte[] bArr = new byte[12];
            c44899LBa.A00.nextBytes(bArr);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, ((C47654Mlz) AbstractC29061Hl.A06(C18P.A0K(), 131859)).A00, ivParameterSpec);
            String string = interfaceC50501OVs.toString();
            Charset charset = AnonymousClass062.A05;
            byte[] bArrDoFinal = cipher.doFinal(AbstractC93744aC.A1Z(string, charset));
            byte[] bArr2 = new byte[2];
            C24750yX.A0G(bArrDoFinal, 0);
            Object[] objArr = {bArr, bArrDoFinal};
            int i = 0;
            char c = 0;
            while (true) {
                Object obj = objArr[c];
                if (obj != null) {
                    byte[] bArr3 = (byte[]) obj;
                    C24750yX.A0G(bArr3, 0);
                    length = bArr3.length;
                } else {
                    length = 1;
                }
                i += length;
                if (c == 1) {
                    break;
                }
                c = 1;
            }
            byte[] bArr4 = new byte[i];
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                Object obj2 = objArr[i2];
                if (obj2 != null) {
                    if (i3 < i2) {
                        int i5 = i2 - i3;
                        System.arraycopy(bArr2, i3, bArr4, i4, i5);
                        i4 += i5;
                    }
                    byte[] bArr5 = (byte[]) obj2;
                    C24750yX.A0G(bArr5, 0);
                    int length2 = bArr5.length;
                    System.arraycopy(obj2, 0, bArr4, i4, length2);
                    i4 += length2;
                    i3 = i2 + 1;
                }
                if (i2 == 1) {
                    break;
                }
                i2 = 1;
            }
            if (i3 < 2) {
                System.arraycopy(bArr2, i3, bArr4, i4, 2 - i3);
            }
            byte[] bArrEncode = Base64.encode(bArr4, 11);
            C24750yX.A0C(bArrEncode);
            return AbstractC10760Rg.A0Z("bkfileurl:", AbstractC93744aC.A0r(new String(bArrEncode, charset)));
        } catch (Exception e) {
            throw AbstractC10760Rg.A06("Failed to encrypt file path URL: ", e.getMessage());
        }
    }

    public static final String A01(InterfaceC50501OVs interfaceC50501OVs, boolean z) {
        SecretKey secretKey = AbstractC44901LBd.A00;
        C24750yX.A0C(C0RG.A01);
        String strBBw = interfaceC50501OVs.BBw();
        if (C24750yX.areEqual(strBBw, "file")) {
            if (z) {
                AbstractC36971HgL.A02("BloksFilePathSecurityFailure", "[BKFileURLObfuscation] Unexpected file URI encountered, expected bkfileurl or other scheme. ");
                throw AnonymousClass001.A0T("Unexpected file URI encountered, expected bkfileurl or other scheme. ");
            }
        } else if (C24750yX.areEqual(strBBw, "bkfileurl")) {
            try {
                String strBBx = interfaceC50501OVs.BBx();
                Charset charset = AnonymousClass062.A05;
                byte[] bArrDecode = Base64.decode(AbstractC93744aC.A1Z(strBBx, charset), 9);
                C24750yX.A0F(bArrDecode);
                C066307b c066307b = new C066307b(0, 11);
                C24750yX.A0G(bArrDecode, 0);
                byte[] bArrA16 = AbstractC12100Xa.A16(c066307b.isEmpty() ? C17700kr.A00 : new C0U2(C14O.A0Q(bArrDecode, c066307b.A00, c066307b.A01 + 1), 0));
                C066307b c066307b2 = new C066307b(12, bArrDecode.length - 1);
                byte[] bArrA162 = AbstractC12100Xa.A16(c066307b2.isEmpty() ? C17700kr.A00 : new C0U2(C14O.A0Q(bArrDecode, c066307b2.A00, c066307b2.A01 + 1), 0));
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA16);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, ((C47654Mlz) AbstractC29061Hl.A06(C18P.A0K(), 131859)).A00, ivParameterSpec);
                byte[] bArrDoFinal = cipher.doFinal(bArrA162);
                C24750yX.A0C(bArrDoFinal);
                return new String(bArrDoFinal, charset);
            } catch (Exception e) {
                throw AbstractC10760Rg.A06("Failed to decrypt encrypted file path URL: ", e.getMessage());
            }
        }
        return null;
    }
}
