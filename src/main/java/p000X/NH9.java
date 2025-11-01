package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.Pair;
import android.webkit.URLUtil;
import com.facebook.common.dextricks.Constants;
import com.facebook.privacy.hpke.SodiumBasedHpke;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class NH9 {
    public static double A00(Integer num, double d, double d2) {
        return d2 + (d * AbstractC47018Mal.A00(num));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Pair A01(NG3 ng3) {
        String strA03;
        Uri uriA01;
        String authority;
        String str = ng3.A02.A05;
        if (str == null || str.length() == 0 || (uriA01 = NQ1.A01(str)) == null) {
            strA03 = "";
        } else {
            strA03 = C24750yX.A03(NQ1.A00(uriA01, new AnonymousClass154()));
            if (URLUtil.isHttpsUrl(strA03)) {
                Uri uriA012 = NQ1.A01(strA03);
                if (uriA012 == null) {
                    authority = "";
                } else {
                    authority = uriA012.getAuthority();
                    if (authority != null) {
                    }
                }
                if (authority.length() == 0) {
                }
            }
        }
        int length = strA03.length();
        C48710NLy c48710NLy = NBY.A01;
        if (length == 0) {
            C48710NLy.A01(c48710NLy, "Invalid url");
            return AbstractC36435HSq.A0e(false, "");
        }
        C48710NLy.A01(c48710NLy, "URL is validated");
        return AbstractC36435HSq.A0e(AnonymousClass001.A0K(), AbstractC44811L6q.A0U(AbstractC93734aB.A0F(strA03).buildUpon().clearQuery()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0203 A[Catch: Exception -> 0x0217, Exception -> 0x05a6, TryCatch #0 {Exception -> 0x0217, blocks: (B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e), top: B:392:0x01e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x020e A[Catch: Exception -> 0x0217, Exception -> 0x05a6, TRY_LEAVE, TryCatch #0 {Exception -> 0x0217, blocks: (B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e), top: B:392:0x01e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x022b A[Catch: Exception -> 0x05a6, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0436 A[Catch: Exception -> 0x05a6, LOOP:1: B:365:0x0434->B:366:0x0436, LOOP_END, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0453 A[Catch: Exception -> 0x05a6, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0455 A[Catch: Exception -> 0x05a6, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x04e2 A[Catch: Exception -> 0x05a6, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0510 A[Catch: Exception -> 0x05a6, TryCatch #1 {Exception -> 0x05a6, blocks: (B:382:0x0541, B:245:0x010f, B:246:0x0122, B:248:0x012a, B:255:0x0151, B:257:0x0156, B:259:0x015a, B:264:0x0167, B:266:0x017b, B:268:0x0183, B:270:0x018c, B:271:0x0190, B:274:0x01a0, B:276:0x01b4, B:278:0x01c0, B:280:0x01cc, B:284:0x01e2, B:286:0x0203, B:287:0x0205, B:288:0x020e, B:289:0x0217, B:291:0x022b, B:294:0x023b, B:296:0x024e, B:299:0x0295, B:301:0x029d, B:304:0x02a7, B:306:0x02b3, B:308:0x02ca, B:310:0x02d0, B:312:0x02dd, B:321:0x0321, B:326:0x032c, B:328:0x035d, B:330:0x036b, B:332:0x0374, B:335:0x037d, B:337:0x038d, B:339:0x0395, B:341:0x039e, B:344:0x03a8, B:347:0x03bf, B:352:0x03f3, B:362:0x0418, B:363:0x041e, B:364:0x0422, B:366:0x0436, B:367:0x0441, B:369:0x0453, B:371:0x045a, B:372:0x04dc, B:374:0x04e2, B:376:0x04f6, B:378:0x04fc, B:380:0x0510, B:381:0x0514, B:370:0x0455, B:361:0x0413, B:359:0x0408, B:313:0x02ff, B:314:0x0303, B:316:0x0309, B:318:0x0317), top: B:394:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:383:0x05a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(Context context, NG3 ng3, boolean z) {
        String strA03;
        String strA032;
        NGo nGo;
        int i;
        int i2;
        String path;
        int i3;
        boolean zA0V;
        String path2;
        int iIntValue;
        double d;
        Double dValueOf;
        Double dValueOf2;
        Iterator itA12;
        String string;
        Pair pairA01 = A01(ng3);
        if (AnonymousClass001.A1U(pairA01.first)) {
            HashMap mapA0w = AnonymousClass001.A0w();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            OZ6 oz6 = ng3.A01;
            String strAZI = oz6.AZI();
            if (strAZI.length() > 0) {
                NGo nGo2 = new NGo();
                nGo2.A05(strAZI, ng3.A02.A03);
                NGo.A00(nGo2, oz6.Agf());
                long jAZJ = oz6.AZJ();
                StringBuilder sb = nGo2.A00;
                AbstractC44811L6q.A1S(sb, "Max-Age");
                sb.append(jAZJ);
                sb.append(";");
                strA03 = C24750yX.A03(nGo2.A00);
            } else {
                strA03 = "";
            }
            if (strA03.length() > 0) {
                arrayListA0t.add(strA03);
            }
            OZ6 oz62 = ng3.A01;
            boolean zBUx = oz62.BUx();
            String strAWx = oz62.AWx();
            boolean zA1T = C18O.A1T(strAWx.length());
            C48007Mry c48007Mry = ng3.A00;
            String str = c48007Mry.A02;
            if (str != null && str.length() != 0 && (zA1T && true)) {
                if (!z && zBUx) {
                    nGo = new NGo();
                    nGo.A05(strAWx, str);
                    nGo.A04(oz62.Agf());
                    nGo.A01();
                    nGo.A02();
                    StringBuilder sb2 = nGo.A00;
                    sb2.append("HttpOnly");
                    sb2.append(";");
                }
                strA032 = C24750yX.A03(nGo.A00);
                if (strA032.length() > 0) {
                }
                mapA0w.put(pairA01.second, arrayListA0t);
                NBY.A01.A05("For url %s, setting bwi cookies- %s", pairA01.second, mapA0w.toString());
                AbstractC48728NNx.A03(context, mapA0w, true);
            }
            if (!z) {
                strA032 = "";
                if (strA032.length() > 0) {
                    arrayListA0t.add(strA032);
                    OZ6 oz63 = ng3.A01;
                    if (oz63.BDz()) {
                        String strBC5 = oz63.BC5();
                        String strBC4 = oz63.BC4();
                        long jBC6 = oz63.BC6();
                        String str2 = ng3.A04;
                        String str3 = str2;
                        if (str2 == null) {
                            str3 = "";
                        }
                        String str4 = ng3.A03;
                        String str5 = ng3.A05;
                        String strA0b = "";
                        int iA04 = AbstractC93754aD.A04(strBC5, str3, 1);
                        if (context != null) {
                            try {
                                Integer num = C0RG.A00;
                                boolean z2 = false;
                                String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su"};
                                int i4 = 0;
                                while (true) {
                                    if (AnonymousClass001.A1V(strArr[i4])) {
                                        break;
                                    }
                                    i4++;
                                    if (i4 >= 4) {
                                        Process processExec = null;
                                        try {
                                            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
                                            if (AbstractC44812L6r.A0y(processExec.getInputStream()).readLine() != null) {
                                                z2 = true;
                                            }
                                        } catch (Throwable unused) {
                                            if (processExec != null) {
                                            }
                                            mapA0w.put(pairA01.second, arrayListA0t);
                                            NBY.A01.A05("For url %s, setting bwi cookies- %s", pairA01.second, mapA0w.toString());
                                            AbstractC48728NNx.A03(context, mapA0w, true);
                                        }
                                        processExec.destroy();
                                        if (!z2) {
                                            String str6 = Build.TAGS;
                                            if (str6 == null || !AbstractC18130li.A0V(str6, "test-keys", false)) {
                                                i = 0;
                                            }
                                        }
                                    }
                                }
                                i = 1;
                                if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(context.getFilesDir().getPath(), "/.magisk")) || AnonymousClass001.A1V("/magisk")) {
                                    i2 = 1;
                                    path = context.getFilesDir().getPath();
                                    if (!AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path, "/de.robv.android.xposed.installer")) || AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path, "/com.mf.xposed.installer")) || AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path, "/io.edxposed.manager"))) {
                                        i3 = 1;
                                        zA0V = false;
                                        try {
                                            InputStream inputStream = new ProcessBuilder("cat", "/proc/self/maps").start().getInputStream();
                                            C24750yX.A0C(inputStream);
                                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, AnonymousClass062.A05);
                                            zA0V = AbstractC18130li.A0V(AnonymousClass063.A00(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED)), "libc.so", false);
                                        } catch (Exception unused2) {
                                        }
                                        path2 = context.getFilesDir().getPath();
                                        if (!AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path2, "/com.dobbyhooker"))) {
                                            int i5 = AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path2, "/com.shizuku.riru.dobby")) ? 1 : 0;
                                            boolean zA1S = AbstractC93754aD.A1S((((System.currentTimeMillis() - Build.TIME) / 86400000) > 7L ? 1 : (((System.currentTimeMillis() - Build.TIME) / 86400000) == 7L ? 0 : -1)));
                                            double dA00 = A00(num, i, 0.0d * AbstractC47018Mal.A00(C0RG.A0u));
                                            Integer num2 = C0RG.A0C;
                                            double dA002 = A00(C0RG.A03, i3, A00(num2, i2, dA00));
                                            double d2 = zA0V ? 1.0d : 0.0d;
                                            Integer num3 = C0RG.A01;
                                            double dA003 = A00(num3, d2, dA002);
                                            Integer num4 = C0RG.A0N;
                                            double dA004 = A00(C0RG.A06, zA1S ? 1.0d : 0.0d, A00(num4, i5, dA003)) + 0.0d;
                                            if (dA004 > 0.0d) {
                                                num = num4;
                                            }
                                            if (!AnonymousClass001.A1V("/system/dualboot")) {
                                                int i6 = AnonymousClass001.A1V("/system/dual") ? 1 : 0;
                                                boolean zA1S2 = AbstractC93754aD.A1S((SystemClock.elapsedRealtime() > LocationComponentOptions.STALE_STATE_DELAY_MS ? 1 : (SystemClock.elapsedRealtime() == LocationComponentOptions.STALE_STATE_DELAY_MS ? 0 : -1)));
                                                String packageName = context.getPackageName();
                                                C24750yX.A0C(packageName);
                                                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = AbstractC165637oT.A0C(context).getRunningAppProcesses();
                                                C24750yX.A0F(runningAppProcesses);
                                                int i7 = 0;
                                                if (!(runningAppProcesses instanceof Collection) || !runningAppProcesses.isEmpty()) {
                                                    Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            break;
                                                        }
                                                        ActivityManager.RunningAppProcessInfo next = it.next();
                                                        if (C24750yX.areEqual(next.processName, packageName) && next.pid != Process.myPid()) {
                                                            i7 = 1;
                                                            break;
                                                        }
                                                    }
                                                }
                                                boolean zA1Z = ECH.A1Z((SystemClock.elapsedRealtime() > 3600000L ? 1 : (SystemClock.elapsedRealtime() == 3600000L ? 0 : -1)));
                                                double dA005 = dA004 + A00(C0RG.A07, zA1Z ? 1.0d : 0.0d, A00(C0RG.A0j, i7, A00(C0RG.A04, zA1S2 ? 1.0d : 0.0d, i6 * AbstractC47018Mal.A00(C0RG.A0Y))));
                                                if (num == num && dA005 > 0.0d) {
                                                    num = num2;
                                                }
                                                boolean zAreEqual = C24750yX.areEqual(Settings.Secure.getString(context.getContentResolver(), "mock_location"), ConstantsKt.CAMERA_ID_BACK);
                                                StatFs statFs = new StatFs(Environment.getDataDirectory().getCanonicalPath());
                                                boolean zA1S3 = AbstractC93754aD.A1S(((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) > 2147483648L ? 1 : ((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) == 2147483648L ? 0 : -1)));
                                                String str7 = Build.FINGERPRINT;
                                                C24750yX.A0F(str7);
                                                int i8 = (AbstractC18130li.A0V(str7, "generic", false) || AbstractC18130li.A0V(str7, "vbox", false) || AbstractC18130li.A0V(str7, "emulator", false)) ? 1 : 0;
                                                String str8 = Build.MODEL;
                                                String str9 = Build.BRAND;
                                                C24750yX.A0F(str8);
                                                int i9 = 0;
                                                if (AbstractC18130li.A0V(str8, "Emulator", false) || AbstractC18130li.A0V(str8, "Android SDK", false)) {
                                                    i9 = 1;
                                                    Object systemService = context.getSystemService("phone");
                                                    C24750yX.A0K(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                                                    int i10 = ((TelephonyManager) systemService).getSimState() != 1 ? 0 : 1;
                                                    double dA006 = dA005 + A00(C0RG.A1O, i10, A00(C0RG.A02, i9, A00(C0RG.A1G, i8, A00(C0RG.A05, zA1S3 ? 1.0d : 0.0d, (zAreEqual ? 1.0d : 0.0d) * AbstractC47018Mal.A00(C0RG.A15)))));
                                                    if (num == num && dA006 > 0.0d) {
                                                        num = num3;
                                                    }
                                                    iIntValue = num.intValue();
                                                    double d3 = 2.5d;
                                                    if (iIntValue == 0) {
                                                        d = 5.0d;
                                                        if (iIntValue != 1) {
                                                            d3 = 7.5d;
                                                            if (iIntValue != iA04) {
                                                                dValueOf = Double.valueOf(7.5d);
                                                                d3 = 10.0d;
                                                            }
                                                            dValueOf2 = Double.valueOf(d3);
                                                            double dDoubleValue = dValueOf.doubleValue();
                                                            double dDoubleValue2 = dValueOf2.doubleValue();
                                                            double dA007 = 0.0d;
                                                            for (Integer num5 : C0RG.A00(16)) {
                                                                dA007 += AbstractC47018Mal.A00(num5);
                                                            }
                                                            double d4 = dDoubleValue + ((dA006 / dA007) * 10.0d);
                                                            int iCeil = d4 % 1.0d >= 0.5d ? (int) d4 : (int) Math.ceil(d4);
                                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                                            itA12 = AnonymousClass001.A12(C05A.A0D(C18O.A0y("isDebugMode", 0), C18O.A0y("isDeviceRooted", i), C18O.A0y("isMagiskInstalled", i2), C18O.A0y("isXposedInstalled", i3), C18O.A0y("isHooked", zA0V ? 1 : 0), C18O.A0y("isDobbyInlineHookActive", i5), C18O.A0y("isRomFlashedRecently", zA1S ? 1 : 0), C18O.A0y("isMultipleOS", i6), C18O.A0y("isBootTimeTooShort", zA1S2 ? 1 : 0), C18O.A0y("isMultipleInstancesOfApp", i7), C18O.A0y("isDeviceRebootedRecently", zA1Z ? 1 : 0), C18O.A0y("isGpsModified", zAreEqual ? 1 : 0), C18O.A0y("isLowStorage", zA1S3 ? 1 : 0), C18O.A0y("isCloudPhone", i8), C18O.A0y("isEmulator", i9), C18O.A0y("isSimNotReady", i10)));
                                                            while (itA12.hasNext()) {
                                                                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                                                Object key = entryA13.getKey();
                                                                int iA01 = AnonymousClass001.A01(entryA13.getValue());
                                                                if (iA01 == 1) {
                                                                    AbstractC44810L6p.A1M(key, mapA0w2, iA01);
                                                                }
                                                            }
                                                            mapA0w2.put("riskScore", String.valueOf(d4));
                                                            AbstractC44810L6p.A1M("roundedScore", mapA0w2, iCeil);
                                                            NOT.A00().A08("IAB_COOKIES_SET", str5, mapA0w2, str4 == null ? Long.parseLong(str4) : 0L);
                                                            int iMin = Math.min((int) dDoubleValue2, iCeil);
                                                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                                            long jA06 = AnonymousClass001.A06();
                                                            jSONObjectA15.put("score", iMin);
                                                            jSONObjectA15.put("external_id", str3);
                                                            jSONObjectA15.put("timestamp", jA06);
                                                            string = jSONObjectA15.toString();
                                                        } else {
                                                            dValueOf = Double.valueOf(2.5d);
                                                            dValueOf2 = Double.valueOf(5.0d);
                                                            double dDoubleValue3 = dValueOf.doubleValue();
                                                            double dDoubleValue22 = dValueOf2.doubleValue();
                                                            double dA0072 = 0.0d;
                                                            while (i < r5) {
                                                            }
                                                            double d42 = dDoubleValue3 + ((dA006 / dA0072) * 10.0d);
                                                            if (d42 % 1.0d >= 0.5d) {
                                                            }
                                                            HashMap mapA0w22 = AnonymousClass001.A0w();
                                                            itA12 = AnonymousClass001.A12(C05A.A0D(C18O.A0y("isDebugMode", 0), C18O.A0y("isDeviceRooted", i), C18O.A0y("isMagiskInstalled", i2), C18O.A0y("isXposedInstalled", i3), C18O.A0y("isHooked", zA0V ? 1 : 0), C18O.A0y("isDobbyInlineHookActive", i5), C18O.A0y("isRomFlashedRecently", zA1S ? 1 : 0), C18O.A0y("isMultipleOS", i6), C18O.A0y("isBootTimeTooShort", zA1S2 ? 1 : 0), C18O.A0y("isMultipleInstancesOfApp", i7), C18O.A0y("isDeviceRebootedRecently", zA1Z ? 1 : 0), C18O.A0y("isGpsModified", zAreEqual ? 1 : 0), C18O.A0y("isLowStorage", zA1S3 ? 1 : 0), C18O.A0y("isCloudPhone", i8), C18O.A0y("isEmulator", i9), C18O.A0y("isSimNotReady", i10)));
                                                            while (itA12.hasNext()) {
                                                            }
                                                            mapA0w22.put("riskScore", String.valueOf(d42));
                                                            AbstractC44810L6p.A1M("roundedScore", mapA0w22, iCeil);
                                                            NOT.A00().A08("IAB_COOKIES_SET", str5, mapA0w22, str4 == null ? Long.parseLong(str4) : 0L);
                                                            int iMin2 = Math.min((int) dDoubleValue22, iCeil);
                                                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                                                            long jA062 = AnonymousClass001.A06();
                                                            jSONObjectA152.put("score", iMin2);
                                                            jSONObjectA152.put("external_id", str3);
                                                            jSONObjectA152.put("timestamp", jA062);
                                                            string = jSONObjectA152.toString();
                                                        }
                                                    } else {
                                                        d = 0.0d;
                                                    }
                                                    dValueOf = Double.valueOf(d);
                                                    dValueOf2 = Double.valueOf(d3);
                                                    double dDoubleValue32 = dValueOf.doubleValue();
                                                    double dDoubleValue222 = dValueOf2.doubleValue();
                                                    double dA00722 = 0.0d;
                                                    while (i < r5) {
                                                    }
                                                    double d422 = dDoubleValue32 + ((dA006 / dA00722) * 10.0d);
                                                    if (d422 % 1.0d >= 0.5d) {
                                                    }
                                                    HashMap mapA0w222 = AnonymousClass001.A0w();
                                                    itA12 = AnonymousClass001.A12(C05A.A0D(C18O.A0y("isDebugMode", 0), C18O.A0y("isDeviceRooted", i), C18O.A0y("isMagiskInstalled", i2), C18O.A0y("isXposedInstalled", i3), C18O.A0y("isHooked", zA0V ? 1 : 0), C18O.A0y("isDobbyInlineHookActive", i5), C18O.A0y("isRomFlashedRecently", zA1S ? 1 : 0), C18O.A0y("isMultipleOS", i6), C18O.A0y("isBootTimeTooShort", zA1S2 ? 1 : 0), C18O.A0y("isMultipleInstancesOfApp", i7), C18O.A0y("isDeviceRebootedRecently", zA1Z ? 1 : 0), C18O.A0y("isGpsModified", zAreEqual ? 1 : 0), C18O.A0y("isLowStorage", zA1S3 ? 1 : 0), C18O.A0y("isCloudPhone", i8), C18O.A0y("isEmulator", i9), C18O.A0y("isSimNotReady", i10)));
                                                    while (itA12.hasNext()) {
                                                    }
                                                    mapA0w222.put("riskScore", String.valueOf(d422));
                                                    AbstractC44810L6p.A1M("roundedScore", mapA0w222, iCeil);
                                                    NOT.A00().A08("IAB_COOKIES_SET", str5, mapA0w222, str4 == null ? Long.parseLong(str4) : 0L);
                                                    int iMin22 = Math.min((int) dDoubleValue222, iCeil);
                                                    JSONObject jSONObjectA1522 = AnonymousClass001.A15();
                                                    long jA0622 = AnonymousClass001.A06();
                                                    jSONObjectA1522.put("score", iMin22);
                                                    jSONObjectA1522.put("external_id", str3);
                                                    jSONObjectA1522.put("timestamp", jA0622);
                                                    string = jSONObjectA1522.toString();
                                                } else {
                                                    C24750yX.A0F(str7);
                                                    if (!AbstractC18130li.A0V(str7, "generic", false)) {
                                                        C24750yX.A0F(str9);
                                                        if (AbstractC18130li.A0V(str9, "generic", false)) {
                                                        }
                                                        Object systemService2 = context.getSystemService("phone");
                                                        C24750yX.A0K(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                                                        if (((TelephonyManager) systemService2).getSimState() != 1) {
                                                        }
                                                        double dA0062 = dA005 + A00(C0RG.A1O, i10, A00(C0RG.A02, i9, A00(C0RG.A1G, i8, A00(C0RG.A05, zA1S3 ? 1.0d : 0.0d, (zAreEqual ? 1.0d : 0.0d) * AbstractC47018Mal.A00(C0RG.A15)))));
                                                        if (num == num) {
                                                            num = num3;
                                                        }
                                                        iIntValue = num.intValue();
                                                        double d32 = 2.5d;
                                                        if (iIntValue == 0) {
                                                        }
                                                        dValueOf = Double.valueOf(d);
                                                        dValueOf2 = Double.valueOf(d32);
                                                        double dDoubleValue322 = dValueOf.doubleValue();
                                                        double dDoubleValue2222 = dValueOf2.doubleValue();
                                                        double dA007222 = 0.0d;
                                                        while (i < r5) {
                                                        }
                                                        double d4222 = dDoubleValue322 + ((dA0062 / dA007222) * 10.0d);
                                                        if (d4222 % 1.0d >= 0.5d) {
                                                        }
                                                        HashMap mapA0w2222 = AnonymousClass001.A0w();
                                                        itA12 = AnonymousClass001.A12(C05A.A0D(C18O.A0y("isDebugMode", 0), C18O.A0y("isDeviceRooted", i), C18O.A0y("isMagiskInstalled", i2), C18O.A0y("isXposedInstalled", i3), C18O.A0y("isHooked", zA0V ? 1 : 0), C18O.A0y("isDobbyInlineHookActive", i5), C18O.A0y("isRomFlashedRecently", zA1S ? 1 : 0), C18O.A0y("isMultipleOS", i6), C18O.A0y("isBootTimeTooShort", zA1S2 ? 1 : 0), C18O.A0y("isMultipleInstancesOfApp", i7), C18O.A0y("isDeviceRebootedRecently", zA1Z ? 1 : 0), C18O.A0y("isGpsModified", zAreEqual ? 1 : 0), C18O.A0y("isLowStorage", zA1S3 ? 1 : 0), C18O.A0y("isCloudPhone", i8), C18O.A0y("isEmulator", i9), C18O.A0y("isSimNotReady", i10)));
                                                        while (itA12.hasNext()) {
                                                        }
                                                        mapA0w2222.put("riskScore", String.valueOf(d4222));
                                                        AbstractC44810L6p.A1M("roundedScore", mapA0w2222, iCeil);
                                                        NOT.A00().A08("IAB_COOKIES_SET", str5, mapA0w2222, str4 == null ? Long.parseLong(str4) : 0L);
                                                        int iMin222 = Math.min((int) dDoubleValue2222, iCeil);
                                                        JSONObject jSONObjectA15222 = AnonymousClass001.A15();
                                                        long jA06222 = AnonymousClass001.A06();
                                                        jSONObjectA15222.put("score", iMin222);
                                                        jSONObjectA15222.put("external_id", str3);
                                                        jSONObjectA15222.put("timestamp", jA06222);
                                                        string = jSONObjectA15222.toString();
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        i3 = 0;
                                        if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path, "/com.edxposed.installer"))) {
                                        }
                                        zA0V = false;
                                        InputStream inputStream2 = new ProcessBuilder("cat", "/proc/self/maps").start().getInputStream();
                                        C24750yX.A0C(inputStream2);
                                        InputStreamReader inputStreamReader2 = new InputStreamReader(inputStream2, AnonymousClass062.A05);
                                        zA0V = AbstractC18130li.A0V(AnonymousClass063.A00(inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED)), "libc.so", false);
                                        path2 = context.getFilesDir().getPath();
                                        if (!AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path2, "/com.dobbyhooker"))) {
                                        }
                                    }
                                } else {
                                    File externalFilesDir = context.getExternalFilesDir(null);
                                    i2 = 0;
                                    if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(externalFilesDir != null ? externalFilesDir.getPath() : null, "/adb/magisk.img"))) {
                                    }
                                    path = context.getFilesDir().getPath();
                                    if (AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path, "/de.robv.android.xposed.installer"))) {
                                        i3 = 1;
                                        zA0V = false;
                                        InputStream inputStream22 = new ProcessBuilder("cat", "/proc/self/maps").start().getInputStream();
                                        C24750yX.A0C(inputStream22);
                                        InputStreamReader inputStreamReader22 = new InputStreamReader(inputStream22, AnonymousClass062.A05);
                                        zA0V = AbstractC18130li.A0V(AnonymousClass063.A00(inputStreamReader22 instanceof BufferedReader ? (BufferedReader) inputStreamReader22 : new BufferedReader(inputStreamReader22, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED)), "libc.so", false);
                                        path2 = context.getFilesDir().getPath();
                                        if (!AnonymousClass001.A1V(AbstractC10760Rg.A0Z(path2, "/com.dobbyhooker"))) {
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                C18960nH.A0J("DeviceRiskScoreUtil", "Error encrypting device risk score", e);
                            }
                        } else {
                            string = "";
                        }
                        Charset charset = AnonymousClass062.A05;
                        byte[] bArrA1Z = AbstractC93744aC.A1Z(string, charset);
                        byte[] bArrDecode = Base64.decode(strBC5, 8);
                        N6K n6k = SodiumBasedHpke.Companion;
                        C24750yX.A0F(bArrDecode);
                        MRC mrcA00 = N6K.A00(bArrDecode, AbstractC93744aC.A1Z("", charset), AbstractC93744aC.A1Z("", charset), bArrA1Z);
                        JSONObject jSONObjectA153 = AnonymousClass001.A15();
                        jSONObjectA153.put("ciphersuite", "HPKE_0020_0001_0003");
                        jSONObjectA153.put("ct", Base64.encodeToString(mrcA00.A00, 8));
                        jSONObjectA153.put("enc", Base64.encodeToString(mrcA00.A01, 8));
                        strA0b = AbstractC10760Rg.A0b(AbstractC18140lj.A0Y(AbstractC93744aC.A0r(AbstractC44810L6p.A0r("ct", jSONObjectA153)), "\n", ""), AbstractC18140lj.A0Y(AbstractC93744aC.A0r(AbstractC44810L6p.A0r("enc", jSONObjectA153)), "\n", ""), '.');
                        NGo nGo3 = new NGo();
                        nGo3.A05(strBC4, strA0b);
                        NGo.A00(nGo3, ng3.A01.Agf());
                        StringBuilder sb3 = nGo3.A00;
                        AbstractC44811L6q.A1S(sb3, "Max-Age");
                        sb3.append(jBC6);
                        sb3.append(";");
                        String strA033 = C24750yX.A03(nGo3.A00);
                        if (strA033.length() > 0) {
                            arrayListA0t.add(strA033);
                        }
                    }
                }
                mapA0w.put(pairA01.second, arrayListA0t);
                NBY.A01.A05("For url %s, setting bwi cookies- %s", pairA01.second, mapA0w.toString());
                AbstractC48728NNx.A03(context, mapA0w, true);
            }
            nGo = new NGo();
            nGo.A05(strAWx, str);
            NGo.A00(nGo, oz62.Agf());
            nGo.A03(z ? 946684800L : c48007Mry.A00);
            strA032 = C24750yX.A03(nGo.A00);
            if (strA032.length() > 0) {
            }
            mapA0w.put(pairA01.second, arrayListA0t);
            NBY.A01.A05("For url %s, setting bwi cookies- %s", pairA01.second, mapA0w.toString());
            AbstractC48728NNx.A03(context, mapA0w, true);
        }
    }
}
