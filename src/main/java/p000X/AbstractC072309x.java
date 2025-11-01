package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.09x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC072309x {
    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a A[LOOP:1: B:31:0x0094->B:33:0x009a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, C0DN c0dn) {
        String strEncodeToString;
        boolean z;
        Iterator it;
        MessageDigest messageDigest;
        if ((c0dn.A02 == C0RG.A0Y || c0dn.A02 == C0RG.A0j) && c0dn.A01 != null) {
            Signature[] signatureArr = c0dn.A01.signatures;
            if (signatureArr == null || signatureArr.length != 1) {
                strEncodeToString = null;
            } else {
                byte[] byteArray = signatureArr[0].toByteArray();
                try {
                    try {
                        try {
                            messageDigest = MessageDigest.getInstance("SHA-256");
                        } catch (NoSuchAlgorithmException unused) {
                            strEncodeToString = null;
                        }
                    } catch (NoSuchAlgorithmException unused2) {
                        Class.forName("org.apache.harmony.security.fortress.Services").getMethod("setNeedRefresh", null).invoke(null, null);
                        messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(byteArray, 0, byteArray.length);
                        strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
                        z = !C0DM.A00(context).A02;
                        HashSet hashSet = new HashSet();
                        Set set = c07890Cs.A08;
                        if (!z) {
                        }
                        it = set.iterator();
                        while (it.hasNext()) {
                        }
                        c0dn.A02 = Collections.unmodifiableSet(hashSet).contains(strEncodeToString) ? C0RG.A15 : C0RG.A0u;
                    }
                } catch (Exception unused3) {
                    messageDigest = MessageDigest.getInstance("SHA-256");
                    messageDigest.update(byteArray, 0, byteArray.length);
                    strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                    C07890Cs c07890Cs2 = (C07890Cs) AbstractC07800Ch.A00;
                    z = !C0DM.A00(context).A02;
                    HashSet hashSet2 = new HashSet();
                    Set set2 = c07890Cs2.A08;
                    if (!z) {
                    }
                    it = set2.iterator();
                    while (it.hasNext()) {
                    }
                    c0dn.A02 = Collections.unmodifiableSet(hashSet2).contains(strEncodeToString) ? C0RG.A15 : C0RG.A0u;
                }
                messageDigest.update(byteArray, 0, byteArray.length);
                strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            }
            C07890Cs c07890Cs22 = (C07890Cs) AbstractC07800Ch.A00;
            z = !C0DM.A00(context).A02;
            HashSet hashSet22 = new HashSet();
            Set set22 = c07890Cs22.A08;
            if (!z) {
                Set set3 = C0Cj.A0e;
                C24750yX.A0G(set22, 0);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj : set22) {
                    C24750yX.A0G(obj, 0);
                    Object obj2 = (Collection) C0Cj.A0d.get(obj);
                    if (obj2 == null) {
                        obj2 = C0Cj.A0e;
                    }
                    linkedHashSet.addAll(obj2);
                }
                set22 = linkedHashSet;
            }
            it = set22.iterator();
            while (it.hasNext()) {
                hashSet22.add(((C061204t) it.next()).sha256Hash);
            }
            c0dn.A02 = Collections.unmodifiableSet(hashSet22).contains(strEncodeToString) ? C0RG.A15 : C0RG.A0u;
        }
    }

    public static boolean A01(Context context, C071709r c071709r, String str) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(context.getPackageName())) {
                C0DN c0dnA01 = c071709r.A01(context, str, 64);
                A00(context, c0dnA01);
                if (c0dnA01.A02 == C0RG.A15) {
                }
            }
            return true;
        }
        return false;
    }
}
