package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neo.threadviewbannerentrypoint.KidThreadBannerNotificationsManager;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.Date;
import redex.C$StoreFenceHelper;

/* renamed from: X.99F */
/* loaded from: classes5.dex */
public final class C99F extends C45I {

    /* renamed from: $t */
    public final int f653$t;
    public final Object A00;

    public C99F(Object obj, int i) {
        this.f653$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0050 A[Catch: all -> 0x0102, TryCatch #0 {, blocks: (B:70:0x003d, B:71:0x0041, B:73:0x0050, B:75:0x0058, B:76:0x0081, B:79:0x009a, B:80:0x009c), top: B:99:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0095  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        C201699he c201699he;
        LithoView lithoViewA04;
        switch (this.f653$t) {
            case 0:
                HT4 ht4 = (HT4) obj;
                if (ht4 == null || (ht4A0J = C18N.A0J(ht4, C99I.class, -686948965, -450932163)) == null) {
                    return;
                }
                ((C99D) this.A00).A00((EnumC168497uK) ht4A0J.A0h(EnumC168497uK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -225732006), (EnumC198269Yh) ht4A0J.A0h(EnumC198269Yh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 556233645), ht4A0J.getBooleanValue(1403835953), ht4A0J.getBooleanValue(1678550940));
                return;
            case 1:
                C201699he c201699he2 = (C201699he) obj;
                KidThreadBannerNotificationsManager kidThreadBannerNotificationsManager = (KidThreadBannerNotificationsManager) this.A00;
                Object obj2 = kidThreadBannerNotificationsManager.A0B;
                synchronized (obj2) {
                    kidThreadBannerNotificationsManager.A00 = c201699he2;
                }
                if (kidThreadBannerNotificationsManager.A02 != null) {
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString(AbstractC93724aA.A00(1269), kidThreadBannerNotificationsManager.A02.A17);
                    synchronized (obj2) {
                        String str = "";
                        String str2 = "";
                        if (c201699he2 != null) {
                            str = c201699he2.A03;
                            str2 = c201699he2.A04;
                            Date date = new Date(C18P.A0D(kidThreadBannerNotificationsManager.A08));
                            c201699he = kidThreadBannerNotificationsManager.A00;
                            if (c201699he == null) {
                                String str3 = c201699he.A00;
                                if (Platform.stringIsNullOrEmpty(str3)) {
                                    lithoViewA04 = null;
                                } else {
                                    Context context = kidThreadBannerNotificationsManager.A04;
                                    C24750yX.A0G(context, 1);
                                    C41681s6 c41681s6 = new C41681s6(context);
                                    C22765ArH c22765ArHA05 = C22766ArI.A05(c41681s6);
                                    c22765ArHA05.A2T(str3);
                                    c22765ArHA05.A2R(LightColorScheme.A00());
                                    lithoViewA04 = LithoView.A04(c41681s6, ComponentTree.A01(c22765ArHA05.A2N(), c41681s6).A00());
                                }
                                Uri uri = kidThreadBannerNotificationsManager.A06;
                                C201569hP c201569hP = new C201569hP();
                                c201569hP.A00 = uri;
                                c201569hP.A04 = str2;
                                c201569hP.A03 = str;
                                c201569hP.A05 = date;
                                c201569hP.A01 = bundleA0G;
                                c201569hP.A02 = lithoViewA04;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                kidThreadBannerNotificationsManager.A01 = c201569hP;
                            }
                        } else {
                            Date date2 = new Date(C18P.A0D(kidThreadBannerNotificationsManager.A08));
                            c201699he = kidThreadBannerNotificationsManager.A00;
                            if (c201699he == null) {
                            }
                        }
                    }
                    WeakReference weakReference = kidThreadBannerNotificationsManager.A03;
                    if (weakReference == null || weakReference.get() == null) {
                        return;
                    }
                    Bundle bundleA0G2 = C18N.A0G();
                    bundleA0G2.putSerializable(AbstractC76793hO.A00(81), EnumC136396aQ.A03);
                    ((ResultReceiver) kidThreadBannerNotificationsManager.A03.get()).send(100, bundleA0G2);
                    return;
                }
                return;
            default:
                C201389gz c201389gz = (C201389gz) obj;
                C24750yX.A0G(c201389gz, 0);
                C142516la.A01((C142516la) this.A00, c201389gz.A01, null);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f653$t) {
            case 0:
                break;
            case 1:
                ImmutableList immutableList = KidThreadBannerNotificationsManager.A0C;
                th.toString();
                break;
            default:
                C24750yX.A0G(th, 0);
                C142516la.A01((C142516la) this.A00, null, th);
                break;
        }
    }
}
