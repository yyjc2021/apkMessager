package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.fido.common.Transport;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC37481ja;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47425Mhv;
import p000X.AbstractC50204OGm;
import p000X.AbstractC94814cG;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18N;
import p000X.C46687MLr;
import p000X.C48761NRv;
import p000X.MBr;
import p000X.MCA;
import p000X.MCB;
import p000X.MCD;
import p000X.MCE;
import p000X.MF0;
import p000X.NC8;
import p000X.O39;
import p000X.O64;
import p000X.O6K;
import p000X.PMQ;
import p000X.RKU;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PublicKeyCredential extends AbstractSafeParcelable {
    public static final Parcelable.Creator CREATOR = C48761NRv.A01(88);
    public AuthenticationExtensionsClientOutputs A00;
    public AuthenticatorAssertionResponse A01;
    public AuthenticatorAttestationResponse A02;
    public AuthenticatorErrorResponse A03;
    public RKU A04;
    public String A05;
    public String A06;
    public String A07;

    public static O6K A00(AbstractC50204OGm abstractC50204OGm, long j) {
        return (O6K) abstractC50204OGm.get(new MCE(j));
    }

    public static void A01(RKU rku, String str, JSONObject jSONObject) throws JSONException {
        jSONObject.put(str, AbstractC37481ja.A00(rku.A05()));
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x019d A[Catch: MLr -> 0x025a, JSONException -> 0x02a5, JSONException -> 0x02fe, TRY_LEAVE, TryCatch #1 {JSONException -> 0x02a5, blocks: (B:218:0x0067, B:220:0x006f, B:221:0x0074, B:223:0x0078, B:224:0x007d, B:225:0x0084, B:227:0x0089, B:229:0x0097, B:231:0x00a2, B:230:0x009d, B:232:0x00a5, B:233:0x00b1, B:235:0x00c4, B:236:0x00c7, B:237:0x00cf, B:239:0x00dc, B:241:0x00e4, B:242:0x00ee, B:243:0x0103, B:245:0x0116, B:246:0x0134, B:248:0x015a, B:249:0x015d, B:250:0x0163, B:254:0x0177, B:287:0x0239, B:289:0x0245, B:259:0x0195, B:261:0x019d, B:266:0x01af, B:269:0x01bf, B:271:0x01d5, B:273:0x01db, B:291:0x0255, B:292:0x0259, B:274:0x01f4, B:279:0x0203, B:281:0x020b, B:283:0x0219, B:284:0x022e, B:285:0x0233, B:290:0x0250, B:314:0x029d, B:315:0x02a4, B:295:0x025c, B:297:0x0262, B:298:0x0265, B:300:0x0267, B:301:0x026f, B:302:0x0275, B:304:0x0277, B:305:0x027f, B:306:0x0285, B:308:0x0287, B:310:0x0290, B:311:0x0293, B:313:0x0295), top: B:351:0x0067, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0245 A[Catch: JSONException -> 0x02a5, JSONException -> 0x02fe, TRY_LEAVE, TryCatch #1 {JSONException -> 0x02a5, blocks: (B:218:0x0067, B:220:0x006f, B:221:0x0074, B:223:0x0078, B:224:0x007d, B:225:0x0084, B:227:0x0089, B:229:0x0097, B:231:0x00a2, B:230:0x009d, B:232:0x00a5, B:233:0x00b1, B:235:0x00c4, B:236:0x00c7, B:237:0x00cf, B:239:0x00dc, B:241:0x00e4, B:242:0x00ee, B:243:0x0103, B:245:0x0116, B:246:0x0134, B:248:0x015a, B:249:0x015d, B:250:0x0163, B:254:0x0177, B:287:0x0239, B:289:0x0245, B:259:0x0195, B:261:0x019d, B:266:0x01af, B:269:0x01bf, B:271:0x01d5, B:273:0x01db, B:291:0x0255, B:292:0x0259, B:274:0x01f4, B:279:0x0203, B:281:0x020b, B:283:0x0219, B:284:0x022e, B:285:0x0233, B:290:0x0250, B:314:0x029d, B:315:0x02a4, B:295:0x025c, B:297:0x0262, B:298:0x0265, B:300:0x0267, B:301:0x026f, B:302:0x0275, B:304:0x0277, B:305:0x027f, B:306:0x0285, B:308:0x0287, B:310:0x0290, B:311:0x0293, B:313:0x0295), top: B:351:0x0067, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0250 A[Catch: MLr -> 0x025a, JSONException -> 0x02a5, JSONException -> 0x02fe, TRY_ENTER, TryCatch #1 {JSONException -> 0x02a5, blocks: (B:218:0x0067, B:220:0x006f, B:221:0x0074, B:223:0x0078, B:224:0x007d, B:225:0x0084, B:227:0x0089, B:229:0x0097, B:231:0x00a2, B:230:0x009d, B:232:0x00a5, B:233:0x00b1, B:235:0x00c4, B:236:0x00c7, B:237:0x00cf, B:239:0x00dc, B:241:0x00e4, B:242:0x00ee, B:243:0x0103, B:245:0x0116, B:246:0x0134, B:248:0x015a, B:249:0x015d, B:250:0x0163, B:254:0x0177, B:287:0x0239, B:289:0x0245, B:259:0x0195, B:261:0x019d, B:266:0x01af, B:269:0x01bf, B:271:0x01d5, B:273:0x01db, B:291:0x0255, B:292:0x0259, B:274:0x01f4, B:279:0x0203, B:281:0x020b, B:283:0x0219, B:284:0x022e, B:285:0x0233, B:290:0x0250, B:314:0x029d, B:315:0x02a4, B:295:0x025c, B:297:0x0262, B:298:0x0265, B:300:0x0267, B:301:0x026f, B:302:0x0275, B:304:0x0277, B:305:0x027f, B:306:0x0285, B:308:0x0287, B:310:0x0290, B:311:0x0293, B:313:0x0295), top: B:351:0x0067, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02() throws JSONException {
        JSONObject jSONObjectA15;
        Object objA00;
        O6K o6kA00;
        byte[] bArrA00;
        try {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            RKU rku = this.A04;
            if (rku != null && rku.A05().length > 0) {
                A01(rku, "rawId", jSONObjectA152);
            }
            Object obj = this.A07;
            if (obj != null) {
                jSONObjectA152.put("authenticatorAttachment", obj);
            }
            Object obj2 = this.A06;
            if (obj2 != null && this.A03 == null) {
                jSONObjectA152.put("type", obj2);
            }
            Object obj3 = this.A05;
            if (obj3 != null) {
                jSONObjectA152.put("id", obj3);
            }
            String str = "response";
            AuthenticatorAssertionResponse authenticatorAssertionResponse = this.A01;
            boolean z = true;
            if (authenticatorAssertionResponse != null) {
                try {
                    jSONObjectA15 = AnonymousClass001.A15();
                    A01(authenticatorAssertionResponse.A01, "clientDataJSON", jSONObjectA15);
                    A01(authenticatorAssertionResponse.A02, "authenticatorData", jSONObjectA15);
                    A01(authenticatorAssertionResponse.A03, "signature", jSONObjectA15);
                    RKU rku2 = authenticatorAssertionResponse.A04;
                    if (rku2 != null) {
                        A01(rku2, "userHandle", jSONObjectA15);
                    }
                } catch (JSONException e) {
                    throw C18N.A0r("Error encoding AuthenticatorAssertionResponse to JSON object", e);
                }
            } else {
                AuthenticatorAttestationResponse authenticatorAttestationResponse = this.A02;
                if (authenticatorAttestationResponse != null) {
                    try {
                        jSONObjectA15 = AnonymousClass001.A15();
                        RKU rku3 = authenticatorAttestationResponse.A01;
                        if (rku3 != null) {
                            A01(rku3, "clientDataJSON", jSONObjectA15);
                        }
                        RKU rku4 = authenticatorAttestationResponse.A02;
                        if (rku4 != null) {
                            A01(rku4, "attestationObject", jSONObjectA15);
                        }
                        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                        int i = 0;
                        while (true) {
                            String[] strArr = authenticatorAttestationResponse.A03;
                            if (i >= strArr.length) {
                                break;
                            }
                            if (strArr[i].equals(Transport.HYBRID.toString())) {
                                jSONArrayA12.put(i, "hybrid");
                            } else {
                                jSONArrayA12.put(i, strArr[i]);
                            }
                            i++;
                        }
                        jSONObjectA15.put("transports", jSONArrayA12);
                        byte[] bArrA05 = authenticatorAttestationResponse.A02.A05();
                        try {
                            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Arrays.copyOf(bArrA05, bArrA05.length));
                            O64 o64 = new O64(byteArrayInputStream);
                            try {
                                O6K o6kA01 = AuthenticatorAttestationResponse.A01(o64, byteArrayInputStream);
                                try {
                                    o64.close();
                                } catch (IOException unused) {
                                }
                                try {
                                    MBr mBr = ((MCD) O6K.A00(o6kA01, MCD.class)).A01;
                                    MCB mcb = new MCB();
                                    mcb.A00 = "authData";
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    O6K o6k = (O6K) mBr.get(mcb);
                                    if (o6k == null) {
                                        throw AnonymousClass001.A0L("attestation object missing authData");
                                    }
                                    RKU rku5 = ((MCA) O6K.A00(o6k, MCA.class)).A00;
                                    PMQ pmq = (PMQ) rku5;
                                    ByteBuffer byteBufferAsReadOnlyBuffer = ByteBuffer.wrap(pmq.zza, pmq.A06(), pmq.A03()).asReadOnlyBuffer();
                                    try {
                                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 32);
                                        if ((byteBufferAsReadOnlyBuffer.get() & 64) == 0) {
                                            throw AnonymousClass001.A0L("authData does not include credential data");
                                        }
                                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 4);
                                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + 16);
                                        byteBufferAsReadOnlyBuffer.position(byteBufferAsReadOnlyBuffer.position() + byteBufferAsReadOnlyBuffer.getShort());
                                        try {
                                            PMQ pmq2 = (PMQ) rku5.A04(byteBufferAsReadOnlyBuffer.position(), rku5.A03());
                                            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(pmq2.zza, pmq2.A06(), pmq2.A03());
                                            o64 = new O64(byteArrayInputStream2);
                                            try {
                                                MBr mBr2 = ((MCD) O6K.A00(AuthenticatorAttestationResponse.A01(o64, byteArrayInputStream2), MCD.class)).A01;
                                                O6K o6kA002 = A00(mBr2, 3L);
                                                O6K o6kA003 = A00(mBr2, 1L);
                                                if (o6kA002 == null || o6kA003 == null) {
                                                    throw AnonymousClass001.A0L("COSE key missing required fields");
                                                }
                                                try {
                                                    long j = ((MCE) O6K.A00(o6kA002, MCE.class)).A00;
                                                    long j2 = ((MCE) O6K.A00(o6kA003, MCE.class)).A00;
                                                    if (j2 == 1) {
                                                        o6kA00 = A00(mBr2, -1L);
                                                        if (o6kA00 != null) {
                                                            throw AnonymousClass001.A0L("COSE key missing required fields");
                                                        }
                                                        long j3 = ((MCE) O6K.A00(o6kA00, MCE.class)).A00;
                                                        if (j2 == 2 && j3 == 1) {
                                                            O6K o6kA004 = A00(mBr2, -2L);
                                                            O6K o6kA005 = A00(mBr2, -3L);
                                                            if (o6kA004 == null || o6kA005 == null) {
                                                                throw AnonymousClass001.A0L("COSE key missing required fields");
                                                            }
                                                            RKU rku6 = ((MCA) O6K.A00(o6kA004, MCA.class)).A00;
                                                            RKU rku7 = ((MCA) O6K.A00(o6kA005, MCA.class)).A00;
                                                            if (rku6.A03() != 32 || rku7.A03() != 32) {
                                                                throw AnonymousClass001.A0L("COSE coordinates are the wrong size");
                                                            }
                                                            bArrA00 = AbstractC47425Mhv.A00(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), rku6.A05(), rku7.A05());
                                                        } else if (j2 == 1 && j3 == 6) {
                                                            O6K o6kA006 = A00(mBr2, -2L);
                                                            if (o6kA006 == null) {
                                                                throw AnonymousClass001.A0L("COSE key missing required fields");
                                                            }
                                                            RKU rku8 = ((MCA) O6K.A00(o6kA006, MCA.class)).A00;
                                                            if (rku8.A03() != 32) {
                                                                throw AnonymousClass001.A0L("COSE coordinates are the wrong size");
                                                            }
                                                            bArrA00 = AbstractC47425Mhv.A00(Base64.decode("MCowBQYDK2VwAyEA", 0), rku8.A05());
                                                        } else {
                                                            bArrA00 = null;
                                                        }
                                                        A01(rku5, "authenticatorData", jSONObjectA15);
                                                        jSONObjectA15.put("publicKeyAlgorithm", j);
                                                        if (bArrA00 != null) {
                                                            jSONObjectA15.put("publicKey", AbstractC44811L6q.A0m(bArrA00));
                                                        }
                                                    } else {
                                                        if (j2 == 2) {
                                                            j2 = 2;
                                                            o6kA00 = A00(mBr2, -1L);
                                                            if (o6kA00 != null) {
                                                            }
                                                        }
                                                        bArrA00 = null;
                                                        A01(rku5, "authenticatorData", jSONObjectA15);
                                                        jSONObjectA15.put("publicKeyAlgorithm", j);
                                                        if (bArrA00 != null) {
                                                        }
                                                    }
                                                } catch (C46687MLr e2) {
                                                    throw new IllegalArgumentException("COSE key ill-formed", e2);
                                                }
                                            } finally {
                                                try {
                                                    o64.close();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                        } catch (MF0 | C46687MLr e3) {
                                            throw new IllegalArgumentException("failed to parse COSE key", e3);
                                        }
                                    } catch (IllegalArgumentException e4) {
                                        throw new IllegalArgumentException("ill-formed authenticator data", e4);
                                    }
                                } catch (C46687MLr e5) {
                                    throw new IllegalArgumentException("authData value has wrong type", e5);
                                }
                            } finally {
                                try {
                                    o64.close();
                                } catch (IOException unused3) {
                                }
                            }
                        } catch (MF0 | C46687MLr e6) {
                            throw new IllegalArgumentException("failed to parse attestation object", e6);
                        }
                    } catch (JSONException e7) {
                        throw C18N.A0r("Error encoding AuthenticatorAttestationResponse to JSON object", e7);
                    }
                } else {
                    AuthenticatorErrorResponse authenticatorErrorResponse = this.A03;
                    z = false;
                    if (authenticatorErrorResponse != null) {
                        try {
                            jSONObjectA15 = AnonymousClass001.A15();
                            jSONObjectA15.put("code", authenticatorErrorResponse.A01.zzb);
                            String str2 = authenticatorErrorResponse.A02;
                            if (str2 != null) {
                                jSONObjectA15.put("message", str2);
                            }
                            str = "error";
                        } catch (JSONException e8) {
                            throw C18N.A0r("Error encoding AuthenticatorErrorResponse to JSON object", e8);
                        }
                    } else {
                        jSONObjectA15 = null;
                    }
                }
            }
            if (jSONObjectA15 != null) {
                jSONObjectA152.put(str, jSONObjectA15);
            }
            AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = this.A00;
            if (authenticationExtensionsClientOutputs == null) {
                if (z) {
                    objA00 = AnonymousClass001.A15();
                }
                return jSONObjectA152.toString();
            }
            objA00 = authenticationExtensionsClientOutputs.A00();
            jSONObjectA152.put("clientExtensionResults", objA00);
            return jSONObjectA152.toString();
        } catch (JSONException e9) {
            throw C18N.A0r("Error encoding PublicKeyCredential to JSON object", e9);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return AbstractC94814cG.A01(this.A05, publicKeyCredential.A05) && AbstractC94814cG.A01(this.A06, publicKeyCredential.A06) && AbstractC94814cG.A01(this.A04, publicKeyCredential.A04) && AbstractC94814cG.A01(this.A02, publicKeyCredential.A02) && AbstractC94814cG.A01(this.A01, publicKeyCredential.A01) && AbstractC94814cG.A01(this.A03, publicKeyCredential.A03) && AbstractC94814cG.A01(this.A00, publicKeyCredential.A00) && AbstractC94814cG.A01(this.A07, publicKeyCredential.A07);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A05, this.A06, this.A04, this.A01, this.A02, this.A03, this.A00, this.A07});
    }

    public final String toString() {
        byte[] bArrA1Z = AbstractC44814L6t.A1Z(this.A04);
        String str = this.A06;
        String str2 = this.A05;
        AuthenticatorAttestationResponse authenticatorAttestationResponse = this.A02;
        AuthenticatorAssertionResponse authenticatorAssertionResponse = this.A01;
        AuthenticatorErrorResponse authenticatorErrorResponse = this.A03;
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = this.A00;
        String str3 = this.A07;
        String strA00 = AbstractC37481ja.A00(bArrA1Z);
        String strValueOf = String.valueOf(authenticatorAttestationResponse);
        String strValueOf2 = String.valueOf(authenticatorAssertionResponse);
        String strValueOf3 = String.valueOf(authenticatorErrorResponse);
        String strValueOf4 = String.valueOf(authenticationExtensionsClientOutputs);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PublicKeyCredential{\n id='");
        sbA0k.append(str2);
        sbA0k.append("', \n type='");
        sbA0k.append(str);
        sbA0k.append("', \n rawId=");
        sbA0k.append(strA00);
        sbA0k.append(", \n registerResponse=");
        sbA0k.append(strValueOf);
        sbA0k.append(", \n signResponse=");
        sbA0k.append(strValueOf2);
        sbA0k.append(", \n errorResponse=");
        sbA0k.append(strValueOf3);
        sbA0k.append(", \n extensionsClientOutputs=");
        sbA0k.append(strValueOf4);
        sbA0k.append(", \n authenticatorAttachment='");
        sbA0k.append(str3);
        return AnonymousClass001.A0e("'}", sbA0k);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        O39.A01.A00.DNf();
        NC8.A0A.DNf();
        throw C0RU.createAndThrow();
    }
}
