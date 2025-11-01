package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.JsonReader;
import android.util.JsonToken;
import android.util.Log;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import redex.C$StoreFenceHelper;

/* renamed from: X.TwJ, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59723TwJ implements Runnable {
    public static final String __redex_internal_original_name = "Uploader$$ExternalSyntheticLambda2";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractC57228SjF A01;
    public final /* synthetic */ C57206Sio A02;
    public final /* synthetic */ Runnable A03;

    public /* synthetic */ RunnableC59723TwJ(AbstractC57228SjF abstractC57228SjF, C57206Sio c57206Sio, Runnable runnable, int i) {
        this.A02 = c57206Sio;
        this.A01 = abstractC57228SjF;
        this.A00 = i;
        this.A03 = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:300:0x0a14, code lost:
    
        throw new java.io.IOException("Response is missing nextRequestWaitMillis field.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0a88, code lost:
    
        r4 = p000X.C59371TnB.A00(r2);
        p000X.C59371TnB.A03(r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0b92, code lost:
    
        r5 = r0.A04;
        r7 = (p000X.C59371TnB) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0b9f, code lost:
    
        if (r20.iterator().hasNext() == false) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0ba1, code lost:
    
        r3 = p000X.AbstractC10760Rg.A0Z("UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in ", p000X.C59371TnB.A02(r20));
        r8 = p000X.C59371TnB.A00(r7);
        p000X.AbstractC058503g.A01(r8, -1684447961);
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0bb6, code lost:
    
        r6 = r8.compileStatement(r3);
        p000X.AbstractC058503g.A00(357671100);
        r6.execute();
        p000X.AbstractC058503g.A00(-1013668204);
        r10 = r8.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x0bd3, code lost:
    
        if (r10.moveToNext() == false) goto L551;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0bd5, code lost:
    
        r7.ClS(p000X.SYX.MAX_RETRIES_REACHED, r10.getString(1), r10.getInt(0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0be6, code lost:
    
        r10.close();
        r2 = r8.compileStatement("DELETE FROM events WHERE num_attempts >= 16");
        p000X.AbstractC058503g.A00(257621068);
        r2.execute();
        p000X.AbstractC058503g.A00(1793396735);
        r8.setTransactionSuccessful();
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0c02, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0c06, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0c07, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0c08, code lost:
    
        p000X.AbstractC058503g.A03(r8, -1029534431);
     */
    /* JADX WARN: Code restructure failed: missing block: B:390:0x0c10, code lost:
    
        p000X.AbstractC058503g.A03(r8, 1571926387);
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x0c15, code lost:
    
        r5.ClW(r1, r0.A06.BJb() + r16);
        r4.setTransactionSuccessful();
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x0c25, code lost:
    
        p000X.AbstractC058503g.A03(r4, 1896311136);
        r0.A02.Cts(r1, r1 + 1, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:?, code lost:
    
        throw r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x08d6 A[Catch: IOException -> 0x0a68, TzF -> 0x0ce8, all -> 0x0cf8, TryCatch #33 {TzF -> 0x0ce8, blocks: (B:3:0x0010, B:11:0x0078, B:13:0x0090, B:15:0x0096, B:16:0x00a6, B:26:0x00fd, B:28:0x0108, B:92:0x0344, B:95:0x0355, B:329:0x0a7b, B:330:0x0a82, B:332:0x0a88, B:392:0x0c25, B:333:0x0a93, B:338:0x0ace, B:340:0x0ad7, B:341:0x0ae1, B:343:0x0ae5, B:344:0x0aed, B:346:0x0af3, B:348:0x0b07, B:349:0x0b0b, B:350:0x0b0f, B:351:0x0b1e, B:357:0x0b4d, B:394:0x0c38, B:435:0x0ce7, B:96:0x0359, B:97:0x0361, B:99:0x0367, B:100:0x0375, B:102:0x037b, B:137:0x04af, B:138:0x04dc, B:140:0x050c, B:141:0x0510, B:142:0x051f, B:143:0x0520, B:145:0x052b, B:147:0x0533, B:148:0x0539, B:150:0x053f, B:396:0x0c4a, B:397:0x0c50, B:412:0x0c8d, B:151:0x0565, B:153:0x0573, B:154:0x057f, B:156:0x0585, B:158:0x0596, B:159:0x05a1, B:160:0x05ab, B:161:0x05b3, B:163:0x05b9, B:167:0x05fc, B:168:0x066e, B:170:0x067f, B:171:0x068d, B:173:0x0693, B:175:0x06ac, B:176:0x06b5, B:180:0x06da, B:184:0x06f4, B:188:0x0710, B:190:0x0729, B:191:0x072b, B:193:0x0731, B:194:0x0737, B:196:0x073b, B:197:0x0741, B:199:0x0745, B:200:0x074b, B:202:0x0751, B:376:0x0b8a, B:187:0x0708, B:183:0x06ec, B:179:0x06d2, B:203:0x077d, B:205:0x078a, B:206:0x07a0, B:209:0x07bb, B:211:0x07c5, B:212:0x07cb, B:214:0x07d1, B:434:0x0ce1, B:169:0x067b, B:166:0x05f4, B:215:0x07fb, B:217:0x080b, B:219:0x0820, B:221:0x0832, B:223:0x083a, B:226:0x0843, B:229:0x0848, B:231:0x084f, B:232:0x085a, B:233:0x085b, B:236:0x086f, B:235:0x0869, B:234:0x0862, B:237:0x0870, B:238:0x087b, B:239:0x087e, B:241:0x08d6, B:243:0x08de, B:247:0x08fb, B:248:0x08fe, B:256:0x0918, B:274:0x098e, B:293:0x09ee, B:294:0x09f1, B:296:0x09f5, B:314:0x0a2e, B:316:0x0a34, B:323:0x0a4a, B:324:0x0a54, B:325:0x0a5e, B:313:0x0a2d, B:312:0x0a2a, B:291:0x09dc, B:292:0x09e9, B:276:0x0994, B:286:0x09be, B:285:0x09bb, B:288:0x09c0, B:290:0x09cf, B:327:0x0a69, B:328:0x0a79, B:395:0x0c40, B:407:0x0c64, B:408:0x0c6b, B:410:0x0c86, B:420:0x0ca2, B:421:0x0ca9, B:423:0x0cbe, B:425:0x0cc5, B:433:0x0cda), top: B:462:0x0010, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x09f5 A[Catch: IOException -> 0x0a68, TzF -> 0x0ce8, all -> 0x0cf8, TryCatch #33 {TzF -> 0x0ce8, blocks: (B:3:0x0010, B:11:0x0078, B:13:0x0090, B:15:0x0096, B:16:0x00a6, B:26:0x00fd, B:28:0x0108, B:92:0x0344, B:95:0x0355, B:329:0x0a7b, B:330:0x0a82, B:332:0x0a88, B:392:0x0c25, B:333:0x0a93, B:338:0x0ace, B:340:0x0ad7, B:341:0x0ae1, B:343:0x0ae5, B:344:0x0aed, B:346:0x0af3, B:348:0x0b07, B:349:0x0b0b, B:350:0x0b0f, B:351:0x0b1e, B:357:0x0b4d, B:394:0x0c38, B:435:0x0ce7, B:96:0x0359, B:97:0x0361, B:99:0x0367, B:100:0x0375, B:102:0x037b, B:137:0x04af, B:138:0x04dc, B:140:0x050c, B:141:0x0510, B:142:0x051f, B:143:0x0520, B:145:0x052b, B:147:0x0533, B:148:0x0539, B:150:0x053f, B:396:0x0c4a, B:397:0x0c50, B:412:0x0c8d, B:151:0x0565, B:153:0x0573, B:154:0x057f, B:156:0x0585, B:158:0x0596, B:159:0x05a1, B:160:0x05ab, B:161:0x05b3, B:163:0x05b9, B:167:0x05fc, B:168:0x066e, B:170:0x067f, B:171:0x068d, B:173:0x0693, B:175:0x06ac, B:176:0x06b5, B:180:0x06da, B:184:0x06f4, B:188:0x0710, B:190:0x0729, B:191:0x072b, B:193:0x0731, B:194:0x0737, B:196:0x073b, B:197:0x0741, B:199:0x0745, B:200:0x074b, B:202:0x0751, B:376:0x0b8a, B:187:0x0708, B:183:0x06ec, B:179:0x06d2, B:203:0x077d, B:205:0x078a, B:206:0x07a0, B:209:0x07bb, B:211:0x07c5, B:212:0x07cb, B:214:0x07d1, B:434:0x0ce1, B:169:0x067b, B:166:0x05f4, B:215:0x07fb, B:217:0x080b, B:219:0x0820, B:221:0x0832, B:223:0x083a, B:226:0x0843, B:229:0x0848, B:231:0x084f, B:232:0x085a, B:233:0x085b, B:236:0x086f, B:235:0x0869, B:234:0x0862, B:237:0x0870, B:238:0x087b, B:239:0x087e, B:241:0x08d6, B:243:0x08de, B:247:0x08fb, B:248:0x08fe, B:256:0x0918, B:274:0x098e, B:293:0x09ee, B:294:0x09f1, B:296:0x09f5, B:314:0x0a2e, B:316:0x0a34, B:323:0x0a4a, B:324:0x0a54, B:325:0x0a5e, B:313:0x0a2d, B:312:0x0a2a, B:291:0x09dc, B:292:0x09e9, B:276:0x0994, B:286:0x09be, B:285:0x09bb, B:288:0x09c0, B:290:0x09cf, B:327:0x0a69, B:328:0x0a79, B:395:0x0c40, B:407:0x0c64, B:408:0x0c6b, B:410:0x0c86, B:420:0x0ca2, B:421:0x0ca9, B:423:0x0cbe, B:425:0x0cc5, B:433:0x0cda), top: B:462:0x0010, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0a34 A[Catch: IOException -> 0x0a68, TzF -> 0x0ce8, all -> 0x0cf8, TryCatch #33 {TzF -> 0x0ce8, blocks: (B:3:0x0010, B:11:0x0078, B:13:0x0090, B:15:0x0096, B:16:0x00a6, B:26:0x00fd, B:28:0x0108, B:92:0x0344, B:95:0x0355, B:329:0x0a7b, B:330:0x0a82, B:332:0x0a88, B:392:0x0c25, B:333:0x0a93, B:338:0x0ace, B:340:0x0ad7, B:341:0x0ae1, B:343:0x0ae5, B:344:0x0aed, B:346:0x0af3, B:348:0x0b07, B:349:0x0b0b, B:350:0x0b0f, B:351:0x0b1e, B:357:0x0b4d, B:394:0x0c38, B:435:0x0ce7, B:96:0x0359, B:97:0x0361, B:99:0x0367, B:100:0x0375, B:102:0x037b, B:137:0x04af, B:138:0x04dc, B:140:0x050c, B:141:0x0510, B:142:0x051f, B:143:0x0520, B:145:0x052b, B:147:0x0533, B:148:0x0539, B:150:0x053f, B:396:0x0c4a, B:397:0x0c50, B:412:0x0c8d, B:151:0x0565, B:153:0x0573, B:154:0x057f, B:156:0x0585, B:158:0x0596, B:159:0x05a1, B:160:0x05ab, B:161:0x05b3, B:163:0x05b9, B:167:0x05fc, B:168:0x066e, B:170:0x067f, B:171:0x068d, B:173:0x0693, B:175:0x06ac, B:176:0x06b5, B:180:0x06da, B:184:0x06f4, B:188:0x0710, B:190:0x0729, B:191:0x072b, B:193:0x0731, B:194:0x0737, B:196:0x073b, B:197:0x0741, B:199:0x0745, B:200:0x074b, B:202:0x0751, B:376:0x0b8a, B:187:0x0708, B:183:0x06ec, B:179:0x06d2, B:203:0x077d, B:205:0x078a, B:206:0x07a0, B:209:0x07bb, B:211:0x07c5, B:212:0x07cb, B:214:0x07d1, B:434:0x0ce1, B:169:0x067b, B:166:0x05f4, B:215:0x07fb, B:217:0x080b, B:219:0x0820, B:221:0x0832, B:223:0x083a, B:226:0x0843, B:229:0x0848, B:231:0x084f, B:232:0x085a, B:233:0x085b, B:236:0x086f, B:235:0x0869, B:234:0x0862, B:237:0x0870, B:238:0x087b, B:239:0x087e, B:241:0x08d6, B:243:0x08de, B:247:0x08fb, B:248:0x08fe, B:256:0x0918, B:274:0x098e, B:293:0x09ee, B:294:0x09f1, B:296:0x09f5, B:314:0x0a2e, B:316:0x0a34, B:323:0x0a4a, B:324:0x0a54, B:325:0x0a5e, B:313:0x0a2d, B:312:0x0a2a, B:291:0x09dc, B:292:0x09e9, B:276:0x0994, B:286:0x09be, B:285:0x09bb, B:288:0x09c0, B:290:0x09cf, B:327:0x0a69, B:328:0x0a79, B:395:0x0c40, B:407:0x0c64, B:408:0x0c6b, B:410:0x0c86, B:420:0x0ca2, B:421:0x0ca9, B:423:0x0cbe, B:425:0x0cc5, B:433:0x0cda), top: B:462:0x0010, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0a3e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0a93 A[Catch: TzF -> 0x0ce8, all -> 0x0cf8, TRY_LEAVE, TryCatch #33 {TzF -> 0x0ce8, blocks: (B:3:0x0010, B:11:0x0078, B:13:0x0090, B:15:0x0096, B:16:0x00a6, B:26:0x00fd, B:28:0x0108, B:92:0x0344, B:95:0x0355, B:329:0x0a7b, B:330:0x0a82, B:332:0x0a88, B:392:0x0c25, B:333:0x0a93, B:338:0x0ace, B:340:0x0ad7, B:341:0x0ae1, B:343:0x0ae5, B:344:0x0aed, B:346:0x0af3, B:348:0x0b07, B:349:0x0b0b, B:350:0x0b0f, B:351:0x0b1e, B:357:0x0b4d, B:394:0x0c38, B:435:0x0ce7, B:96:0x0359, B:97:0x0361, B:99:0x0367, B:100:0x0375, B:102:0x037b, B:137:0x04af, B:138:0x04dc, B:140:0x050c, B:141:0x0510, B:142:0x051f, B:143:0x0520, B:145:0x052b, B:147:0x0533, B:148:0x0539, B:150:0x053f, B:396:0x0c4a, B:397:0x0c50, B:412:0x0c8d, B:151:0x0565, B:153:0x0573, B:154:0x057f, B:156:0x0585, B:158:0x0596, B:159:0x05a1, B:160:0x05ab, B:161:0x05b3, B:163:0x05b9, B:167:0x05fc, B:168:0x066e, B:170:0x067f, B:171:0x068d, B:173:0x0693, B:175:0x06ac, B:176:0x06b5, B:180:0x06da, B:184:0x06f4, B:188:0x0710, B:190:0x0729, B:191:0x072b, B:193:0x0731, B:194:0x0737, B:196:0x073b, B:197:0x0741, B:199:0x0745, B:200:0x074b, B:202:0x0751, B:376:0x0b8a, B:187:0x0708, B:183:0x06ec, B:179:0x06d2, B:203:0x077d, B:205:0x078a, B:206:0x07a0, B:209:0x07bb, B:211:0x07c5, B:212:0x07cb, B:214:0x07d1, B:434:0x0ce1, B:169:0x067b, B:166:0x05f4, B:215:0x07fb, B:217:0x080b, B:219:0x0820, B:221:0x0832, B:223:0x083a, B:226:0x0843, B:229:0x0848, B:231:0x084f, B:232:0x085a, B:233:0x085b, B:236:0x086f, B:235:0x0869, B:234:0x0862, B:237:0x0870, B:238:0x087b, B:239:0x087e, B:241:0x08d6, B:243:0x08de, B:247:0x08fb, B:248:0x08fe, B:256:0x0918, B:274:0x098e, B:293:0x09ee, B:294:0x09f1, B:296:0x09f5, B:314:0x0a2e, B:316:0x0a34, B:323:0x0a4a, B:324:0x0a54, B:325:0x0a5e, B:313:0x0a2d, B:312:0x0a2a, B:291:0x09dc, B:292:0x09e9, B:276:0x0994, B:286:0x09be, B:285:0x09bb, B:288:0x09c0, B:290:0x09cf, B:327:0x0a69, B:328:0x0a79, B:395:0x0c40, B:407:0x0c64, B:408:0x0c6b, B:410:0x0c86, B:420:0x0ca2, B:421:0x0ca9, B:423:0x0cbe, B:425:0x0cc5, B:433:0x0cda), top: B:462:0x0010, outer: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:522:0x0a88 A[EDGE_INSN: B:522:0x0a88->B:332:0x0a88 BREAK  A[LOOP:1: B:16:0x00a6->B:526:0x00a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0a2e A[EDGE_INSN: B:571:0x0a2e->B:314:0x0a2e BREAK  A[LOOP:18: B:239:0x087e->B:573:?], SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        InterfaceC60209UDo interfaceC60209UDo;
        C59371TnB c59371TnB;
        SQLiteDatabase sQLiteDatabaseA00;
        Boolean boolValueOf;
        Integer num;
        C57148Sh1 c57148Sh1;
        int i;
        HttpURLConnection httpURLConnection;
        String strA00;
        String str;
        int responseCode;
        C57149Sh2 c57149Sh2;
        long j;
        URL url;
        SRD srd;
        C0FB c0fbA01;
        GZIPOutputStream gZIPOutputStream;
        long jNextLong;
        SR9 sr9;
        String str2;
        TLG tlg;
        String strA0Z;
        C59524Trg c59524Trg;
        Class<?> cls;
        InterfaceC60119U8w interfaceC60119U8w;
        SYX syx;
        Integer num2;
        byte[] blob;
        C57206Sio c57206Sio = this.A02;
        AbstractC57228SjF abstractC57228SjF = this.A01;
        int i2 = this.A00;
        Runnable runnable = this.A03;
        try {
            try {
                U74 u74 = c57206Sio.A05;
                interfaceC60209UDo = c57206Sio.A04;
                interfaceC60209UDo.getClass();
                c59371TnB = (C59371TnB) u74;
                sQLiteDatabaseA00 = C59371TnB.A00(c59371TnB);
                C59371TnB.A03(sQLiteDatabaseA00, c59371TnB);
            } catch (C59883TzF unused) {
                ((C59370TnA) c57206Sio.A02).Cts(abstractC57228SjF, i2 + 1, false);
            }
            try {
                C59371TnB c59371TnB2 = (C59371TnB) interfaceC60209UDo;
                long jBJb = c59371TnB2.A04.BJb() - ((SRG) c59371TnB2.A01).A03;
                SQLiteDatabase sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB2);
                AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                try {
                    String[] strArr = {String.valueOf(jBJb)};
                    Cursor cursorRawQuery = sQLiteDatabaseA002.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            c59371TnB2.ClS(SYX.MESSAGE_TOO_OLD, cursorRawQuery.getString(1), cursorRawQuery.getInt(0));
                        } finally {
                        }
                    }
                    cursorRawQuery.close();
                    sQLiteDatabaseA002.delete("events", "timestamp_ms < ?", strArr);
                    sQLiteDatabaseA002.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                    sQLiteDatabaseA00.setTransactionSuccessful();
                    AbstractC058503g.A03(sQLiteDatabaseA00, 1896311136);
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) c57206Sio.A00.getSystemService("connectivity")).getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        SQLiteDatabase sQLiteDatabaseA003 = C59371TnB.A00(c59371TnB);
                        C59371TnB.A03(sQLiteDatabaseA003, c59371TnB);
                        try {
                            ((C59370TnA) c57206Sio.A02).Cts(abstractC57228SjF, i2 + 1, false);
                            sQLiteDatabaseA003.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabaseA003, 1896311136);
                        } catch (Throwable th) {
                            AbstractC058503g.A03(sQLiteDatabaseA003, -274389898);
                        }
                    } else {
                        SRC src = (SRC) abstractC57228SjF;
                        InterfaceC60111U8m interfaceC60111U8mAWB = c57206Sio.A01.AWB(src.A01);
                        long jMax = 0;
                        loop1: while (true) {
                            C59371TnB c59371TnB3 = (C59371TnB) c57206Sio.A05;
                            SQLiteDatabase sQLiteDatabaseA004 = C59371TnB.A00(c59371TnB3);
                            C59371TnB.A03(sQLiteDatabaseA004, c59371TnB3);
                            try {
                                C59371TnB c59371TnB4 = (C59371TnB) c57206Sio.A04;
                                sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB4);
                                AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                                try {
                                    Long lA01 = C59371TnB.A01(sQLiteDatabaseA002, abstractC57228SjF);
                                    if (lA01 == null) {
                                        boolValueOf = false;
                                    } else {
                                        cursorRawQuery = C59371TnB.A00(c59371TnB4).rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lA01.toString()});
                                        try {
                                            boolValueOf = Boolean.valueOf(cursorRawQuery.moveToNext());
                                            cursorRawQuery.close();
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                    sQLiteDatabaseA002.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                                    sQLiteDatabaseA004.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabaseA004, 1896311136);
                                    if (!boolValueOf.booleanValue()) {
                                        SQLiteDatabase sQLiteDatabaseA005 = C59371TnB.A00(c59371TnB3);
                                        C59371TnB.A03(sQLiteDatabaseA005, c59371TnB3);
                                        c57206Sio.A04.ClW(abstractC57228SjF, c57206Sio.A06.BJb() + jMax);
                                        sQLiteDatabaseA005.setTransactionSuccessful();
                                        AbstractC058503g.A03(sQLiteDatabaseA005, 1896311136);
                                        break;
                                    }
                                    SQLiteDatabase sQLiteDatabaseA006 = C59371TnB.A00(c59371TnB3);
                                    C59371TnB.A03(sQLiteDatabaseA006, c59371TnB3);
                                    try {
                                        C59371TnB c59371TnB5 = (C59371TnB) c57206Sio.A04;
                                        sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB5);
                                        AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                                        try {
                                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                                            Long lA012 = C59371TnB.A01(sQLiteDatabaseA002, abstractC57228SjF);
                                            if (lA012 != null) {
                                                Cursor cursorQuery = sQLiteDatabaseA002.query("events", new String[]{"_id", "transport_name", AbstractC76793hO.A00(96), "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lA012.toString()}, null, null, null, String.valueOf(((SRG) c59371TnB5.A01).A01));
                                                while (cursorQuery.moveToNext()) {
                                                    try {
                                                        long j2 = cursorQuery.getLong(0);
                                                        boolean z = cursorQuery.getInt(7) != 0;
                                                        Integer numValueOf = null;
                                                        HashMap mapA0w = AnonymousClass001.A0w();
                                                        String string = cursorQuery.getString(1);
                                                        if (string == null) {
                                                            throw AnonymousClass001.A0R("Null transportName");
                                                        }
                                                        Long lValueOf = Long.valueOf(cursorQuery.getLong(2));
                                                        Long lValueOf2 = Long.valueOf(cursorQuery.getLong(3));
                                                        String string2 = cursorQuery.getString(4);
                                                        TGQ tgq = string2 == null ? C59371TnB.A05 : new TGQ(string2);
                                                        if (z) {
                                                            blob = cursorQuery.getBlob(5);
                                                        } else {
                                                            Cursor cursorQuery2 = C59371TnB.A00(c59371TnB5).query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j2)}, null, null, "sequence_num");
                                                            try {
                                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                int length = 0;
                                                                while (cursorQuery2.moveToNext()) {
                                                                    byte[] blob2 = cursorQuery2.getBlob(0);
                                                                    arrayListA0t2.add(blob2);
                                                                    length += blob2.length;
                                                                }
                                                                blob = new byte[length];
                                                                int i3 = 0;
                                                                for (int i4 = 0; i4 < arrayListA0t2.size(); i4++) {
                                                                    byte[] bArr = (byte[]) arrayListA0t2.get(i4);
                                                                    int length2 = bArr.length;
                                                                    System.arraycopy(bArr, 0, blob, i3, length2);
                                                                    i3 += length2;
                                                                }
                                                                cursorQuery2.close();
                                                            } catch (Throwable th3) {
                                                                cursorQuery2.close();
                                                                throw th3;
                                                            }
                                                        }
                                                        TGZ tgz = new TGZ(tgq, blob);
                                                        if (!cursorQuery.isNull(6)) {
                                                            numValueOf = Integer.valueOf(cursorQuery.getInt(6));
                                                        }
                                                        arrayListA0t.add(AbstractC57719Stt.A00(AbstractC57717Str.A00(tgz, numValueOf, lValueOf, lValueOf2, string, mapA0w), abstractC57228SjF, j2));
                                                    } catch (Throwable th4) {
                                                        cursorQuery.close();
                                                        throw th4;
                                                    }
                                                }
                                                cursorQuery.close();
                                            }
                                            HashMap mapA0w2 = AnonymousClass001.A0w();
                                            StringBuilder sb = new StringBuilder("event_id IN (");
                                            for (int i5 = 0; i5 < arrayListA0t.size(); i5++) {
                                                sb.append(((SRH) ((AbstractC57719Stt) arrayListA0t.get(i5))).A00);
                                                if (i5 < arrayListA0t.size() - 1) {
                                                    sb.append(',');
                                                }
                                            }
                                            sb.append(')');
                                            Cursor cursorQuery3 = sQLiteDatabaseA002.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
                                            while (cursorQuery3.moveToNext()) {
                                                try {
                                                    Long lValueOf3 = Long.valueOf(cursorQuery3.getLong(0));
                                                    Set setA0x = (Set) mapA0w2.get(lValueOf3);
                                                    if (setA0x == null) {
                                                        setA0x = AnonymousClass001.A0x();
                                                        mapA0w2.put(lValueOf3, setA0x);
                                                    }
                                                    String string3 = cursorQuery3.getString(1);
                                                    String string4 = cursorQuery3.getString(2);
                                                    Sfp sfp = new Sfp();
                                                    sfp.A00 = string3;
                                                    sfp.A01 = string4;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    setA0x.add(sfp);
                                                } catch (Throwable th5) {
                                                    cursorQuery3.close();
                                                    throw th5;
                                                }
                                            }
                                            cursorQuery3.close();
                                            ListIterator listIterator = arrayListA0t.listIterator();
                                            while (listIterator.hasNext()) {
                                                SRH srh = (SRH) ((AbstractC57719Stt) listIterator.next());
                                                long j3 = srh.A00;
                                                Long lValueOf4 = Long.valueOf(j3);
                                                if (mapA0w2.containsKey(lValueOf4)) {
                                                    SRB srb = (SRB) srh.A01;
                                                    String str3 = srb.A04;
                                                    if (str3 == null) {
                                                        throw AnonymousClass001.A0R("Null transportName");
                                                    }
                                                    Integer num3 = srb.A03;
                                                    TGZ tgz2 = srb.A02;
                                                    if (tgz2 == null) {
                                                        throw AnonymousClass001.A0R("Null encodedPayload");
                                                    }
                                                    Long lValueOf5 = Long.valueOf(srb.A00);
                                                    Long lValueOf6 = Long.valueOf(srb.A01);
                                                    HashMap mapA12 = AbstractC50863Ofy.A12(srb.A05);
                                                    for (Sfp sfp2 : (Set) mapA0w2.get(lValueOf4)) {
                                                        mapA12.put(sfp2.A00, sfp2.A01);
                                                    }
                                                    listIterator.set(AbstractC57719Stt.A00(AbstractC57717Str.A00(tgz2, num3, lValueOf5, lValueOf6, str3, mapA12), srh.A02, j3));
                                                }
                                            }
                                            sQLiteDatabaseA002.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                                            sQLiteDatabaseA006.setTransactionSuccessful();
                                            AbstractC058503g.A03(sQLiteDatabaseA006, 1896311136);
                                            if (!arrayListA0t.iterator().hasNext()) {
                                                break;
                                            }
                                            if (interfaceC60111U8mAWB == null) {
                                                num = C0RG.A0C;
                                            } else {
                                                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                Iterator it = arrayListA0t.iterator();
                                                while (it.hasNext()) {
                                                    arrayListA0t3.add(((SRH) ((AbstractC57719Stt) it.next())).A01);
                                                }
                                                if (src.A02 != null) {
                                                    InterfaceC60114U8p interfaceC60114U8p = c57206Sio.A03;
                                                    interfaceC60114U8p.getClass();
                                                    SQLiteDatabase sQLiteDatabaseA007 = C59371TnB.A00(c59371TnB3);
                                                    C59371TnB.A03(sQLiteDatabaseA007, c59371TnB3);
                                                    try {
                                                        C59371TnB c59371TnB6 = (C59371TnB) interfaceC60114U8p;
                                                        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                                                        HashMap mapA0w3 = AnonymousClass001.A0w();
                                                        sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB6);
                                                        AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                                                        try {
                                                            cursorRawQuery = sQLiteDatabaseA002.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]);
                                                            while (cursorRawQuery.moveToNext()) {
                                                                try {
                                                                    String string5 = cursorRawQuery.getString(0);
                                                                    int i6 = cursorRawQuery.getInt(1);
                                                                    SYX syx2 = SYX.REASON_UNKNOWN;
                                                                    if (i6 != syx2.number_) {
                                                                        syx = SYX.MESSAGE_TOO_OLD;
                                                                        if (i6 != syx.number_) {
                                                                            syx = SYX.CACHE_FULL;
                                                                            if (i6 != syx.number_) {
                                                                                syx = SYX.PAYLOAD_TOO_BIG;
                                                                                if (i6 != syx.number_) {
                                                                                    syx = SYX.MAX_RETRIES_REACHED;
                                                                                    if (i6 != syx.number_) {
                                                                                        syx = SYX.INVALID_PAYLOD;
                                                                                        if (i6 != syx.number_) {
                                                                                            syx = SYX.SERVER_ERROR;
                                                                                            if (i6 != syx.number_) {
                                                                                                syx = syx2;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    long j4 = cursorRawQuery.getLong(2);
                                                                    if (!mapA0w3.containsKey(string5)) {
                                                                        mapA0w3.put(string5, AnonymousClass001.A0t());
                                                                    }
                                                                    List list = (List) mapA0w3.get(string5);
                                                                    Sfm sfm = new Sfm();
                                                                    sfm.A00 = j4;
                                                                    sfm.A01 = syx;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    list.add(sfm);
                                                                } catch (Throwable th6) {
                                                                    throw th6;
                                                                }
                                                            }
                                                            Iterator itA10 = AnonymousClass001.A10(mapA0w3);
                                                            while (itA10.hasNext()) {
                                                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                                                String strA0j = AnonymousClass001.A0j(entryA13);
                                                                List listUnmodifiableList = Collections.unmodifiableList((List) entryA13.getValue());
                                                                TCL tcl = new TCL();
                                                                tcl.A00 = strA0j;
                                                                tcl.A01 = listUnmodifiableList;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                arrayListA0t4.add(tcl);
                                                            }
                                                            long jBJb2 = c59371TnB6.A04.BJb();
                                                            sQLiteDatabaseA002 = C59371TnB.A00(c59371TnB6);
                                                            AbstractC058503g.A01(sQLiteDatabaseA002, -1684447961);
                                                            try {
                                                                cursorRawQuery = sQLiteDatabaseA002.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                                                                try {
                                                                    cursorRawQuery.moveToNext();
                                                                    long j5 = cursorRawQuery.getLong(0);
                                                                    Sfo sfo = new Sfo();
                                                                    sfo.A01 = j5;
                                                                    sfo.A00 = jBJb2;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    cursorRawQuery.close();
                                                                    sQLiteDatabaseA002.setTransactionSuccessful();
                                                                    AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                                                                    long jA0S = AbstractC56225RyY.A0S(c59371TnB6);
                                                                    long j6 = ((SRG) T88.A00).A04;
                                                                    Sfn sfn = new Sfn();
                                                                    sfn.A00 = jA0S;
                                                                    sfn.A01 = j6;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    TBM tbm = new TBM();
                                                                    tbm.A00 = sfn;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    String str4 = (String) c59371TnB6.A00.get();
                                                                    List listUnmodifiableList2 = Collections.unmodifiableList(arrayListA0t4);
                                                                    TD8 td8 = new TD8();
                                                                    td8.A01 = sfo;
                                                                    td8.A03 = listUnmodifiableList2;
                                                                    td8.A00 = tbm;
                                                                    td8.A02 = str4;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    cursorRawQuery.close();
                                                                    sQLiteDatabaseA002.setTransactionSuccessful();
                                                                    AbstractC058503g.A03(sQLiteDatabaseA002, 1571926387);
                                                                    sQLiteDatabaseA007.setTransactionSuccessful();
                                                                    AbstractC058503g.A03(sQLiteDatabaseA007, 1896311136);
                                                                    HashMap mapA0w4 = AnonymousClass001.A0w();
                                                                    Long lValueOf7 = Long.valueOf(c57206Sio.A06.BJb());
                                                                    Long lValueOf8 = Long.valueOf(c57206Sio.A07.BJb());
                                                                    TGQ tgq2 = new TGQ("proto");
                                                                    C57155Sh8 c57155Sh8 = TKA.A00;
                                                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                                                    try {
                                                                        Map map = c57155Sh8.A01;
                                                                        Map map2 = c57155Sh8.A02;
                                                                        InterfaceC60205UDk interfaceC60205UDk = c57155Sh8.A00;
                                                                        c59524Trg = new C59524Trg();
                                                                        C59527Trj c59527Trj = new C59527Trj();
                                                                        c59527Trj.A02 = false;
                                                                        c59527Trj.A03 = false;
                                                                        c59527Trj.A01 = c59524Trg;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c59524Trg.A01 = c59527Trj;
                                                                        c59524Trg.A02 = byteArrayOutputStream;
                                                                        c59524Trg.A03 = map;
                                                                        c59524Trg.A04 = map2;
                                                                        c59524Trg.A00 = interfaceC60205UDk;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        cls = td8.getClass();
                                                                        interfaceC60119U8w = (InterfaceC60119U8w) map.get(cls);
                                                                    } catch (IOException unused2) {
                                                                    }
                                                                    if (interfaceC60119U8w == null) {
                                                                        throw new C59884TzG(AnonymousClass001.A0Z(cls, "No encoder for ", AnonymousClass001.A0k()));
                                                                    }
                                                                    interfaceC60119U8w.AQp(td8, c59524Trg);
                                                                    TGZ tgz3 = new TGZ(tgq2, byteArrayOutputStream.toByteArray());
                                                                    String strA0Z2 = lValueOf7 == null ? AbstractC10760Rg.A0Z("", " eventMillis") : "";
                                                                    if (lValueOf8 == null) {
                                                                        strA0Z2 = AbstractC10760Rg.A0Z(strA0Z2, " uptimeMillis");
                                                                    }
                                                                    if (!strA0Z2.isEmpty()) {
                                                                        throw C18O.A0W("Missing required properties:", strA0Z2);
                                                                    }
                                                                    long jLongValue = lValueOf7.longValue();
                                                                    long jLongValue2 = lValueOf8.longValue();
                                                                    SRB srb2 = new SRB();
                                                                    srb2.A04 = "GDT_CLIENT_METRICS";
                                                                    srb2.A03 = null;
                                                                    srb2.A02 = tgz3;
                                                                    srb2.A00 = jLongValue;
                                                                    srb2.A01 = jLongValue2;
                                                                    srb2.A05 = mapA0w4;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    arrayListA0t3.add(interfaceC60111U8mAWB.ANF(srb2));
                                                                } catch (Throwable th7) {
                                                                    throw th7;
                                                                }
                                                            } catch (Throwable th8) {
                                                                throw th8;
                                                            }
                                                        } finally {
                                                        }
                                                    } catch (Throwable th9) {
                                                        AbstractC058503g.A03(sQLiteDatabaseA007, -274389898);
                                                        throw th9;
                                                    }
                                                }
                                                byte[] bArr2 = src.A02;
                                                if (!"".isEmpty()) {
                                                    throw C18O.A0W("Missing required properties:", "");
                                                }
                                                Tn8 tn8 = (Tn8) interfaceC60111U8mAWB;
                                                HashMap mapA0w5 = AnonymousClass001.A0w();
                                                Iterator it2 = arrayListA0t3.iterator();
                                                while (it2.hasNext()) {
                                                    AbstractC57227SjE abstractC57227SjE = (AbstractC57227SjE) it2.next();
                                                    String str5 = ((SRB) abstractC57227SjE).A04;
                                                    if (mapA0w5.containsKey(str5)) {
                                                        ((List) mapA0w5.get(str5)).add(abstractC57227SjE);
                                                    } else {
                                                        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                                                        arrayListA0t5.add(abstractC57227SjE);
                                                        mapA0w5.put(str5, arrayListA0t5);
                                                    }
                                                }
                                                ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                                                Iterator itA102 = AnonymousClass001.A10(mapA0w5);
                                                while (itA102.hasNext()) {
                                                    Map.Entry entryA132 = AnonymousClass001.A13(itA102);
                                                    AbstractC57227SjE abstractC57227SjE2 = (AbstractC57227SjE) ((List) entryA132.getValue()).get(0);
                                                    Integer numValueOf2 = null;
                                                    String strA0j2 = null;
                                                    SUX sux = SUX.DEFAULT;
                                                    Long lValueOf9 = Long.valueOf(tn8.A04.BJb());
                                                    Long lValueOf10 = Long.valueOf(tn8.A03.BJb());
                                                    SUV suv = SUV.ANDROID_FIREBASE;
                                                    String strA0c = AnonymousClass001.A0c("sdk-version", ((SRB) abstractC57227SjE2).A05);
                                                    Integer numValueOf3 = Integer.valueOf(strA0c == null ? 0 : Integer.valueOf(strA0c).intValue());
                                                    String strA002 = abstractC57227SjE2.A00("model");
                                                    String strA003 = abstractC57227SjE2.A00("hardware");
                                                    String strA004 = abstractC57227SjE2.A00("device");
                                                    String strA005 = abstractC57227SjE2.A00("product");
                                                    String strA006 = abstractC57227SjE2.A00("os-uild");
                                                    String strA007 = abstractC57227SjE2.A00("manufacturer");
                                                    String strA008 = abstractC57227SjE2.A00("fingerprint");
                                                    String strA009 = abstractC57227SjE2.A00("country");
                                                    String strA0010 = abstractC57227SjE2.A00("locale");
                                                    String strA0011 = abstractC57227SjE2.A00("mcc_mnc");
                                                    String strA0012 = abstractC57227SjE2.A00("application_build");
                                                    SR4 sr4 = new SR4();
                                                    sr4.A00 = numValueOf3;
                                                    sr4.A09 = strA002;
                                                    sr4.A05 = strA003;
                                                    sr4.A03 = strA004;
                                                    sr4.A0B = strA005;
                                                    sr4.A0A = strA006;
                                                    sr4.A07 = strA007;
                                                    sr4.A04 = strA008;
                                                    sr4.A06 = strA0010;
                                                    sr4.A02 = strA009;
                                                    sr4.A08 = strA0011;
                                                    sr4.A01 = strA0012;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    SR6 sr6 = new SR6();
                                                    sr6.A01 = suv;
                                                    sr6.A00 = sr4;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    try {
                                                        numValueOf2 = Integer.valueOf(Integer.parseInt(AnonymousClass001.A0j(entryA132)));
                                                    } catch (NumberFormatException unused3) {
                                                        strA0j2 = AnonymousClass001.A0j(entryA132);
                                                    }
                                                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                                                    Iterator it3 = ((List) entryA132.getValue()).iterator();
                                                    while (it3.hasNext()) {
                                                        SRB srb3 = (SRB) ((AbstractC57227SjE) it3.next());
                                                        TGZ tgz4 = srb3.A02;
                                                        TGQ tgq3 = tgz4.A00;
                                                        if (tgq3.equals(new TGQ("proto"))) {
                                                            byte[] bArr3 = tgz4.A01;
                                                            tlg = new TLG();
                                                            tlg.A06 = bArr3;
                                                        } else if (tgq3.equals(new TGQ("json"))) {
                                                            String str6 = new String(tgz4.A01, Charset.forName("UTF-8"));
                                                            tlg = new TLG();
                                                            tlg.A05 = str6;
                                                        } else {
                                                            Log.w(AbstractC10760Rg.A0Z("TransportRuntime.", "CctTransportBackend"), String.format("Received event of unsupported encoding %s. Skipping...", tgq3));
                                                        }
                                                        tlg.A02 = Long.valueOf(srb3.A00);
                                                        tlg.A03 = Long.valueOf(srb3.A01);
                                                        String strA0c2 = AnonymousClass001.A0c("tz-offset", srb3.A05);
                                                        tlg.A04 = Long.valueOf(strA0c2 == null ? 0L : Long.valueOf(strA0c2).longValue());
                                                        String strA0c3 = AnonymousClass001.A0c("net-type", srb3.A05);
                                                        SUW suw = (SUW) SUW.A00.get(strA0c3 == null ? 0 : Integer.valueOf(strA0c3).intValue());
                                                        String strA0c4 = AnonymousClass001.A0c("mobile-subtype", srb3.A05);
                                                        SUY suy = (SUY) SUY.A00.get(strA0c4 == null ? 0 : Integer.valueOf(strA0c4).intValue());
                                                        SRA sra = new SRA();
                                                        sra.A01 = suw;
                                                        sra.A00 = suy;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        tlg.A00 = sra;
                                                        Integer num4 = srb3.A03;
                                                        if (num4 != null) {
                                                            tlg.A01 = num4;
                                                        }
                                                        Long l = tlg.A02;
                                                        strA0Z = "";
                                                        strA0Z = l == null ? AbstractC10760Rg.A0Z(strA0Z, " eventTimeMs") : "";
                                                        Long l2 = tlg.A03;
                                                        if (l2 == null) {
                                                            strA0Z = AbstractC10760Rg.A0Z(strA0Z, " eventUptimeMs");
                                                        }
                                                        Long l3 = tlg.A04;
                                                        if (l3 == null) {
                                                            strA0Z = AbstractC10760Rg.A0Z(strA0Z, " timezoneOffsetSeconds");
                                                        }
                                                        if (!strA0Z.isEmpty()) {
                                                            throw C18O.A0W("Missing required properties:", strA0Z);
                                                        }
                                                        long jLongValue3 = l.longValue();
                                                        Integer num5 = tlg.A01;
                                                        long jLongValue4 = l2.longValue();
                                                        byte[] bArr4 = tlg.A06;
                                                        String str7 = tlg.A05;
                                                        long jLongValue5 = l3.longValue();
                                                        SR7 sr7 = new SR7();
                                                        sr7.A00 = jLongValue3;
                                                        sr7.A04 = num5;
                                                        sr7.A01 = jLongValue4;
                                                        sr7.A06 = bArr4;
                                                        sr7.A05 = str7;
                                                        sr7.A02 = jLongValue5;
                                                        sr7.A03 = sra;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        arrayListA0t7.add(sr7);
                                                    }
                                                    String strA0Z3 = lValueOf9 == null ? AbstractC10760Rg.A0Z("", " requestTimeMs") : "";
                                                    if (lValueOf10 == null) {
                                                        strA0Z3 = AbstractC10760Rg.A0Z(strA0Z3, " requestUptimeMs");
                                                    }
                                                    if (!strA0Z3.isEmpty()) {
                                                        throw C18O.A0W("Missing required properties:", strA0Z3);
                                                    }
                                                    long jLongValue6 = lValueOf9.longValue();
                                                    long jLongValue7 = lValueOf10.longValue();
                                                    SR8 sr8 = new SR8();
                                                    sr8.A00 = jLongValue6;
                                                    sr8.A01 = jLongValue7;
                                                    sr8.A02 = sr6;
                                                    sr8.A04 = numValueOf2;
                                                    sr8.A05 = strA0j2;
                                                    sr8.A06 = arrayListA0t7;
                                                    sr8.A03 = sux;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    arrayListA0t6.add(sr8);
                                                }
                                                SR5 sr5 = new SR5();
                                                sr5.A00 = arrayListA0t6;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                URL url2 = tn8.A06;
                                                if (bArr2 != null) {
                                                    try {
                                                        str2 = new String(bArr2, Charset.forName("UTF-8"));
                                                    } catch (IllegalArgumentException unused4) {
                                                        num = C0RG.A0C;
                                                    }
                                                    if (!str2.startsWith("1$")) {
                                                        throw AnonymousClass001.A0L("Version marker missing from extras");
                                                    }
                                                    String[] strArrSplit = str2.substring(2).split(Pattern.quote("\\"), 2);
                                                    if (strArrSplit.length != 2) {
                                                        throw AnonymousClass001.A0L("Extra is not a valid encoded LegacyFlgDestination");
                                                    }
                                                    String str8 = strArrSplit[0];
                                                    if (str8.isEmpty()) {
                                                        throw AnonymousClass001.A0L("Missing endpoint in CCTDestination extras");
                                                    }
                                                    String str9 = strArrSplit[1];
                                                    if (str9.isEmpty()) {
                                                        str9 = null;
                                                    }
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    str = str9 != null ? str9 : null;
                                                    try {
                                                        url2 = new URL(str8);
                                                        try {
                                                            c57148Sh1 = new C57148Sh1();
                                                            c57148Sh1.A02 = url2;
                                                            c57148Sh1.A00 = sr5;
                                                            c57148Sh1.A01 = str;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            i = 5;
                                                            do {
                                                                httpURLConnection = (HttpURLConnection) c57148Sh1.A02.openConnection();
                                                                httpURLConnection.setConnectTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                                                                httpURLConnection.setReadTimeout(tn8.A00);
                                                                httpURLConnection.setDoOutput(true);
                                                                httpURLConnection.setInstanceFollowRedirects(false);
                                                                httpURLConnection.setRequestMethod("POST");
                                                                httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.0"));
                                                                strA00 = AbstractC76793hO.A00(2);
                                                                httpURLConnection.setRequestProperty(strA00, "gzip");
                                                                String strA0013 = AbstractC50862Ofx.A00(25);
                                                                String strA0014 = AnonymousClass000.A00(170);
                                                                httpURLConnection.setRequestProperty(strA0014, strA0013);
                                                                httpURLConnection.setRequestProperty(C18M.A00(60), "gzip");
                                                                str = c57148Sh1.A01;
                                                                if (str != null) {
                                                                    httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
                                                                }
                                                                try {
                                                                    c0fbA01 = C0F9.A01(httpURLConnection, -793538524);
                                                                } catch (C59884TzG | IOException e) {
                                                                    Log.e(AbstractC10760Rg.A0Z("TransportRuntime.", "CctTransportBackend"), "Couldn't encode request, returning with 400", e);
                                                                    responseCode = 400;
                                                                } catch (ConnectException | UnknownHostException e2) {
                                                                    Log.e(AbstractC10760Rg.A0Z("TransportRuntime.", "CctTransportBackend"), "Couldn't open connection, returning with 500", e2);
                                                                    responseCode = 500;
                                                                }
                                                                try {
                                                                    gZIPOutputStream = new GZIPOutputStream(c0fbA01);
                                                                    try {
                                                                        tn8.A05.A00(new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)), c57148Sh1.A00);
                                                                        gZIPOutputStream.close();
                                                                        c0fbA01.close();
                                                                        responseCode = httpURLConnection.getResponseCode();
                                                                        httpURLConnection.getHeaderField(strA0014);
                                                                        httpURLConnection.getHeaderField(strA00);
                                                                        if (responseCode != 302 || responseCode == 301 || responseCode == 307) {
                                                                            URL url3 = new URL(httpURLConnection.getHeaderField("Location"));
                                                                            j = 0;
                                                                            c57149Sh2 = new C57149Sh2();
                                                                            c57149Sh2.A00 = responseCode;
                                                                            c57149Sh2.A02 = url3;
                                                                            c57149Sh2.A01 = j;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            url = c57149Sh2.A02;
                                                                            if (url != null) {
                                                                                break;
                                                                            }
                                                                            AbstractC57712Stm abstractC57712Stm = c57148Sh1.A00;
                                                                            String str10 = c57148Sh1.A01;
                                                                            c57148Sh1 = new C57148Sh1();
                                                                            c57148Sh1.A02 = url;
                                                                            c57148Sh1.A00 = abstractC57712Stm;
                                                                            c57148Sh1.A01 = str10;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            i--;
                                                                        } else {
                                                                            if (responseCode == 200) {
                                                                                C0FV c0fvA00 = C0F9.A00(httpURLConnection, -2077750413);
                                                                                try {
                                                                                    InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField(strA00)) ? new GZIPInputStream(c0fvA00) : c0fvA00;
                                                                                    try {
                                                                                        JsonReader jsonReader = new JsonReader(new BufferedReader(new InputStreamReader(gZIPInputStream)));
                                                                                        try {
                                                                                            jsonReader.beginObject();
                                                                                            while (jsonReader.hasNext()) {
                                                                                                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                                                                                                    if (jsonReader.peek() == JsonToken.STRING) {
                                                                                                        jNextLong = Long.parseLong(jsonReader.nextString());
                                                                                                        sr9 = new SR9();
                                                                                                    } else {
                                                                                                        jNextLong = jsonReader.nextLong();
                                                                                                        sr9 = new SR9();
                                                                                                    }
                                                                                                    sr9.A00 = jNextLong;
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    jsonReader.close();
                                                                                                    long j7 = sr9.A00;
                                                                                                    c57149Sh2 = new C57149Sh2();
                                                                                                    c57149Sh2.A00 = 200;
                                                                                                    c57149Sh2.A02 = null;
                                                                                                    c57149Sh2.A01 = j7;
                                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                    gZIPInputStream.close();
                                                                                                    c0fvA00.close();
                                                                                                    url = c57149Sh2.A02;
                                                                                                    if (url != null) {
                                                                                                    }
                                                                                                } else {
                                                                                                    jsonReader.skipValue();
                                                                                                }
                                                                                            }
                                                                                            break loop1;
                                                                                        } catch (Throwable th10) {
                                                                                            jsonReader.close();
                                                                                            throw th10;
                                                                                        }
                                                                                    } finally {
                                                                                    }
                                                                                } catch (Throwable th11) {
                                                                                    try {
                                                                                        c0fvA00.close();
                                                                                    } catch (Throwable th12) {
                                                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th11, th12);
                                                                                    }
                                                                                    throw th11;
                                                                                }
                                                                            }
                                                                            j = 0;
                                                                            c57149Sh2 = new C57149Sh2();
                                                                            c57149Sh2.A00 = responseCode;
                                                                            c57149Sh2.A02 = null;
                                                                            c57149Sh2.A01 = j;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            url = c57149Sh2.A02;
                                                                            if (url != null) {
                                                                            }
                                                                        }
                                                                    } catch (Throwable th13) {
                                                                        try {
                                                                            gZIPOutputStream.close();
                                                                        } catch (Throwable th14) {
                                                                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th13, th14);
                                                                        }
                                                                        throw th13;
                                                                    }
                                                                } catch (Throwable th15) {
                                                                    try {
                                                                        c0fbA01.close();
                                                                    } catch (Throwable th16) {
                                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th15, th16);
                                                                    }
                                                                    throw th15;
                                                                }
                                                            } while (i >= 1);
                                                            int i7 = c57149Sh2.A00;
                                                            srd = i7 != 200 ? new SRD(C0RG.A00, c57149Sh2.A01) : (i7 >= 500 || i7 == 404) ? new SRD(C0RG.A01, -1L) : i7 == 400 ? new SRD(C0RG.A0N, -1L) : new SRD(C0RG.A0C, -1L);
                                                        } catch (IOException e3) {
                                                            Log.e(AbstractC10760Rg.A0Z("TransportRuntime.", "CctTransportBackend"), "Could not make request to the backend", e3);
                                                            num = C0RG.A01;
                                                        }
                                                        num2 = srd.A01;
                                                        if (num2 == C0RG.A01) {
                                                            break;
                                                        }
                                                        SQLiteDatabase sQLiteDatabaseA008 = C59371TnB.A00(c59371TnB3);
                                                        C59371TnB.A03(sQLiteDatabaseA008, c59371TnB3);
                                                        try {
                                                            C59371TnB c59371TnB7 = (C59371TnB) c57206Sio.A04;
                                                            if (arrayListA0t.iterator().hasNext()) {
                                                                SQLiteStatement sQLiteStatementCompileStatement = C59371TnB.A00(c59371TnB7).compileStatement(AbstractC10760Rg.A0Z("DELETE FROM events WHERE _id in ", C59371TnB.A02(arrayListA0t)));
                                                                AbstractC058503g.A00(1002143966);
                                                                sQLiteStatementCompileStatement.execute();
                                                                AbstractC058503g.A00(1052965446);
                                                            }
                                                            sQLiteDatabaseA008.setTransactionSuccessful();
                                                            AbstractC058503g.A03(sQLiteDatabaseA008, 1896311136);
                                                            if (num2 == C0RG.A00) {
                                                                jMax = Math.max(jMax, srd.A00);
                                                            } else if (num2 == C0RG.A0N) {
                                                                HashMap mapA0w6 = AnonymousClass001.A0w();
                                                                Iterator it4 = arrayListA0t.iterator();
                                                                while (it4.hasNext()) {
                                                                    String str11 = ((SRB) ((SRH) ((AbstractC57719Stt) it4.next())).A01).A04;
                                                                    mapA0w6.put(str11, !mapA0w6.containsKey(str11) ? 1 : Integer.valueOf(AnonymousClass001.A02(mapA0w6.get(str11)) + 1));
                                                                }
                                                                SQLiteDatabase sQLiteDatabaseA009 = C59371TnB.A00(c59371TnB3);
                                                                C59371TnB.A03(sQLiteDatabaseA009, c59371TnB3);
                                                                Iterator itA103 = AnonymousClass001.A10(mapA0w6);
                                                                while (itA103.hasNext()) {
                                                                    c57206Sio.A03.ClS(SYX.INVALID_PAYLOD, AnonymousClass001.A0j(AnonymousClass001.A13(itA103)), AnonymousClass001.A02(r5.getValue()));
                                                                }
                                                                sQLiteDatabaseA009.setTransactionSuccessful();
                                                                AbstractC058503g.A03(sQLiteDatabaseA009, 1896311136);
                                                            }
                                                        } catch (Throwable th17) {
                                                            AbstractC058503g.A03(sQLiteDatabaseA008, -274389898);
                                                            throw th17;
                                                        }
                                                    } catch (MalformedURLException e4) {
                                                        throw new IllegalArgumentException(AbstractC10760Rg.A0Z("Invalid url: ", str8), e4);
                                                    }
                                                } else {
                                                    c57148Sh1 = new C57148Sh1();
                                                    c57148Sh1.A02 = url2;
                                                    c57148Sh1.A00 = sr5;
                                                    c57148Sh1.A01 = str;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    i = 5;
                                                    do {
                                                        httpURLConnection = (HttpURLConnection) c57148Sh1.A02.openConnection();
                                                        httpURLConnection.setConnectTimeout(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                                                        httpURLConnection.setReadTimeout(tn8.A00);
                                                        httpURLConnection.setDoOutput(true);
                                                        httpURLConnection.setInstanceFollowRedirects(false);
                                                        httpURLConnection.setRequestMethod("POST");
                                                        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.0"));
                                                        strA00 = AbstractC76793hO.A00(2);
                                                        httpURLConnection.setRequestProperty(strA00, "gzip");
                                                        String strA00132 = AbstractC50862Ofx.A00(25);
                                                        String strA00142 = AnonymousClass000.A00(170);
                                                        httpURLConnection.setRequestProperty(strA00142, strA00132);
                                                        httpURLConnection.setRequestProperty(C18M.A00(60), "gzip");
                                                        str = c57148Sh1.A01;
                                                        if (str != null) {
                                                        }
                                                        c0fbA01 = C0F9.A01(httpURLConnection, -793538524);
                                                        gZIPOutputStream = new GZIPOutputStream(c0fbA01);
                                                        tn8.A05.A00(new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)), c57148Sh1.A00);
                                                        gZIPOutputStream.close();
                                                        c0fbA01.close();
                                                        responseCode = httpURLConnection.getResponseCode();
                                                        httpURLConnection.getHeaderField(strA00142);
                                                        httpURLConnection.getHeaderField(strA00);
                                                        if (responseCode != 302) {
                                                        }
                                                        URL url32 = new URL(httpURLConnection.getHeaderField("Location"));
                                                        j = 0;
                                                        c57149Sh2 = new C57149Sh2();
                                                        c57149Sh2.A00 = responseCode;
                                                        c57149Sh2.A02 = url32;
                                                        c57149Sh2.A01 = j;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        url = c57149Sh2.A02;
                                                        if (url != null) {
                                                        }
                                                    } while (i >= 1);
                                                    int i72 = c57149Sh2.A00;
                                                    if (i72 != 200) {
                                                    }
                                                    num2 = srd.A01;
                                                    if (num2 == C0RG.A01) {
                                                    }
                                                }
                                            }
                                            srd = new SRD(num, -1L);
                                            num2 = srd.A01;
                                            if (num2 == C0RG.A01) {
                                            }
                                        } finally {
                                        }
                                    } catch (Throwable th18) {
                                        AbstractC058503g.A03(sQLiteDatabaseA006, -274389898);
                                        throw th18;
                                    }
                                } finally {
                                }
                            } catch (Throwable th19) {
                                AbstractC058503g.A03(sQLiteDatabaseA004, -274389898);
                                throw th19;
                            }
                        }
                    }
                } catch (Throwable th20) {
                    throw th20;
                }
            } catch (Throwable th21) {
                AbstractC058503g.A03(sQLiteDatabaseA00, -274389898);
            }
        } finally {
            runnable.run();
        }
    }
}
