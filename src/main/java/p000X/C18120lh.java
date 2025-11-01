package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18120lh implements InterfaceC18240lt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0111  */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Object, java.lang.String] */
    @Override // p000X.InterfaceC18240lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AAL(Context context, String str, String str2) throws JSONException, IllegalAccessException, NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, C18380m9, IllegalArgumentException, InvocationTargetException {
        JSONArray jSONArray;
        String length;
        Signature signature;
        boolean z;
        String packageName = context.getPackageName();
        try {
            try {
                InputStream inputStreamOpen = context.createPackageContext(str, 0).getAssets().open("fbpermissions.json");
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            sbA0k.append(line);
                        }
                    }
                    bufferedReader.close();
                    if (sbA0k.length() == 0) {
                        throw AbstractC10760Rg.A02("Consumer app '", str, "' has an empty FbPermissions asset file");
                    }
                    JSONObject jSONObject = new JSONObject(sbA0k.toString());
                    if (!jSONObject.has(packageName)) {
                        throw AnonymousClass001.A0H(AbstractC10760Rg.A12("Consumer app '", str, "' is missing an entry for provider '", packageName, "'"));
                    }
                    JSONObject jSONObject2 = jSONObject.getJSONObject(packageName);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("permissions");
                    if (jSONArray2.length() == 0) {
                        throw new JSONException("Empty permissions list");
                    }
                    int i = 0;
                    for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                        hashSetA0x.add(jSONArray2.getString(i2));
                    }
                    if (jSONObject2.has("signatures")) {
                        jSONArray = jSONObject2.getJSONArray("signatures");
                    } else {
                        jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2.getJSONObject("signature"));
                    }
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    while (true) {
                        length = jSONArray.length();
                        if (i >= length) {
                            break;
                        }
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                        String string = jSONObject3.getString("algorithm");
                        String string2 = jSONObject3.getString("value");
                        C18250lu c18250lu = new C18250lu();
                        c18250lu.A00 = string;
                        c18250lu.A01 = string2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        hashSetA0x2.add(c18250lu);
                        i++;
                    }
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                    try {
                        length = str2;
                        String str3 = C0DR.A02(context, str).sha256Hash;
                        if (str3 == null || str3.isEmpty()) {
                            throw new C0FW(AbstractC10760Rg.A12("Empty developer key for package '", str, "' while verifying '", length, "'"));
                        }
                        try {
                            C24750yX.A0G(str, 1);
                            long longVersionCode = AbstractC08370Ex.A02(context, str, 0).A01.getLongVersionCode();
                            if (longVersionCode <= 0) {
                                throw new C0FW(AbstractC10760Rg.A12("Invalid version code for package '", str, "' while verifying '", length, "'"));
                            }
                            boolean z2 = false;
                            if (!hashSetA0x2.isEmpty() && !hashSetA0x.isEmpty()) {
                                Iterator it = hashSetA0x2.iterator();
                                while (it.hasNext()) {
                                    C18250lu c18250lu2 = (C18250lu) it.next();
                                    if (!TextUtils.isEmpty(c18250lu2.A00)) {
                                        z = true;
                                        if (TextUtils.isEmpty(c18250lu2.A01)) {
                                            z = false;
                                        }
                                    }
                                    z2 |= z;
                                }
                                if (z2) {
                                    try {
                                        String packageName2 = context.getPackageName();
                                        PublicKey publicKey = CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(C0DR.A00(C0DR.A01(context, packageName)).toByteArray())).getPublicKey();
                                        if (!hashSetA0x.contains(length)) {
                                            throw new C0FW(AbstractC10760Rg.A0k("Permission '", length, "' is not contained in the set of permissions granted"));
                                        }
                                        if (hashSetA0x2.isEmpty()) {
                                            throw new C0FW("Empty signature list in the grants");
                                        }
                                        try {
                                            String strA0W = AbstractC10760Rg.A0W("", longVersionCode);
                                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                            byteArrayOutputStream.write(-5);
                                            byteArrayOutputStream.write(0);
                                            TreeSet treeSet = new TreeSet(hashSetA0x);
                                            if (treeSet.size() > 255) {
                                                throw new C18380m9("Collection size (duplicates removed) cannot exceed 255");
                                            }
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Iterator it2 = treeSet.iterator();
                                            while (it2.hasNext()) {
                                                byte[] bytes = AnonymousClass001.A0h(it2).getBytes(AbstractC18350m5.A00);
                                                if (bytes.length > 255) {
                                                    throw new C18380m9("String size (UTF-8 encoded) cannot exceed 255");
                                                }
                                                arrayListA0t.add(bytes);
                                            }
                                            byteArrayOutputStream.write(1);
                                            byteArrayOutputStream.write(treeSet.size() & 255);
                                            Iterator it3 = arrayListA0t.iterator();
                                            while (it3.hasNext()) {
                                                byte[] bArr = (byte[]) it3.next();
                                                int length2 = bArr.length;
                                                byteArrayOutputStream.write(length2 & 255);
                                                byteArrayOutputStream.write(bArr, 0, length2);
                                            }
                                            Charset charset = AbstractC18350m5.A00;
                                            byte[] bytes2 = str.getBytes(charset);
                                            int length3 = bytes2.length;
                                            if (length3 > 255) {
                                                throw new C18380m9("String size (UTF-8 encoded) cannot exceed 255");
                                            }
                                            byteArrayOutputStream.write(2);
                                            byteArrayOutputStream.write(length3 & 255);
                                            byteArrayOutputStream.write(bytes2, 0, length3);
                                            byte[] bytes3 = strA0W.getBytes(charset);
                                            int length4 = bytes3.length;
                                            if (length4 > 255) {
                                                throw new C18380m9("String size (UTF-8 encoded) cannot exceed 255");
                                            }
                                            byteArrayOutputStream.write(3);
                                            byteArrayOutputStream.write(length4 & 255);
                                            byteArrayOutputStream.write(bytes3, 0, length4);
                                            byte[] bytes4 = str3.getBytes(charset);
                                            int length5 = bytes4.length;
                                            if (length5 > 255) {
                                                throw new C18380m9("String size (UTF-8 encoded) cannot exceed 255");
                                            }
                                            byteArrayOutputStream.write(4);
                                            byteArrayOutputStream.write(length5 & 255);
                                            byteArrayOutputStream.write(bytes4, 0, length5);
                                            byte[] bytes5 = packageName2.getBytes(charset);
                                            int length6 = bytes5.length;
                                            if (length6 > 255) {
                                                throw new C18380m9("String size (UTF-8 encoded) cannot exceed 255");
                                            }
                                            byteArrayOutputStream.write(5);
                                            byteArrayOutputStream.write(length6 & 255);
                                            byteArrayOutputStream.write(bytes5, 0, length6);
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            byteArray[1] = 5;
                                            Iterator it4 = hashSetA0x2.iterator();
                                            while (it4.hasNext()) {
                                                C18250lu c18250lu3 = (C18250lu) it4.next();
                                                byte[] bArrDecode = Base64.decode(c18250lu3.A01, 10);
                                                try {
                                                    signature = Signature.getInstance(c18250lu3.A00);
                                                    signature.initVerify(publicKey);
                                                    signature.update(byteArray);
                                                } catch (InvalidKeyException | NoSuchAlgorithmException | SignatureException unused) {
                                                }
                                                if (signature.verify(bArrDecode)) {
                                                    return;
                                                }
                                            }
                                            throw new C0FW(AbstractC10760Rg.A15("Permission '", length, "' is contained in the set of permissions, but is not specifically granted to '", str, "' by '", packageName2, "'"));
                                        } catch (C18380m9 e) {
                                            throw new C0FW("Unable to encode data for signature validation", e);
                                        }
                                    } catch (SecurityException e2) {
                                        throw new C0FW("Failed to get provider package signature", e2);
                                    } catch (CertificateException e3) {
                                        throw new C0FW("Unable to parse consumer package certificate", e3);
                                    }
                                }
                            }
                            throw new C0FW(AbstractC10760Rg.A12("Invalid signature or algorithm for package '", str, "' while verifying '", length, "'"));
                        } catch (PackageManager.NameNotFoundException | RuntimeException e4) {
                            throw new C0FW(AbstractC10760Rg.A12("Exception in getting version code for package '", str, "' while verifying '", length, "'"), e4);
                        }
                    } catch (SecurityException e5) {
                        throw new C0FW(AbstractC10760Rg.A12("Invalid developer key for package '", str, "' while verifying '", length, "'"), e5);
                    }
                } catch (Throwable th) {
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                throw new C0FW(AbstractC10760Rg.A0k("Failed to read FBPermission asset file from package '", str, "'"), e6);
            } catch (JSONException e7) {
            }
        } catch (PackageManager.NameNotFoundException e8) {
            throw new C0FW(AbstractC10760Rg.A0k("Cannot create package context for '", str, "'"), e8);
        }
    }
}
