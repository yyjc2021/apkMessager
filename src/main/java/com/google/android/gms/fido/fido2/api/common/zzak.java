package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC10760Rg;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47425Mhv;
import p000X.AbstractC47535Mjy;
import p000X.AbstractC48712Cu;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.C1ZW;
import p000X.C48761NRv;
import p000X.MC4;
import p000X.MC5;
import p000X.O3B;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class zzak extends AbstractSafeParcelable {
    public final byte[][] A00;
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(86);
    public static final byte[] A01 = "WebAuthn PRF\u0000".getBytes(StandardCharsets.UTF_8);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzak(byte[][] bArr) {
        boolean z;
        boolean z2;
        C1ZW.A07(AnonymousClass001.A1S(bArr));
        int length = bArr.length;
        C1ZW.A07(1 == ((length & 1) ^ 1));
        for (int i = 0; i < length; i += 2) {
            if (i != 0) {
                z = bArr[i] != null;
            }
            C1ZW.A07(z);
            int i2 = i + 1;
            C1ZW.A07(AnonymousClass001.A1S(bArr[i2]));
            int length2 = bArr[i2].length;
            if (length2 != 32) {
                z2 = false;
                if (length2 == 64) {
                    z2 = true;
                }
            }
            C1ZW.A07(z2);
        }
        this.A00 = bArr;
    }

    public static zzak A00(JSONObject jSONObject, boolean z) {
        byte[] bArrA03;
        byte[] bArrA032;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            if (jSONObject.has("eval")) {
                arrayListA0t.add(null);
                if (z) {
                    bArrA032 = A02(jSONObject.getJSONObject("eval"));
                } else {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("eval");
                    bArrA032 = A03(AbstractC44815L6u.A1X("first", jSONObject2));
                    if (jSONObject2.has("second")) {
                        bArrA032 = AbstractC47425Mhv.A00(bArrA032, A03(AbstractC44815L6u.A1X("second", jSONObject2)));
                    }
                }
                arrayListA0t.add(bArrA032);
            }
            if (jSONObject.has("evalByCredential")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("evalByCredential");
                Iterator<String> itKeys = jSONObject3.keys();
                while (itKeys.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(itKeys);
                    arrayListA0t.add(strA0h == null ? null : Base64.decode(strA0h, 11));
                    if (z) {
                        bArrA03 = A02(jSONObject3.getJSONObject(strA0h));
                    } else {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject(strA0h);
                        bArrA03 = A03(AbstractC44815L6u.A1X("first", jSONObject4));
                        if (jSONObject4.has("second")) {
                            bArrA03 = AbstractC47425Mhv.A00(bArrA03, A03(AbstractC44815L6u.A1X("second", jSONObject4)));
                        }
                    }
                    arrayListA0t.add(bArrA03);
                }
            }
            return new zzak((byte[][]) arrayListA0t.toArray(new byte[0][]));
        } catch (IllegalArgumentException unused) {
            throw new JSONException("invalid base64url value");
        }
    }

    public static JSONObject A01(byte[] bArr) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (bArr.length == 32) {
            jSONObjectA15.put("first", AbstractC44811L6q.A0m(bArr));
            return jSONObjectA15;
        }
        jSONObjectA15.put("first", Base64.encodeToString(bArr, 0, 32, 11));
        jSONObjectA15.put("second", Base64.encodeToString(bArr, 32, 32, 11));
        return jSONObjectA15;
    }

    public static byte[] A02(JSONObject jSONObject) throws JSONException {
        byte[] bArrA1X = AbstractC44815L6u.A1X("first", jSONObject);
        if (bArrA1X.length != 32) {
            throw new JSONException("hashed PRF value with wrong length");
        }
        if (!jSONObject.has("second")) {
            return bArrA1X;
        }
        byte[] bArrA1X2 = AbstractC44815L6u.A1X("second", jSONObject);
        if (bArrA1X2.length == 32) {
            return AbstractC47425Mhv.A00(bArrA1X, bArrA1X2);
        }
        throw new JSONException("hashed PRF value with wrong length");
    }

    public static byte[] A03(byte[] bArr) throws NoSuchAlgorithmException {
        MC4 mc4;
        O3B o3b = (O3B) AbstractC47535Mjy.A00;
        if (o3b.zzc) {
            try {
                MessageDigest messageDigest = (MessageDigest) o3b.zza.clone();
                int i = o3b.zzb;
                mc4 = new MC4();
                mc4.A01 = messageDigest;
                mc4.A00 = i;
            } catch (CloneNotSupportedException unused) {
            }
        } else {
            try {
                MessageDigest messageDigest2 = MessageDigest.getInstance(o3b.zza.getAlgorithm());
                int i2 = o3b.zzb;
                mc4 = new MC4();
                mc4.A01 = messageDigest2;
                mc4.A00 = i2;
            } catch (NoSuchAlgorithmException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        byte[] bArr2 = A01;
        if (bArr2 != null) {
            int length = bArr2.length;
            boolean z = !mc4.A02;
            String strA00 = C18M.A00(689);
            if (!z) {
                throw AnonymousClass001.A0P(strA00);
            }
            mc4.A01.update(bArr2, 0, length);
            if (bArr != null) {
                int length2 = bArr.length;
                if (!(!mc4.A02)) {
                    throw AnonymousClass001.A0P(strA00);
                }
                mc4.A01.update(bArr, 0, length2);
                if (!(!mc4.A02)) {
                    throw AnonymousClass001.A0P(strA00);
                }
                mc4.A02 = true;
                int i3 = mc4.A00;
                MessageDigest messageDigest3 = mc4.A01;
                byte[] bArrDigest = i3 == messageDigest3.getDigestLength() ? messageDigest3.digest() : Arrays.copyOf(messageDigest3.digest(), i3);
                MC5 mc5 = new MC5();
                if (bArrDigest != null) {
                    mc5.zza = bArrDigest;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return mc5.A00();
                }
            }
        }
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzak) {
            return Arrays.deepEquals(this.A00, ((zzak) obj).A00);
        }
        return false;
    }

    public final int hashCode() {
        int iA01 = 0;
        for (byte[] bArr : this.A00) {
            if (bArr != null) {
                iA01 ^= AbstractC44811L6q.A01(bArr);
            }
        }
        return iA01;
    }

    public final String toString() throws JSONException {
        try {
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            int i = 0;
            JSONObject jSONObjectA152 = null;
            while (true) {
                byte[][] bArr = this.A00;
                if (i >= bArr.length) {
                    return AbstractC10760Rg.A0k("PrfExtension{", jSONObjectA15.toString(), "}");
                }
                if (bArr[i] == null) {
                    jSONObjectA15.put("eval", A01(bArr[i + 1]));
                } else {
                    if (jSONObjectA152 == null) {
                        jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA15.put("evalByCredential", jSONObjectA152);
                    }
                    jSONObjectA152.put(AbstractC37481ja.A00(bArr[i]), A01(bArr[i + 1]));
                }
                i += 2;
            }
        } catch (JSONException e) {
            return AbstractC10760Rg.A0k("PrfExtension{Exception:", e.getMessage(), "}");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        byte[][] bArr = this.A00;
        int iA00 = AbstractC44811L6q.A00(parcel);
        if (bArr != null) {
            int iA01 = AbstractC48712Cu.A01(parcel, 1);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            AbstractC48712Cu.A05(parcel, iA01);
        }
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
