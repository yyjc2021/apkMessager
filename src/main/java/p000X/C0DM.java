package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.build.BuildConstants;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0DM */
/* loaded from: classes.dex */
public final class C0DM {
    public static C0DM A04;
    public static final Date A05 = new Date(Build.TIME);
    public static final Pattern A06 = Pattern.compile("^([0-9]+)L$");
    public final String A00;
    public final String A01;
    public final boolean A02;
    public final Date A03;

    public static synchronized C0DM A00(Context context) {
        C0DM c0dm;
        c0dm = A04;
        if (c0dm == null) {
            c0dm = new C0DM(context);
            A04 = c0dm;
        }
        return c0dm;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0DM(Context context) throws PackageManager.NameNotFoundException {
        Date date;
        boolean zA03;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        Object obj;
        String strGroup;
        C0DN c0dnA01 = C071709r.A02.A01(context, context.getPackageName(), 128);
        PackageInfo packageInfo = c0dnA01.A01;
        String strValueOf = ConstantsKt.CAMERA_ID_BACK;
        String str = XplatRemoteAsset.UNKNOWN;
        if (packageInfo != null) {
            this.A01 = TextUtils.isEmpty(c0dnA01.A01.versionName) ? str : c0dnA01.A01.versionName;
            if (c0dnA01.A01.versionCode > 0) {
                strValueOf = String.valueOf(BuildConstants.A01());
            }
        } else {
            this.A01 = XplatRemoteAsset.UNKNOWN;
        }
        this.A00 = strValueOf;
        PackageInfo packageInfo2 = c0dnA01.A01;
        if (packageInfo2 == null || (applicationInfo = packageInfo2.applicationInfo) == null || (bundle = ((PackageItemInfo) applicationInfo).metaData) == null || (obj = bundle.get("com.facebook.build_time")) == null) {
            date = A05;
        } else {
            Matcher matcher = A06.matcher(obj.toString());
            if (matcher.matches() && (strGroup = matcher.group(1)) != null) {
                date = new Date(Long.parseLong(strGroup));
            }
        }
        date.toString();
        this.A03 = date;
        try {
            zA03 = C0DR.A03(context);
        } catch (SecurityException e) {
            if (e.getCause() == null || !AnonymousClass001.A1X(e.getCause())) {
                throw e;
            }
            zA03 = false;
        }
        this.A02 = zA03;
    }
}
