package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* renamed from: X.0lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C18150lk {
    public final boolean A05(Context context, ThreadKey threadKey, String str, String str2) {
        String stringExtra;
        String strA1A;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(str, 2);
        boolean zA15 = threadKey.A15();
        boolean zA16 = threadKey.A16();
        if (!AbstractC18130li.A0Q(str)) {
            try {
                Uri uriA04 = C0C4.A04(str);
                if (uriA04 != null) {
                    String scheme = uriA04.getScheme();
                    String authority = uriA04.getAuthority();
                    if (scheme != null && authority != null && ((zA15 || zA16) && !A04(context, uriA04, zA15, zA16))) {
                        String scheme2 = uriA04.getScheme();
                        String strA04 = scheme2 != null ? C24750yX.A04(scheme2) : null;
                        if (strA04 != null && strA04.equals("fb-messenger-secure")) {
                            String[] strArr = {"omnipicker", "share", "settings"};
                            String authority2 = uriA04.getAuthority();
                            if (AbstractC061004r.A0I(authority2 != null ? C24750yX.A04(authority2) : null, strArr)) {
                                strA1A = "sensitiveNotMigratedToDFA";
                            }
                            A03(uriA04, str2, strA1A);
                            return true;
                        }
                        Intent intentA0D = AbstractC83583uP.A0D(context, str);
                        if (intentA0D != null && (stringExtra = intentA0D.getStringExtra("access_scope")) != null && !stringExtra.equals(EnumC83853uz.A04.toString())) {
                            strA1A = AbstractC10760Rg.A1A("nonPublicAccessScope,E2EE:", ",MetaAI:", zA15, zA16);
                            A03(uriA04, str2, strA1A);
                            return true;
                        }
                    }
                }
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
        }
        return false;
    }

    public static final void A03(Uri uri, String str, String str2) {
        C56332fO c56332fOA01 = A01(A00(C273518x.A00(16518)));
        if (C0JZ.A00(c56332fOA01)) {
            c56332fOA01.A0C("sanitized_url", AnonymousClass089.A00(new C0Ha().A03(uri, AnonymousClass089.A04)));
            c56332fOA01.A0C(Property.SYMBOL_Z_ORDER_SOURCE, AbstractC10760Rg.A0n("DeepLinkChecker;", str, str2, ';'));
            c56332fOA01.Beo();
        }
    }

    public static final InterfaceC12540aG A00(C273418w c273418w) {
        return (InterfaceC12540aG) c273418w.A0M();
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return C56332fO.A03(interfaceC12540aG);
    }

    public static final InterfaceC90234Iy A02(C273418w c273418w) {
        return (InterfaceC90234Iy) c273418w.A0M();
    }

    public static final boolean A04(Context context, Uri uri, boolean z, boolean z2) {
        C273418w c273418wA01 = C273318u.A01(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(A02(c273418wA01));
        InterfaceC90164Io interfaceC90164IoA07 = C1CO.A07();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z) {
            String strBGD = ((MobileConfigUnsafeContext) interfaceC90164IoA07).BGD(36888623702017835L);
            C24750yX.A0C(strBGD);
            if (!AbstractC18130li.A0Q(strBGD)) {
                List listA0M = AbstractC18130li.A0M(strBGD, new char[]{','}, 0);
                ArrayList arrayListA1S = AnonymousClass177.A1S(listA0M);
                Iterator it = listA0M.iterator();
                while (it.hasNext()) {
                    arrayListA1S.add(AbstractC18130li.A0A(AnonymousClass001.A0h(it)).toString());
                }
                linkedHashSet.addAll(arrayListA1S);
            }
        }
        if (z2) {
            String strBGD2 = ((MobileConfigUnsafeContext) interfaceC90164IoA07).BGD(36888623702214446L);
            C24750yX.A0C(strBGD2);
            if (!AbstractC18130li.A0Q(strBGD2)) {
                List listA0M2 = AbstractC18130li.A0M(strBGD2, new char[]{','}, 0);
                ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0M2);
                Iterator it2 = listA0M2.iterator();
                while (it2.hasNext()) {
                    arrayListA1S2.add(AbstractC18130li.A0A(AnonymousClass001.A0h(it2)).toString());
                }
                linkedHashSet.addAll(arrayListA1S2);
            }
        }
        if (linkedHashSet.isEmpty()) {
            return false;
        }
        String scheme = uri.getScheme();
        String strA04 = scheme != null ? C24750yX.A04(scheme) : null;
        String authority = uri.getAuthority();
        boolean zContains = linkedHashSet.contains(AbstractC10760Rg.A0k(strA04, "://", authority != null ? C24750yX.A04(authority) : null));
        linkedHashSet.size();
        return zContains;
    }
}
