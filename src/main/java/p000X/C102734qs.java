package p000X;

import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Set;

/* renamed from: X.4qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102734qs {
    public final ComponentName A00;
    public final InterfaceC161307gu A01;

    static {
        C101804pE.A00("SystemJobInfoConverter");
    }

    public C102734qs(Context context, InterfaceC161307gu interfaceC161307gu) {
        this.A01 = interfaceC161307gu;
        this.A00 = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JobInfo A00(C101824pG c101824pG, int i) {
        int i2;
        long jMax;
        int i3;
        Set<C7ZX> set;
        String str;
        C101884pM c101884pM = c101824pG.A0B;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c101824pG.A0N);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c101824pG.A0L);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c101824pG.A06 != 0);
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i, this.A00).setRequiresCharging(c101884pM.A06);
        boolean z = c101884pM.A07;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z).setExtras(persistableBundle);
        NetworkRequest networkRequestBuild = (NetworkRequest) c101884pM.A02.A00;
        if (networkRequestBuild != null) {
            C24750yX.A0G(extras, 0);
        } else {
            Integer num = c101884pM.A03;
            if (Build.VERSION.SDK_INT < 30 || num != C0RG.A0j) {
                int iIntValue = num.intValue();
                if (iIntValue != 0) {
                    i2 = 2;
                    if (iIntValue == 1) {
                        i2 = 1;
                    } else if (iIntValue != 2) {
                        i2 = 4;
                        if (iIntValue == 3) {
                            i2 = 3;
                        } else if (iIntValue != 4) {
                            C101804pE.A01();
                            i2 = 1;
                        }
                    }
                    if (!z) {
                        extras.setBackoffCriteria(c101824pG.A03, c101824pG.A0F == C0RG.A01 ? 0 : 1);
                    }
                    jMax = Math.max(c101824pG.A00() - System.currentTimeMillis(), 0L);
                    i3 = Build.VERSION.SDK_INT;
                    if (i3 <= 28 || jMax > 0) {
                        extras.setMinimumLatency(jMax);
                    } else if (!c101824pG.A0K) {
                        extras.setImportantWhileForeground(true);
                    }
                    set = c101884pM.A04;
                    if (!set.isEmpty()) {
                        for (C7ZX c7zx : set) {
                            extras.addTriggerContentUri(new JobInfo.TriggerContentUri(c7zx.A00, c7zx.A01 ? 1 : 0));
                        }
                        extras.setTriggerContentUpdateDelay(c101884pM.A01);
                        extras.setTriggerContentMaxDelay(c101884pM.A00);
                    }
                    extras.setPersisted(false);
                    extras.setRequiresBatteryNotLow(c101884pM.A05);
                    extras.setRequiresStorageNotLow(c101884pM.A08);
                    boolean z2 = c101824pG.A02 > 0;
                    boolean z3 = jMax > 0;
                    if (i3 >= 31) {
                        if (c101824pG.A0K && !z2 && !z3) {
                            extras.setExpedited(true);
                        }
                        if (i3 >= 35 && (str = c101824pG.A0I) != null) {
                            extras.setTraceTag(str);
                        }
                    }
                    return extras.build();
                }
                i2 = 0;
                extras.setRequiredNetworkType(i2);
                if (!z) {
                }
                jMax = Math.max(c101824pG.A00() - System.currentTimeMillis(), 0L);
                i3 = Build.VERSION.SDK_INT;
                if (i3 <= 28) {
                    extras.setMinimumLatency(jMax);
                }
                set = c101884pM.A04;
                if (!set.isEmpty()) {
                }
                extras.setPersisted(false);
                extras.setRequiresBatteryNotLow(c101884pM.A05);
                extras.setRequiresStorageNotLow(c101884pM.A08);
                if (c101824pG.A02 > 0) {
                }
                if (jMax > 0) {
                }
                if (i3 >= 31) {
                }
                return extras.build();
            }
            networkRequestBuild = new NetworkRequest.Builder().addCapability(25).build();
        }
        extras.setRequiredNetwork(networkRequestBuild);
        if (!z) {
        }
        jMax = Math.max(c101824pG.A00() - System.currentTimeMillis(), 0L);
        i3 = Build.VERSION.SDK_INT;
        if (i3 <= 28) {
        }
        set = c101884pM.A04;
        if (!set.isEmpty()) {
        }
        extras.setPersisted(false);
        extras.setRequiresBatteryNotLow(c101884pM.A05);
        extras.setRequiresStorageNotLow(c101884pM.A08);
        if (c101824pG.A02 > 0) {
        }
        if (jMax > 0) {
        }
        if (i3 >= 31) {
        }
        return extras.build();
    }
}
