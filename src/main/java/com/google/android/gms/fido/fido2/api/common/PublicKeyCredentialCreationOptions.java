package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC165647oU;
import p000X.AbstractC37481ja;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC48712Cu;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C1ZW;
import p000X.C46680MLi;
import p000X.C46681MLk;
import p000X.C48379N0y;
import p000X.C48761NRv;
import p000X.MBk;
import p000X.MBl;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PublicKeyCredentialCreationOptions extends RequestOptions {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(87);
    public AttestationConveyancePreference A00;
    public AuthenticationExtensions A01;
    public AuthenticatorSelectionCriteria A02;
    public PublicKeyCredentialRpEntity A03;
    public PublicKeyCredentialUserEntity A04;
    public TokenBinding A05;
    public Double A06;
    public Integer A07;
    public String A08;
    public List A09;
    public List A0A;
    public byte[] A0B;
    public ResultReceiver A0C;

    public PublicKeyCredentialCreationOptions(ResultReceiver resultReceiver, AuthenticationExtensions authenticationExtensions, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, TokenBinding tokenBinding, Double d, Integer num, String str, String str2, List list, List list2, byte[] bArr) {
        this.A0C = resultReceiver;
        if (str2 != null) {
            try {
                RequestOptions.A00(this, str2);
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            C1ZW.A02(publicKeyCredentialRpEntity);
            this.A03 = publicKeyCredentialRpEntity;
            C1ZW.A02(publicKeyCredentialUserEntity);
            this.A04 = publicKeyCredentialUserEntity;
            C1ZW.A02(bArr);
            this.A0B = bArr;
            C1ZW.A02(list);
            this.A09 = list;
            this.A06 = d;
            this.A0A = list2;
            this.A02 = authenticatorSelectionCriteria;
            this.A07 = num;
            this.A05 = tokenBinding;
            if (str != null) {
                try {
                    this.A00 = AttestationConveyancePreference.A00(str);
                } catch (C46681MLk e2) {
                    throw new IllegalArgumentException(e2);
                }
            } else {
                this.A00 = null;
            }
            this.A01 = authenticationExtensions;
            this.A08 = null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static PublicKeyCredentialCreationOptions A01(JSONObject jSONObject) throws JSONException {
        ArrayList arrayListA0v;
        Object obj;
        C48379N0y c48379N0y = new C48379N0y();
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        c48379N0y.A03 = new PublicKeyCredentialRpEntity(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        c48379N0y.A04 = new PublicKeyCredentialUserEntity(AbstractC44815L6u.A1X("id", jSONObject3), jSONObject3.getString("name"), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] bArrA1X = AbstractC44815L6u.A1X("challenge", jSONObject);
        C1ZW.A02(bArrA1X);
        c48379N0y.A08 = bArrA1X;
        JSONArray jSONArray = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject4 = jSONArray.getJSONObject(i);
            try {
                PublicKeyCredentialParameters publicKeyCredentialParameters = new PublicKeyCredentialParameters(jSONObject4.getString("type"), jSONObject4.getInt("alg"));
                MBk mBk = new MBk();
                mBk.zza = publicKeyCredentialParameters;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                obj = mBk;
            } catch (IllegalArgumentException unused) {
                obj = MBl.A00;
            }
            if (obj instanceof MBk) {
                arrayListA0t.add(((MBk) obj).zza);
            }
        }
        c48379N0y.A06 = arrayListA0t;
        if (jSONObject.has("timeout")) {
            c48379N0y.A05 = Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d);
        }
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject5 = jSONArray2.getJSONObject(i2);
                Parcelable.Creator creator = PublicKeyCredentialDescriptor.CREATOR;
                String string = jSONObject5.getString("type");
                byte[] bArrDecode = Base64.decode(jSONObject5.getString("id"), 11);
                if (jSONObject5.has("transports")) {
                    JSONArray jSONArray3 = jSONObject5.getJSONArray("transports");
                    if (jSONArray3 == null) {
                        arrayListA0v = null;
                    } else {
                        HashSet hashSet = new HashSet(jSONArray3.length());
                        for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                            String string2 = jSONArray3.getString(i3);
                            if (string2 != null && !string2.isEmpty()) {
                                try {
                                    hashSet.add(Transport.A00(string2));
                                } catch (C46680MLi unused2) {
                                    Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                                }
                            }
                        }
                        arrayListA0v = AnonymousClass001.A0v(hashSet);
                    }
                } else {
                    arrayListA0v = null;
                }
                arrayListA0t2.add(new PublicKeyCredentialDescriptor(bArrDecode, string, arrayListA0v));
            }
            c48379N0y.A07 = arrayListA0t2;
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            c48379N0y.A02 = new AuthenticatorSelectionCriteria(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            FidoAppIdExtension fidoAppIdExtension = null;
            UserVerificationMethodExtension userVerificationMethodExtension = null;
            zzs zzsVar = null;
            zzz zzzVar = null;
            zzab zzabVar = null;
            zzad zzadVar = null;
            zzu zzuVar = null;
            zzag zzagVar = null;
            GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension = null;
            zzak zzakVarA00 = null;
            zzaw zzawVar = null;
            if (jSONObject7.has("fidoAppIdExtension")) {
                String string3 = jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid");
                fidoAppIdExtension = new FidoAppIdExtension();
                C1ZW.A02(string3);
                fidoAppIdExtension.A00 = string3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("appid")) {
                String string4 = jSONObject7.getString("appid");
                fidoAppIdExtension = new FidoAppIdExtension();
                C1ZW.A02(string4);
                fidoAppIdExtension.A00 = string4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("prf")) {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                zzakVarA00 = zzak.A00(jSONObject7.getJSONObject("prf"), false);
            } else if (jSONObject7.has("prfAlreadyHashed")) {
                zzakVarA00 = zzak.A00(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
            }
            if (jSONObject7.has("cableAuthenticationExtension")) {
                JSONArray jSONArray4 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                for (int i4 = 0; i4 < jSONArray4.length(); i4++) {
                    JSONObject jSONObject8 = jSONArray4.getJSONObject(i4);
                    arrayListA0t3.add(new zzq(Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11), jSONObject8.getLong(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY)));
                }
                zzsVar = new zzs();
                zzsVar.A00 = arrayListA0t3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("userVerificationMethodExtension")) {
                boolean z = jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm");
                userVerificationMethodExtension = new UserVerificationMethodExtension();
                userVerificationMethodExtension.A00 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("google_multiAssertionExtension")) {
                boolean z2 = jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion");
                zzzVar = new zzz();
                C1ZW.A02(Boolean.valueOf(z2));
                zzzVar.A00 = z2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("google_sessionIdExtension")) {
                long j = jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId");
                zzabVar = new zzab();
                C1ZW.A02(Long.valueOf(j));
                zzabVar.A00 = j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("google_silentVerificationExtension")) {
                boolean z3 = jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification");
                zzadVar = new zzad();
                C1ZW.A02(Boolean.valueOf(z3));
                zzadVar.A00 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
                jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                zzuVar = new zzu();
            }
            if (jSONObject7.has("google_tunnelServerIdExtension")) {
                String string5 = jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId");
                zzagVar = new zzag();
                C1ZW.A02(string5);
                zzagVar.A00 = string5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("google_thirdPartyPaymentExtension")) {
                boolean z4 = jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment");
                googleThirdPartyPaymentExtension = new GoogleThirdPartyPaymentExtension();
                googleThirdPartyPaymentExtension.A00 = z4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            if (jSONObject7.has("txAuthSimple")) {
                String string6 = jSONObject7.getString("txAuthSimple");
                zzawVar = new zzaw();
                zzawVar.A00 = string6;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
            AuthenticationExtensions authenticationExtensions = new AuthenticationExtensions();
            authenticationExtensions.A00 = fidoAppIdExtension;
            authenticationExtensions.A02 = userVerificationMethodExtension;
            authenticationExtensions.A09 = zzsVar;
            authenticationExtensions.A0B = zzzVar;
            authenticationExtensions.A03 = zzabVar;
            authenticationExtensions.A04 = zzadVar;
            authenticationExtensions.A0A = zzuVar;
            authenticationExtensions.A05 = zzagVar;
            authenticationExtensions.A01 = googleThirdPartyPaymentExtension;
            authenticationExtensions.A07 = zzakVarA00;
            authenticationExtensions.A08 = zzawVar;
            authenticationExtensions.A06 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c48379N0y.A01 = authenticationExtensions;
        }
        if (jSONObject.has("attestation")) {
            try {
                c48379N0y.A00 = AttestationConveyancePreference.A00(jSONObject.getString("attestation"));
            } catch (C46681MLk e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                c48379N0y.A00 = AttestationConveyancePreference.NONE;
            }
        }
        return c48379N0y.A00();
    }

    public boolean equals(Object obj) {
        if (obj instanceof PublicKeyCredentialCreationOptions) {
            PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
            if (AbstractC94814cG.A01(this.A03, publicKeyCredentialCreationOptions.A03) && AbstractC94814cG.A01(this.A04, publicKeyCredentialCreationOptions.A04) && Arrays.equals(this.A0B, publicKeyCredentialCreationOptions.A0B) && AbstractC94814cG.A01(this.A06, publicKeyCredentialCreationOptions.A06)) {
                List list = this.A09;
                List list2 = publicKeyCredentialCreationOptions.A09;
                if (list.containsAll(list2) && list2.containsAll(list)) {
                    List list3 = this.A0A;
                    List list4 = publicKeyCredentialCreationOptions.A0A;
                    if (list3 != null ? !(list4 == null || !list3.containsAll(list4) || !list4.containsAll(list3)) : list4 == null) {
                        if (AbstractC94814cG.A01(this.A02, publicKeyCredentialCreationOptions.A02) && AbstractC94814cG.A01(this.A07, publicKeyCredentialCreationOptions.A07) && AbstractC94814cG.A01(this.A05, publicKeyCredentialCreationOptions.A05) && AbstractC94814cG.A01(this.A00, publicKeyCredentialCreationOptions.A00) && AbstractC94814cG.A01(this.A01, publicKeyCredentialCreationOptions.A01) && AbstractC94814cG.A01(this.A08, publicKeyCredentialCreationOptions.A08)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A04, Integer.valueOf(Arrays.hashCode(this.A0B)), this.A09, this.A06, this.A0A, this.A02, this.A07, this.A05, this.A00, this.A01, this.A08});
    }

    public final String toString() {
        AuthenticationExtensions authenticationExtensions = this.A01;
        AttestationConveyancePreference attestationConveyancePreference = this.A00;
        TokenBinding tokenBinding = this.A05;
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = this.A02;
        List list = this.A0A;
        List list2 = this.A09;
        byte[] bArr = this.A0B;
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = this.A04;
        String strValueOf = String.valueOf(this.A03);
        String strValueOf2 = String.valueOf(publicKeyCredentialUserEntity);
        String strA00 = AbstractC37481ja.A00(bArr);
        String strValueOf3 = String.valueOf(list2);
        String strValueOf4 = String.valueOf(list);
        String strValueOf5 = String.valueOf(authenticatorSelectionCriteria);
        String strValueOf6 = String.valueOf(tokenBinding);
        String strValueOf7 = String.valueOf(attestationConveyancePreference);
        String strValueOf8 = String.valueOf(authenticationExtensions);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PublicKeyCredentialCreationOptions{\n rp=");
        sbA0k.append(strValueOf);
        sbA0k.append(", \n user=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", \n challenge=");
        sbA0k.append(strA00);
        sbA0k.append(", \n parameters=");
        sbA0k.append(strValueOf3);
        sbA0k.append(", \n timeoutSeconds=");
        sbA0k.append(this.A06);
        sbA0k.append(", \n excludeList=");
        sbA0k.append(strValueOf4);
        sbA0k.append(", \n authenticatorSelection=");
        sbA0k.append(strValueOf5);
        sbA0k.append(", \n requestId=");
        sbA0k.append(this.A07);
        sbA0k.append(", \n tokenBinding=");
        sbA0k.append(strValueOf6);
        sbA0k.append(", \n attestationConveyancePreference=");
        sbA0k.append(strValueOf7);
        sbA0k.append(", \n authenticationExtensions=");
        return AbstractC165647oU.A0b(strValueOf8, sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA00 = AbstractC44811L6q.A00(parcel);
        AbstractC48712Cu.A09(parcel, this.A03, 2, i);
        AbstractC48712Cu.A09(parcel, this.A04, 3, i);
        AbstractC48712Cu.A0D(parcel, this.A0B, 4);
        AbstractC48712Cu.A0C(parcel, this.A09, 5);
        Double d = this.A06;
        if (d != null) {
            parcel.writeInt(524294);
            parcel.writeDouble(d.doubleValue());
        }
        AbstractC48712Cu.A0C(parcel, this.A0A, 7);
        AbstractC48712Cu.A09(parcel, this.A02, 8, i);
        Integer num = this.A07;
        if (num != null) {
            parcel.writeInt(262153);
            AbstractC44814L6t.A16(parcel, num);
        }
        AbstractC48712Cu.A09(parcel, this.A05, 10, i);
        AbstractC48712Cu.A0A(parcel, AbstractC44814L6t.A0r(this.A00), 11);
        AbstractC48712Cu.A09(parcel, this.A01, 12, i);
        AbstractC48712Cu.A0A(parcel, this.A08, 13);
        AbstractC48712Cu.A09(parcel, this.A0C, 14, i);
        AbstractC48712Cu.A05(parcel, iA00);
    }
}
