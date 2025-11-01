package p000X;

import com.facebook.crypto.keychain.UserStorageKeyChainLegacy;
import com.facebook.crypto.module.LightSharedPreferencesPersistence;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.31C */
/* loaded from: classes2.dex */
public final class C31C extends UserStorageKeyChainLegacy {
    public final /* synthetic */ C30381Nj A00;

    public C31C(C1NT c1nt, LightSharedPreferencesPersistence lightSharedPreferencesPersistence, C30381Nj c30381Nj, String str) {
        int length;
        this.A00 = c30381Nj;
        this.A01 = lightSharedPreferencesPersistence;
        super.A00 = c1nt;
        this.A02 = str;
        this.A03 = c1nt.A01;
        if (str != null) {
            byte[] bArr = this.A04;
            byte[] bArr2 = null;
            if (bArr != null) {
                Arrays.fill(bArr, (byte) 0);
                this.A04 = null;
            }
            LightSharedPreferencesPersistence lightSharedPreferencesPersistence2 = this.A01;
            byte[] bArrA02 = LightSharedPreferencesPersistence.A02(lightSharedPreferencesPersistence2, "user_storage_device_key");
            if (bArrA02 == null || (length = bArrA02.length) == C1Pb.A00(UserStorageKeyChainLegacy.A06) || Arrays.equals(bArrA02, UserStorageKeyChainLegacy.A07)) {
                bArr2 = bArrA02;
                if (bArrA02 == null) {
                }
                this.A04 = bArr2;
            } else {
                lightSharedPreferencesPersistence2.A07(null);
                A00(AbstractC10760Rg.A0V("Error loading device key. Length: ", length), null);
            }
            if (this.A02 != null) {
                bArr2 = UserStorageKeyChainLegacy.A07;
                lightSharedPreferencesPersistence2.A07(bArr2);
            }
            this.A04 = bArr2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
