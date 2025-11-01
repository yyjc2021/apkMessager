package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NEX {
    public static MWM A00;
    public static final NEX A01 = new NEX();
    public static final C273418w A02 = AbstractC165607oQ.A0O();
    public static final C273418w A03 = C273318u.A00(67683);

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k) throws PackageManager.NameNotFoundException {
        C0M4 c0m4;
        Object objA02 = c44871L9k.A02(0);
        C24750yX.A0K(objA02, "null cannot be cast to non-null type kotlin.String");
        String str = (String) objA02;
        Object objA01 = c44871L9k.A01();
        C24750yX.A0K(objA01, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) objA01;
        C118825ig c118825ig = c36624HaZ.A03;
        if (c118825ig == null) {
            throw AnonymousClass001.A0O();
        }
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        String strA0i = AbstractC44811L6q.A0i(c44871L9k.A00, 3);
        InterfaceC44543KyP interfaceC44543KyPA00 = LDQ.A00(c44871L9k, 4);
        FbFragmentActivity fbFragmentActivityA0K = AbstractC44812L6r.A0K(context);
        if (fbFragmentActivityA0K != null) {
            LWG lwg = new LWG();
            MWM mwm = new MWM();
            mwm.A00 = context;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            A00 = mwm;
            fbFragmentActivityA0K.A5G(lwg);
            Intent intentA08 = AnonymousClass001.A08("android.intent.action.VIEW");
            C0M4 c0m42 = A02.A00;
            intentA08.setData(C0C4.A02(new C83953vD((C0NH) c0m42.get(), "SecureUriParser"), str));
            List<ResolveInfo> listQueryIntentActivities = fbFragmentActivityA0K.getPackageManager().queryIntentActivities(intentA08, 65600);
            C24750yX.A0C(listQueryIntentActivities);
            if ((listQueryIntentActivities instanceof Collection) && listQueryIntentActivities.isEmpty()) {
                str = str2;
                Intent intentA082 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA082.setData(C0C4.A02(new C83953vD((C0NH) c0m42.get(), "SecureUriParser"), str));
                if (strA0i != null) {
                }
                AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyPA00);
                c0m4 = A03.A00;
                if (((C111455Kn) c0m4.get()).A08()) {
                    ((C111455Kn) c0m4.get()).A06(context, strA0i);
                }
            } else {
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    ActivityInfo activityInfo = it.next().activityInfo;
                    if (C24750yX.areEqual(strA0i, activityInfo != null ? ((PackageItemInfo) activityInfo).packageName : null)) {
                        break;
                    }
                }
                str = str2;
                Intent intentA0822 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA0822.setData(C0C4.A02(new C83953vD((C0NH) c0m42.get(), "SecureUriParser"), str));
                if (strA0i != null) {
                    try {
                        fbFragmentActivityA0K.getPackageManager().getPackageInfo(strA0i, 0);
                        AbstractC10200Or.A07(fbFragmentActivityA0K, intentA0822, 0);
                        return null;
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
                AbstractC44810L6p.A1G(c36624HaZ, interfaceC44543KyPA00);
                c0m4 = A03.A00;
                if (((C111455Kn) c0m4.get()).A08() && ((C111455Kn) c0m4.get()).A09() && strA0i != null) {
                    ((C111455Kn) c0m4.get()).A06(context, strA0i);
                }
            }
        }
        return null;
    }
}
