package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.concurrent.Callable;

/* renamed from: X.OGr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class CallableC50209OGr implements Callable {
    public /* synthetic */ NRC A00;

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0154, code lost:
    
        if (r9 == 0) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0102 A[Catch: Exception -> 0x013e, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0137 A[Catch: Exception -> 0x013e, TRY_LEAVE, TryCatch #1 {Exception -> 0x013e, blocks: (B:16:0x002e, B:19:0x0041, B:28:0x005a, B:30:0x0060, B:35:0x0070, B:42:0x0089, B:43:0x0096, B:48:0x00a0, B:50:0x00a8, B:52:0x00b0, B:54:0x00b8, B:56:0x00c0, B:58:0x00c8, B:60:0x00d0, B:62:0x00d8, B:67:0x00e4, B:69:0x00ea, B:73:0x00f3, B:75:0x00f7, B:77:0x0102, B:79:0x0109, B:81:0x012f, B:82:0x0133, B:83:0x0137, B:39:0x0084, B:36:0x0079, B:20:0x004d, B:17:0x0037), top: B:121:0x002e }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        Bundle bundleA0G;
        int i;
        String strA0k;
        C48736NPk c48736NPk;
        PN9 pn9;
        int i2;
        boolean z;
        boolean z2;
        int i3;
        int iDOx;
        int i4;
        boolean z3;
        boolean z4;
        NRC nrc = this.A00;
        synchronized (nrc.A02) {
            if (nrc.A01) {
                return null;
            }
            if (TextUtils.isEmpty(null)) {
                bundleA0G = null;
            } else {
                bundleA0G = C18N.A0G();
                bundleA0G.putString("accountName", null);
            }
            int i5 = 3;
            try {
                c48736NPk = nrc.A03;
                C48736NPk.A03(c48736NPk);
                i2 = 22;
                int iDOx2 = 3;
                while (true) {
                    if (bundleA0G == null) {
                        try {
                            iDOx2 = c48736NPk.A0M.DOx(i2, "subs");
                        } catch (Exception e) {
                            e = e;
                            i5 = iDOx2;
                            NQ8.A0B("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                            if (e instanceof DeadObjectException) {
                                i = 101;
                            } else if (e instanceof RemoteException) {
                                i = 100;
                            } else {
                                i = 102;
                                if (!(e instanceof SecurityException)) {
                                    i = 42;
                                    String strA0X = AnonymousClass001.A0X(e);
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    strA0k = AbstractC10760Rg.A0k(strA0X, ": ", message);
                                    if (strA0k.length() > 70) {
                                        strA0k = strA0k.substring(0, 70);
                                    }
                                }
                                c48736NPk = nrc.A03;
                                c48736NPk.A0J = 0;
                                c48736NPk.A0M = null;
                            }
                            strA0k = null;
                            c48736NPk = nrc.A03;
                            c48736NPk.A0J = 0;
                            c48736NPk.A0M = null;
                        }
                    } else {
                        iDOx2 = c48736NPk.A0M.DNz(bundleA0G, "subs", i2);
                    }
                    if (iDOx2 == 0) {
                        NQ8.A09("BillingClient", AbstractC10760Rg.A0V("highestLevelSupportedForSubs: ", i2));
                        break;
                    }
                    i2--;
                    if (i2 < 3) {
                        i2 = 0;
                        break;
                    }
                }
                z = true;
            } catch (Exception e2) {
                e = e2;
            }
            if (i2 < 5) {
                z2 = false;
                if (i2 >= 3) {
                }
                c48736NPk.A07 = z2;
                if (i2 >= 3) {
                    NQ8.A09("BillingClient", "In-app billing API does not support subscription on this device.");
                    i = 9;
                } else {
                    i = 1;
                }
                i3 = 22;
                while (true) {
                    iDOx = bundleA0G != null ? c48736NPk.A0M.DOx(i3, "inapp") : c48736NPk.A0M.DNz(bundleA0G, "inapp", i3);
                    if (iDOx == 0) {
                        i3--;
                        if (i3 < 3) {
                            break;
                        }
                    } else {
                        c48736NPk.A00 = i3;
                        NQ8.A09("BillingClient", AbstractC10760Rg.A0V("mHighestLevelSupportedForInApp: ", i3));
                        break;
                    }
                }
                i4 = c48736NPk.A00;
                if (i4 < 22) {
                    z3 = false;
                    if (i4 >= 21) {
                    }
                    c48736NPk.A0I = z3;
                    c48736NPk.A0H = C18O.A1U(i4, 20);
                    c48736NPk.A0G = C18O.A1U(i4, 19);
                    c48736NPk.A0F = C18O.A1U(i4, 18);
                    c48736NPk.A0E = C18O.A1U(i4, 17);
                    c48736NPk.A0D = C18O.A1U(i4, 16);
                    c48736NPk.A0C = C18O.A1U(i4, 15);
                    c48736NPk.A0B = C18O.A1U(i4, 14);
                    if (i4 < 12) {
                        z4 = false;
                        if (i4 >= 10) {
                        }
                        c48736NPk.A0A = z4;
                        c48736NPk.A09 = C18O.A1U(i4, 9);
                        if (i4 < 8 && i4 < 6) {
                            z = false;
                        }
                        c48736NPk.A08 = z;
                        if (i4 < 3) {
                            NQ8.A0A("BillingClient", "In-app billing API version 3 is not supported on this device.");
                            i = 36;
                        }
                        if (iDOx != 0) {
                            c48736NPk.A0J = 2;
                            if (c48736NPk.A0L != null) {
                                MUj mUj = c48736NPk.A0L;
                                boolean z5 = c48736NPk.A0I;
                                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                                mUj.A05 = z5;
                                LHI lhi = mUj.A04;
                                Context context = mUj.A00;
                                lhi.A02(context, intentFilter2);
                                boolean z6 = mUj.A05;
                                LHI lhi2 = mUj.A03;
                                if (z6) {
                                    lhi2.A03(context, intentFilter);
                                } else {
                                    lhi2.A02(context, intentFilter);
                                }
                            }
                            C48736NPk.A07(c48736NPk, NH8.A01(6));
                            NRC.A00(AbstractC47632Mlb.A0D, nrc);
                            return null;
                        }
                        c48736NPk.A0J = 0;
                        c48736NPk.A0M = null;
                        strA0k = null;
                        NEj nEj = AbstractC47632Mlb.A03;
                        NH8 nh8 = NH8.$redex_init_class;
                        try {
                            C51917PMy c51917PMyA00 = PNA.A00();
                            c51917PMyA00.A08(nEj.A00);
                            c51917PMyA00.A0B(nEj.A01);
                            c51917PMyA00.A09(i);
                            if (strA0k != null) {
                                c51917PMyA00.A0A(strA0k);
                            }
                            C51915PMw c51915PMwA00 = PN9.A00();
                            c51915PMwA00.A09(c51917PMyA00);
                            c51915PMwA00.A08(6);
                            pn9 = (PN9) c51915PMwA00.A04();
                        } catch (Exception e3) {
                            NQ8.A0B("BillingLogger", "Unable to create logging payload", e3);
                            pn9 = null;
                        }
                        c48736NPk.A04.DNo(pn9, c48736NPk.A00);
                        NRC.A00(nEj, nrc);
                        return null;
                    }
                    z4 = true;
                    c48736NPk.A0A = z4;
                    c48736NPk.A09 = C18O.A1U(i4, 9);
                    if (i4 < 8) {
                        z = false;
                    }
                    c48736NPk.A08 = z;
                    if (i4 < 3) {
                    }
                    if (iDOx != 0) {
                    }
                }
                z3 = true;
                c48736NPk.A0I = z3;
                c48736NPk.A0H = C18O.A1U(i4, 20);
                c48736NPk.A0G = C18O.A1U(i4, 19);
                c48736NPk.A0F = C18O.A1U(i4, 18);
                c48736NPk.A0E = C18O.A1U(i4, 17);
                c48736NPk.A0D = C18O.A1U(i4, 16);
                c48736NPk.A0C = C18O.A1U(i4, 15);
                c48736NPk.A0B = C18O.A1U(i4, 14);
                if (i4 < 12) {
                }
                z4 = true;
                c48736NPk.A0A = z4;
                c48736NPk.A09 = C18O.A1U(i4, 9);
                if (i4 < 8) {
                }
                c48736NPk.A08 = z;
                if (i4 < 3) {
                }
                if (iDOx != 0) {
                }
            }
            z2 = true;
            c48736NPk.A07 = z2;
            if (i2 >= 3) {
            }
            i3 = 22;
            while (true) {
                if (bundleA0G != null) {
                }
                if (iDOx == 0) {
                }
            }
            i4 = c48736NPk.A00;
            if (i4 < 22) {
            }
            z3 = true;
            c48736NPk.A0I = z3;
            c48736NPk.A0H = C18O.A1U(i4, 20);
            c48736NPk.A0G = C18O.A1U(i4, 19);
            c48736NPk.A0F = C18O.A1U(i4, 18);
            c48736NPk.A0E = C18O.A1U(i4, 17);
            c48736NPk.A0D = C18O.A1U(i4, 16);
            c48736NPk.A0C = C18O.A1U(i4, 15);
            c48736NPk.A0B = C18O.A1U(i4, 14);
            if (i4 < 12) {
            }
            z4 = true;
            c48736NPk.A0A = z4;
            c48736NPk.A09 = C18O.A1U(i4, 9);
            if (i4 < 8) {
            }
            c48736NPk.A08 = z;
            if (i4 < 3) {
            }
            if (iDOx != 0) {
            }
        }
    }
}
