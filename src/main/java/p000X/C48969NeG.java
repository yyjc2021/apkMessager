package p000X;

import android.util.Base64;
import com.facebook.auth.credentials.DBLFacebookCredentials;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import redex.C$StoreFenceHelper;

/* renamed from: X.NeG */
/* loaded from: classes9.dex */
public final class C48969NeG implements InterfaceC76423fI {
    public final C0M4 A00 = C271918d.A00(49397);
    public final C0M4 A02 = AbstractC93744aC.A0G();
    public final C0M4 A01 = C271918d.A00(49398);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    public static DBLFacebookCredentials A00(DBLFacebookCredentials dBLFacebookCredentials) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        ?? A0u;
        ?? A0u2;
        if (dBLFacebookCredentials == null) {
            return null;
        }
        AbstractC272018e.A05(98667);
        String str = dBLFacebookCredentials.mNonce;
        C24750yX.A0B(str);
        byte[] bArrDecode = Base64.decode(str, 0);
        C24750yX.A0F(bArrDecode);
        C24750yX.A0G(bArrDecode, 0);
        int length = bArrDecode.length;
        if (12 >= length) {
            A0u = AbstractC061004r.A08(bArrDecode);
        } else {
            A0u = AnonymousClass001.A0u(12);
            for (int i = length - 12; i < length; i++) {
                A0u.add(Byte.valueOf(bArrDecode[i]));
            }
        }
        byte[] bArrA16 = AbstractC12100Xa.A16(A0u);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, N4K.A00(), new GCMParameterSpec(128, bArrA16));
        int i2 = length - 12;
        if (i2 < 0 || i2 == 0) {
            A0u2 = C17700kr.A00;
        } else if (i2 < length) {
            int i3 = 0;
            if (i2 != 1) {
                A0u2 = AnonymousClass001.A0u(i2);
                int i4 = 0;
                do {
                    A0u2.add(Byte.valueOf(bArrDecode[i3]));
                    i4++;
                    if (i4 == i2) {
                        break;
                    }
                    i3++;
                } while (i3 < length);
            } else {
                A0u2 = C24750yX.A07(Byte.valueOf(bArrDecode[0]));
            }
        } else {
            A0u2 = AbstractC061004r.A08(bArrDecode);
        }
        byte[] bArrDoFinal = cipher.doFinal(AbstractC12100Xa.A16(A0u2));
        C24750yX.A0F(bArrDoFinal);
        return A02(dBLFacebookCredentials, AbstractC44810L6p.A0v(bArrDoFinal));
    }

    public static DBLFacebookCredentials A01(DBLFacebookCredentials dBLFacebookCredentials) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        AbstractC272018e.A05(98667);
        String str = dBLFacebookCredentials.mNonce;
        C24750yX.A0B(str);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        C24750yX.A0C(cipher);
        cipher.init(1, N4K.A00());
        byte[] bArrDoFinal = cipher.doFinal(AbstractC44812L6r.A1Z(str));
        C24750yX.A0C(bArrDoFinal);
        byte[] iv = cipher.getIV();
        C24750yX.A0C(iv);
        return A02(dBLFacebookCredentials, AbstractC44811L6q.A0n(C14O.A0R(bArrDoFinal, iv), 0));
    }

    public static final DBLFacebookCredentials A02(DBLFacebookCredentials dBLFacebookCredentials, String str) {
        String str2 = dBLFacebookCredentials.mUserId;
        int i = dBLFacebookCredentials.mTime;
        String str3 = dBLFacebookCredentials.mName;
        String str4 = dBLFacebookCredentials.mFullName;
        String str5 = dBLFacebookCredentials.mUsername;
        String str6 = dBLFacebookCredentials.mPicUrl;
        Boolean bool = dBLFacebookCredentials.mIsPinSet;
        String str7 = dBLFacebookCredentials.mAlternativeAccessToken;
        String str8 = dBLFacebookCredentials.mLopNonce;
        DBLFacebookCredentials dBLFacebookCredentials2 = new DBLFacebookCredentials();
        dBLFacebookCredentials2.mUserId = str2;
        dBLFacebookCredentials2.mTime = i;
        dBLFacebookCredentials2.mName = str3;
        dBLFacebookCredentials2.mFullName = str4;
        dBLFacebookCredentials2.mUsername = str5;
        dBLFacebookCredentials2.mPicUrl = str6;
        dBLFacebookCredentials2.mNonce = str;
        dBLFacebookCredentials2.mIsPinSet = bool;
        dBLFacebookCredentials2.mAlternativeAccessToken = str7;
        dBLFacebookCredentials2.mLopNonce = str8;
        dBLFacebookCredentials2.mIsPrimaryTestUser = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return dBLFacebookCredentials2;
    }

    private void A03(DBLFacebookCredentials dBLFacebookCredentials) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        DBLFacebookCredentials dBLFacebookCredentialsA01 = A01(dBLFacebookCredentials);
        C103794tI c103794tI = (C103794tI) this.A00.get();
        AbstractC93744aC.A17(c103794tI.A00);
        C28051Cd c28051Cd = C1YC.A04;
        c103794tI.A01.get();
        String str = dBLFacebookCredentialsA01.mUserId;
        if (str != null) {
            C28051Cd c28051CdA0S = C18N.A0S(c28051Cd, str);
            C103794tI.A01(c103794tI, dBLFacebookCredentialsA01.mUserId);
            try {
                C48c c48cA0V = C18P.A0V(c103794tI.A03);
                c48cA0V.CkF(c28051CdA0S, ((C47P) c103794tI.A04.get()).A0T(dBLFacebookCredentialsA01));
                c48cA0V.commit();
            } catch (IOException e) {
                C18N.A0I(c103794tI.A02).softReport("FB4ADBLStoreManager", "Error encountered in saving the DBLcredentials in FbSharedPreferences", e);
            }
        }
    }

    private void A04(DBLFacebookCredentials dBLFacebookCredentials) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        DBLFacebookCredentials dBLFacebookCredentialsA01 = A01(dBLFacebookCredentials);
        C103794tI c103794tI = (C103794tI) this.A00.get();
        String str = dBLFacebookCredentialsA01.mUserId;
        if (str != null) {
            C28051Cd c28051CdA0S = C18N.A0S(C1YC.A0O, str);
            try {
                C48c c48cA0V = C18P.A0V(c103794tI.A03);
                c48cA0V.CkF(c28051CdA0S, ((C47P) c103794tI.A04.get()).A0T(dBLFacebookCredentialsA01));
                c48cA0V.commit();
            } catch (IOException e) {
                C18N.A0I(c103794tI.A02).softReport("FB4ADBLStoreManager", "Error encountered in saving the Password account credentials in FbSharedPreferences", e);
            }
        }
    }

    private void A05(String str) {
        C18N.A0I(this.A02).DBK("EncryptedDBLStoreManager", AbstractC10760Rg.A0Z("Encountered plain DBL token during ", str), null, 1);
    }

    public static boolean A06(DBLFacebookCredentials dBLFacebookCredentials) {
        String str = dBLFacebookCredentials.mNonce;
        return str == null || str.isEmpty() || str.length() > 8;
    }

    @Override // p000X.InterfaceC76423fI
    public void ANV(String str) {
        ((C103794tI) this.A00.get()).ANV(str);
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BWz(String str) {
        return ((C103794tI) this.A00.get()).BWz(str);
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BZq(String str) {
        return ((C103794tI) this.A00.get()).BZq(str);
    }

    @Override // p000X.InterfaceC76423fI
    public boolean BZz(String str) {
        return ((C103794tI) this.A00.get()).BZz(str);
    }

    @Override // p000X.InterfaceC76423fI
    public DBLFacebookCredentials Csg(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        DBLFacebookCredentials dBLFacebookCredentialsCsg = ((C103794tI) this.A00.get()).Csg(str);
        if (dBLFacebookCredentialsCsg != null && !A06(dBLFacebookCredentialsCsg)) {
            A05("retrieve");
            if (BZq(str)) {
                A04(dBLFacebookCredentialsCsg);
            } else {
                A03(dBLFacebookCredentialsCsg);
            }
            dBLFacebookCredentialsCsg = Csg(str);
        }
        return A00(dBLFacebookCredentialsCsg);
    }

    @Override // p000X.InterfaceC76423fI
    public ArrayList Csh() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C0M4 c0m4 = this.A00;
        Iterator it = ((C103794tI) c0m4.get()).A02().iterator();
        while (it.hasNext()) {
            DBLFacebookCredentials dBLFacebookCredentials = (DBLFacebookCredentials) it.next();
            if (dBLFacebookCredentials != null && !A06(dBLFacebookCredentials)) {
                A05("retrieveOneTapLoginAccounts");
                A03(dBLFacebookCredentials);
            }
        }
        ArrayList arrayListCsh = ((C103794tI) c0m4.get()).Csh();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it2 = arrayListCsh.iterator();
        while (it2.hasNext()) {
            arrayListA0t2.add(A00((DBLFacebookCredentials) it2.next()));
        }
        arrayListA0t.addAll(arrayListA0t2);
        Iterator it3 = ((C103794tI) c0m4.get()).A03().iterator();
        while (it3.hasNext()) {
            DBLFacebookCredentials dBLFacebookCredentials2 = (DBLFacebookCredentials) it3.next();
            if (dBLFacebookCredentials2 != null && !A06(dBLFacebookCredentials2)) {
                A05("retrievePasswordAccounts");
                A04(dBLFacebookCredentials2);
            }
        }
        ArrayList arrayListCsh2 = ((C103794tI) c0m4.get()).Csh();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Iterator it4 = arrayListCsh2.iterator();
        while (it4.hasNext()) {
            arrayListA0t3.add(A00((DBLFacebookCredentials) it4.next()));
        }
        arrayListA0t.addAll(arrayListA0t3);
        Collections.sort(arrayListA0t, new C187428rm(this.A01.get(), 2));
        return arrayListA0t;
    }
}
