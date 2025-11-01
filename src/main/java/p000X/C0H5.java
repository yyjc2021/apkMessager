package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Base64;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0H5 */
/* loaded from: classes.dex */
public final class C0H5 {
    public final int A00;
    public final String A01;
    public final String A02;
    public final List A03;
    public final List A04;
    public final List A05;
    public final int A06;

    public static C0H5 A02(Context context, String str, boolean z) {
        try {
            C24750yX.A0G(context, 0);
            C24750yX.A0G(str, 1);
            return A03(AbstractC08370Ex.A02(context, str, 134217728), new HashSet(), z);
        } catch (PackageManager.NameNotFoundException e) {
            throw new C16850jD(AbstractC10760Rg.A0Z("Unable to get packageInfo for package ", str), e);
        }
    }

    public static C0H5 A03(C07740Cb c07740Cb, Set set, boolean z) {
        C061204t c061204t;
        C0EG c0egA00 = c07740Cb.A00();
        if (c0egA00 == null) {
            throw new C0OR("Unable to construct AppIdentity -- signingInfo was null. Make sure you called getPackageInfo() with GET_SIGNATURES or GET_CERTIFICATES flag.");
        }
        List<Signature> list = c0egA00.A00;
        if (list.isEmpty()) {
            throw new C0OR("Unable to construct AppIdentity -- packageInfo does not have any signatures. Make sure you called getPackageInfo() with GET_SIGNATURES or GET_CERTIFICATES flag.");
        }
        ApplicationInfo applicationInfo = c07740Cb.A00;
        if (applicationInfo == null) {
            throw AnonymousClass001.A0V("Unable to construct AppIdentity -- package applicationInfo is null");
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        for (Signature signature : list) {
            byte[] byteArray = signature.toByteArray();
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(byteArray);
                String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                if (z) {
                    MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-1");
                    messageDigest2.update(byteArray);
                    String strEncodeToString2 = Base64.encodeToString(messageDigest2.digest(), 11);
                    c061204t = new C061204t();
                    c061204t.sha1Hash = strEncodeToString2;
                    if (strEncodeToString.length() != 43) {
                        throw AnonymousClass001.A0V("Invalid SHA256 key hash - should be 256-bit.");
                    }
                    c061204t.sha256Hash = strEncodeToString;
                } else {
                    c061204t = new C061204t(strEncodeToString);
                }
                arrayList.add(c061204t);
                arrayList2.add(signature);
            } catch (NoSuchAlgorithmException unused) {
                throw AnonymousClass001.A0V("Error obtaining SHA1/SHA256");
            }
        }
        set.add(c07740Cb.A02);
        int i = applicationInfo.uid;
        return new C0H5(c07740Cb.A03, null, new ArrayList(set), arrayList, arrayList2, i, applicationInfo.flags);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0H5 c0h5 = (C0H5) obj;
                if (this.A00 != c0h5.A00 || !this.A03.equals(c0h5.A03) || !C0FU.A00(this.A05, c0h5.A05) || !C0FU.A00(this.A02, c0h5.A02) || !C0FU.A00(this.A01, c0h5.A01) || !C0FU.A00(this.A04, c0h5.A04) || this.A06 != c0h5.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public C061204t A04() {
        List list = this.A05;
        if (list.isEmpty()) {
            return null;
        }
        return (C061204t) list.get(0);
    }

    public String A05() {
        List list = this.A03;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0P("Invalid AppIdentity object: no package names");
        }
        return (String) list.iterator().next();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A03, this.A05, this.A02, this.A01, Integer.valueOf(this.A06), this.A04});
    }

    public C0H5(String str, String str2, List list, List list2, List list3, int i, int i2) {
        this.A00 = i;
        this.A03 = Collections.unmodifiableList(list);
        this.A05 = list2;
        this.A02 = str;
        this.A01 = str2;
        this.A06 = i2;
        this.A04 = list3;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("At least one package name is required");
        }
    }

    public static C0H5 A00(Context context, int i) {
        try {
            String[] strArrA04 = AbstractC08370Ex.A04(context, i);
            String str = strArrA04[0];
            C24750yX.A0G(context, 0);
            C24750yX.A0G(str, 1);
            C07740Cb c07740CbA02 = AbstractC08370Ex.A02(context, str, 134217728);
            HashSet hashSet = new HashSet();
            hashSet.addAll(Arrays.asList(strArrA04));
            return A03(c07740CbA02, hashSet, false);
        } catch (PackageManager.NameNotFoundException e) {
            throw new C16850jD(AbstractC10760Rg.A0V("Unable to get packageInfo for uid ", i), e);
        }
    }

    public static C0H5 A01(Context context, int i, boolean z) {
        try {
            String str = AbstractC08370Ex.A04(context, i)[0];
            C24750yX.A0G(context, 0);
            C24750yX.A0G(str, 1);
            return A03(AbstractC08370Ex.A02(context, str, 134217728), new HashSet(), z);
        } catch (PackageManager.NameNotFoundException e) {
            throw new C16850jD(AbstractC10760Rg.A0V("Unable to get packageInfo for uid ", i), e);
        }
    }

    public String toString() {
        C061204t c061204tA04 = A04();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AppIdentity{uid=");
        sbA0k.append(this.A00);
        sbA0k.append(", packageNames=");
        sbA0k.append(this.A03);
        sbA0k.append(", sha2=");
        String str = StrictModeDI.empty;
        String string = StrictModeDI.empty;
        sbA0k.append(c061204tA04 == null ? StrictModeDI.empty : c061204tA04.sha256Hash);
        sbA0k.append(", version=");
        String str2 = this.A02;
        if (str2 == null) {
            str2 = StrictModeDI.empty;
        }
        sbA0k.append(str2);
        sbA0k.append(", domain=");
        String str3 = this.A01;
        if (str3 != null) {
            str = str3;
        }
        sbA0k.append(str);
        sbA0k.append(", flags=");
        sbA0k.append(this.A06);
        sbA0k.append(", rawCertificates=");
        List list = this.A04;
        if (!list.isEmpty()) {
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            int i = 0;
            while (i < list.size()) {
                Signature signature = (Signature) list.get(i);
                i++;
                sbA0k2.append(AbstractC10760Rg.A0i("Certificate #", "\n", i));
                sbA0k2.append(Base64.encodeToString(signature.toByteArray(), 0));
            }
            string = sbA0k2.toString();
        }
        sbA0k.append(string);
        return AnonymousClass001.A0f(sbA0k);
    }
}
