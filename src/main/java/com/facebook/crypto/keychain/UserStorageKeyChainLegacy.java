package com.facebook.crypto.keychain;

import com.facebook.crypto.keychain.UserStorageKeyChainLegacy;
import com.facebook.crypto.module.LightSharedPreferencesPersistence;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C0CO;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1NT;
import p000X.C1O7;
import p000X.C1Pb;
import p000X.C30671Pa;
import p000X.C30681Pc;
import p000X.C31C;
import p000X.C39V;
import p000X.C39W;
import p000X.C3H6;
import p000X.C79163m4;
import p000X.C79173m6;
import p000X.InterfaceC89464Fh;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public abstract class UserStorageKeyChainLegacy implements InterfaceC89464Fh {
    public C1NT A00;
    public LightSharedPreferencesPersistence A01;
    public String A02;
    public SecureRandom A03;
    public byte[] A04;
    public static final Integer A06 = C0RG.A01;
    public static final C1O7 A05 = new C1O7("device_key".getBytes(C1O7.A01));
    public static final byte[] A07 = {0, 0, 0, 0};

    public void A00(String str, Throwable th) {
        C18N.A0I(((C31C) this).A00.A04).softReport(UserStorageKeyChainLegacy.class.getName(), str, th);
    }

    @Override // p000X.InterfaceC89464Fh
    public synchronized boolean BRU() {
        return AnonymousClass001.A1S(this.A04);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9 A[Catch: all -> 0x013c, TryCatch #4 {all -> 0x013c, blocks: (B:13:0x0031, B:15:0x003b, B:17:0x0041, B:18:0x0046, B:35:0x0098, B:37:0x00a1, B:39:0x00a9, B:40:0x00b3, B:42:0x00b9, B:48:0x00f0, B:43:0x00c6, B:45:0x00cf, B:47:0x00d5, B:49:0x00f3, B:51:0x00fb, B:52:0x0102, B:64:0x0134, B:65:0x013b, B:55:0x0105, B:21:0x004b, B:24:0x0050, B:26:0x0056, B:27:0x006c, B:30:0x007c, B:29:0x0074, B:63:0x012c, B:31:0x0089, B:32:0x008f), top: B:77:0x0031, outer: #0, inners: #6, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f0 A[Catch: all -> 0x013c, TRY_LEAVE, TryCatch #4 {all -> 0x013c, blocks: (B:13:0x0031, B:15:0x003b, B:17:0x0041, B:18:0x0046, B:35:0x0098, B:37:0x00a1, B:39:0x00a9, B:40:0x00b3, B:42:0x00b9, B:48:0x00f0, B:43:0x00c6, B:45:0x00cf, B:47:0x00d5, B:49:0x00f3, B:51:0x00fb, B:52:0x0102, B:64:0x0134, B:65:0x013b, B:55:0x0105, B:21:0x004b, B:24:0x0050, B:26:0x0056, B:27:0x006c, B:30:0x007c, B:29:0x0074, B:63:0x012c, B:31:0x0089, B:32:0x008f), top: B:77:0x0031, outer: #0, inners: #6, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e A[Catch: all -> 0x0160, LOOP:0: B:57:0x0118->B:59:0x011e, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x0012, B:9:0x0017, B:11:0x001e, B:12:0x0022, B:72:0x015f, B:71:0x0152, B:56:0x0114, B:57:0x0118, B:59:0x011e, B:67:0x013d, B:68:0x0141, B:70:0x0147, B:13:0x0031, B:15:0x003b, B:17:0x0041, B:18:0x0046, B:35:0x0098, B:37:0x00a1, B:39:0x00a9, B:40:0x00b3, B:42:0x00b9, B:48:0x00f0, B:43:0x00c6, B:45:0x00cf, B:47:0x00d5, B:49:0x00f3, B:51:0x00fb, B:52:0x0102, B:64:0x0134, B:65:0x013b, B:55:0x0105, B:21:0x004b, B:24:0x0050, B:26:0x0056, B:27:0x006c, B:30:0x007c, B:29:0x0074, B:63:0x012c, B:31:0x0089, B:32:0x008f), top: B:76:0x0001, inners: #4 }] */
    @Override // p000X.InterfaceC89464Fh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void Bhv(String str, byte[] bArr, byte[] bArr2) throws C39W, C39V {
        byte[] bArr3;
        C3H6 c3h6;
        byte[] bArr4;
        byte[] bArrA01;
        Iterator it;
        ArrayList arrayListA0u = AnonymousClass001.A0u(2);
        if (bArr != null) {
            int length = bArr.length;
            Integer num = A06;
            int iA00 = C1Pb.A00(num);
            if (length != iA00) {
                throw new C39W(AbstractC10760Rg.A0C(length, iA00, "Incorrect key length: ", ". It should be: "), null);
            }
            arrayListA0u.add(bArr);
            if (bArr2 != null) {
                int length2 = bArr2.length;
                int iA002 = C1Pb.A00(num);
                if (length2 != iA002) {
                    throw new C39W(AbstractC10760Rg.A0C(length2, iA002, "Incorrect key length: ", ". It should be: "), null);
                }
                arrayListA0u.add(bArr2);
            }
        }
        try {
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence = this.A01;
            C30671Pa c30671PaA03 = lightSharedPreferencesPersistence.A03(str);
            byte[] bArr5 = c30671PaA03.A01;
            if ((bArr5 == null || !arrayListA0u.isEmpty()) && (bArr3 = c30671PaA03.A00) != null) {
                for (int i = 0; i < arrayListA0u.size(); i++) {
                    final byte[] bArr6 = (byte[]) arrayListA0u.get(i);
                    try {
                        byte[] bArrA00 = new C30681Pc(new KeyChain() { // from class: X.3Ph
                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getCipherKey() {
                                return bArr6;
                            }

                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getMacKey() {
                                throw AnonymousClass001.A0p();
                            }

                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getNewIV() {
                                Integer num2 = UserStorageKeyChainLegacy.A06;
                                byte[] bArr7 = new byte[12];
                                this.A00.A03.nextBytes(bArr7);
                                return bArr7;
                            }
                        }, this.A00.A00, C0RG.A01).A00(A05, bArr3);
                        c3h6 = new C3H6();
                        c3h6.A01 = bArrA00;
                        c3h6.A00 = i;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        break;
                    } catch (C79163m4 | C79173m6 e) {
                        throw new C39V("Crypto library is unavailable", e);
                    } catch (IOException e2) {
                        A00("Wrong user-key", e2);
                    }
                }
                A00("Cannot decrypt device-key with either user-key!", null);
                c3h6 = new C3H6();
                bArr4 = c3h6.A01;
                if (bArr4 == null) {
                    bArr4 = bArr5;
                    if (bArr5 != null) {
                        int length3 = bArr5.length;
                        if (length3 != C1Pb.A00(A06) && !Arrays.equals(bArr5, A07)) {
                            A00(AbstractC10760Rg.A0V("Device key stored plain was not valid!!! Length: ", length3), null);
                            if (arrayListA0u.isEmpty()) {
                            }
                        }
                    } else if (arrayListA0u.isEmpty()) {
                        bArr4 = new byte[C1Pb.A00(A06)];
                        this.A03.nextBytes(bArr4);
                    } else {
                        bArr4 = A07;
                    }
                }
                C0CO.A02(bArr4);
                bArrA01 = c30671PaA03.A00;
                if (c3h6.A00 != 0 && !arrayListA0u.isEmpty()) {
                    final byte[] bArr7 = (byte[]) arrayListA0u.get(0);
                    C0CO.A02(bArr4);
                    try {
                        bArrA01 = new C30681Pc(new KeyChain() { // from class: X.3Ph
                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getCipherKey() {
                                return bArr7;
                            }

                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getMacKey() {
                                throw AnonymousClass001.A0p();
                            }

                            @Override // com.facebook.crypto.keychain.KeyChain
                            public byte[] getNewIV() {
                                Integer num2 = UserStorageKeyChainLegacy.A06;
                                byte[] bArr72 = new byte[12];
                                this.A00.A03.nextBytes(bArr72);
                                return bArr72;
                            }
                        }, this.A00.A00, C0RG.A01).A01(A05, bArr4);
                    } catch (C79163m4 | C79173m6 e3) {
                        throw new C39V("Crypto library is unavailable", e3);
                    } catch (IOException e4) {
                        throw new C39V("Crypto library is unavailable", e4);
                    }
                }
                lightSharedPreferencesPersistence.A05(new C30671Pa(bArrA01, bArr4), str);
                lightSharedPreferencesPersistence.A07(bArr4);
                this.A04 = bArr4;
                this.A02 = str;
                it = arrayListA0u.iterator();
                while (it.hasNext()) {
                    Arrays.fill((byte[]) it.next(), (byte) 0);
                }
            } else {
                c3h6 = new C3H6();
                bArr4 = c3h6.A01;
                if (bArr4 == null) {
                }
                C0CO.A02(bArr4);
                bArrA01 = c30671PaA03.A00;
                if (c3h6.A00 != 0) {
                    final byte[] bArr72 = (byte[]) arrayListA0u.get(0);
                    C0CO.A02(bArr4);
                    bArrA01 = new C30681Pc(new KeyChain() { // from class: X.3Ph
                        @Override // com.facebook.crypto.keychain.KeyChain
                        public byte[] getCipherKey() {
                            return bArr72;
                        }

                        @Override // com.facebook.crypto.keychain.KeyChain
                        public byte[] getMacKey() {
                            throw AnonymousClass001.A0p();
                        }

                        @Override // com.facebook.crypto.keychain.KeyChain
                        public byte[] getNewIV() {
                            Integer num2 = UserStorageKeyChainLegacy.A06;
                            byte[] bArr722 = new byte[12];
                            this.A00.A03.nextBytes(bArr722);
                            return bArr722;
                        }
                    }, this.A00.A00, C0RG.A01).A01(A05, bArr4);
                }
                lightSharedPreferencesPersistence.A05(new C30671Pa(bArrA01, bArr4), str);
                lightSharedPreferencesPersistence.A07(bArr4);
                this.A04 = bArr4;
                this.A02 = str;
                it = arrayListA0u.iterator();
                while (it.hasNext()) {
                }
            }
        } catch (Throwable th) {
            Iterator it2 = arrayListA0u.iterator();
            while (it2.hasNext()) {
                Arrays.fill((byte[]) it2.next(), (byte) 0);
            }
            throw th;
        }
    }

    @Override // p000X.InterfaceC89464Fh
    public synchronized void Bhx(boolean z) {
        if (this.A04 != null) {
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence = this.A01;
            byte[] bArr = lightSharedPreferencesPersistence.A03(this.A02).A00;
            if (bArr == null || z) {
                lightSharedPreferencesPersistence.A05(new C30671Pa(bArr, this.A04), this.A02);
            } else {
                lightSharedPreferencesPersistence.A05(new C30671Pa(bArr, null), this.A02);
                lightSharedPreferencesPersistence.A07(null);
            }
            this.A02 = null;
            Arrays.fill(this.A04, (byte) 0);
            this.A04 = null;
        }
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public synchronized byte[] getCipherKey() {
        byte[] bArr = this.A04;
        if (bArr == null) {
            C79163m4 c79163m4 = new C79163m4("Key is not configured");
            A00(c79163m4.getMessage(), c79163m4);
            throw c79163m4;
        }
        if (Arrays.equals(bArr, A07)) {
            byte[] bArr2 = new byte[C1Pb.A00(A06)];
            this.A03.nextBytes(bArr2);
            this.A01.A07(bArr2);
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
        this.A03.nextBytes(bArr);
        return bArr;
    }
}
