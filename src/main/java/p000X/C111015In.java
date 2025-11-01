package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import redex.C$StoreFenceHelper;

/* renamed from: X.5In, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111015In implements InterfaceC164307lv {
    public static final C111015In A00 = new C111015In();

    @Override // p000X.InterfaceC164307lv
    public String B6R() {
        return "hpke_notif_decryption";
    }

    @Override // p000X.InterfaceC164307lv
    public Object Cj7(C110955Ih c110955Ih) throws IllegalStateException, BadPaddingException, MLb, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, NumberFormatException, InvalidKeyException, IOException, KeyStoreException, InvalidAlgorithmParameterException {
        L8Z l8z;
        IllegalArgumentException illegalArgumentExceptionA0L;
        InterfaceC163817l6 interfaceC163817l6;
        InterfaceC163817l6 interfaceC163817l62;
        AbstractC48613NCh abstractC48613NCh;
        AbstractC48613NCh abstractC48613NCh2;
        C24750yX.A0G(c110955Ih, 0);
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        String str = pushInfraMetaData.A06;
        if (str == null) {
            illegalArgumentExceptionA0L = AnonymousClass001.A0L("Ciphersuite is null");
        } else {
            String str2 = pushInfraMetaData.A07;
            if (str2 == null) {
                illegalArgumentExceptionA0L = AnonymousClass001.A0L("encappedKey is null");
            } else {
                String str3 = pushInfraMetaData.A08;
                if (str3 != null) {
                    Context context = c110955Ih.A06;
                    C24750yX.A0G(context, 0);
                    try {
                        l8z = new L8Z(new L8Y(context), str3);
                    } catch (MLc | KeyStoreException e) {
                        try {
                            if (NyL.A01 == null) {
                                synchronized (NyL.class) {
                                    if (NyL.A01 == null) {
                                        NyL nyL = new NyL();
                                        nyL.A00 = context.getApplicationContext();
                                        NyL.A01 = nyL;
                                    }
                                }
                            }
                            l8z = new L8Z(NyL.A01, str3);
                        } catch (Exception e2) {
                            throw new KeyStoreException(AbstractC10760Rg.A0x("Cask Exception: ", e.getMessage(), "\nECP Exception: ", e2.getMessage()));
                        }
                    }
                    KeyPair keyPair = l8z.A01;
                    if (!(keyPair.getPublic() instanceof ECPublicKey)) {
                        throw new KeyStoreException("Key retrieved from keystore is not an ECPublicKey");
                    }
                    ECPublicKey eCPublicKey = (ECPublicKey) keyPair.getPublic();
                    AbstractC44842L8c.A00(eCPublicKey.getW());
                    if (!(keyPair.getPrivate() instanceof ECPrivateKey)) {
                        throw new KeyStoreException("Key retrieved from keystore is not an ECPrivateKey");
                    }
                    PrivateKey privateKey = keyPair.getPrivate();
                    try {
                        long j = Long.parseLong(str, 16);
                        long j2 = 255 & (j >> 8);
                        long j3 = (j >> 16) & QplEventsProvider.ACTION_ID_MASK;
                        long j4 = (j >> 32) & QplEventsProvider.ACTION_ID_MASK;
                        long j5 = (j >> 48) & QplEventsProvider.ACTION_ID_MASK;
                        EnumC44843L8d enumC44843L8d = (EnumC44843L8d) EnumC44843L8d.A00.get(Byte.valueOf((byte) j2));
                        if (enumC44843L8d == null) {
                            throw new NoSuchAlgorithmException("Algorithm mode does not exist for value");
                        }
                        EnumC44846L8g enumC44846L8g = (EnumC44846L8g) EnumC44846L8g.A00.get(Integer.valueOf((int) j3));
                        if (enumC44846L8g == null) {
                            throw new NoSuchAlgorithmException("Algorithm aead does not exist for value");
                        }
                        EnumC44845L8f enumC44845L8f = (EnumC44845L8f) EnumC44845L8f.A00.get(Integer.valueOf((int) j4));
                        if (enumC44845L8f == null) {
                            throw new NoSuchAlgorithmException("Algorithm kdf does not exist for value");
                        }
                        EnumC44844L8e enumC44844L8e = (EnumC44844L8e) EnumC44844L8e.A00.get(Integer.valueOf((int) j5));
                        if (enumC44844L8e == null) {
                            throw new NoSuchAlgorithmException("Algorithm kdf does not exist for value");
                        }
                        byte[] bArrDecode = Base64.decode(AbstractC93744aC.A1Z(str2, AnonymousClass062.A05), 0);
                        C24750yX.A0F(bArrDecode);
                        byte[] bArr = new byte[0];
                        C24750yX.A0G(bArrDecode, 0);
                        try {
                            if (enumC44845L8f.mValue != EnumC44845L8f.DHKEM_P256_SHA256.mValue) {
                                throw new MLb("Only DHKEM_P256_SHA256 is supported.");
                            }
                            if (enumC44844L8e.mValue != EnumC44844L8e.A02.mValue) {
                                throw new MLb("Only HKDF-SHA256 is supported.");
                            }
                            C24750yX.A0C(privateKey);
                            if (bArrDecode.length != 65) {
                                throw AnonymousClass001.A0H("Point does not match P256 EC field size");
                            }
                            if (bArrDecode[0] != 4) {
                                throw AnonymousClass001.A0H("Only uncompressed point format accepted");
                            }
                            ECPoint eCPoint = new ECPoint(new BigInteger(1, Arrays.copyOfRange(bArrDecode, 1, 33)), new BigInteger(1, Arrays.copyOfRange(bArrDecode, 33, 65)));
                            AbstractC44842L8c.A00(eCPoint);
                            AbstractC44842L8c.A00(eCPoint);
                            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(eCPoint, AbstractC44842L8c.A00));
                            C24750yX.A0K(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
                            KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
                            if (keyAgreement == null) {
                                throw new NoSuchAlgorithmException("Could not get instance of KeyAgreement for algorithm ECDH.");
                            }
                            keyAgreement.init(privateKey);
                            keyAgreement.doPhase(publicKeyGeneratePublic, true);
                            byte[] bArrGenerateSecret = keyAgreement.generateSecret();
                            C24750yX.A0C(bArrGenerateSecret);
                            ECPoint w = eCPublicKey.getW();
                            C24750yX.A0C(w);
                            byte[] bArrA03 = AbstractC158087bD.A03(bArrDecode, AbstractC44842L8c.A01(w));
                            byte[] bArrA032 = AbstractC158087bD.A03(AbstractC158087bD.A03, AbstractC158087bD.A00(enumC44845L8f.mValue));
                            int i = enumC44845L8f.mNSecret;
                            byte[] bArr2 = AbstractC158087bD.A00;
                            C24750yX.A0F(bArrA032);
                            byte[] bArrA033 = AbstractC158087bD.A03(AbstractC158087bD.A02, bArrA032, bArr2, bArrGenerateSecret);
                            SecretKeySpec secretKeySpec = new SecretKeySpec(new byte[32], "HmacSHA256");
                            Mac mac = Mac.getInstance("HmacSHA256");
                            mac.init(secretKeySpec);
                            byte[] bArrDoFinal = mac.doFinal(bArrA033);
                            C24750yX.A0C(bArrDoFinal);
                            SecretKeySpec secretKeySpec2 = new SecretKeySpec(bArrDoFinal, "HmacSHA256");
                            byte[] bArr3 = AbstractC158087bD.A04;
                            C24750yX.A0F(bArrA03);
                            byte[] bArrA01 = AbstractC158087bD.A01(secretKeySpec2, bArr3, bArrA03, bArrA032, i);
                            byte[] bArr4 = C7XE.A00;
                            byte b = enumC44843L8d.mValue;
                            if (b != 0) {
                                throw AnonymousClass001.A0q("Only mode_base is supported");
                            }
                            int i2 = enumC44845L8f.mValue;
                            int i3 = enumC44844L8e.mValue;
                            int i4 = enumC44846L8g.mValue;
                            int i5 = enumC44846L8g.mNk;
                            int i6 = enumC44846L8g.mNn;
                            int i7 = enumC44844L8e.mNh;
                            byte[] bArrA034 = AbstractC158087bD.A03(AbstractC158087bD.A01, AbstractC158087bD.A00(i2), AbstractC158087bD.A00(i3), AbstractC158087bD.A00(i4));
                            byte[] bArrA02 = AbstractC158087bD.A02(new byte[i7], C7XE.A03, new byte[0], bArrA034);
                            byte[] bArrA022 = AbstractC158087bD.A02(new byte[i7], C7XE.A01, bArr, bArrA034);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(b);
                            byteArrayOutputStream.write(bArrA02);
                            byteArrayOutputStream.write(bArrA022);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            SecretKeySpec secretKeySpec3 = new SecretKeySpec(AbstractC158087bD.A02(bArrA01, C7XE.A04, new byte[0], bArrA034), "HmacSHA256");
                            byte[] bArrA012 = AbstractC158087bD.A01(secretKeySpec3, C7XE.A02, byteArray, bArrA034, i5);
                            byte[] bArrA013 = AbstractC158087bD.A01(secretKeySpec3, C7XE.A00, byteArray, bArrA034, i6);
                            int length = bArrA013.length;
                            byte[] bArr5 = new byte[length];
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC163817l6 interfaceC163817l63 = c110955Ih.A09;
                            InterfaceC163817l6 interfaceC163817l64 = c110955Ih.A08;
                            if (interfaceC163817l63 instanceof C111065Is) {
                                byte[] bArr6 = new byte[0];
                                byte[] bArr7 = ((C111065Is) interfaceC163817l63).A00;
                                C24750yX.A0G(bArr7, 2);
                                C24750yX.A0G(str, 3);
                                try {
                                    long j6 = (Long.parseLong(str, 16) >> 16) & QplEventsProvider.ACTION_ID_MASK;
                                    if (j6 == EnumC44846L8g.A02.mValue) {
                                        abstractC48613NCh2 = new AbstractC48613NCh() { // from class: X.7LW
                                            {
                                                int i8 = EnumC44846L8g.A02.mNk;
                                            }
                                        };
                                    } else {
                                        if (j6 != EnumC44846L8g.A03.mValue) {
                                            throw new MLb("Only AES256GCM or AES128GCM are supported.");
                                        }
                                        abstractC48613NCh2 = new AbstractC48613NCh() { // from class: X.7LX
                                            {
                                                int i8 = EnumC44846L8g.A03.mNk;
                                            }
                                        };
                                    }
                                    byte[] bArr8 = new byte[length];
                                    System.arraycopy(bArrA013, 0, bArr8, 0, length);
                                    for (int i8 = 0; i8 < length; i8++) {
                                        bArr8[i8] = (byte) (bArr8[i8] ^ bArr5[i8]);
                                    }
                                    int length2 = bArrA012.length;
                                    if (length2 != abstractC48613NCh2.A00) {
                                        throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0V("Key has invalid length: ", length2));
                                    }
                                    EnumC44846L8g enumC44846L8g2 = AbstractC48613NCh.A01;
                                    if (length != enumC44846L8g2.mNn) {
                                        throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0V("Nonce has invalid length: ", length));
                                    }
                                    SecretKeySpec secretKeySpec4 = new SecretKeySpec(bArrA012, "AES");
                                    GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(enumC44846L8g2.mNt * 8, bArr8);
                                    Cipher cipher = Cipher.getInstance(AbstractC44809L6o.A00(33));
                                    cipher.init(2, secretKeySpec4, gCMParameterSpec);
                                    cipher.updateAAD(bArr6);
                                    byte[] bArrDoFinal2 = cipher.doFinal(bArr7);
                                    C24750yX.A0C(bArrDoFinal2);
                                    boolean z = false;
                                    for (int i9 = length - 1; i9 >= 0 && !z; i9--) {
                                        byte b2 = bArr5[i9];
                                        if (b2 != -1) {
                                            bArr5[i9] = (byte) (b2 + 1);
                                            z = true;
                                        } else {
                                            bArr5[i9] = 0;
                                        }
                                    }
                                    C111065Is c111065Is = new C111065Is();
                                    c111065Is.A00 = bArrDoFinal2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC163817l6 = c111065Is;
                                } catch (InvalidAlgorithmParameterException e3) {
                                    throw new MLb(e3);
                                } catch (InvalidKeyException e4) {
                                    throw new MLb(e4);
                                } catch (NoSuchAlgorithmException e5) {
                                    throw new MLb(e5);
                                } catch (BadPaddingException e6) {
                                    throw new MLb(e6);
                                } catch (IllegalBlockSizeException e7) {
                                    throw new MLb(e7);
                                } catch (NoSuchPaddingException e8) {
                                    throw new MLb(e8);
                                }
                            } else {
                                boolean z2 = interfaceC163817l63 instanceof C110945Ig;
                                interfaceC163817l6 = interfaceC163817l63;
                                if (z2) {
                                    illegalArgumentExceptionA0L = AnonymousClass001.A0L("HPKE decryption failed, plugin expects type \"ByteArray\" not \"String\"");
                                }
                            }
                            if (interfaceC163817l64 instanceof C111065Is) {
                                byte[] bArr9 = new byte[0];
                                byte[] bArr10 = ((C111065Is) interfaceC163817l64).A00;
                                C24750yX.A0G(bArr10, 2);
                                C24750yX.A0G(str, 3);
                                try {
                                    long j7 = (Long.parseLong(str, 16) >> 16) & QplEventsProvider.ACTION_ID_MASK;
                                    if (j7 == EnumC44846L8g.A02.mValue) {
                                        abstractC48613NCh = new AbstractC48613NCh() { // from class: X.7LW
                                            {
                                                int i82 = EnumC44846L8g.A02.mNk;
                                            }
                                        };
                                    } else {
                                        if (j7 != EnumC44846L8g.A03.mValue) {
                                            throw new MLb("Only AES256GCM or AES128GCM are supported.");
                                        }
                                        abstractC48613NCh = new AbstractC48613NCh() { // from class: X.7LX
                                            {
                                                int i82 = EnumC44846L8g.A03.mNk;
                                            }
                                        };
                                    }
                                    byte[] bArr11 = new byte[length];
                                    System.arraycopy(bArrA013, 0, bArr11, 0, length);
                                    for (int i10 = 0; i10 < length; i10++) {
                                        bArr11[i10] = (byte) (bArr11[i10] ^ bArr5[i10]);
                                    }
                                    int length3 = bArrA012.length;
                                    if (length3 != abstractC48613NCh.A00) {
                                        throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0V("Key has invalid length: ", length3));
                                    }
                                    EnumC44846L8g enumC44846L8g3 = AbstractC48613NCh.A01;
                                    if (length != enumC44846L8g3.mNn) {
                                        throw new InvalidAlgorithmParameterException(AbstractC10760Rg.A0V("Nonce has invalid length: ", length));
                                    }
                                    SecretKeySpec secretKeySpec5 = new SecretKeySpec(bArrA012, "AES");
                                    GCMParameterSpec gCMParameterSpec2 = new GCMParameterSpec(enumC44846L8g3.mNt * 8, bArr11);
                                    Cipher cipher2 = Cipher.getInstance(AbstractC44809L6o.A00(33));
                                    cipher2.init(2, secretKeySpec5, gCMParameterSpec2);
                                    cipher2.updateAAD(bArr9);
                                    byte[] bArrDoFinal3 = cipher2.doFinal(bArr10);
                                    C24750yX.A0C(bArrDoFinal3);
                                    boolean z3 = false;
                                    for (int i11 = length - 1; i11 >= 0 && !z3; i11--) {
                                        byte b3 = bArr5[i11];
                                        if (b3 != -1) {
                                            bArr5[i11] = (byte) (b3 + 1);
                                            z3 = true;
                                        } else {
                                            bArr5[i11] = 0;
                                        }
                                    }
                                    C111065Is c111065Is2 = new C111065Is();
                                    c111065Is2.A00 = bArrDoFinal3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC163817l62 = c111065Is2;
                                } catch (InvalidAlgorithmParameterException e9) {
                                    throw new MLb(e9);
                                } catch (InvalidKeyException e10) {
                                    throw new MLb(e10);
                                } catch (NoSuchAlgorithmException e11) {
                                    throw new MLb(e11);
                                } catch (BadPaddingException e12) {
                                    throw new MLb(e12);
                                } catch (IllegalBlockSizeException e13) {
                                    throw new MLb(e13);
                                } catch (NoSuchPaddingException e14) {
                                    throw new MLb(e14);
                                }
                            } else {
                                boolean z4 = interfaceC163817l64 instanceof C110945Ig;
                                interfaceC163817l62 = interfaceC163817l64;
                                if (z4) {
                                    illegalArgumentExceptionA0L = AnonymousClass001.A0L("HPKE decryption failed, plugin expects type \"ByteArray\" not \"String\"");
                                }
                            }
                            String str4 = c110955Ih.A0D;
                            Integer num = c110955Ih.A00;
                            boolean z5 = c110955Ih.A02;
                            String str5 = c110955Ih.A0C;
                            String str6 = c110955Ih.A0B;
                            String str7 = c110955Ih.A0A;
                            boolean z6 = c110955Ih.A01;
                            int i12 = c110955Ih.A05;
                            int i13 = c110955Ih.A04;
                            C24750yX.A0G(str4, 4);
                            return new C110955Ih(context, pushInfraMetaData, interfaceC163817l6, interfaceC163817l62, num, str4, str5, str6, str7, i12, i13, true, z5, z6);
                        } catch (IOException e15) {
                            throw new MLb(e15);
                        } catch (InvalidAlgorithmParameterException e16) {
                            throw new MLb(e16);
                        } catch (InvalidKeyException e17) {
                            throw new MLb(e17);
                        } catch (InvalidParameterException e18) {
                            throw new MLb(e18);
                        } catch (NoSuchAlgorithmException e19) {
                            throw new MLb(e19);
                        } catch (InvalidKeySpecException e20) {
                            throw new MLb(e20);
                        }
                    } catch (Exception e21) {
                        throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("Error parsing ciphersuite string: ", str), e21);
                    }
                }
                illegalArgumentExceptionA0L = AnonymousClass001.A0L("keystoreId is null");
            }
        }
        return C0AX.A00(illegalArgumentExceptionA0L);
    }

    @Override // p000X.InterfaceC164307lv
    public boolean D8L(C110955Ih c110955Ih) {
        C24750yX.A0G(c110955Ih, 0);
        PushInfraMetaData pushInfraMetaData = c110955Ih.A07;
        return (pushInfraMetaData.A06 == null || pushInfraMetaData.A07 == null || pushInfraMetaData.A08 == null) ? false : true;
    }
}
