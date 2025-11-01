package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* renamed from: X.0Mf */
/* loaded from: classes.dex */
public abstract class C0Mf extends AbstractC09270Ju {
    public abstract void A05(Context context, Intent intent, C0NL c0nl);

    /* JADX WARN: Removed duplicated region for block: B:81:0x004b A[EDGE_INSN: B:119:0x004b->B:81:0x004b BREAK  A[LOOP:1: B:103:0x00d7->B:106:0x00e6, LOOP_LABEL: LOOP:0: B:89:0x0096->B:120:0x0096]] */
    @Override // p000X.AbstractC09270Ju, android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int i;
        int i2;
        int iA01 = C0DX.A01(-619043177);
        C24750yX.A0G(context, 0);
        C24750yX.A0G(intent, 1);
        try {
            super.onReceive(context, intent);
            if (intent.getComponent() != null) {
                String action = intent.getAction();
                if (action == null) {
                    action = "";
                }
                if (action.length() != 0 || A04()) {
                    PackageManager packageManager = context.getPackageManager();
                    C24750yX.A0C(packageManager);
                    try {
                        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(new Intent(action), 64);
                        C24750yX.A0C(listQueryBroadcastReceivers);
                        loop0: for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                            ActivityInfo activityInfo = resolveInfo.activityInfo;
                            if (activityInfo != null && ((PackageItemInfo) activityInfo).packageName.equals(context.getPackageName())) {
                                String str = ((PackageItemInfo) resolveInfo.activityInfo).name;
                                ComponentName component = intent.getComponent();
                                if (str.equals(String.valueOf(component != null ? component.getClassName() : null))) {
                                    IntentFilter intentFilter = resolveInfo.filter;
                                    C24750yX.A0B(intentFilter);
                                    int iCountActions = intentFilter.countActions() - 1;
                                    if (iCountActions >= 0) {
                                        while (true) {
                                            String action2 = intentFilter.getAction(i2);
                                            C24750yX.A0C(action2);
                                            if (action2.compareTo(action) == 0) {
                                                break loop0;
                                            } else {
                                                i2 = i2 != iCountActions ? i2 + 1 : 0;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    } catch (RuntimeException unused) {
                    }
                    C0D7 c0d7 = C0D6.A00;
                    C24750yX.A0D(c0d7);
                    c0d7.A00(intent, AbstractC09270Ju.A00(context), null, "deny");
                    i = 2038865751;
                }
            } else if (A06(intent.getAction())) {
                A05(context, intent, this);
                C0D7 c0d72 = C0D6.A00;
                C24750yX.A0D(c0d72);
                c0d72.A00(intent, AbstractC09270Ju.A00(context), null, "allow");
                i = -2099207629;
            } else {
                C0D7 c0d73 = C0D6.A00;
                C24750yX.A0D(c0d73);
                c0d73.A00(intent, AbstractC09270Ju.A00(context), null, "deny");
                i = 1464439651;
            }
        } catch (SecurityException e) {
            C0D7 c0d74 = C0D6.A00;
            C24750yX.A0D(c0d74);
            c0d74.A00(intent, AbstractC09270Ju.A00(context), null, "deny");
            i = 17134509;
            if (e instanceof C0OR) {
                C0DX.A0D(-1462407272, iA01, intent);
                throw e;
            }
        }
        C0DX.A0D(i, iA01, intent);
    }

    @Override // p000X.AbstractC09270Ju
    public Object A03(String str) {
        return this;
    }

    public boolean A06(String str) {
        return true;
    }
}
