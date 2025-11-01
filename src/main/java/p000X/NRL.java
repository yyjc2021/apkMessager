package p000X;

import android.location.OnNmeaMessageListener;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.EvictingQueue;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NRL implements OnNmeaMessageListener {
    public final /* synthetic */ MYM A00;

    public NRL(MYM mym) {
        this.A00 = mym;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02b4 A[Catch: Exception -> 0x004d, TryCatch #1 {Exception -> 0x004d, blocks: (B:211:0x0059, B:213:0x0067, B:215:0x006e, B:217:0x0076, B:219:0x007e, B:220:0x0082, B:222:0x0088, B:224:0x0090, B:225:0x0092, B:230:0x009b, B:232:0x00a9, B:234:0x00bb, B:235:0x00bf, B:237:0x00d9, B:238:0x00df, B:240:0x00e7, B:242:0x00ef, B:244:0x00f7, B:246:0x00ff, B:247:0x0109, B:249:0x010f, B:250:0x011e, B:252:0x0124, B:254:0x012a, B:255:0x012c, B:258:0x0132, B:260:0x013c, B:262:0x014c, B:263:0x0154, B:265:0x0160, B:267:0x016a, B:295:0x01f1, B:272:0x018a, B:277:0x01a1, B:280:0x01ac, B:283:0x01ba, B:286:0x01c8, B:289:0x01d6, B:292:0x01e4, B:296:0x01f7, B:298:0x0203, B:300:0x020d, B:301:0x0219, B:303:0x0225, B:305:0x022f, B:306:0x023b, B:308:0x0247, B:310:0x0251, B:311:0x0259, B:314:0x0281, B:318:0x02a8, B:319:0x02ae, B:321:0x02b4, B:323:0x02c2, B:324:0x02c4, B:330:0x02cc, B:315:0x0286, B:317:0x02a4, B:325:0x02c5, B:326:0x02c8), top: B:338:0x0059, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // android.location.OnNmeaMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onNmeaMessage(String str, long j) throws NumberFormatException {
        String strGroup;
        ?? SingletonList;
        Iterator it;
        double d;
        ScheduledFuture scheduledFuture;
        MQX mqx = new MQX();
        mqx.A00 = j;
        mqx.A01 = str;
        MYM mym = this.A00;
        synchronized (mym.A07) {
            ScheduledFuture scheduledFuture2 = mym.A0F;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(false);
                mym.A0F = null;
            }
            mym.A0B.add(mqx);
            if (mym.A04.now() - mym.A00 > mym.A01 && (scheduledFuture = mym.A0E) != null) {
                scheduledFuture.cancel(true);
                mym.A0E = null;
                synchronized (mym) {
                    mym.A00();
                }
            }
        }
        Iterator it2 = mym.A0C.iterator();
        while (it2.hasNext()) {
            C48617NCl c48617NCl = (C48617NCl) it2.next();
            try {
                Matcher matcher = C48617NCl.A06.matcher(mqx.A01);
                if (matcher.find() && (strGroup = matcher.group(1)) != null && AbstractC44811L6q.A1Y(strGroup, C48617NCl.A05) && mqx.A00 > 0) {
                    String str2 = mqx.A01;
                    int i = 0;
                    for (int i2 = 0; i2 < str2.length(); i2++) {
                        if (str2.charAt(i2) == ',') {
                            i++;
                        }
                    }
                    if (i == 3 || i == 4) {
                        String str3 = mqx.A01;
                        long j2 = mqx.A00;
                        MYC myc = new MYC();
                        myc.A01 = j2;
                        myc.A06 = str3;
                        myc.A07 = strGroup;
                        myc.A08 = null;
                        myc.A05 = null;
                        myc.A03 = null;
                        myc.A02 = null;
                        myc.A04 = null;
                        myc.A00 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        SingletonList = Collections.singletonList(myc);
                        it = c48617NCl.A00.iterator();
                        while (it.hasNext()) {
                            NNS nns = ((C46760MOo) it.next()).A00;
                            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) SingletonList);
                            if (immutableListCopyOf != null) {
                                EvictingQueue evictingQueue = nns.A07;
                                synchronized (evictingQueue) {
                                    evictingQueue.addAll(immutableListCopyOf);
                                }
                            }
                        }
                    } else {
                        Pattern pattern = C48617NCl.A02;
                        String strReplace = mqx.A01;
                        Matcher matcher2 = pattern.matcher(strReplace);
                        if (matcher2.find()) {
                            String strGroup2 = matcher2.group();
                            if (!strGroup2.replaceAll("[0-9]", "").equals("")) {
                                strReplace = strReplace.replace(strGroup2, "");
                            }
                        }
                        String strReplaceAll = strReplace.replaceAll(C48617NCl.A04.pattern(), "");
                        if (strReplaceAll.charAt(strReplaceAll.length() - 1) != ',') {
                            strReplaceAll = strReplaceAll.concat(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                        if (!strReplaceAll.contains("S") && !strReplaceAll.contains("W") && !strReplaceAll.contains("E") && !strReplaceAll.contains("N")) {
                            Matcher matcher3 = C48617NCl.A07.matcher(strReplaceAll);
                            SingletonList = AnonymousClass001.A0t();
                            while (matcher3.find()) {
                                String strGroup3 = matcher3.group();
                                Double dValueOf = null;
                                Double dValueOf2 = null;
                                Double dValueOf3 = null;
                                String str4 = mqx.A01;
                                long j3 = mqx.A00;
                                int i3 = 0;
                                for (int i4 = 0; i4 < strGroup3.length(); i4++) {
                                    if (strGroup3.charAt(i4) == ',') {
                                        i3++;
                                    }
                                }
                                if (i3 == 3) {
                                    Pattern pattern2 = C48617NCl.A09;
                                    String str5 = mqx.A01;
                                    if (AbstractC44811L6q.A1Y(str5, pattern2)) {
                                        Matcher matcher4 = Pattern.compile(".*,([+-]?[0-9]*[.]?[0-9]+)[^0-9]?").matcher(str5);
                                        if (matcher4.find()) {
                                            strGroup3 = strGroup3.concat(matcher4.group(1));
                                        }
                                    }
                                }
                                Matcher matcher5 = C48617NCl.A0A.matcher(strGroup3);
                                if (matcher5.find() && !matcher5.group(1).isEmpty()) {
                                    double d2 = Double.parseDouble(matcher5.group(1));
                                    dValueOf3 = Double.valueOf(d2);
                                    if (strGroup.equals("GLGSV") && d2 < 65.0d) {
                                        d = 64.0d;
                                    } else if (strGroup.equals("GAGSV") && d2 < 301.0d) {
                                        d = 300.0d;
                                    } else if (strGroup.equals("GBGSV")) {
                                        d = 400.0d;
                                    } else if (strGroup.equals("QZGSV")) {
                                        d = 1000.0d;
                                    } else if (strGroup.equals("PQGSV")) {
                                        d = 2000.0d;
                                    } else if (strGroup.equals("BDGSV")) {
                                        d = 3000.0d;
                                    } else if (strGroup.equals("SBGSV")) {
                                        d = 4000.0d;
                                    } else if (strGroup.equals("GQGSV")) {
                                        d = 5000.0d;
                                    }
                                    dValueOf3 = Double.valueOf(d2 + d);
                                }
                                Matcher matcher6 = C48617NCl.A03.matcher(strGroup3);
                                if (matcher6.find() && !matcher6.group(1).isEmpty()) {
                                    dValueOf2 = Double.valueOf(Double.parseDouble(matcher6.group(1)));
                                }
                                Matcher matcher7 = C48617NCl.A01.matcher(strGroup3);
                                if (matcher7.find() && !matcher7.group(1).isEmpty()) {
                                    dValueOf = Double.valueOf(Double.parseDouble(matcher7.group(1)));
                                }
                                Matcher matcher8 = C48617NCl.A08.matcher(strGroup3);
                                Double dValueOf4 = Double.valueOf((!matcher8.find() || matcher8.group(1).isEmpty()) ? 0.0d : Double.parseDouble(matcher8.group(1)));
                                int iHashCode = mqx.hashCode();
                                MYC myc2 = new MYC();
                                myc2.A01 = j3;
                                myc2.A06 = str4;
                                myc2.A07 = strGroup;
                                myc2.A08 = strGroup3;
                                myc2.A05 = dValueOf3;
                                myc2.A03 = dValueOf2;
                                myc2.A02 = dValueOf;
                                myc2.A04 = dValueOf4;
                                myc2.A00 = iHashCode;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                SingletonList.add(myc2);
                            }
                            it = c48617NCl.A00.iterator();
                            while (it.hasNext()) {
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }
}
