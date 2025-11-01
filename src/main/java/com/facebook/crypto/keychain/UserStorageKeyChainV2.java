package com.facebook.crypto.keychain;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.crypto.keychain.UserStorageKeyChainV2;
import com.facebook.crypto.module.LightSharedPreferencesPersistence;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.tigon.tigonhuc.HucClient;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C06F;
import p000X.C0CO;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C1NT;
import p000X.C1O7;
import p000X.C1OB;
import p000X.C1PW;
import p000X.C1PX;
import p000X.C1Pb;
import p000X.C273418w;
import p000X.C30671Pa;
import p000X.C30681Pc;
import p000X.C31Z;
import p000X.C39U;
import p000X.C3H7;
import p000X.C4LW;
import p000X.C62112rg;
import p000X.C71233Pi;
import p000X.C79163m4;
import p000X.C79173m6;
import p000X.C84783ws;
import p000X.InterfaceC056402f;
import p000X.InterfaceC89464Fh;
import p000X.InterfaceC90234Iy;
import p000X.MLV;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class UserStorageKeyChainV2 implements InterfaceC89464Fh {
    public static boolean A0A;
    public int A00;
    public int A01;
    public String A02;
    public boolean A03 = false;
    public byte[] A04;
    public C1PW A05;
    public final C1NT A06;
    public final LightSharedPreferencesPersistence A07;
    public final C1OB A08;
    public final SecureRandom A09;
    public static final Integer A0C = C0RG.A01;
    public static final C1O7 A0B = new C1O7("device_key".getBytes(C1O7.A01));
    public static final byte[] A0D = {0, 0, 0, 0};

    public UserStorageKeyChainV2(C1PW c1pw, C1NT c1nt, LightSharedPreferencesPersistence lightSharedPreferencesPersistence, C1OB c1ob, String str) {
        boolean z;
        this.A00 = -1;
        this.A01 = -1;
        this.A07 = lightSharedPreferencesPersistence;
        this.A06 = c1nt;
        this.A02 = str;
        this.A09 = c1nt.A01;
        this.A08 = c1ob;
        this.A05 = c1pw;
        if (str != null) {
            this.A00 = A01(str);
            this.A01 = A00();
            A03(str);
            String str2 = this.A02;
            if (str2 != null) {
                LightSharedPreferencesPersistence lightSharedPreferencesPersistence2 = this.A07;
                if (lightSharedPreferencesPersistence2.A08(str2, this.A00)) {
                    byte[] bArr = this.A04;
                    if (bArr != null) {
                        Arrays.fill(bArr, (byte) 0);
                        this.A04 = null;
                    }
                    C30671Pa c30671PaA04 = lightSharedPreferencesPersistence2.A04(this.A02, this.A00);
                    byte[] bArr2 = c30671PaA04.A01;
                    if (bArr2 == null) {
                        bArr2 = A0D;
                        lightSharedPreferencesPersistence2.A06(new C30671Pa(c30671PaA04.A00, bArr2), this.A02, this.A00);
                        this.A04 = bArr2;
                    } else {
                        int length = bArr2.length;
                        if (length != C1Pb.A00(A0C) && !Arrays.equals(bArr2, A0D)) {
                            lightSharedPreferencesPersistence2.A06(new C30671Pa(null, null), this.A02, this.A00);
                            A05(AbstractC10760Rg.A0q("Error loading device key. Length: ", "version:", "will use ondemond key", length, this.A00), null);
                            bArr2 = A0D;
                            lightSharedPreferencesPersistence2.A06(new C30671Pa(c30671PaA04.A00, bArr2), this.A02, this.A00);
                        }
                        this.A04 = bArr2;
                    }
                }
            }
            synchronized (this) {
                if (!this.A03) {
                    z = this.A01 > this.A00;
                }
            }
            if (z) {
                final String str3 = this.A02;
                if (str3 == null) {
                    C0CO.A02(str3);
                    throw C0RU.createAndThrow();
                }
                if (A0A) {
                    return;
                }
                C30671Pa c30671PaA042 = this.A07.A04(str3, this.A01);
                if (c30671PaA042.A00 != null && c30671PaA042.A01 != null) {
                    A0A = true;
                } else {
                    A02(this, C0RG.A00, null, null, null, this.A00, this.A01);
                    C1E6.A0D(new C4LW() { // from class: X.3V8
                        @Override // p000X.C4LW
                        public void onFailure(Throwable th) {
                            UserStorageKeyChainV2 userStorageKeyChainV2 = this.A00;
                            boolean z2 = UserStorageKeyChainV2.A0A;
                            UserStorageKeyChainV2.A02(userStorageKeyChainV2, C0RG.A01, AbstractC059703u.A00(th), th.getClass().getCanonicalName(), ECE.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), userStorageKeyChainV2.A00, userStorageKeyChainV2.A01);
                            UserStorageKeyChainV2.A0A = false;
                        }

                        @Override // p000X.C4LW
                        public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
                            Object obj2;
                            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                            if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                                HT4 ht4 = (HT4) obj2;
                                if (ht4.A0L(-2085467097, C31Y.class, -1942989156) != null && C18N.A0J(ht4, C31Y.class, -2085467097, -1942989156).A0t(601564825) != null) {
                                    try {
                                        byte[] bArrA05 = AbstractC29151Hw.A00.A01().A05(C18N.A0J(ht4, C31Y.class, -2085467097, -1942989156).A0t(601564825));
                                        UserStorageKeyChainV2 userStorageKeyChainV2 = this.A00;
                                        byte[] bArr3 = new byte[C1Pb.A00(UserStorageKeyChainV2.A0C)];
                                        userStorageKeyChainV2.A09.nextBytes(bArr3);
                                        userStorageKeyChainV2.A07.A06(new C30671Pa(UserStorageKeyChainV2.A04(userStorageKeyChainV2, bArrA05, bArr3), bArr3), str3, userStorageKeyChainV2.A01);
                                        UserStorageKeyChainV2.A0A = true;
                                        UserStorageKeyChainV2.A02(userStorageKeyChainV2, C0RG.A0C, null, null, null, userStorageKeyChainV2.A00, userStorageKeyChainV2.A01);
                                        return;
                                    } catch (C39U e) {
                                        UserStorageKeyChainV2 userStorageKeyChainV22 = this.A00;
                                        boolean z2 = UserStorageKeyChainV2.A0A;
                                        UserStorageKeyChainV2.A02(userStorageKeyChainV22, C0RG.A0N, AbstractC059703u.A00(e), e.getClass().getCanonicalName(), null, userStorageKeyChainV22.A00, userStorageKeyChainV22.A01);
                                        C18960nH.A0H("com.facebook.crypto.keychain.UserStorageKeyChainV2", "Error generating new DEK.", e);
                                        LightSharedPreferencesPersistence lightSharedPreferencesPersistence3 = userStorageKeyChainV22.A07;
                                        String str4 = str3;
                                        int i = userStorageKeyChainV22.A01;
                                        if (lightSharedPreferencesPersistence3.A08(str4, i)) {
                                            String strA0Z = AbstractC10760Rg.A0Z(LightSharedPreferencesPersistence.A00("user_storage_encrypted_key.", i), str4);
                                            String strA0Z2 = AbstractC10760Rg.A0Z(LightSharedPreferencesPersistence.A00("user_storage_not_encrypted_key.", i), str4);
                                            InterfaceC056402f interfaceC056402f = lightSharedPreferencesPersistence3.A00;
                                            C06F c06fAQD = interfaceC056402f.AQD();
                                            if (interfaceC056402f.contains(strA0Z)) {
                                                c06fAQD.A07(strA0Z);
                                            }
                                            if (interfaceC056402f.contains(strA0Z2)) {
                                                c06fAQD.A07(strA0Z2);
                                            }
                                            c06fAQD.A0D();
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                            boolean z3 = UserStorageKeyChainV2.A0A;
                            C18960nH.A0E("com.facebook.crypto.keychain.UserStorageKeyChainV2", "server return empty user key");
                        }
                    }, this.A08.A03(C18O.A0F(new GraphQlQueryParamSet(), new C84783ws(C31Z.class, null, "UserStorageKey", null, "fbandroid", null, -801261429, 0, 2737443381L, 2737443381L, false, true))));
                }
            }
        }
    }

    private int A00() {
        int i = this.A01;
        if (i != -1) {
            return i;
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36593340405319100L);
        this.A01 = iAxI;
        return iAxI;
    }

    private int A01(String str) {
        if (this.A00 == -1) {
            InterfaceC056402f interfaceC056402f = this.A07.A00;
            int i = interfaceC056402f.getInt(AbstractC10760Rg.A0Z("user_storage_device_key_version#", str), 0);
            this.A00 = i;
            C06F c06fAQD = interfaceC056402f.AQD();
            c06fAQD.A08(AbstractC10760Rg.A0Z("user_storage_device_key_version#", str), i);
            c06fAQD.A0D();
        }
        return this.A00;
    }

    public static void A02(UserStorageKeyChainV2 userStorageKeyChainV2, Integer num, String str, String str2, String str3, int i, int i2) {
        String str4;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(userStorageKeyChainV2.A05.A00), "dek_generation");
        if (c62112rgA0A.isSampled()) {
            switch (num.intValue()) {
                case 0:
                    str4 = "DEK_GENERATION_ATTEMPT";
                    break;
                case 1:
                    str4 = "DEK_GENERATION_NO_OP";
                    break;
                case 2:
                    str4 = "DEK_GENERATION_SUCCESS";
                    break;
                default:
                    str4 = "DEK_GENERATION_FAILED";
                    break;
            }
            c62112rgA0A.A7f("event_type", str4);
            c62112rgA0A.A6X("local_storage_key_version", C18N.A0l(i));
            c62112rgA0A.A6X("server_storage_key_version", C18N.A0l(i2));
            c62112rgA0A.A7f("error_info", str);
            c62112rgA0A.A7f("exception_type", str2);
            c62112rgA0A.A7f("extra_info", str3);
            c62112rgA0A.Beo();
        }
    }

    private void A03(String str) {
        LightSharedPreferencesPersistence lightSharedPreferencesPersistence = this.A07;
        String strA0Z = AbstractC10760Rg.A0Z("has_migrated_to_versioned_storage", str);
        InterfaceC056402f interfaceC056402f = lightSharedPreferencesPersistence.A00;
        if (interfaceC056402f.getBoolean(strA0Z, false)) {
            return;
        }
        byte[] bArrA02 = LightSharedPreferencesPersistence.A02(lightSharedPreferencesPersistence, "user_storage_device_key");
        C30671Pa c30671PaA03 = lightSharedPreferencesPersistence.A03(str);
        if (bArrA02 != null && c30671PaA03.A01 == null) {
            c30671PaA03 = new C30671Pa(c30671PaA03.A00, bArrA02);
        }
        lightSharedPreferencesPersistence.A06(c30671PaA03, str, this.A00);
        String strA0Z2 = AbstractC10760Rg.A0Z("has_migrated_to_versioned_storage", str);
        C06F c06fAQD = interfaceC056402f.AQD();
        c06fAQD.A0C(strA0Z2, true);
        c06fAQD.A0D();
        C06F c06fAQD2 = interfaceC056402f.AQD();
        if (interfaceC056402f.contains("user_storage_device_key")) {
            c06fAQD2.A07("user_storage_device_key");
        }
        c06fAQD2.A0D();
        String strA0Z3 = AbstractC10760Rg.A0Z("user_storage_encrypted_key.", str);
        String strA0Z4 = AbstractC10760Rg.A0Z("user_storage_not_encrypted_key.", str);
        if (interfaceC056402f.contains(strA0Z3) || interfaceC056402f.contains(strA0Z4)) {
            String strA0Z5 = AbstractC10760Rg.A0Z("user_storage_encrypted_key.", str);
            String strA0Z6 = AbstractC10760Rg.A0Z("user_storage_not_encrypted_key.", str);
            C06F c06fAQD3 = interfaceC056402f.AQD();
            if (interfaceC056402f.contains(strA0Z5)) {
                c06fAQD3.A07(strA0Z5);
            }
            if (interfaceC056402f.contains(strA0Z6)) {
                c06fAQD3.A07(strA0Z6);
            }
            c06fAQD3.A0D();
        }
    }

    public static byte[] A04(UserStorageKeyChainV2 userStorageKeyChainV2, byte[] bArr, byte[] bArr2) throws C39U {
        C0CO.A02(bArr2);
        try {
            return new C30681Pc(new C71233Pi(userStorageKeyChainV2, bArr), userStorageKeyChainV2.A06.A00, C0RG.A01).A01(A0B, bArr2);
        } catch (C79163m4 | C79173m6 e) {
            throw new C39U("Crypto library is unavailable", e);
        } catch (IOException e2) {
            throw new C39U("Crypto library is unavailable", e2);
        }
    }

    @NeverInline
    private void A05(String str, Throwable th) {
        if (this instanceof C1PX) {
            ((C0NH) ((C1PX) this).A00.A04.get()).softReport(UserStorageKeyChainV2.class.getName(), str, th);
        }
    }

    @Override // p000X.InterfaceC89464Fh
    public synchronized boolean BRU() {
        return this.A04 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd A[Catch: all -> 0x0123, TryCatch #1 {all -> 0x0123, blocks: (B:14:0x0032, B:16:0x004f, B:18:0x0055, B:19:0x005a, B:36:0x00ac, B:38:0x00b5, B:40:0x00bd, B:41:0x00c7, B:43:0x00cd, B:50:0x0100, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:49:0x00f1, B:22:0x005f, B:25:0x0064, B:27:0x006a, B:28:0x0080, B:31:0x0090, B:30:0x0088, B:58:0x011b, B:59:0x0122, B:32:0x009d, B:33:0x00a3), top: B:70:0x0032, outer: #2, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100 A[Catch: all -> 0x0123, TRY_LEAVE, TryCatch #1 {all -> 0x0123, blocks: (B:14:0x0032, B:16:0x004f, B:18:0x0055, B:19:0x005a, B:36:0x00ac, B:38:0x00b5, B:40:0x00bd, B:41:0x00c7, B:43:0x00cd, B:50:0x0100, B:44:0x00da, B:46:0x00e0, B:48:0x00e6, B:49:0x00f1, B:22:0x005f, B:25:0x0064, B:27:0x006a, B:28:0x0080, B:31:0x0090, B:30:0x0088, B:58:0x011b, B:59:0x0122, B:32:0x009d, B:33:0x00a3), top: B:70:0x0032, outer: #2, inners: #4 }] */
    @Override // p000X.InterfaceC89464Fh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void Bhv(String str, byte[] bArr, byte[] bArr2) throws MLV {
        byte[] bArr3;
        C3H7 c3h7;
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        if (bArr != null) {
            int length = bArr.length;
            Integer num = A0C;
            int iA00 = C1Pb.A00(num);
            if (length != iA00) {
                throw new MLV(AbstractC10760Rg.A0C(length, iA00, "Incorrect key length: ", ". It should be: "), null);
            }
            arrayListA0u.add(bArr);
            if (bArr2 != null) {
                int length2 = bArr2.length;
                int iA002 = C1Pb.A00(num);
                if (length2 != iA002) {
                    throw new MLV(AbstractC10760Rg.A0C(length2, iA002, "Incorrect key length: ", ". It should be: "), null);
                }
                arrayListA0u.add(bArr2);
            }
        }
        try {
            this.A03 = true;
            this.A00 = A01(str);
            this.A01 = A00();
            A03(str);
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence = this.A07;
            C30671Pa c30671PaA04 = lightSharedPreferencesPersistence.A04(str, this.A00);
            byte[] bArr4 = c30671PaA04.A01;
            if ((bArr4 == null || !arrayListA0u.isEmpty()) && (bArr3 = c30671PaA04.A00) != null) {
                for (int i = 0; i < arrayListA0u.size(); i++) {
                    try {
                        byte[] bArrA00 = new C30681Pc(new C71233Pi(this, (byte[]) arrayListA0u.get(i)), this.A06.A00, C0RG.A01).A00(A0B, bArr3);
                        c3h7 = new C3H7();
                        c3h7.A01 = bArrA00;
                        c3h7.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        break;
                    } catch (C79163m4 | C79173m6 e) {
                        throw new C39U("Crypto library is unavailable", e);
                    } catch (IOException e2) {
                        A05("Wrong user-key", e2);
                    }
                }
                A05("Cannot decrypt device-key with either user-key!", null);
                c3h7 = new C3H7();
            } else {
                c3h7 = new C3H7();
            }
            byte[] bArr5 = c3h7.A01;
            if (bArr5 == null) {
                bArr5 = bArr4;
                if (bArr4 != null) {
                    int length3 = bArr4.length;
                    if (length3 != C1Pb.A00(A0C) && !Arrays.equals(bArr4, A0D)) {
                        A05(AbstractC10760Rg.A0V("Device key stored plain was not valid!!! Length: ", length3), null);
                        if (arrayListA0u.isEmpty()) {
                        }
                    }
                } else if (arrayListA0u.isEmpty()) {
                    bArr5 = new byte[C1Pb.A00(A0C)];
                    this.A09.nextBytes(bArr5);
                } else {
                    bArr5 = A0D;
                }
            }
            byte[] bArrA04 = c30671PaA04.A00;
            if (c3h7.A00 != 0 && !arrayListA0u.isEmpty()) {
                bArrA04 = A04(this, (byte[]) arrayListA0u.get(0), bArr5);
            }
            lightSharedPreferencesPersistence.A06(new C30671Pa(bArrA04, bArr5), str, this.A00);
            this.A04 = bArr5;
            this.A02 = str;
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                Arrays.fill((byte[]) it.next(), (byte) 0);
            }
        } catch (Throwable th) {
            Iterator it2 = arrayListA0u.iterator();
            while (it2.hasNext()) {
                Arrays.fill((byte[]) it2.next(), (byte) 0);
            }
        }
    }

    @Override // p000X.InterfaceC89464Fh
    public synchronized void Bhx(boolean z) {
        if (this.A04 != null) {
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence = this.A07;
            byte[] bArr = lightSharedPreferencesPersistence.A04(this.A02, this.A00).A00;
            if (bArr == null || z) {
                lightSharedPreferencesPersistence.A06(new C30671Pa(bArr, this.A04), this.A02, 0);
            } else {
                lightSharedPreferencesPersistence.A06(new C30671Pa(bArr, null), this.A02, this.A00);
            }
            this.A02 = null;
            Arrays.fill(this.A04, (byte) 0);
            this.A04 = null;
        }
        this.A00 = -1;
        this.A01 = -1;
        A0A = false;
        this.A03 = false;
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public synchronized byte[] getCipherKey() {
        byte[] bArr = this.A04;
        if (bArr == null) {
            C79163m4 c79163m4 = new C79163m4("User storage key is not configured");
            A05(c79163m4.getMessage(), c79163m4);
            throw c79163m4;
        }
        if (Arrays.equals(bArr, A0D)) {
            byte[] bArr2 = new byte[C1Pb.A00(A0C)];
            this.A09.nextBytes(bArr2);
            this.A07.A06(new C30671Pa(null, bArr2), this.A02, this.A00);
            this.A04 = bArr2;
        }
        return this.A04;
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public byte[] getMacKey() {
        throw AnonymousClass001.A0p();
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public byte[] getNewIV() {
        byte[] bArr = new byte[12];
        this.A09.nextBytes(bArr);
        return bArr;
    }
}
