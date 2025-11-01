package com.facebook.crypto.module;

import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AbstractC29151Hw;
import p000X.C056302e;
import p000X.C06F;
import p000X.C0NH;
import p000X.C30671Pa;
import p000X.InterfaceC056402f;

/* loaded from: classes2.dex */
public final class LightSharedPreferencesPersistence {
    public static final AbstractC29151Hw A02 = AbstractC29151Hw.A00.A01();
    public final InterfaceC056402f A00;
    public final C0NH A01;

    public LightSharedPreferencesPersistence(C0NH c0nh, C056302e c056302e) {
        this.A00 = c056302e.A00("user_storage_device_key");
        this.A01 = c0nh;
    }

    public static String A00(String str, int i) {
        StringBuilder sb;
        String string;
        if (i <= 0 || str.equals("user_storage_device_key")) {
            sb = new StringBuilder();
            sb.append(str);
            sb.append(".v");
            string = Integer.toString(i);
        } else {
            sb = new StringBuilder();
            sb.append(str);
            sb.append("v");
            sb.append(Integer.toString(i));
            string = ".";
        }
        sb.append(string);
        return sb.toString();
    }

    public static void A01(C06F c06f, String str, byte[] bArr) {
        if (bArr == null) {
            c06f.A07(str);
        } else {
            c06f.A0A(str, A02.A03(bArr));
        }
    }

    public static byte[] A02(LightSharedPreferencesPersistence lightSharedPreferencesPersistence, String str) {
        InterfaceC056402f interfaceC056402f = lightSharedPreferencesPersistence.A00;
        String string = interfaceC056402f.getString(str, "");
        byte[] bArrA05 = null;
        if (string.isEmpty()) {
            return null;
        }
        try {
            bArrA05 = A02.A05(string);
            return bArrA05;
        } catch (IllegalArgumentException unused) {
            lightSharedPreferencesPersistence.A01.DBI("com.facebook.crypto.module.LightSharedPreferencesPersistence", AbstractC10760Rg.A0x("Error loading hex key, ", str, " = ", string));
            C06F c06fAQD = interfaceC056402f.AQD();
            c06fAQD.A07(str);
            c06fAQD.A0D();
            return bArrA05;
        }
    }

    @NeverInline
    public C30671Pa A03(String str) {
        String strA0Z = AbstractC10760Rg.A0Z("user_storage_encrypted_key.", str);
        return new C30671Pa(A02(this, strA0Z), A02(this, AbstractC10760Rg.A0Z("user_storage_not_encrypted_key.", str)));
    }

    public C30671Pa A04(String str, int i) {
        String strA0Z = AbstractC10760Rg.A0Z(A00("user_storage_encrypted_key.", i), str);
        return new C30671Pa(A02(this, strA0Z), A02(this, AbstractC10760Rg.A0Z(A00("user_storage_not_encrypted_key.", i), str)));
    }

    public void A05(C30671Pa c30671Pa, String str) {
        String strA0Z = AbstractC10760Rg.A0Z("user_storage_encrypted_key.", str);
        String strA0Z2 = AbstractC10760Rg.A0Z("user_storage_not_encrypted_key.", str);
        C06F c06fAQD = this.A00.AQD();
        A01(c06fAQD, strA0Z, c30671Pa.A00);
        A01(c06fAQD, strA0Z2, c30671Pa.A01);
        c06fAQD.A0D();
    }

    @NeverInline
    public void A06(C30671Pa c30671Pa, String str, int i) {
        String strA0Z = AbstractC10760Rg.A0Z(A00("user_storage_encrypted_key.", i), str);
        String strA0Z2 = AbstractC10760Rg.A0Z(A00("user_storage_not_encrypted_key.", i), str);
        C06F c06fAQD = this.A00.AQD();
        A01(c06fAQD, strA0Z, c30671Pa.A00);
        A01(c06fAQD, strA0Z2, c30671Pa.A01);
        c06fAQD.A0D();
    }

    public void A07(byte[] bArr) {
        C06F c06fAQD = this.A00.AQD();
        A01(c06fAQD, "user_storage_device_key", bArr);
        c06fAQD.A0D();
    }

    public boolean A08(String str, int i) {
        String strA0Z = AbstractC10760Rg.A0Z(A00("user_storage_encrypted_key.", i), str);
        String strA0Z2 = AbstractC10760Rg.A0Z(A00("user_storage_not_encrypted_key.", i), str);
        InterfaceC056402f interfaceC056402f = this.A00;
        return interfaceC056402f.contains(strA0Z) || interfaceC056402f.contains(strA0Z2);
    }
}
