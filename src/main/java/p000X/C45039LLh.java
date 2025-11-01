package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import androidx.lifecycle.MutableLiveData;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.LLh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45039LLh extends MutableLiveData {
    public final /* synthetic */ NE0 A00;

    public C45039LLh(NE0 ne0) {
        this.A00 = ne0;
    }

    @Override // androidx.lifecycle.LiveData
    public void onActive() {
        Collection collectionEmptySet;
        int i;
        NE0 ne0 = this.A00;
        synchronized (ne0) {
            C0U1 c0u1 = NE0.A0B;
            IBinder iBinder = ne0.A01;
            if (ne0.A00 == null || iBinder == null) {
                ne0.A00 = new NRA(c0u1, ne0, 0);
                Context context = ne0.A02;
                PackageManager packageManager = context.getPackageManager();
                Intent intentA08 = AnonymousClass001.A08("org.chromium.intent.action.PAY");
                PackageManager packageManager2 = context.getPackageManager();
                List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intentA08, 128);
                C24750yX.A0C(listQueryIntentActivities);
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ResolveInfo next = it.next();
                    ActivityInfo activityInfo = next.activityInfo;
                    intentA08.setClassName(((PackageItemInfo) activityInfo).packageName, ((PackageItemInfo) activityInfo).name);
                    intentA08.setPackage(((PackageItemInfo) next.activityInfo).packageName);
                    if (intentA08.getPackage() != null) {
                        if (context.getPackageName().equals(intentA08.getPackage()) && C0DR.A05(context, intentA08.getPackage())) {
                            ActivityInfo activityInfo2 = next.activityInfo;
                            C24750yX.A0B(activityInfo2);
                            Bundle bundle = ((PackageItemInfo) activityInfo2).metaData;
                            if (bundle == null || (i = bundle.getInt("org.chromium.payment_method_names")) == 0) {
                                collectionEmptySet = Collections.emptySet();
                                C24750yX.A0C(collectionEmptySet);
                            } else {
                                try {
                                    String[] stringArray = packageManager2.getResourcesForApplication(((ComponentInfo) activityInfo2).applicationInfo).getStringArray(i);
                                    collectionEmptySet = C18N.A0y(AbstractC16250gj.A1H(Arrays.copyOf(stringArray, stringArray.length)));
                                } catch (PackageManager.NameNotFoundException unused) {
                                    collectionEmptySet = Collections.emptySet();
                                    C24750yX.A0C(collectionEmptySet);
                                }
                            }
                            if (!Collections.disjoint(ne0.A0A, collectionEmptySet)) {
                                Intent intentA082 = AnonymousClass001.A08("com.fbpay.w3c.FB_EXTENSIONS");
                                intentA082.setPackage(intentA08.getPackage());
                                List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intentA082, 128);
                                C24750yX.A0C(listQueryIntentServices);
                                Iterator<ResolveInfo> it2 = listQueryIntentServices.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    ServiceInfo serviceInfo = it2.next().serviceInfo;
                                    intentA082.setClassName(((PackageItemInfo) serviceInfo).packageName, ((PackageItemInfo) serviceInfo).name);
                                    if (intentA082.getPackage() != null) {
                                        if (context.getPackageName().equals(intentA082.getPackage()) && C0DR.A05(context, intentA082.getPackage())) {
                                            if (C18O.A0M().A0C(context, intentA082, ne0.A00, 1)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ne0.A00 = null;
                ne0.A01 = null;
            } else {
                c0u1.accept(iBinder);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void onInactive() {
        NE0 ne0 = this.A00;
        ServiceConnection serviceConnection = ne0.A00;
        Context context = ne0.A02;
        synchronized (ne0) {
            if (serviceConnection != null) {
                try {
                    context.unbindService(serviceConnection);
                } catch (IllegalArgumentException e) {
                    C18960nH.A0H("W3CClient", "Service is already unbound.", e);
                }
            }
        }
        ne0.A00 = null;
        ne0.A01 = null;
    }
}
