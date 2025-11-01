package com.facebook.msys.mci.transcoder;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.media.MediaCodecInfo;
import android.net.Uri;
import android.util.Pair;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.msys.mci.Execution;
import com.facebook.msys.mci.MediaTranscoder;
import com.facebook.msys.mci.TraceLogger;
import com.facebook.msys.mci.TranscodeGifCompletionCallback;
import com.facebook.msys.mci.TranscodeImageCompletionCallback;
import com.facebook.msys.mci.TranscodeVideoCompletionCallback;
import com.facebook.msys.mci.VideoEdits;
import com.facebook.msys.mci.VideoSizeEstimatorCompletionCallback;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.collect.ImmutableMap;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11090Sv;
import p000X.AbstractC16250gj;
import p000X.AbstractC18060lY;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC50864Ofz;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53802QbY;
import p000X.AbstractC53950Qjh;
import p000X.AbstractC54022QmM;
import p000X.AbstractC54083QoE;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C09670Ly;
import p000X.C09U;
import p000X.C0C4;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RE;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22371AkX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2D2;
import p000X.C43376KeO;
import p000X.C43381KeT;
import p000X.C43384KeW;
import p000X.C43392Kee;
import p000X.C51313OqE;
import p000X.C51316OqH;
import p000X.C51764P1g;
import p000X.C51854P6l;
import p000X.C51857P6o;
import p000X.C52401Pmh;
import p000X.C52473Pnx;
import p000X.C52474Pny;
import p000X.C52533Pp0;
import p000X.C52594Pq1;
import p000X.C52601Pq8;
import p000X.C52666PrJ;
import p000X.C52835PuE;
import p000X.C52872Pus;
import p000X.C53444QHq;
import p000X.C53445QHr;
import p000X.C53477QJb;
import p000X.C53569QOl;
import p000X.C53575QOt;
import p000X.C53692QXa;
import p000X.C53695QXe;
import p000X.C53712QYt;
import p000X.C53718QYz;
import p000X.C53733QZw;
import p000X.C53734QZx;
import p000X.C53763Qaa;
import p000X.C53774Qan;
import p000X.C53861QhY;
import p000X.C53862QhZ;
import p000X.C53868Qhf;
import p000X.C53897QiD;
import p000X.C53906QiN;
import p000X.C53936QjG;
import p000X.C53971Qk8;
import p000X.C54044Qmv;
import p000X.C54098Qox;
import p000X.C54549RAk;
import p000X.C54550RAl;
import p000X.C54559RAu;
import p000X.C70403Kv;
import p000X.C86033zW;
import p000X.C8DA;
import p000X.C8DB;
import p000X.InterfaceC55819RqF;
import p000X.InterfaceC55860RrE;
import p000X.InterfaceC55875RrU;
import p000X.InterfaceC56076RvQ;
import p000X.InterfaceC76443fK;
import p000X.P1w;
import p000X.P21;
import p000X.P22;
import p000X.P23;
import p000X.P24;
import p000X.P25;
import p000X.P26;
import p000X.P63;
import p000X.P6D;
import p000X.P6T;
import p000X.PfR;
import p000X.Pfp;
import p000X.Q61;
import p000X.Q8M;
import p000X.Q8X;
import p000X.QBU;
import p000X.QFO;
import p000X.QGM;
import p000X.QJ4;
import p000X.QLI;
import p000X.QQI;
import p000X.QWX;
import p000X.QXG;
import p000X.QZ6;
import p000X.QZS;
import p000X.RA4;
import p000X.RA5;
import p000X.RA9;
import p000X.RBA;
import p000X.RBC;
import p000X.RBG;
import p000X.RBO;
import p000X.RC7;
import p000X.RCI;
import p000X.RCR;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class DefaultMediaTranscoder implements MediaTranscoder {
    public static MediaTranscoder A0J;
    public Context A00;
    public C0NH A01;
    public InterfaceC56076RvQ A02;
    public InterfaceC56076RvQ A03;
    public C70403Kv A04;
    public C53971Qk8 A05;
    public QLI A06;
    public P63 A07;
    public QFO A08;
    public QWX A09;
    public C52533Pp0 A0A;
    public QuickPerformanceLogger A0B;
    public C53861QhY A0C;
    public C52473Pnx A0D;
    public InterfaceC55875RrU A0E;
    public ExecutorService A0F;
    public ExecutorService A0G;
    public boolean A0H;
    public boolean A0I;

    public static final C52594Pq1 A00(Map map) throws NumberFormatException {
        boolean zA1U = false;
        boolean zA1U2 = false;
        boolean zA1U3 = false;
        String str = null;
        if (map != null) {
            boolean zContainsKey = map.containsKey("TARGET_IMAGE_SIZE_LIMIT");
            String strA00 = C18M.A00(5);
            if (zContainsKey) {
                try {
                    Object obj = map.get("TARGET_IMAGE_SIZE_LIMIT");
                    C24750yX.A0K(obj, strA00);
                    Integer.parseInt((String) obj);
                } catch (NumberFormatException unused) {
                }
            }
            if (map.containsKey("REMOVE_PII")) {
                C24750yX.A0K(map.get("REMOVE_PII"), "null cannot be cast to non-null type kotlin.Boolean");
            }
            if (map.containsKey("ENABLE_RESCALE_ON_ROTATE")) {
                C24750yX.A0K(map.get("ENABLE_RESCALE_ON_ROTATE"), "null cannot be cast to non-null type kotlin.Boolean");
            }
            if (map.containsKey("IS_PREVIEW")) {
                Object obj2 = map.get("IS_PREVIEW");
                C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                zA1U3 = AnonymousClass001.A1U(obj2);
            }
            if (map.containsKey("ENABLE_IMAGE_TRANSCODER_IN_MEMORY_CACHE")) {
                C24750yX.A0K(map.get("ENABLE_IMAGE_TRANSCODER_IN_MEMORY_CACHE"), "null cannot be cast to non-null type kotlin.Boolean");
            }
            if (map.containsKey("IS_HD")) {
                Object obj3 = map.get("IS_HD");
                C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                zA1U2 = AnonymousClass001.A1U(obj3);
            }
            if (map.containsKey("TRACE_ID")) {
                Object obj4 = map.get("TRACE_ID");
                C24750yX.A0K(obj4, strA00);
                str = (String) obj4;
            }
            if (map.containsKey("IS_ARMADILLO")) {
                Object obj5 = map.get("IS_ARMADILLO");
                C24750yX.A0K(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                zA1U = AnonymousClass001.A1U(obj5);
            }
        }
        C52594Pq1 c52594Pq1 = new C52594Pq1();
        c52594Pq1.A03 = zA1U3;
        c52594Pq1.A02 = zA1U2;
        c52594Pq1.A00 = str;
        c52594Pq1.A01 = zA1U;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52594Pq1;
    }

    public static final C52835PuE A01(DefaultMediaTranscoder defaultMediaTranscoder, ByteArrayOutputStream byteArrayOutputStream, String str, Map map, double d, double d2) throws NumberFormatException, IOException {
        C52835PuE c52835PuEA00;
        int iA00;
        Bitmap bitmapDecodeFile;
        boolean z;
        BitmapFactory.Options options;
        int i;
        C53971Qk8 c53971Qk8;
        IllegalArgumentException illegalArgumentException;
        String str2;
        int i2;
        Integer numValueOf;
        Integer numValueOf2;
        int iMin = Math.min((int) d, Integer.MAX_VALUE);
        int iMin2 = Math.min((int) d2, Integer.MAX_VALUE);
        C52594Pq1 c52594Pq1A00 = A00(map);
        if (str == null) {
            c52835PuEA00 = Q61.A00(AnonymousClass001.A0L("transcodeImage: inputFilePath must be provided"));
        } else {
            C53971Qk8 c53971Qk82 = defaultMediaTranscoder.A05;
            long jA0N = AbstractC50864Ofz.A0N(str);
            byteArrayOutputStream.reset();
            try {
                try {
                    iA00 = C0RE.A00(AbstractC18060lY.A00(new C54098Qox(str).A0V("Orientation", 1)));
                    try {
                        bitmapDecodeFile = BitmapFactory.decodeFile(str);
                        if (bitmapDecodeFile == null) {
                            C53971Qk8.A00(c53971Qk82, null, str, -1, -1, -1, -1);
                        }
                        z = c52594Pq1A00.A02;
                        options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                    } catch (IllegalArgumentException e) {
                        C53971Qk8.A00(c53971Qk82, e, str, -1, -1, -1, -1);
                        throw e;
                    }
                } catch (IOException e2) {
                    C70403Kv c70403Kv = c53971Qk82.A00;
                    if (c70403Kv != null) {
                        C70403Kv.A00(c70403Kv, new C43376KeO(e2, c70403Kv, str, 15));
                    }
                    throw e2;
                }
            } catch (IOException e3) {
                e = e3;
            }
            try {
                BitmapFactory.decodeFile(str, options);
                float f = iMin;
                float f2 = iMin2;
                options.inSampleSize = Math.min(C09670Ly.A01(Math.max(options.outWidth / f, options.outHeight / f2)), 4);
                options.inJustDecodeBounds = false;
                try {
                    Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(str, options);
                    if (bitmapDecodeFile2 == null) {
                        C53971Qk8.A00(c53971Qk82, null, str, options.outWidth, options.outHeight, iMin, iMin2);
                        e = AnonymousClass001.A0T("BitmapImageTranscoder: Unable to decode into a bitmap");
                    } else {
                        bitmapDecodeFile2.getWidth();
                        bitmapDecodeFile2.getHeight();
                        if (bitmapDecodeFile != null) {
                            bitmapDecodeFile = C53971Qk8.A02.A01(bitmapDecodeFile, c53971Qk82.A00, iA00);
                        }
                        C70403Kv c70403Kv2 = c53971Qk82.A00;
                        int i3 = iA00 % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
                        if (i3 != 0) {
                            float fMin = Math.min(Math.min(f / bitmapDecodeFile2.getWidth(), f2 / bitmapDecodeFile2.getHeight()), 1.0f);
                            Matrix matrixA0T = AbstractC36435HSq.A0T();
                            matrixA0T.postScale(fMin, fMin);
                            matrixA0T.postRotate(i3);
                            try {
                                int width = bitmapDecodeFile2.getWidth();
                                int height = bitmapDecodeFile2.getHeight();
                                AbstractC11090Sv.A00(bitmapDecodeFile2);
                                bitmapDecodeFile2 = Bitmap.createBitmap(bitmapDecodeFile2, 0, 0, width, height, matrixA0T, true);
                                C24750yX.A0C(bitmapDecodeFile2);
                            } catch (IllegalArgumentException e4) {
                                if (c70403Kv2 == null) {
                                    throw e4;
                                }
                                C70403Kv.A00(c70403Kv2, new C22371AkX(44, e4, c70403Kv2));
                                throw e4;
                            }
                        }
                        int width2 = bitmapDecodeFile2.getWidth();
                        int height2 = bitmapDecodeFile2.getHeight();
                        if (height2 > iMin2 || width2 > iMin) {
                            int i4 = iMin * height2;
                            int i5 = iMin2 * width2;
                            if (i4 < i5) {
                                iMin2 = i4 / width2;
                            } else {
                                iMin = i5 / height2;
                            }
                            numValueOf = Integer.valueOf(iMin);
                            numValueOf2 = Integer.valueOf(iMin2);
                        } else {
                            numValueOf = Integer.valueOf(width2);
                            numValueOf2 = Integer.valueOf(height2);
                        }
                        Pair pairCreate = Pair.create(numValueOf, numValueOf2);
                        C24750yX.A0C(pairCreate);
                        Number number = (Number) pairCreate.first;
                        Number number2 = (Number) pairCreate.second;
                        QLI qli = c53971Qk82.A01;
                        int i6 = (int) (qli.A06 * 100.0d);
                        double d3 = qli.A08 * 100.0d;
                        int iMax = z ? Math.max(C53695QXe.A00(height2, width2, i6, (int) d3, true), qli.A0B) : C53695QXe.A00(height2, width2, i6, (int) d3, false);
                        int iIntValue = number.intValue();
                        if (width2 > iIntValue || height2 > number2.intValue()) {
                            try {
                                int iA0D = AbstractC50863Ofy.A0D(number2);
                                AbstractC11090Sv.A00(bitmapDecodeFile2);
                                if (!Bitmap.createScaledBitmap(bitmapDecodeFile2, iIntValue, iA0D, true).compress(Bitmap.CompressFormat.JPEG, iMax, byteArrayOutputStream)) {
                                    int size = byteArrayOutputStream.size();
                                    if (c70403Kv2 != null) {
                                        C70403Kv.A00(c70403Kv2, new C43384KeW(c70403Kv2, iMax, width2, height2, size, z));
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                double[] dArrA01 = C53971Qk8.A01(bitmapDecodeFile, BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length), c53971Qk82);
                                long size2 = byteArrayOutputStream.size();
                                double d4 = dArrA01[0];
                                Integer num = C0RG.A00;
                                c52835PuEA00 = new C52835PuE();
                                c52835PuEA00.A0A = num;
                                c52835PuEA00.A03 = width2;
                                c52835PuEA00.A01 = height2;
                                c52835PuEA00.A02 = iA00;
                                c52835PuEA00.A07 = jA0N;
                                c52835PuEA00.A06 = iIntValue;
                                c52835PuEA00.A04 = iA0D;
                                c52835PuEA00.A08 = size2;
                                c52835PuEA00.A05 = iMax;
                                c52835PuEA00.A09 = null;
                                c52835PuEA00.A00 = d4;
                            } catch (IllegalArgumentException e5) {
                                C18960nH.A0H("BitmapImageTranscoder", "transcodeImageHelper: invalid dimensions passed to bitmap scaling - ", e5);
                                int iA0D2 = AbstractC50863Ofy.A0D(number2);
                                if (c70403Kv2 != null) {
                                    C70403Kv.A00(c70403Kv2, new C43381KeT(c70403Kv2, iIntValue, e5, iA0D2, 0));
                                }
                                e = new IllegalArgumentException("transcodeImageHelper: invalid dimensions passed to bitmap scaling", e5);
                            }
                        } else {
                            if (!bitmapDecodeFile2.compress(Bitmap.CompressFormat.JPEG, iMax, byteArrayOutputStream)) {
                                int size3 = byteArrayOutputStream.size();
                                if (c70403Kv2 != null) {
                                    C70403Kv.A00(c70403Kv2, new C43384KeW(c70403Kv2, iMax, width2, height2, size3, z));
                                }
                            }
                            byte[] byteArray2 = byteArrayOutputStream.toByteArray();
                            double[] dArrA012 = C53971Qk8.A01(bitmapDecodeFile, BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length), c53971Qk82);
                            int size4 = byteArrayOutputStream.size();
                            double d5 = dArrA012[0];
                            Integer num2 = C0RG.A0C;
                            long j = size4;
                            c52835PuEA00 = new C52835PuE();
                            c52835PuEA00.A0A = num2;
                            c52835PuEA00.A03 = width2;
                            c52835PuEA00.A01 = height2;
                            c52835PuEA00.A02 = iA00;
                            c52835PuEA00.A07 = jA0N;
                            c52835PuEA00.A06 = width2;
                            c52835PuEA00.A04 = height2;
                            c52835PuEA00.A08 = j;
                            c52835PuEA00.A05 = iMax;
                            c52835PuEA00.A09 = null;
                            c52835PuEA00.A00 = d5;
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    c52835PuEA00 = Q61.A00(e);
                } catch (IllegalArgumentException e6) {
                    e = e6;
                    c53971Qk8 = c53971Qk82;
                    illegalArgumentException = e;
                    str2 = str;
                    i = options.outWidth;
                    i2 = options.outHeight;
                    C53971Qk8.A00(c53971Qk8, illegalArgumentException, str2, i, i2, iMin, iMin2);
                    throw e;
                }
            } catch (IllegalArgumentException e7) {
                e = e7;
                i = -1;
                c53971Qk8 = c53971Qk82;
                illegalArgumentException = e;
                str2 = str;
                i2 = -1;
            }
        }
        if (!c52835PuEA00.A00()) {
            C18960nH.A0N("DefaultMediaTranscoder", "transcodeImage: TranscodeResult from %s: %s", "BitmapImageTranscoder", c52835PuEA00);
        }
        String str3 = c52594Pq1A00.A00;
        if (c52835PuEA00.A00() && str3 != null) {
            TraceLogger.log(null, c52594Pq1A00.A01 ? 15 : 4, null, c52594Pq1A00.A03 ? 1156 : 1148, str3, null, 0, AbstractC16250gj.A1H(C18N.A0l(c52835PuEA00.A03), C18N.A0l(c52835PuEA00.A01), C18N.A0l(c52835PuEA00.A06), C18N.A0l(c52835PuEA00.A04), 0L, 0L, 0L, C18N.A0l(c52835PuEA00.A05), Long.valueOf(c52835PuEA00.A07), Long.valueOf(c52835PuEA00.A08), Long.valueOf(c52594Pq1A00.A02 ? 1L : 0L), Long.valueOf((long) (c52835PuEA00.A00 * 100.0d))));
        }
        return c52835PuEA00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.AbstractCollection, java.util.ArrayList] */
    private final C54044Qmv A02(Uri uri, Uri uri2, C52666PrJ c52666PrJ, boolean z) {
        Double d;
        TimeUnit timeUnit;
        C51764P1g c51764P1g;
        C17700kr c17700kr;
        String path = uri.getPath();
        if (path == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        File fileA0G = AnonymousClass001.A0G(path);
        Double d2 = c52666PrJ.A02;
        if ((d2 == null || d2.doubleValue() < 0.0d) && ((d = c52666PrJ.A01) == null || d.doubleValue() < 0.0d)) {
            timeUnit = TimeUnit.MILLISECONDS;
            c51764P1g = new C51764P1g(timeUnit, -1L, -1L);
        } else {
            long jA01 = AbstractC53950Qjh.A01(c52666PrJ.A02);
            long jA012 = AbstractC53950Qjh.A01(c52666PrJ.A01);
            timeUnit = TimeUnit.MILLISECONDS;
            c51764P1g = new C51764P1g(timeUnit, jA01, jA012);
        }
        if (z) {
            ?? A0u = AnonymousClass001.A0u(1);
            A0u.add(new C53906QiN(new C51764P1g(timeUnit, -1L, -1L), new P6T(c52666PrJ.A04 ? 0.0f : 1.0f)));
            c17700kr = A0u;
        } else {
            c17700kr = C17700kr.A00;
        }
        C53763Qaa c53763QaaA00 = AbstractC53802QbY.A00(this.A00, c51764P1g, fileA0G, C17700kr.A00, c17700kr);
        if (uri2 != null && this.A06.A0o) {
            String path2 = uri2.getPath();
            if (path2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C53897QiD c53897QiD = new C53897QiD(AnonymousClass001.A0G(path2));
            c53897QiD.A03 = new C51764P1g(timeUnit, -1L, -1L);
            AbstractC36438HSt.A1U(c53763QaaA00, new C53936QjG(PfR.A05, 0L), c53897QiD.A00());
        }
        return new C54044Qmv(c53763QaaA00);
    }

    public static final void A03(Uri uri, Uri uri2, InterfaceC56076RvQ interfaceC56076RvQ, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, C52666PrJ c52666PrJ, C53733QZw c53733QZw, C53734QZx c53734QZx, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        int i7;
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "source_type", (Object) (z ? "e2ee_default_media_transcoder" : "open_default_media_transcoder"));
        C24750yX.A0C(immutableMapM424of);
        C54550RAl c54550RAl = new C54550RAl(c53733QZw);
        QLI qli = defaultMediaTranscoder.A06;
        InterfaceC55860RrE interfaceC55860RrE = qli.A0G;
        C53477QJb c53477QJb = qli.A0H;
        if (interfaceC55860RrE == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (c53477QJb == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C54044Qmv c54044QmvA02 = defaultMediaTranscoder.A02(uri, uri2, c52666PrJ, qli.A0y);
        C24750yX.A0G(c54044QmvA02, 0);
        C52401Pmh c52401Pmh = new C52401Pmh();
        c52401Pmh.A00 = c54044QmvA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53575QOt c53575QOt = new C53575QOt("");
        c53575QOt.A0T = c52401Pmh;
        c53575QOt.A0g = true;
        c53575QOt.A0f = true;
        c53575QOt.A00(immutableMapM424of);
        c53575QOt.A06 = interfaceC55860RrE;
        c53575QOt.A05 = new C51316OqH(new C51313OqE());
        c53575QOt.A0N = c54550RAl;
        c53575QOt.A0M = new C54549RAk();
        C0M4 c0m4 = c53477QJb.A00;
        c53575QOt.A0Y = new RCI((Context) c0m4.get(), null, null, new C54559RAu(), new RBA(), null, new RBC(), c53477QJb.A02, null, c53477QJb.A03, c53477QJb.A01, AnonymousClass001.A0x());
        c53575QOt.A0a = new C51857P6o(defaultMediaTranscoder);
        c53575QOt.A0h = false;
        c53575QOt.A0i = c52666PrJ.A04;
        c53575QOt.A0O = c53734QZx;
        QuickPerformanceLogger quickPerformanceLogger = defaultMediaTranscoder.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(i5, i6, "mci_video_transcode_params", c53734QZx.toString());
        }
        RCR rcr = new RCR(uri, transcodeVideoCompletionCallback, defaultMediaTranscoder, c53733QZw, i, i2, i5, i6, i3, i4);
        QQI qqi = new QQI(c53575QOt);
        RC7 rc7 = new RC7(defaultMediaTranscoder.A00, interfaceC56076RvQ, qqi, rcr, C24750yX.A03(uri));
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(i5, i6, "mci_media_upload_params", qqi.toString());
        }
        try {
            rc7.DJh().DLM();
        } catch (InterruptedException e) {
            e = e;
            i7 = 7;
            A05(transcodeVideoCompletionCallback, defaultMediaTranscoder, e, i7, i, i2, i5, i6);
        } catch (ExecutionException e2) {
            e = e2;
            i7 = 8;
            A05(transcodeVideoCompletionCallback, defaultMediaTranscoder, e, i7, i, i2, i5, i6);
        }
    }

    public static final void A04(TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, C53774Qan c53774Qan, int i, int i2, int i3, int i4, int i5, int i6) {
        double d;
        int i7;
        int i8;
        C53734QZx c53734QZx;
        C53445QHr c53445QHrA01;
        QuickPerformanceLogger quickPerformanceLogger = defaultMediaTranscoder.A0B;
        if (quickPerformanceLogger != null) {
            quickPerformanceLogger.markerAnnotate(i5, i6, "mci_video_resize_result", c53774Qan.toString());
        }
        String strA03 = C24750yX.A03(Uri.fromFile(c53774Qan.A0M));
        double d2 = c53774Qan.A0J / 1000000.0d;
        QLI qli = defaultMediaTranscoder.A06;
        P63 p63 = defaultMediaTranscoder.A07;
        if (p63 == null || (c53734QZx = p63.A02) == null) {
            d = -1.0d;
        } else {
            if (p63.A03) {
                C52872Pus c52872Pus = c53734QZx.A0G;
                boolean z = c52872Pus != null ? c52872Pus.A04 : false;
                int i9 = c53734QZx.A08;
                if (i9 <= 1) {
                    i9 = c53774Qan.A07;
                }
                int i10 = c53734QZx.A06;
                if (i10 <= 1) {
                    i10 = c53774Qan.A06;
                }
                int i11 = (int) c53774Qan.A0H;
                int i12 = c53734QZx.A02;
                c53445QHrA01 = p63.A02(p63.A01, new QXG(i9, i10, i11, i12, c53734QZx.A0C, c53734QZx.A0A, (int) c53774Qan.A0I, i12, z));
            } else {
                C52872Pus c52872Pus2 = c53734QZx.A0G;
                boolean z2 = c52872Pus2 != null ? c52872Pus2.A04 : false;
                boolean zAreEqual = C24750yX.areEqual(Pfp.A0C.value, c52872Pus2 != null ? c52872Pus2.A02.value : null);
                String str = Pfp.A09.value;
                C52872Pus c52872Pus3 = c53734QZx.A0G;
                boolean zAreEqual2 = C24750yX.areEqual(str, c52872Pus3 != null ? c52872Pus3.A02.value : null);
                int i13 = c53734QZx.A08;
                if (i13 <= 1) {
                    i13 = c53774Qan.A07;
                }
                int i14 = c53734QZx.A06;
                if (i14 <= 1) {
                    i14 = c53774Qan.A06;
                }
                c53445QHrA01 = p63.A01(p63.A00, new C53718QYz(i13, i14, (int) c53774Qan.A0H, c53734QZx.A02, c53734QZx.A0C, c53734QZx.A0A, (int) c53774Qan.A0I, z2, false, zAreEqual, zAreEqual2));
            }
            d = c53445QHrA01.A00;
        }
        int i15 = c53774Qan.A0C;
        if (i15 == 90 || i15 == 270) {
            i7 = c53774Qan.A0B;
            i8 = c53774Qan.A0D;
        } else {
            i7 = c53774Qan.A0D;
            i8 = c53774Qan.A0B;
        }
        Execution.executeOnUtilityContext(new P25(transcodeVideoCompletionCallback, c53774Qan, strA03, d2, d, i, i2, i7, i3, i8, i4, qli.A0r), 0, 0L, false);
    }

    public static final void A05(TranscodeVideoCompletionCallback transcodeVideoCompletionCallback, DefaultMediaTranscoder defaultMediaTranscoder, Throwable th, int i, int i2, int i3, int i4, int i5) {
        QuickPerformanceLogger quickPerformanceLogger = defaultMediaTranscoder.A0B;
        if (quickPerformanceLogger != null && i4 != 0) {
            quickPerformanceLogger.markerAnnotate(i4, i5, "mci_video_transcode_failure", th.toString());
        }
        C0NH c0nh = defaultMediaTranscoder.A01;
        if (c0nh != null) {
            c0nh.DBK("DefaultMediaTranscoderVideoTranscodeFailure", "Exception while transcoding video", th, 100);
        }
        Execution.executeOnUtilityContext(new P21(transcodeVideoCompletionCallback, th, i2, i3, i), 0, 0L, false);
    }

    public static final void A06(DefaultMediaTranscoder defaultMediaTranscoder, Exception exc, String str) {
        C70403Kv c70403Kv = defaultMediaTranscoder.A04;
        if (c70403Kv != null) {
            C70403Kv.A00(c70403Kv, new C43376KeO(exc, c70403Kv, str, 16));
        }
    }

    public final Bitmap decodeBitmap(String str, double d, double d2) {
        String path;
        C70403Kv c70403Kv;
        Function0 c43376KeO;
        Integer numValueOf;
        Integer numValueOf2;
        Bitmap bitmap = null;
        if (str != null) {
            try {
                path = AbstractC53950Qjh.A02(str).getPath();
            } catch (IOException | IllegalArgumentException | SecurityException e) {
                C18960nH.A0N("DefaultMediaTranscoder", "decodeBitmap: Error parsing inputFileURL: %s, Exception %s", str, e);
                A06(this, e, str);
                return null;
            }
        } else {
            path = null;
        }
        int iMin = Math.min((int) d, Integer.MAX_VALUE);
        int iMin2 = Math.min((int) d2, Integer.MAX_VALUE);
        if (path == null) {
            A06(this, null, null);
            throw AnonymousClass001.A0P("decodeBitmap: At least one of input params should be not null");
        }
        try {
            int iA00 = C0RE.A00(AbstractC18060lY.A00(new C54098Qox(path).A0V("Orientation", 1)));
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(path);
            if (bitmapDecodeFile == null) {
                C18960nH.A0N("DefaultMediaTranscoder", "decodeBitmap: Error converting to bitmap: %s.", str);
                C70403Kv c70403Kv2 = this.A04;
                if (c70403Kv2 != null) {
                    C70403Kv.A00(c70403Kv2, new C43392Kee(c70403Kv2, null, path, -1, -1, -1, -1));
                }
                throw AnonymousClass001.A0P("decodeBitmap: Bitmap decoding fail");
            }
            Bitmap bitmapA01 = C53971Qk8.A02.A01(bitmapDecodeFile, this.A04, iA00);
            int width = bitmapA01.getWidth();
            int height = bitmapA01.getHeight();
            if (height > iMin2 || width > iMin) {
                int i = iMin * height;
                int i2 = iMin2 * width;
                if (i < i2) {
                    iMin2 = i / width;
                } else {
                    iMin = i2 / height;
                }
                numValueOf = Integer.valueOf(iMin);
                numValueOf2 = Integer.valueOf(iMin2);
            } else {
                numValueOf = Integer.valueOf(width);
                numValueOf2 = Integer.valueOf(height);
            }
            Pair pairCreate = Pair.create(numValueOf, numValueOf2);
            C24750yX.A0C(pairCreate);
            Number number = (Number) pairCreate.first;
            Number number2 = (Number) pairCreate.second;
            try {
                int iA0D = AbstractC50863Ofy.A0D(number);
                int iA0D2 = AbstractC50863Ofy.A0D(number2);
                AbstractC11090Sv.A00(bitmapA01);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapA01, iA0D, iA0D2, true);
                if (bitmapCreateScaledBitmap == null) {
                    try {
                        C18960nH.A0E("DefaultMediaTranscoder", "decodeBitmap: bitmap scaling returned null");
                        C70403Kv c70403Kv3 = this.A04;
                        if (c70403Kv3 != null) {
                            C70403Kv.A00(c70403Kv3, new C43381KeT(c70403Kv3, iA0D, null, iA0D2, 0));
                        }
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        bitmap = bitmapCreateScaledBitmap;
                        C18960nH.A0H("DefaultMediaTranscoder", "decodeBitmap: invalid dimensions passed to bitmap scaling - ", e);
                        int iA0D3 = AbstractC50863Ofy.A0D(number);
                        int iA0D4 = AbstractC50863Ofy.A0D(number2);
                        c70403Kv = this.A04;
                        if (c70403Kv != null) {
                            c43376KeO = new C43381KeT(c70403Kv, iA0D3, e, iA0D4, 0);
                            C70403Kv.A00(c70403Kv, c43376KeO);
                        }
                        return bitmap;
                    }
                }
                return bitmapCreateScaledBitmap;
            } catch (IllegalArgumentException e3) {
                e = e3;
            }
        } catch (IOException e4) {
            C18960nH.A0N("DefaultMediaTranscoder", "decodeBitmap: Error getting rotation: %s, Exception %s", str, e4);
            c70403Kv = this.A04;
            if (c70403Kv != null) {
                c43376KeO = new C43376KeO(e4, c70403Kv, path, 15);
                C70403Kv.A00(c70403Kv, c43376KeO);
            }
        }
    }

    @Override // com.facebook.msys.mci.MediaTranscoder
    public void estimateVideoSize(String str, long j, Double d, Double d2, Map map, VideoSizeEstimatorCompletionCallback videoSizeEstimatorCompletionCallback) {
        C18O.A1N(str, 0, videoSizeEstimatorCompletionCallback);
        Execution.executeOnUtilityContext(new P22(videoSizeEstimatorCompletionCallback, this, d, d2, str, j), 0, 0L, false);
    }

    public int getImageOrientation(String str) {
        int i = 0;
        if (str != null) {
            try {
                String path = AbstractC53950Qjh.A02(str).getPath();
                if (path == null) {
                    C18960nH.A0N("DefaultMediaTranscoder", "getImageOrientation: Error getting inputFilePath: %s", str);
                    return 0;
                }
                try {
                    i = 1;
                    switch (new C54098Qox(path).A0V("Orientation", 0)) {
                        case 2:
                            return 5;
                        case 3:
                            return 2;
                        case 4:
                            return 6;
                        case 5:
                            return 8;
                        case 6:
                            return 4;
                        case 7:
                            return 7;
                        case 8:
                            return 3;
                        default:
                            return 1;
                    }
                } catch (IOException e) {
                    C18960nH.A0N("DefaultMediaTranscoder", "getImageOrientation: Error getting rotation: %s, Exception %s", str, e);
                    C70403Kv c70403Kv = this.A04;
                    if (c70403Kv != null) {
                        C70403Kv.A00(c70403Kv, new C43376KeO(e, c70403Kv, path, 15));
                        return i;
                    }
                }
            } catch (IOException | IllegalArgumentException | SecurityException e2) {
                C18960nH.A0N("DefaultMediaTranscoder", "getImageOrientation: Error parsing inputFileURL: %s, Exception %s", str, e2);
                A06(this, e2, str);
                return 0;
            }
        }
        return i;
    }

    public final int getImageTranscodeQuality(Bitmap bitmap, Map map) throws NumberFormatException {
        if (bitmap == null) {
            C18960nH.A0E("DefaultMediaTranscoder", "getImageTranscodeQuality: Image bitmap is null");
            return 0;
        }
        C52594Pq1 c52594Pq1A00 = A00(map);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        QLI qli = this.A06;
        C53695QXe c53695QXe = C53971Qk8.A02;
        boolean z = c52594Pq1A00.A02;
        int iA00 = C53695QXe.A00(height, width, (int) (qli.A06 * 100.0d), (int) (qli.A08 * 100.0d), z);
        return z ? Math.max(iA00, qli.A0B) : iA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map getTranscodeConfig() {
        boolean z;
        boolean z2;
        Long l;
        Integer num;
        Integer num2;
        Double d;
        Double d2;
        HashMap mapA0w = AnonymousClass001.A0w();
        QLI qli = this.A06;
        mapA0w.put("NATIVE_TRANSCODE_ENABLE_JARVIS", Boolean.valueOf(qli.A0a));
        mapA0w.put("NATIVE_TRANSCODE_JARVIS_REWARD_SCALE_FACTOR", Double.valueOf(qli.A05));
        mapA0w.put("NATIVE_TRANSCODE_DEVICE_AR_CLASS", Integer.valueOf(qli.A0A));
        QWX qwx = this.A09;
        Double dValueOf = Double.valueOf(0.0d);
        boolean z3 = false;
        if (qwx != null) {
            C86033zW c86033zWB1j = ((InterfaceC76443fK) C273418w.A0D(qwx.A01)).B1j();
            mapA0w.put("NATIVE_TRANSCODE_DOWNLOAD_BANDWIDTH_KBPS", Double.valueOf((c86033zWB1j == null || (d2 = c86033zWB1j.A04) == null) ? 0.0d : d2.doubleValue()));
            C0M4 c0m4 = qwx.A01.A00;
            C86033zW c86033zWB1j2 = ((InterfaceC76443fK) c0m4.get()).B1j();
            mapA0w.put("NATIVE_TRANSCODE_UPLOAD_BANDWIDTH_KBPS", Double.valueOf((c86033zWB1j2 == null || (d = c86033zWB1j2.A08) == null) ? 0.0d : d.doubleValue()));
            Map map = QWX.A03;
            C0M4 c0m42 = qwx.A00.A00;
            AnonymousClass001.A1E("NATIVE_TRANSCODE_CONNECTION_TYPE", mapA0w, C18P.A03(C18N.A0m(((FbNetworkManager) c0m42.get()).A0J(), map)));
            AnonymousClass001.A1E("NATIVE_TRANSCODE_CONNECTION_SUBTYPE", mapA0w, C18P.A03(C18N.A0m(((FbNetworkManager) c0m42.get()).A0I(), QWX.A02)));
            C86033zW c86033zWB1j3 = ((InterfaceC76443fK) c0m4.get()).B1j();
            mapA0w.put("NATIVE_TRANSCODE_SIGNAL_STRENGTH_LEVEL", Float.valueOf((c86033zWB1j3 == null || (num2 = c86033zWB1j3.A0D) == null) ? 0.0f : num2.intValue()));
            C86033zW c86033zWB1j4 = ((InterfaceC76443fK) c0m4.get()).B1j();
            mapA0w.put("NATIVE_TRANSCODE_SIGNAL_STRENGTH_DBM", Float.valueOf((c86033zWB1j4 == null || (num = c86033zWB1j4.A0C) == null) ? 0.0f : num.intValue()));
            C86033zW c86033zWB1j5 = ((InterfaceC76443fK) c0m4.get()).B1j();
            mapA0w.put("NATIVE_TRANSCODE_RTT_AVG_MS", Double.valueOf((c86033zWB1j5 == null || (l = c86033zWB1j5.A0J) == null) ? 0.0d : l.longValue()));
        } else {
            mapA0w.put("NATIVE_TRANSCODE_DOWNLOAD_BANDWIDTH_KBPS", dValueOf);
            mapA0w.put("NATIVE_TRANSCODE_UPLOAD_BANDWIDTH_KBPS", dValueOf);
            mapA0w.put("NATIVE_TRANSCODE_CONNECTION_TYPE", 0);
            mapA0w.put("NATIVE_TRANSCODE_CONNECTION_SUBTYPE", 0);
            Float fA0o = AbstractC22355AkG.A0o();
            mapA0w.put("NATIVE_TRANSCODE_SIGNAL_STRENGTH_LEVEL", fA0o);
            mapA0w.put("NATIVE_TRANSCODE_SIGNAL_STRENGTH_DBM", fA0o);
            mapA0w.put("NATIVE_TRANSCODE_RTT_AVG_MS", dValueOf);
        }
        mapA0w.put("NATIVE_TRANSCODE_JARVIS_RISK_PREDICTOR_CONFIGS_JSON", qli.A0M);
        mapA0w.put("NATIVE_TRANSCODE_JARVIS_REWARD_PREDICTOR_CONFIGS_JSON", qli.A0L);
        mapA0w.put("ENABLE_RANDOMIZED_COMPRESSION_QUALITY", Boolean.valueOf(qli.A0j));
        mapA0w.put("ENABLE_NATIVE_TRANSCODING", Boolean.valueOf(qli.A0v));
        mapA0w.put("MAX_COMPRESSION_QUALITY", Double.valueOf(qli.A06));
        mapA0w.put("MAX_HD_COMPRESSION_QUALITY", Double.valueOf(qli.A07));
        mapA0w.put("MIN_COMPRESSION_QUALITY", Double.valueOf(qli.A08));
        mapA0w.put("ENABLE_FALLBACK_TO_JAVA_TRANSCODER", Boolean.valueOf(qli.A0m));
        double d3 = qli.A09;
        boolean z4 = d3 <= 0.0d || d3 >= 1.0d ? d3 == 1.0d : Math.random() < d3;
        if (qli.A0h) {
            z = z4;
        }
        mapA0w.put("ENABLE_PSNR", Boolean.valueOf(z));
        mapA0w.put("ENABLE_PSNR_SIMD", Boolean.valueOf(qli.A0i));
        mapA0w.put("USE_PROGRESSIVE_JPEG", Boolean.valueOf(qli.A0w));
        mapA0w.put("ENABLE_RAW_IMAGE_SUPPORT", Boolean.valueOf(qli.A0k));
        mapA0w.put("USE_EXISTING_SCAN_PROFILE", Boolean.valueOf(qli.A0s));
        double d4 = qli.A03;
        boolean z5 = d4 <= 0.0d || d4 >= 1.0d ? d4 == 1.0d : Math.random() < d4;
        if (qli.A0X) {
            z2 = z5;
        }
        mapA0w.put("ENABLE_UPLOAD_MOS", Boolean.valueOf(z2));
        double d5 = qli.A02;
        boolean z6 = d5 <= 0.0d || d5 >= 1.0d || !qli.A0W ? d5 == 1.0d : Math.random() < d5;
        if (qli.A0W && z6) {
            z3 = true;
        }
        mapA0w.put("ENABLE_MS_SSIM", Boolean.valueOf(z3));
        mapA0w.put("ENABLE_ROTATION_FOR_ALL_IMAGE_TYPES", Boolean.valueOf(qli.A0R));
        mapA0w.put("ENABLE_JPEGLI_CODEC", Boolean.valueOf(qli.A0c));
        mapA0w.put("SMOOTHING_FACTOR", Integer.valueOf(qli.A0E));
        mapA0w.put("PASSTHROUGH_THRESHOLD_KB", Integer.valueOf(qli.A0D));
        return mapA0w;
    }

    public void reportTranscodeFailure(int i) {
        String strA0V = i != 0 ? i != 1 ? i != 2 ? i != 3 ? AbstractC10760Rg.A0V("Transcode failure code: ", i) : "MCDMediaSendJobFailedTranscodeDueToMissingVideo" : "MCDMediaSendJobFailedTranscodeDueToMissingImage" : "MCDMediaSendJobFailedFileTooLarge" : "MCDMediaSendJobFailedTranscodingVideo";
        C0NH c0nh = this.A01;
        if (c0nh != null) {
            c0nh.DBJ("DefaultMediaTranscoderVideoTranscodeFailure", strA0V, 100);
        }
    }

    @Override // com.facebook.msys.mci.MediaTranscoder
    public void transcodeGif(String str, TranscodeGifCompletionCallback transcodeGifCompletionCallback) {
        C24750yX.A0G(transcodeGifCompletionCallback, 1);
        AbstractC50866Og1.A1G(new P1w(transcodeGifCompletionCallback));
    }

    @Override // com.facebook.msys.mci.MediaTranscoder
    public byte[] transcodeImage(String str, double d, double d2, String str2, Map map) {
        String path;
        if (str != null) {
            try {
                path = AbstractC53950Qjh.A02(str).getPath();
            } catch (IOException | IllegalArgumentException | SecurityException e) {
                C18960nH.A0N("DefaultMediaTranscoder", "transcodeImage: Error parsing inputFileURL: %s, Exception %s", str, e);
                A06(this, e, str);
                return null;
            }
        } else {
            path = null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (A01(this, byteArrayOutputStream, path, map, d, d2).A00()) {
            return byteArrayOutputStream.toByteArray();
        }
        return null;
    }

    @Override // com.facebook.msys.mci.MediaTranscoder
    public void transcodeImageAsync(String str, double d, double d2, String str2, Map map, TranscodeImageCompletionCallback transcodeImageCompletionCallback) {
        C24750yX.A0G(transcodeImageCompletionCallback, 5);
        ExecutorService executorService = this.A0F;
        if (executorService == null) {
            executorService = this.A0G;
        }
        executorService.execute(new P23(transcodeImageCompletionCallback, this, str, map, d, d2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:400:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x04f8 A[PHI: r10
      0x04f8: PHI (r10v10 android.net.Uri) = (r10v5 android.net.Uri), (r10v11 android.net.Uri) binds: [B:509:0x0318, B:581:0x04f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:644:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:677:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x0794  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.facebook.msys.mci.transcoder.DefaultMediaTranscoder] */
    @Override // com.facebook.msys.mci.MediaTranscoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void transcodeVideo(String str, VideoEdits videoEdits, long j, long j2, Map map, TranscodeVideoCompletionCallback transcodeVideoCompletionCallback) throws IOException {
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        C52666PrJ c52666PrJ;
        IOException iOExceptionA0H;
        int i2;
        C53861QhY c53861QhY;
        QFO qfo;
        C52473Pnx c52473Pnx;
        C53712QYt c53712QYt;
        C53718QYz c53718QYz;
        int i3;
        int i4;
        Integer numValueOf;
        double d;
        boolean z4;
        int iA02;
        ActivityManager activityManager;
        boolean z5;
        C53734QZx c53734QZxA04;
        String str2;
        int i5;
        int i6;
        int i7;
        P63 p63;
        double d2;
        C53445QHr c53445QHrA01;
        Double d3;
        Double d4;
        InterfaceC56076RvQ interfaceC56076RvQ;
        RBG rbgA00;
        String str3;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        String str4;
        String str5;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(transcodeVideoCompletionCallback, 5);
        boolean zA1U = false;
        DefaultMediaTranscoder defaultMediaTranscoder = map;
        if (map != null) {
            Object obj = defaultMediaTranscoder.get("QPL_MARKER_ID");
            iA01 = obj instanceof Integer ? AnonymousClass001.A01(obj) : 0;
            Object obj2 = defaultMediaTranscoder.get("QPL_INSTANCE_KEY");
            iA01 = obj2 instanceof Integer ? AnonymousClass001.A01(obj2) : 0;
            Object obj3 = defaultMediaTranscoder.get("IS_ARMADILLO");
            zA1U = obj3 instanceof Boolean ? AnonymousClass001.A1U(obj3) : false;
            Object obj4 = defaultMediaTranscoder.get("IS_OPEN");
            zA1U = obj4 instanceof Boolean ? AnonymousClass001.A1U(obj4) : false;
            defaultMediaTranscoder.get("IS_SHARED_ALBUM");
            defaultMediaTranscoder.get("REMOVE_PII");
            Object obj5 = defaultMediaTranscoder.get("IS_HD");
            if (obj5 instanceof Boolean) {
                zA1U = AnonymousClass001.A1U(obj5);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            defaultMediaTranscoder = this;
            Uri uriA02 = AbstractC53950Qjh.A02(str);
            QLI qli = defaultMediaTranscoder.A06;
            if (qli.A0Y) {
                z = true;
            } else {
                z = false;
                if (zA1U ? qli.A0Z : qli.A0b) {
                }
            }
            Context context = defaultMediaTranscoder.A00;
            C53733QZw c53733QZwA03 = AbstractC54083QoE.A03(context, uriA02, false);
            if (c53733QZwA03 == null) {
                iOExceptionA0H = AnonymousClass001.A0H("MediaMetadata is null");
                i2 = 3;
            } else {
                if (zA1U) {
                    z3 = defaultMediaTranscoder.A06.A0t;
                } else if (zA1U) {
                    z3 = defaultMediaTranscoder.A06.A0u;
                } else {
                    z2 = false;
                    C52533Pp0 c52533Pp0 = defaultMediaTranscoder.A0A;
                    Pair pairA03 = AbstractC53950Qjh.A03(c53733QZwA03, c52533Pp0 != null ? null : new QJ4(c52533Pp0.A02, c52533Pp0.A00, c52533Pp0.A01), zA1U);
                    Integer num = (Integer) pairA03.first;
                    Integer num2 = (Integer) pairA03.second;
                    int i8 = c53733QZwA03.A05;
                    int i9 = c53733QZwA03.A03;
                    i = c53733QZwA03.A04;
                    if (videoEdits != null) {
                        c52666PrJ = new C52666PrJ();
                        c52666PrJ.A03 = null;
                        c52666PrJ.A00 = 0;
                        c52666PrJ.A04 = false;
                        c52666PrJ.A02 = null;
                        c52666PrJ.A01 = null;
                        c52666PrJ.A05 = false;
                    } else {
                        Integer overlayImageRotationInDegrees = videoEdits.getOverlayImageRotationInDegrees();
                        String overlayImageUrl = videoEdits.getOverlayImageUrl();
                        int iIntValue = overlayImageRotationInDegrees != null ? overlayImageRotationInDegrees.intValue() : 0;
                        boolean isMuted = videoEdits.getIsMuted();
                        Double trimStartTimeInSeconds = videoEdits.getTrimStartTimeInSeconds();
                        Double trimEndTimeInSeconds = videoEdits.getTrimEndTimeInSeconds();
                        boolean wasTranscoded = videoEdits.getWasTranscoded();
                        videoEdits.getPreviewComposerSessionId();
                        c52666PrJ = new C52666PrJ();
                        c52666PrJ.A03 = overlayImageUrl;
                        c52666PrJ.A00 = iIntValue;
                        c52666PrJ.A04 = isMuted;
                        c52666PrJ.A02 = trimStartTimeInSeconds;
                        c52666PrJ.A01 = trimEndTimeInSeconds;
                        c52666PrJ.A05 = wasTranscoded;
                        if (iIntValue != 0 && iIntValue != 90 && iIntValue != 180 && iIntValue != 270) {
                            throw AnonymousClass001.A0L("Failed requirement.");
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (i == 90) {
                        boolean z6 = false;
                        int i10 = i8;
                        int i11 = i9;
                        if (i == 270) {
                            z6 = true;
                            i10 = i9;
                            i11 = i8;
                        }
                        if (i10 >= 1 && i11 >= 1) {
                            if (z) {
                                try {
                                    c53861QhY = defaultMediaTranscoder.A0C;
                                } catch (RuntimeException e) {
                                    C18960nH.A0N("DefaultMediaTranscoder", "transcodeVideo: Jarvis failed to predict transcoding decision, fallback to bitrate: %s, resolution: %s. Error msg: %s", num2, num, e.getMessage());
                                }
                                if (c53861QhY == null || (qfo = defaultMediaTranscoder.A08) == null || (c52473Pnx = defaultMediaTranscoder.A0D) == null) {
                                    numValueOf = num;
                                } else {
                                    c53861QhY.A02 = iA01;
                                    c53861QhY.A01 = iA01;
                                    C24750yX.A0G(context, 0);
                                    try {
                                        int iA07 = (int) AbstractC93734aB.A07(c53733QZwA03.A07);
                                        int i12 = (int) c53733QZwA03.A08;
                                        int iMin = Math.min(i9, i8);
                                        int i13 = (int) c53733QZwA03.A06;
                                        try {
                                            activityManager = (ActivityManager) context.getSystemService("activity");
                                        } catch (RuntimeException e2) {
                                            C18960nH.A0H("MsgrClientSideJarvisHelper", "Failed to get total mem size, Exception msg: %s", e2);
                                        }
                                        if (activityManager != null) {
                                            activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
                                            d = r1.totalMem / 1.073741824E9d;
                                        } else {
                                            d = 1.0d;
                                        }
                                        if (qfo != null) {
                                            C0M4 c0m4 = qfo.A00.A00;
                                            String strA07 = ((FbDataConnectionManager) c0m4.get()).A07();
                                            if (!C24750yX.areEqual(strA07, "HOTSPOT")) {
                                                z4 = C24750yX.areEqual(strA07, "WIFI");
                                                iA02 = (int) ((FbDataConnectionManager) c0m4.get()).A02();
                                            }
                                        } else {
                                            z4 = false;
                                            iA02 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                        }
                                        c53712QYt = new C53712QYt(d, iA07, i12, iMin, i13, 0, 0, iA02, z4);
                                    } catch (RuntimeException e3) {
                                        C18960nH.A0H("MsgrClientSideJarvisHelper", "Failed to prepare the Risk features, Exception msg: %s", e3);
                                        c53712QYt = null;
                                    }
                                    try {
                                        Pfp pfp = Pfp.A0C;
                                        String str6 = pfp.value;
                                        String str7 = c53733QZwA03.A0B;
                                        c53718QYz = new C53718QYz(i8, i9, (int) c53733QZwA03.A06, 30, 0, 0, 0, false, false, C24750yX.areEqual(str6, str7), C24750yX.areEqual(pfp.value, str7));
                                    } catch (RuntimeException e4) {
                                        C18960nH.A0H("MsgrClientSideJarvisHelper", "Failed to prepare the Reward features, Exception msg: %s", e4);
                                        c53718QYz = null;
                                    }
                                    C53444QHq c53444QHqA01 = C53861QhY.A01(c53861QhY, qli.A0I, c53718QYz, c52473Pnx, c53712QYt, c53733QZwA03.A07, qli.A0d ? qli.A0F : 0L);
                                    if (c53444QHqA01 != null && (i3 = c53444QHqA01.A00) > 0 && (i4 = c53444QHqA01.A01) > 0) {
                                        Integer numValueOf2 = Integer.valueOf(i3);
                                        int iMax = (int) (i4 * ((Math.max(i11, i10) * 1.0d) / Math.min(i10, i11)));
                                        numValueOf = Integer.valueOf(iMax);
                                        if (iMax <= 0) {
                                            throw AnonymousClass001.A0T("Jarvis failed to predict or convert to longer dimension! Falling back to default settings.");
                                        }
                                        num2 = numValueOf2;
                                    }
                                }
                            }
                            if (zA1U) {
                                numValueOf = Integer.valueOf(Math.max(AbstractC50863Ofy.A0D(numValueOf), AbstractC50863Ofy.A0D(num)));
                            }
                            String str8 = c52666PrJ.A03;
                            Uri uriFromFile = null;
                            if (str8 != null && str8.length() != 0) {
                                File fileA0G = AnonymousClass001.A0G(str8);
                                if (fileA0G.exists()) {
                                    uriFromFile = Uri.fromFile(fileA0G);
                                } else {
                                    C18960nH.A0N("DefaultMediaTranscoder", "Overlay file path for video edits does not point to a valid file (%s)", fileA0G);
                                }
                            }
                            int i14 = c52666PrJ.A00;
                            C52872Pus c52872PusA00 = null;
                            if (uriFromFile != null && uriFromFile.getPath() != null && (i14 != 0 || defaultMediaTranscoder.A06.A0o)) {
                                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(uriFromFile.getPath());
                                if (bitmapDecodeFile != null) {
                                    Bitmap bitmapA01 = C53971Qk8.A02.A01(bitmapDecodeFile, defaultMediaTranscoder.A04, i14 % 180);
                                    try {
                                        File fileALx = defaultMediaTranscoder.A0E.ALx("overlay_", ".rotated.png");
                                        if (fileALx == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        try {
                                            FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileALx);
                                            try {
                                                bitmapA01.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStreamA0b);
                                                fileOutputStreamA0b.close();
                                                uriFromFile = Uri.fromFile(fileALx);
                                                if (uriFromFile == null) {
                                                }
                                            } finally {
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            str5 = "transcodeVideo: Error while writing rotated overlay";
                                            C18960nH.A0H("DefaultMediaTranscoder", str5, e);
                                            uriFromFile = null;
                                            C53868Qhf c53868QhfA00 = C53868Qhf.A00(AbstractC50863Ofy.A0D(numValueOf), AbstractC50863Ofy.A0D(num2));
                                            boolean z7 = !qli.A0P;
                                            z5 = qli.A0o;
                                            c53734QZxA04 = AbstractC54022QmM.A04(c53733QZwA03, c53868QhfA00, null, z7, z5);
                                            if (z5) {
                                            }
                                            if (defaultMediaTranscoder.A0H) {
                                            }
                                            if (uriFromFile != null) {
                                                if (z6) {
                                                }
                                            } else if (z6) {
                                            }
                                            i7 = i6;
                                            p63 = defaultMediaTranscoder.A07;
                                            if (p63 != null) {
                                            }
                                            int iIntValue2 = numValueOf.intValue();
                                            int iIntValue3 = num2.intValue();
                                            int i15 = qli.A0C;
                                            if (!qli.A0d) {
                                            }
                                            if (defaultMediaTranscoder.A06.A0l) {
                                                if (p63 != null) {
                                                }
                                                Execution.executeOnUtilityContext(new P24(transcodeVideoCompletionCallback, c53733QZwA03, str, AbstractC36437HSs.A00(c53733QZwA03.A07), d2, i10, i11), 0, 0L, false);
                                                return;
                                            } else {
                                                if (p63 != null) {
                                                }
                                                Execution.executeOnUtilityContext(new P24(transcodeVideoCompletionCallback, c53733QZwA03, str, AbstractC36437HSs.A00(c53733QZwA03.A07), d2, i10, i11), 0, 0L, false);
                                                return;
                                            }
                                            if (zA1U) {
                                            }
                                            if (interfaceC56076RvQ == null) {
                                            }
                                            P6D p6d = new P6D(uriA02, transcodeVideoCompletionCallback, defaultMediaTranscoder, i10, i11, i5, i7, iA01, iA01);
                                            C54044Qmv c54044QmvA02 = defaultMediaTranscoder.A02(uriA02, uriFromFile, c52666PrJ, false);
                                            C53692QXa c53692QXa = new C53692QXa();
                                            c53692QXa.A08 = c53734QZxA04;
                                            c53692QXa.A0A = c54044QmvA02;
                                            c53692QXa.A09 = p6d;
                                            QLI qli2 = defaultMediaTranscoder.A06;
                                            c53692QXa.A0D = (!qli2.A0V || qli2.A0g) ? new C51854P6l(defaultMediaTranscoder) : null;
                                            if (c53733QZwA03.A0M) {
                                            }
                                            C53569QOl c53569QOl = new C53569QOl();
                                            c53569QOl.A0C = new QZ6(c53692QXa);
                                            c53569QOl.A00 = defaultMediaTranscoder.A00;
                                            c53569QOl.A07 = defaultMediaTranscoder.A0E;
                                            c53569QOl.A0E = defaultMediaTranscoder.A0G;
                                            c53569QOl.A0A = new RBO();
                                            c53569QOl.A08 = new RBA();
                                            c53569QOl.A09 = new RBC();
                                            c53569QOl.A01 = interfaceC56076RvQ;
                                            AbstractC54083QoE.A02(c53569QOl.A00());
                                            return;
                                        }
                                    } catch (IOException e6) {
                                        e = e6;
                                        str5 = "transcodeVideo: Unable to create a temp file for rotated overlay";
                                    }
                                }
                                uriFromFile = null;
                                C53868Qhf c53868QhfA002 = C53868Qhf.A00(AbstractC50863Ofy.A0D(numValueOf), AbstractC50863Ofy.A0D(num2));
                                boolean z72 = !qli.A0P;
                                z5 = qli.A0o;
                                c53734QZxA04 = AbstractC54022QmM.A04(c53733QZwA03, c53868QhfA002, null, z72, z5);
                            } else if (uriFromFile == null) {
                                C52474Pny c52474Pny = new C52474Pny();
                                c52474Pny.A01 = uriFromFile;
                                c52474Pny.A00 = 1.0f;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                int iA0D = AbstractC50863Ofy.A0D(numValueOf);
                                int iA0D2 = AbstractC50863Ofy.A0D(num2);
                                InterfaceC55819RqF interfaceC55819RqF = QBU.A00;
                                C24750yX.A0C(interfaceC55819RqF);
                                z5 = qli.A0o;
                                C24750yX.A0G(context, 0);
                                float f = i8 / i9;
                                if (i % 180 != 0) {
                                    f = 1.0f / f;
                                }
                                List<C52474Pny> listA07 = C24750yX.A07(c52474Pny);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                for (C52474Pny c52474Pny2 : listA07) {
                                    Uri uri = c52474Pny2.A01;
                                    if (uri == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C2D2 c2d2Be6 = interfaceC55819RqF.Be6(context, uri);
                                    float f2 = -1.0f;
                                    if (c2d2Be6 != null) {
                                        try {
                                            Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2Be6);
                                            int height = bitmapA0C.getHeight();
                                            int width = bitmapA0C.getWidth();
                                            if (width > 0 && height > 0) {
                                                f2 = width / height;
                                            }
                                        } finally {
                                            try {
                                            } finally {
                                            }
                                        }
                                    }
                                    String string = uri.toString();
                                    float f3 = c52474Pny2.A00;
                                    float fA00 = C18N.A00(f2 > 0.0f ? Float.valueOf((f3 * f) / f2) : 0);
                                    C52601Pq8 c52601Pq8 = new C52601Pq8();
                                    c52601Pq8.A00 = fA00;
                                    c52601Pq8.A02 = string;
                                    c52601Pq8.A01 = f3;
                                    c52601Pq8.A03 = true;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA0t.add(c52601Pq8);
                                }
                                ArrayList arrayListA1E = AbstractC16250gj.A1E(new RA5(true));
                                ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
                                Iterator it = arrayListA0t.iterator();
                                while (it.hasNext()) {
                                    C52601Pq8 c52601Pq82 = (C52601Pq8) it.next();
                                    RA4 ra4 = new RA4();
                                    ra4.A02 = true;
                                    Uri uriA04 = (c52601Pq82 == null || (str2 = c52601Pq82.A02) == null) ? null : C0C4.A04(str2);
                                    QZS qzs = new QZS();
                                    qzs.A00 = uriA04;
                                    qzs.A01 = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
                                    RA9 ra9 = new RA9();
                                    ra9.A09 = interfaceC55819RqF;
                                    float[] fArrA1Y = AbstractC50863Ofy.A1Y();
                                    ra9.A0H = fArrA1Y;
                                    ra9.A03 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                                    ra9.A0D = true;
                                    ra9.A0E = true;
                                    ra9.A0B = qzs;
                                    ra9.A0G = true;
                                    float[] fArr = qzs.A01;
                                    if (fArr == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C8DA c8da = new C8DA(fArr);
                                    ra9.A08 = c8da;
                                    android.opengl.Matrix.setIdentityM(fArrA1Y, 0);
                                    C8DB c8db = new C8DB(4);
                                    c8db.A00 = 5;
                                    c8db.A00(c8da, "aPosition");
                                    ra9.A06 = AbstractC50865Og0.A0T(c8db, new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f});
                                    ra9.A04 = uriA04;
                                    ra9.A0C = true;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ra4.A00 = ra9;
                                    if (c52601Pq82 != null) {
                                        ra4.A01 = c52601Pq82;
                                    } else if (uriA04 == null || !uriA04.equals(null)) {
                                        RA9.A00(ra9, true);
                                        ra9.A0B.A00 = null;
                                        ra9.A04 = null;
                                    }
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    arrayListA1R.add(ra4);
                                }
                                arrayListA1E.addAll(arrayListA1R);
                                c53734QZxA04 = AbstractC54022QmM.A04(c53733QZwA03, C53868Qhf.A00(iA0D, iA0D2), arrayListA1E, true, z5);
                                c53734QZxA04.A0B = 0;
                                c53734QZxA04.A0O = true;
                                c53734QZxA04.A03 = 5;
                                c53734QZxA04.A01 = iA0D2;
                                c53734QZxA04.A04 = iA0D2;
                            } else {
                                C53868Qhf c53868QhfA0022 = C53868Qhf.A00(AbstractC50863Ofy.A0D(numValueOf), AbstractC50863Ofy.A0D(num2));
                                boolean z722 = !qli.A0P;
                                z5 = qli.A0o;
                                c53734QZxA04 = AbstractC54022QmM.A04(c53733QZwA03, c53868QhfA0022, null, z722, z5);
                            }
                            if (z5) {
                                c53734QZxA04.A0B = 0;
                            }
                            if (defaultMediaTranscoder.A0H) {
                                if (!defaultMediaTranscoder.A0I) {
                                    MediaCodecInfo.CodecCapabilities codecCapabilitiesA01 = AbstractC54022QmM.A01();
                                    if (codecCapabilitiesA01 != null && (codecProfileLevelArr = codecCapabilitiesA01.profileLevels) != null) {
                                        C09U c09u = new C09U(codecProfileLevelArr);
                                        boolean z8 = false;
                                        boolean z9 = false;
                                        while (c09u.hasNext()) {
                                            int i16 = ((MediaCodecInfo.CodecProfileLevel) c09u.next()).profile;
                                            if (i16 == 2) {
                                                z8 = true;
                                            } else if (i16 == 1) {
                                                z9 = true;
                                            }
                                        }
                                        if (!z8) {
                                            str4 = z9 ? "baseline" : "main";
                                        }
                                        c52872PusA00 = Q8M.A00(str4);
                                    }
                                    c53734QZxA04.A0G = c52872PusA00;
                                } else if (qli.A0U) {
                                    c53734QZxA04.A0M = true;
                                }
                            }
                            if (uriFromFile != null ? !z5 : !qli.A0N) {
                                if (z6) {
                                    i5 = c53734QZxA04.A0A;
                                    i6 = c53734QZxA04.A0C;
                                } else {
                                    i5 = c53734QZxA04.A0C;
                                    i6 = c53734QZxA04.A0A;
                                }
                            }
                            i7 = i6;
                            p63 = defaultMediaTranscoder.A07;
                            if (p63 != null) {
                                p63.A02 = c53734QZxA04;
                            }
                            int iIntValue22 = numValueOf.intValue();
                            int iIntValue32 = num2.intValue();
                            int i152 = qli.A0C;
                            long j3 = !qli.A0d ? qli.A0F : 0L;
                            if ((defaultMediaTranscoder.A06.A0l || !((rbgA00 = Q8X.A00(new RBC(), str)) == null || (str3 = rbgA00.A08) == null || C24750yX.A0W(Pfp.A0B.value, 1, str3))) && (c52666PrJ.A05 || ((j3 <= 0 || c53733QZwA03.A08 <= j3) && (i152 <= 0 ? !(i8 > iIntValue22 || i9 > iIntValue22 || ((int) c53733QZwA03.A06) > iIntValue32) : c53733QZwA03.A08 < ((iIntValue32 * c53733QZwA03.A07) / ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS) + (i152 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)) && uriFromFile == null && (!(c52666PrJ.A04 && c53733QZwA03.A0M) && (((d3 = c52666PrJ.A02) == null || d3.doubleValue() < 0.0d) && ((d4 = c52666PrJ.A01) == null || d4.doubleValue() < 0.0d)))))) {
                                if (p63 != null) {
                                    if (p63.A03) {
                                        int i17 = (int) c53733QZwA03.A06;
                                        c53445QHrA01 = p63.A02(p63.A01, new QXG(i8, i9, i17, 30, i8, i9, i17, 30, false));
                                    } else {
                                        String str9 = Pfp.A0C.value;
                                        String str10 = c53733QZwA03.A0B;
                                        boolean zAreEqual = C24750yX.areEqual(str9, str10);
                                        boolean zAreEqual2 = C24750yX.areEqual(Pfp.A09.value, str10);
                                        int i18 = (int) c53733QZwA03.A06;
                                        c53445QHrA01 = p63.A01(p63.A00, new C53718QYz(i8, i9, i18, 30, i8, i9, i18, false, true, zAreEqual, zAreEqual2));
                                    }
                                    d2 = c53445QHrA01.A00;
                                } else {
                                    d2 = -1.0d;
                                }
                                Execution.executeOnUtilityContext(new P24(transcodeVideoCompletionCallback, c53733QZwA03, str, AbstractC36437HSs.A00(c53733QZwA03.A07), d2, i10, i11), 0, 0L, false);
                                return;
                            }
                            interfaceC56076RvQ = (zA1U || defaultMediaTranscoder.A06.A0e) ? defaultMediaTranscoder.A02 : defaultMediaTranscoder.A03;
                            if (interfaceC56076RvQ == null && z2 && qli.A0G != null && qli.A0H != null) {
                                if (defaultMediaTranscoder.A06.A0O) {
                                    A03(uriA02, uriFromFile, interfaceC56076RvQ, transcodeVideoCompletionCallback, defaultMediaTranscoder, c52666PrJ, c53733QZwA03, c53734QZxA04, i10, i11, i5, i7, iA01, iA01, zA1U);
                                    return;
                                } else {
                                    defaultMediaTranscoder.A0G.execute(new P26(uriA02, uriFromFile, interfaceC56076RvQ, transcodeVideoCompletionCallback, defaultMediaTranscoder, c52666PrJ, c53733QZwA03, c53734QZxA04, i10, i11, i5, i7, iA01, iA01, zA1U));
                                    return;
                                }
                            }
                            P6D p6d2 = new P6D(uriA02, transcodeVideoCompletionCallback, defaultMediaTranscoder, i10, i11, i5, i7, iA01, iA01);
                            C54044Qmv c54044QmvA022 = defaultMediaTranscoder.A02(uriA02, uriFromFile, c52666PrJ, false);
                            C53692QXa c53692QXa2 = new C53692QXa();
                            c53692QXa2.A08 = c53734QZxA04;
                            c53692QXa2.A0A = c54044QmvA022;
                            c53692QXa2.A09 = p6d2;
                            QLI qli22 = defaultMediaTranscoder.A06;
                            c53692QXa2.A0D = (!qli22.A0V || qli22.A0g) ? new C51854P6l(defaultMediaTranscoder) : null;
                            if (c53733QZwA03.A0M) {
                                if (c52666PrJ.A04) {
                                    c53692QXa2.A0K = true;
                                } else {
                                    new QGM().A00 = 2;
                                    C53862QhZ c53862QhZ = new C53862QhZ();
                                    c53692QXa2.A0U = false;
                                    c53692QXa2.A0E = c53862QhZ;
                                }
                            }
                            C53569QOl c53569QOl2 = new C53569QOl();
                            c53569QOl2.A0C = new QZ6(c53692QXa2);
                            c53569QOl2.A00 = defaultMediaTranscoder.A00;
                            c53569QOl2.A07 = defaultMediaTranscoder.A0E;
                            c53569QOl2.A0E = defaultMediaTranscoder.A0G;
                            c53569QOl2.A0A = new RBO();
                            c53569QOl2.A08 = new RBA();
                            c53569QOl2.A09 = new RBC();
                            c53569QOl2.A01 = interfaceC56076RvQ;
                            AbstractC54083QoE.A02(c53569QOl2.A00());
                            return;
                        }
                        iOExceptionA0H = AnonymousClass001.A0H("Unable to read video metadata");
                        i2 = 4;
                    }
                }
                z2 = z3;
                C52533Pp0 c52533Pp02 = defaultMediaTranscoder.A0A;
                Pair pairA032 = AbstractC53950Qjh.A03(c53733QZwA03, c52533Pp02 != null ? null : new QJ4(c52533Pp02.A02, c52533Pp02.A00, c52533Pp02.A01), zA1U);
                Integer num3 = (Integer) pairA032.first;
                Integer num22 = (Integer) pairA032.second;
                int i82 = c53733QZwA03.A05;
                int i92 = c53733QZwA03.A03;
                i = c53733QZwA03.A04;
                if (videoEdits != null) {
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (i == 90) {
                }
            }
            A05(transcodeVideoCompletionCallback, defaultMediaTranscoder, iOExceptionA0H, i2, 0, 0, iA01, iA01);
        } catch (IOException | IllegalArgumentException | SecurityException e7) {
            C18960nH.A0H("DefaultMediaTranscoder", "transcodeVideo: Error with source Uri", e7);
            A05(transcodeVideoCompletionCallback, defaultMediaTranscoder, e7, 2, 0, 0, iA01, iA01);
        }
    }
}
