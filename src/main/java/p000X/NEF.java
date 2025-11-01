package p000X;

import android.content.Intent;
import android.net.Uri;
import android.os.Handler;

/* loaded from: classes9.dex */
public final class NEF {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A00(Intent intent) {
        Integer num;
        String stringExtra = intent != null ? intent.getStringExtra("BrowserLiteIntent.EXTRA_IS_WEBVIEW_HOT_INSTANCE_EXPERIMENT_TYPE") : null;
        Handler handler = NKV.A00;
        if (stringExtra != null) {
            switch (stringExtra.hashCode()) {
                case -1130324112:
                    if (!stringExtra.equals("instant_helium")) {
                        num = C0RG.A00;
                        break;
                    } else {
                        num = C0RG.A0C;
                        break;
                    }
                case 374351032:
                    if (stringExtra.equals("reload_helium")) {
                        num = C0RG.A01;
                        break;
                    }
                    break;
                case 830253703:
                    if (stringExtra.equals("instant_nves_v2")) {
                        num = C0RG.A0N;
                        break;
                    }
                    break;
            }
        }
        C24750yX.A0C(num);
        return num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0074, code lost:
    
        if (r2 == null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0072 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(Intent intent) {
        Intent intent2;
        String str;
        MUl mUl = NKV.A02;
        if (mUl == null) {
            mUl = null;
        }
        if (intent != null) {
            if (!intent.getBooleanExtra("BrowserLiteIntent.EXTRA_DISABLE_HOT_INSTANCE", false)) {
                Integer numA00 = A00(intent);
                Integer num = C0RG.A00;
                if (numA00 != num && (mUl == null || mUl.A01.A0X)) {
                    str = "eligibleForWebViewHotInstance find WebView is destroyed";
                } else if (A00(intent) != num) {
                    Integer numA002 = A00(intent);
                    Uri data = intent.getData();
                    boolean zA1N = AnonymousClass001.A1N(intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_SAOFF_HOT_INSTANCE_IGNORE_FBCLID", false) ? 1 : 0);
                    if (!intent.getBooleanExtra("BrowserLiteIntent.InstagramExtras.EXTRA_IS_BOOKMARK__SUMMARY", false) && numA002 != num) {
                        MUl mUl2 = NKV.A02;
                        Uri data2 = (mUl2 == null || (intent2 = mUl2.A00) == null) ? null : intent2.getData();
                        if (zA1N) {
                            if (data != null) {
                                boolean zEquals = data2 != null ? NKV.A00(data).equals(NKV.A00(data2)) : data.equals(data2);
                                if (zEquals) {
                                    if (NKV.A02 == null) {
                                        return true;
                                    }
                                }
                            }
                            if (data2 != null) {
                                return false;
                            }
                            if (NKV.A02 == null) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        str = "willReuseHotInstance returned false because intent is null";
        C18960nH.A0G("iab hot instance", str);
        return false;
    }
}
