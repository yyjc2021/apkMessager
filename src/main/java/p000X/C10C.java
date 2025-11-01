package p000X;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Base64;
import androidx.fragment.app.Fragment;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.10C */
/* loaded from: classes.dex */
public class C10C extends C10E {
    public final C0V8 A00;
    public final String A01;
    public final List A02;
    public final Set A03;

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        if (activity == null) {
            return false;
        }
        C15U c15uA03 = A03(activity, intent, this);
        C0V8 c0v8 = this.A00;
        Intent intentA0B = c0v8.A0B(activity, intent, this.A01);
        if (intentA0B == null) {
            return false;
        }
        Intent intentA01 = A01(activity, intentA0B, Integer.valueOf(i));
        A05(activity, intent, intentA01, this, c15uA03);
        activity.startActivityForResult(intentA01, i, A02(null, c0v8));
        return true;
    }

    public void A0I(Context context, Intent intent) {
        A0L(context, intent, null);
    }

    public static Intent A00(Context context, Intent intent, C10C c10c) {
        Intent intentA0B = c10c.A00.A0B(context, intent, c10c.A01);
        if (intentA0B != null) {
            return c10c.A01(context, intentA0B, null);
        }
        return null;
    }

    private Intent A01(Context context, Intent intent, Integer num) {
        if (context != null) {
            Set<InterfaceC18900n2> set = this.A03;
            if (!set.isEmpty()) {
                synchronized (set) {
                    for (InterfaceC18900n2 interfaceC18900n2 : set) {
                        if (interfaceC18900n2 != null && AbstractC061004r.A0G(C0QS.values()).contains(this.A00.A0D()) && interfaceC18900n2.BWm(intent)) {
                            if (num == null) {
                                interfaceC18900n2.A8u(context, intent);
                            } else {
                                interfaceC18900n2.A8v(context, intent);
                            }
                        }
                    }
                }
                return intent;
            }
        }
        return intent;
    }

    public static Bundle A02(Bundle bundle, C0V8 c0v8) {
        if (Build.VERSION.SDK_INT >= 34) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setShareIdentityEnabled(c0v8.A0K());
            Bundle bundle2 = activityOptionsMakeBasic.toBundle();
            if (bundle == null) {
                return bundle2;
            }
            bundle.putAll(bundle2);
        }
        return bundle;
    }

    public static C15U A03(Context context, Intent intent, C10C c10c) {
        C15U c15u;
        if (context != null) {
            List list = c10c.A02;
            if (!list.isEmpty()) {
                synchronized (C15U.class) {
                    if (TextUtils.isEmpty(intent.getStringExtra("MSF_INTENT_METADATA_ID"))) {
                        byte[] bArr = new byte[16];
                        new SecureRandom().nextBytes(bArr);
                        String strEncodeToString = Base64.encodeToString(bArr, 8);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String packageName = context.getPackageName();
                        intent.putExtra("MSF_INTENT_METADATA_ID", strEncodeToString);
                        intent.putExtra("MSF_INTENT_METADATA_LAUNCH_START_TIME", jCurrentTimeMillis);
                        intent.putExtra("MSF_INTENT_METADATA_ORIGIN_PACKAGE_NAME", packageName);
                        c15u = new C15U();
                    } else {
                        intent.getLongExtra("MSF_INTENT_METADATA_LAUNCH_START_TIME", -1L);
                        intent.getStringExtra("MSF_INTENT_METADATA_ORIGIN_PACKAGE_NAME");
                        c15u = new C15U();
                    }
                }
                new Intent(intent);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((InterfaceC14140d5) it.next()).D8D(intent, c10c.A00.A0D());
                    } catch (Exception unused) {
                    }
                }
                return c15u;
            }
        }
        return null;
    }

    public static void A05(Context context, Intent intent, Intent intent2, C10C c10c, C15U c15u) {
        C0QS c0qsA0D;
        if (context == null || c15u == null) {
            return;
        }
        List<InterfaceC14140d5> list = c10c.A02;
        if (list.isEmpty()) {
            return;
        }
        Intent intent3 = new Intent(intent);
        Intent intent4 = new Intent(intent2);
        for (InterfaceC14140d5 interfaceC14140d5 : list) {
            try {
                c0qsA0D = c10c.A00.A0D();
            } catch (Exception unused) {
            }
            if (interfaceC14140d5.D8D(intent3, c0qsA0D) || interfaceC14140d5.D8D(intent4, c0qsA0D)) {
                interfaceC14140d5.Boe(context, intent4, c0qsA0D);
            }
        }
    }

    @Override // p000X.C10E
    public /* bridge */ /* synthetic */ AbstractC10740Re A09(C0NP c0np, C0NW c0nw, AbstractC10790Rk abstractC10790Rk) {
        return new C071509p(c0nw.AXZ().A02(c0np, new C071009j(abstractC10790Rk, this), "google_photos_key"));
    }

    public C10C A0F(String str) {
        return new C10C(this.A00, str, this.A02, this.A03);
    }

    @Override // p000X.C10E
    /* renamed from: A0G */
    public C071509p A08(C0NP c0np, InterfaceC09510Lb interfaceC09510Lb, AbstractC10790Rk abstractC10790Rk) {
        return new C071509p(interfaceC09510Lb.registerForActivityResult(new C071009j(abstractC10790Rk, this), c0np));
    }

    public C10C(C0V8 c0v8, String str, List list, Set set) {
        this.A00 = c0v8;
        this.A03 = set;
        this.A02 = list;
        this.A01 = str;
    }

    public static void A04(Context context, Intent intent) {
        ComponentName componentNameStartForegroundService = context.startForegroundService(intent);
        Iterator it = AbstractC058102y.A00.iterator();
        while (it.hasNext()) {
            ((InterfaceC09750Ml) it.next()).DCD(componentNameStartForegroundService, intent);
        }
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        C15U c15uA03 = A03(context, intent, this);
        Intent intentA00 = A00(context, intent, this);
        if (intentA00 == null) {
            return false;
        }
        if (C10E.A07(context, intentA00)) {
            this.A00.A01.CqO("Warning: launching intent with a non-Activity Context requires FLAG_ACTIVITY_NEW_TASK, or the Android Runtime will throw a AndroidRuntimeException. Adding the flag to prevent a crash. This might lead to unexpected behavior with the back button. Please pass in an Activity Context.");
        }
        if (context != null && c15uA03 != null) {
            A05(context, intent, intentA00, this, c15uA03);
        }
        context.startActivity(intentA00, A02(null, this.A00));
        return true;
    }

    @Override // p000X.C10E
    public boolean A0C(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        C15U c15uA03 = A03(context, intent, this);
        Intent intentA0C = this.A00.A0C(context, intent, this.A01);
        if (intentA0C == null) {
            return false;
        }
        if (context != null && c15uA03 != null) {
            A05(context, intent, intentA0C, this, c15uA03);
        }
        return context.bindService(intentA0C, serviceConnection, i | 512);
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Context context = fragment.getContext();
        if (context == null) {
            return false;
        }
        C15U c15uA03 = A03(context, intent, this);
        C0V8 c0v8 = this.A00;
        Intent intentA0B = c0v8.A0B(context, intent, this.A01);
        if (intentA0B == null) {
            return false;
        }
        Intent intentA01 = A01(context, intentA0B, Integer.valueOf(i));
        A05(context, intent, intentA01, this, c15uA03);
        fragment.startActivityForResult(intentA01, i, A02(null, c0v8));
        return true;
    }

    public ComponentName A0E(Context context, Intent intent) {
        C15U c15uA03 = A03(context, intent, this);
        Intent intentA0C = this.A00.A0C(context, intent, this.A01);
        if (intentA0C == null) {
            return null;
        }
        A05(context, intent, intentA0C, this, c15uA03);
        return context.startService(intentA0C);
    }

    public void A0H(Context context, Intent intent) {
        C15U c15uA03 = A03(context, intent, this);
        Intent intentA0C = this.A00.A0C(context, intent, this.A01);
        if (intentA0C != null) {
            if (c15uA03 != null) {
                A05(context, intent, intentA0C, this, c15uA03);
            }
            A04(context, intentA0C);
        }
    }

    public void A0J(Context context, Intent intent) {
        C15U c15uA03 = A03(context, intent, this);
        Intent intentA0C = this.A00.A0C(context, intent, this.A01);
        if (intentA0C != null) {
            A05(context, intent, intentA0C, this, c15uA03);
            context.stopService(intentA0C);
        }
    }

    public void A0K(Context context, Intent intent, Bundle bundle) {
        C15U c15uA03 = A03(context, intent, this);
        C0V8 c0v8 = this.A00;
        Intent intentA0B = c0v8.A0B(context, intent, this.A01);
        if (intentA0B != null) {
            Intent intentA01 = A01(context, intentA0B, null);
            if (C10E.A07(context, intentA01)) {
                c0v8.A01.CqO("Warning: launching intent with a non-Activity Context requires FLAG_ACTIVITY_NEW_TASK, or the Android Runtime will throw a AndroidRuntimeException. Adding the flag to prevent a crash. This might lead to unexpected behavior with the back button. Please pass in an Activity Context.");
            }
            A05(context, intent, intentA01, this, c15uA03);
            context.startActivity(intentA01, A02(bundle, c0v8));
        }
    }

    public void A0L(Context context, Intent intent, String str) {
        if (intent.getPackage() == null && intent.getComponent() == null && intent.getSelector() == null) {
            StrictMode.noteSlowCall("Implicit intents using ScopedIntentLauncher queries all packages.");
        }
        C15U c15uA03 = A03(context, intent, this);
        C0V8 c0v8 = this.A00;
        List<Intent> listA0G = c0v8.A0G(context, intent, this.A01);
        if (listA0G.isEmpty()) {
            return;
        }
        for (Intent intent2 : listA0G) {
            if (context != null && c15uA03 != null) {
                A05(context, intent, intent2, this, c15uA03);
            }
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
                    broadcastOptionsMakeBasic.setShareIdentityEnabled(c0v8.A0K());
                    context.sendBroadcast(intent2, str, broadcastOptionsMakeBasic.toBundle());
                } else {
                    context.sendBroadcast(intent2, str);
                }
            } catch (RuntimeException e) {
                if (!AnonymousClass001.A1X(e)) {
                    throw e;
                }
            }
        }
    }
}
