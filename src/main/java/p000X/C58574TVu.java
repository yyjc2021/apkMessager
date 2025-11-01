package p000X;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.io.IOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.TVu */
/* loaded from: classes11.dex */
public final class C58574TVu {
    public C57247SjZ A00;
    public C57278SkC A01;
    public C57281SkF A02;
    public C57273Sk6 A03;
    public C57274Sk7 A04;
    public C57200Sid A05;
    public C57282SkG A06;
    public C57292Ske A07;
    public C57283SkH A08;
    public C57279SkD A09;
    public C57201Sie A0A;
    public C57275Sk8 A0B;
    public C57277SkA A0C;
    public C57276Sk9 A0D;
    public final Handler A0E;
    public final HandlerThread A0F;
    public final Map A0G = AnonymousClass001.A0w();
    public final Map A0H;
    public final Map A0I;
    public final Map A0J;
    public final Set A0K;

    public C58574TVu() {
        HandlerThread handlerThread = new HandlerThread("TAArrowLoggerHandlerThread", 10);
        AbstractC11190Tg.A00(handlerThread);
        this.A0F = handlerThread;
        handlerThread.start();
        this.A0E = new Handler(handlerThread.getLooper());
        this.A0K = Collections.synchronizedSet(AnonymousClass001.A0x());
        this.A0J = AbstractC44812L6r.A1D();
        this.A0I = AbstractC44812L6r.A1D();
        this.A0H = AbstractC44812L6r.A1D();
        C57277SkA c57277SkA = new C57277SkA();
        c57277SkA.A00 = 0;
        c57277SkA.A08 = AnonymousClass001.A0S();
        c57277SkA.A07 = this;
        c57277SkA.A0A = new List[]{AnonymousClass001.A0t(), AnonymousClass001.A0t()};
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A05(A00(64), "mTime", arrayListA0t, null);
        A05(A02(A02(A00(32), "mPort", arrayListA0t, 32), "mBytesRecd", arrayListA0t, 64), "mStreamId", arrayListA0t, null);
        S9X s9xA03 = A03("SocketRead", arrayListA0t);
        c57277SkA.A05 = s9xA03;
        c57277SkA.A06 = new C56479S9r(A04(s9xA03), 0);
        S9X s9x = c57277SkA.A05;
        c57277SkA.A05 = s9x;
        ArrayList arrayListA00 = S9X.A00(s9x);
        c57277SkA.A02 = AbstractC56225RyY.A0b(arrayListA00, 0);
        c57277SkA.A04 = AbstractC56225RyY.A0c(arrayListA00, 1);
        c57277SkA.A03 = AbstractC56225RyY.A0c(arrayListA00, 2);
        c57277SkA.A01 = AbstractC56225RyY.A0b(arrayListA00, 3);
        c57277SkA.A09 = arrayListA00;
        c57277SkA.A09 = arrayListA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c57277SkA;
        C57276Sk9 c57276Sk9 = new C57276Sk9();
        c57276Sk9.A00 = 0;
        c57276Sk9.A07 = AnonymousClass001.A0S();
        c57276Sk9.A06 = this;
        c57276Sk9.A09 = A08();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        A05(A02(A02(A00(64), "mTime", arrayListA0t2, 32), "mPort", arrayListA0t2, 32), "mBytesSent", arrayListA0t2, null);
        S9X s9xA032 = A03("SocketWrite", arrayListA0t2);
        c57276Sk9.A04 = s9xA032;
        c57276Sk9.A05 = new C56479S9r(A04(s9xA032), 1);
        S9X s9x2 = c57276Sk9.A04;
        c57276Sk9.A04 = s9x2;
        ArrayList arrayListA002 = S9X.A00(s9x2);
        c57276Sk9.A01 = AbstractC56225RyY.A0b(arrayListA002, 0);
        c57276Sk9.A03 = AbstractC56225RyY.A0c(arrayListA002, 1);
        c57276Sk9.A02 = AbstractC56225RyY.A0c(arrayListA002, 2);
        c57276Sk9.A08 = arrayListA002;
        c57276Sk9.A08 = arrayListA002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0D = c57276Sk9;
        C57201Sie c57201Sie = new C57201Sie();
        c57201Sie.A06 = AnonymousClass001.A0S();
        c57201Sie.A05 = this;
        c57201Sie.A08 = A08();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        A05(A02(A02(A00(64), "mTime", arrayListA0t3, 32), "mPort", arrayListA0t3, 32), "mRtx", arrayListA0t3, null);
        S9X s9xA033 = A03("ServerRetransmit", arrayListA0t3);
        c57201Sie.A03 = s9xA033;
        c57201Sie.A04 = new C56479S9r(A04(s9xA033), 2);
        S9X s9x3 = c57201Sie.A03;
        c57201Sie.A03 = s9x3;
        ArrayList arrayListA003 = S9X.A00(s9x3);
        c57201Sie.A00 = AbstractC56225RyY.A0b(arrayListA003, 0);
        c57201Sie.A01 = AbstractC56225RyY.A0c(arrayListA003, 1);
        c57201Sie.A02 = AbstractC56225RyY.A0c(arrayListA003, 2);
        c57201Sie.A07 = arrayListA003;
        c57201Sie.A07 = arrayListA003;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c57201Sie;
        C57273Sk6 c57273Sk6 = new C57273Sk6();
        c57273Sk6.A00 = 0;
        c57273Sk6.A06 = AnonymousClass001.A0S();
        c57273Sk6.A05 = this;
        c57273Sk6.A08 = A08();
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        A05(A01(A00(64), "mTime", arrayListA0t4), "mQuality", arrayListA0t4, null);
        S9X s9xA034 = A03("ConnectionQuality", arrayListA0t4);
        c57273Sk6.A02 = s9xA034;
        c57273Sk6.A04 = new C56479S9r(A04(s9xA034), 3);
        S9X s9x4 = c57273Sk6.A02;
        c57273Sk6.A02 = s9x4;
        ArrayList arrayListA004 = S9X.A00(s9x4);
        c57273Sk6.A01 = AbstractC56225RyY.A0b(arrayListA004, 0);
        c57273Sk6.A03 = AbstractC56225RyY.A0d(arrayListA004, 1);
        c57273Sk6.A07 = arrayListA004;
        c57273Sk6.A07 = arrayListA004;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c57273Sk6;
        C57275Sk8 c57275Sk8 = new C57275Sk8();
        c57275Sk8.A00 = 0;
        c57275Sk8.A07 = AnonymousClass001.A0S();
        c57275Sk8.A06 = this;
        c57275Sk8.A09 = A08();
        ArrayList arrayListA0t5 = AnonymousClass001.A0t();
        A05(A01(A00(64), "mTime", arrayListA0t5), "mRadio", arrayListA0t5, null);
        SUZ suz = SUZ.SINGLE;
        C56463S9b c56463S9b = new C56463S9b();
        c56463S9b.A00 = suz;
        A05(new C58438TFl(c56463S9b, null, true), "mDbm", arrayListA0t5, null);
        S9X s9xA035 = A03("SignalStrength", arrayListA0t5);
        c57275Sk8.A03 = s9xA035;
        c57275Sk8.A05 = new C56479S9r(A04(s9xA035), 4);
        S9X s9x5 = c57275Sk8.A03;
        c57275Sk8.A03 = s9x5;
        ArrayList arrayListA005 = S9X.A00(s9x5);
        c57275Sk8.A01 = AbstractC56225RyY.A0b(arrayListA005, 0);
        c57275Sk8.A04 = AbstractC56225RyY.A0d(arrayListA005, 1);
        c57275Sk8.A02 = (C56471S9j) arrayListA005.get(2);
        c57275Sk8.A08 = arrayListA005;
        c57275Sk8.A08 = arrayListA005;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = c57275Sk8;
        C57274Sk7 c57274Sk7 = new C57274Sk7();
        c57274Sk7.A00 = 0;
        c57274Sk7.A07 = AnonymousClass001.A0S();
        c57274Sk7.A06 = this;
        c57274Sk7.A09 = A08();
        ArrayList arrayListA0t6 = AnonymousClass001.A0t();
        A05(A01(A01(A00(64), "mTime", arrayListA0t6), "mNetworkType", arrayListA0t6), "mNetworkSubtype", arrayListA0t6, null);
        S9X s9xA036 = A03("ConnectivityChange", arrayListA0t6);
        c57274Sk7.A02 = s9xA036;
        c57274Sk7.A05 = new C56479S9r(A04(s9xA036), 5);
        S9X s9x6 = c57274Sk7.A02;
        c57274Sk7.A02 = s9x6;
        ArrayList arrayListA006 = S9X.A00(s9x6);
        c57274Sk7.A01 = AbstractC56225RyY.A0b(arrayListA006, 0);
        c57274Sk7.A04 = AbstractC56225RyY.A0d(arrayListA006, 1);
        c57274Sk7.A03 = AbstractC56225RyY.A0d(arrayListA006, 2);
        c57274Sk7.A08 = arrayListA006;
        c57274Sk7.A08 = arrayListA006;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c57274Sk7;
        C57283SkH c57283SkH = new C57283SkH();
        c57283SkH.A00 = 0;
        c57283SkH.A0k = AnonymousClass001.A0S();
        c57283SkH.A0h = this;
        c57283SkH.A0m = A08();
        C57184SiE c57184SiE = new C57184SiE();
        c57184SiE.A04 = this;
        c57184SiE.A06 = A08();
        ArrayList arrayListA0t7 = AnonymousClass001.A0t();
        A05(A01(new C58438TFl(new C56468S9g(), null, true), "mPropertyName", arrayListA0t7), "mPropertyValue", arrayListA0t7, null);
        S9X s9xA037 = A03("TigonProperty", arrayListA0t7);
        c57184SiE.A00 = s9xA037;
        c57184SiE.A03 = new C56479S9r(A04(s9xA037), 7);
        S9X s9x7 = c57184SiE.A00;
        c57184SiE.A00 = s9x7;
        ArrayList arrayListA007 = S9X.A00(s9x7);
        c57184SiE.A01 = AbstractC56225RyY.A0d(arrayListA007, 0);
        c57184SiE.A02 = AbstractC56225RyY.A0d(arrayListA007, 1);
        c57184SiE.A05 = arrayListA007;
        c57184SiE.A05 = arrayListA007;
        c57283SkH.A0j = c57184SiE;
        C58574TVu c58574TVu = c57283SkH.A0h;
        C57270Sk3 c57270Sk3 = new C57270Sk3();
        c57270Sk3.A02 = c58574TVu;
        c57270Sk3.A04 = A08();
        ArrayList arrayListA0t8 = AnonymousClass001.A0t();
        A05(A00(64), "mTimestamp", arrayListA0t8, null);
        A05(new C58438TFl(new C56466S9e(), null, true), "mIncremental", arrayListA0t8, null);
        A05(A00(32), "mUrgency", arrayListA0t8, null);
        S9X s9xA038 = A03("HttpPriorityChange", arrayListA0t8);
        c57270Sk3.A00 = s9xA038;
        c57270Sk3.A01 = new C56479S9r(A04(s9xA038), 11);
        c57270Sk3.A03 = c57270Sk3.A00(c57270Sk3.A00);
        c57283SkH.A0i = c57270Sk3;
        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
        A05(A02(A02(A02(A02(A02(A01(A02(A02(A02(A02(A02(A02(A02(A02(A00(64), "mTime", arrayListA0t9, 64), "mNetreqCreation", arrayListA0t9, 64), "mSent", arrayListA0t9, 64), "mTtfb", arrayListA0t9, 64), "mTtlb", arrayListA0t9, 64), "mReport", arrayListA0t9, 64), "mUplat", arrayListA0t9, 64), "mFirstByteFlushed", arrayListA0t9, 64), "mLastByteFlushed", arrayListA0t9), "mName", arrayListA0t9, 32), "mPort", arrayListA0t9, 64), "mRequestHeaderSize", arrayListA0t9, 64), "mRequestBodySize", arrayListA0t9, 64), "mResponseHeaderSize", arrayListA0t9, 64), "mResponseBodySize", arrayListA0t9, null);
        A05(new C58438TFl(new C56466S9e(), null, true), "mIsInflight", arrayListA0t9, null);
        A05(A01(A01(A01(A02(A02(A02(A02(A01(A02(A02(A01(A02(A01(A02(A01(A01(A02(new C58438TFl(new C56466S9e(), null, true), "mVideoIsPrefetch", arrayListA0t9, 32), "mRlrInKbps", arrayListA0t9), "mError", arrayListA0t9), "mRange", arrayListA0t9, 32), "mNewconn", arrayListA0t9), "mVideoId", arrayListA0t9, 32), "mVideoBitrate", arrayListA0t9), "mVideoStreamType", arrayListA0t9, 64), "mVideoStartMs", arrayListA0t9, 64), "mVideoDurationMs", arrayListA0t9), "mUri", arrayListA0t9, 64), "mBufferDurationMs", arrayListA0t9, 64), "mRequestId", arrayListA0t9, 64), "mEstimatedTtfbMs", arrayListA0t9, 64), "mEstimatedBandwidthBps", arrayListA0t9), "mProtocol", arrayListA0t9), "mQuicServerCid", arrayListA0t9), "mQuicClientCid", arrayListA0t9, null);
        A05(A02(A02(A02(new C58438TFl(new C56466S9e(), null, true), "mIsPushRequest", arrayListA0t9, 64), "mHttpStreamId", arrayListA0t9, 32), "mStatusCode", arrayListA0t9, 64), "mServerRtx", arrayListA0t9, null);
        A05(new C58438TFl(new S9Z(), null, true), "mTigonProperties", arrayListA0t9, A04(c57283SkH.A0j.A00));
        A05(new C58438TFl(new S9Z(), null, true), "mHttpPriorityChanges", arrayListA0t9, A04(c57283SkH.A0i.A00));
        S9X s9xA039 = A03("RequestResponseInfo", arrayListA0t9);
        c57283SkH.A0W = s9xA039;
        c57283SkH.A0g = new C56479S9r(A04(s9xA039), 6);
        S9X s9x8 = c57283SkH.A0W;
        c57283SkH.A0W = s9x8;
        ArrayList arrayListA008 = S9X.A00(s9x8);
        c57283SkH.A0G = AbstractC56225RyY.A0b(arrayListA008, 0);
        c57283SkH.A07 = AbstractC56225RyY.A0b(arrayListA008, 1);
        c57283SkH.A0E = AbstractC56225RyY.A0b(arrayListA008, 2);
        c57283SkH.A0H = AbstractC56225RyY.A0b(arrayListA008, 3);
        c57283SkH.A0I = AbstractC56225RyY.A0b(arrayListA008, 4);
        c57283SkH.A08 = AbstractC56225RyY.A0b(arrayListA008, 5);
        c57283SkH.A0J = AbstractC56225RyY.A0b(arrayListA008, 6);
        c57283SkH.A04 = AbstractC56225RyY.A0b(arrayListA008, 7);
        c57283SkH.A06 = AbstractC56225RyY.A0b(arrayListA008, 8);
        c57283SkH.A0Y = AbstractC56225RyY.A0d(arrayListA008, 9);
        c57283SkH.A0Q = AbstractC56225RyY.A0c(arrayListA008, 10);
        c57283SkH.A0A = AbstractC56225RyY.A0b(arrayListA008, 11);
        c57283SkH.A09 = AbstractC56225RyY.A0b(arrayListA008, 12);
        c57283SkH.A0D = AbstractC56225RyY.A0b(arrayListA008, 13);
        c57283SkH.A0C = AbstractC56225RyY.A0b(arrayListA008, 14);
        c57283SkH.A0M = (C56473S9l) arrayListA008.get(15);
        c57283SkH.A0O = (C56473S9l) arrayListA008.get(16);
        c57283SkH.A0R = AbstractC56225RyY.A0c(arrayListA008, 17);
        c57283SkH.A0X = AbstractC56225RyY.A0d(arrayListA008, 18);
        c57283SkH.A0c = AbstractC56225RyY.A0d(arrayListA008, 19);
        c57283SkH.A0P = AbstractC56225RyY.A0c(arrayListA008, 20);
        c57283SkH.A0e = AbstractC56225RyY.A0d(arrayListA008, 21);
        c57283SkH.A0T = AbstractC56225RyY.A0c(arrayListA008, 22);
        c57283SkH.A0f = AbstractC56225RyY.A0d(arrayListA008, 23);
        c57283SkH.A0L = AbstractC56225RyY.A0b(arrayListA008, 24);
        c57283SkH.A0K = AbstractC56225RyY.A0b(arrayListA008, 25);
        c57283SkH.A0d = AbstractC56225RyY.A0d(arrayListA008, 26);
        c57283SkH.A01 = AbstractC56225RyY.A0b(arrayListA008, 27);
        c57283SkH.A0B = AbstractC56225RyY.A0b(arrayListA008, 28);
        c57283SkH.A03 = AbstractC56225RyY.A0b(arrayListA008, 29);
        c57283SkH.A02 = AbstractC56225RyY.A0b(arrayListA008, 30);
        c57283SkH.A0Z = AbstractC56225RyY.A0d(arrayListA008, 31);
        c57283SkH.A0b = AbstractC56225RyY.A0d(arrayListA008, 32);
        c57283SkH.A0a = AbstractC56225RyY.A0d(arrayListA008, 33);
        c57283SkH.A0N = (C56473S9l) arrayListA008.get(34);
        c57283SkH.A05 = AbstractC56225RyY.A0b(arrayListA008, 35);
        c57283SkH.A0S = AbstractC56225RyY.A0c(arrayListA008, 36);
        c57283SkH.A0F = AbstractC56225RyY.A0b(arrayListA008, 37);
        c57283SkH.A0V = (C56476S9o) arrayListA008.get(38);
        c57283SkH.A0U = (C56476S9o) arrayListA008.get(39);
        c57283SkH.A0l = arrayListA008;
        c57283SkH.A0l = arrayListA008;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = c57283SkH;
        C57282SkG c57282SkG = new C57282SkG();
        c57282SkG.A00 = 0;
        c57282SkG.A0P = AnonymousClass001.A0S();
        c57282SkG.A0O = this;
        c57282SkG.A0R = A08();
        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
        A05(A01(A01(A01(A01(A01(A01(A01(A01(A01(A01(A02(A02(A02(A02(A02(A02(A02(A01(A00(32), "mSchemaVersion", arrayListA0t10), "mSessionId", arrayListA0t10, 64), "mSystemTime", arrayListA0t10, 64), "mMonotonicTime", arrayListA0t10, 64), "mSystemElapsedRealTime", arrayListA0t10, 64), "mSystemGnssTime", arrayListA0t10, 64), "mSkew", arrayListA0t10, 32), "mMissingFlowStatsCnt", arrayListA0t10, 64), "mDurationMs", arrayListA0t10), "mDeviceType", arrayListA0t10), "mAppVersion", arrayListA0t10), "mAppId", arrayListA0t10), "mYearClass", arrayListA0t10), "mOsVersion", arrayListA0t10), "mCountry", arrayListA0t10), "mCarrier", arrayListA0t10), "mTraceGk", arrayListA0t10), "mNetworkType", arrayListA0t10), "mNetworkSubtype", arrayListA0t10, null);
        A05(A01(new C58438TFl(new C56466S9e(), null, true), "mShouldSubtractTime", arrayListA0t10), "mTimezone", arrayListA0t10, null);
        S9X s9xA0310 = A03("MetaData", arrayListA0t10);
        c57282SkG.A0A = s9xA0310;
        c57282SkG.A0N = new C56479S9r(A04(s9xA0310), 8);
        S9X s9x9 = c57282SkG.A0A;
        c57282SkG.A0A = s9x9;
        ArrayList arrayListA009 = S9X.A00(s9x9);
        c57282SkG.A09 = AbstractC56225RyY.A0c(arrayListA009, 0);
        c57282SkG.A0J = AbstractC56225RyY.A0d(arrayListA009, 1);
        c57282SkG.A06 = AbstractC56225RyY.A0b(arrayListA009, 2);
        c57282SkG.A02 = AbstractC56225RyY.A0b(arrayListA009, 3);
        c57282SkG.A04 = AbstractC56225RyY.A0b(arrayListA009, 4);
        c57282SkG.A05 = AbstractC56225RyY.A0b(arrayListA009, 5);
        c57282SkG.A03 = AbstractC56225RyY.A0b(arrayListA009, 6);
        c57282SkG.A08 = AbstractC56225RyY.A0c(arrayListA009, 7);
        c57282SkG.A01 = AbstractC56225RyY.A0b(arrayListA009, 8);
        c57282SkG.A0F = AbstractC56225RyY.A0d(arrayListA009, 9);
        c57282SkG.A0C = AbstractC56225RyY.A0d(arrayListA009, 10);
        c57282SkG.A0B = AbstractC56225RyY.A0d(arrayListA009, 11);
        c57282SkG.A0M = AbstractC56225RyY.A0d(arrayListA009, 12);
        c57282SkG.A0I = AbstractC56225RyY.A0d(arrayListA009, 13);
        c57282SkG.A0E = AbstractC56225RyY.A0d(arrayListA009, 14);
        c57282SkG.A0D = AbstractC56225RyY.A0d(arrayListA009, 15);
        c57282SkG.A0L = AbstractC56225RyY.A0d(arrayListA009, 16);
        c57282SkG.A0H = AbstractC56225RyY.A0d(arrayListA009, 17);
        c57282SkG.A0G = AbstractC56225RyY.A0d(arrayListA009, 18);
        c57282SkG.A07 = (C56473S9l) arrayListA009.get(19);
        c57282SkG.A0K = AbstractC56225RyY.A0d(arrayListA009, 20);
        c57282SkG.A0Q = arrayListA009;
        c57282SkG.A0Q = arrayListA009;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c57282SkG;
        C57292Ske c57292Ske = new C57292Ske();
        c57292Ske.A00 = 0;
        c57292Ske.A0E = AnonymousClass001.A0S();
        c57292Ske.A0D = this;
        c57292Ske.A0G = A08();
        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
        A05(A02(A01(A01(A01(A02(A02(A02(A02(A02(A00(32), "mEntryType", arrayListA0t11, 64), "mTimestamp", arrayListA0t11, 32), "mTid", arrayListA0t11, 32), "mUniqueID", arrayListA0t11, 32), "mMarkerID", arrayListA0t11, 32), "mActionID", arrayListA0t11), "mName", arrayListA0t11), "mStringKey", arrayListA0t11), "mStringValue", arrayListA0t11, 64), "mExtra", arrayListA0t11, null);
        S9X s9xA0311 = A03("QPLEntry", arrayListA0t11);
        c57292Ske.A08 = s9xA0311;
        c57292Ske.A0C = new C56479S9r(A04(s9xA0311), 9);
        S9X s9x10 = c57292Ske.A08;
        c57292Ske.A08 = s9x10;
        ArrayList arrayListA0010 = S9X.A00(s9x10);
        c57292Ske.A04 = AbstractC56225RyY.A0c(arrayListA0010, 0);
        c57292Ske.A02 = AbstractC56225RyY.A0b(arrayListA0010, 1);
        c57292Ske.A06 = AbstractC56225RyY.A0c(arrayListA0010, 2);
        c57292Ske.A07 = AbstractC56225RyY.A0c(arrayListA0010, 3);
        c57292Ske.A05 = AbstractC56225RyY.A0c(arrayListA0010, 4);
        c57292Ske.A03 = AbstractC56225RyY.A0c(arrayListA0010, 5);
        c57292Ske.A09 = AbstractC56225RyY.A0d(arrayListA0010, 6);
        c57292Ske.A0A = AbstractC56225RyY.A0d(arrayListA0010, 7);
        c57292Ske.A0B = AbstractC56225RyY.A0d(arrayListA0010, 8);
        c57292Ske.A01 = AbstractC56225RyY.A0b(arrayListA0010, 9);
        c57292Ske.A0F = arrayListA0010;
        c57292Ske.A0F = arrayListA0010;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c57292Ske;
        C57279SkD c57279SkD = new C57279SkD();
        c57279SkD.A00 = 0;
        c57279SkD.A09 = AnonymousClass001.A0S();
        c57279SkD.A08 = this;
        c57279SkD.A0B = A08();
        ArrayList arrayListA0t12 = AnonymousClass001.A0t();
        A05(A02(A02(A02(A02(A00(64), "mTime", arrayListA0t12, 64), "mTotalRxBytes", arrayListA0t12, 64), "mTotalTxBytes", arrayListA0t12, 64), "mUidRxBytes", arrayListA0t12, 64), "mUidTxBytes", arrayListA0t12, null);
        S9X s9xA0312 = A03("RxTxBytes", arrayListA0t12);
        c57279SkD.A06 = s9xA0312;
        c57279SkD.A07 = new C56479S9r(A04(s9xA0312), 10);
        S9X s9x11 = c57279SkD.A06;
        c57279SkD.A06 = s9x11;
        ArrayList arrayListA0011 = S9X.A00(s9x11);
        c57279SkD.A01 = AbstractC56225RyY.A0b(arrayListA0011, 0);
        c57279SkD.A02 = AbstractC56225RyY.A0b(arrayListA0011, 1);
        c57279SkD.A03 = AbstractC56225RyY.A0b(arrayListA0011, 2);
        c57279SkD.A04 = AbstractC56225RyY.A0b(arrayListA0011, 3);
        c57279SkD.A05 = AbstractC56225RyY.A0b(arrayListA0011, 4);
        c57279SkD.A0A = arrayListA0011;
        c57279SkD.A0A = arrayListA0011;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c57279SkD;
        C57278SkC c57278SkC = new C57278SkC();
        c57278SkC.A00 = 0;
        c57278SkC.A09 = AnonymousClass001.A0S();
        c57278SkC.A08 = this;
        c57278SkC.A0B = A08();
        ArrayList arrayListA0t13 = AnonymousClass001.A0t();
        A05(A02(A02(A01(A01(A00(64), "mTimestamp", arrayListA0t13), "mNetworkType", arrayListA0t13), "mAnonGlobalCellId", arrayListA0t13, 32), "mArfcn", arrayListA0t13, 32), "mBandwidth", arrayListA0t13, null);
        S9X s9xA0313 = A03("CellIdentity", arrayListA0t13);
        c57278SkC.A04 = s9xA0313;
        c57278SkC.A07 = new C56479S9r(A04(s9xA0313), 12);
        S9X s9x12 = c57278SkC.A04;
        c57278SkC.A04 = s9x12;
        ArrayList arrayListA0012 = S9X.A00(s9x12);
        c57278SkC.A01 = AbstractC56225RyY.A0b(arrayListA0012, 0);
        c57278SkC.A06 = AbstractC56225RyY.A0d(arrayListA0012, 1);
        c57278SkC.A05 = AbstractC56225RyY.A0d(arrayListA0012, 2);
        c57278SkC.A02 = AbstractC56225RyY.A0c(arrayListA0012, 3);
        c57278SkC.A03 = AbstractC56225RyY.A0c(arrayListA0012, 4);
        c57278SkC.A0A = arrayListA0012;
        c57278SkC.A0A = arrayListA0012;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c57278SkC;
        C57281SkF c57281SkF = new C57281SkF();
        c57281SkF.A00 = 0;
        c57281SkF.A0J = AnonymousClass001.A0S();
        c57281SkF.A0I = this;
        c57281SkF.A0L = A08();
        ArrayList arrayListA0t14 = AnonymousClass001.A0t();
        A05(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A02(A01(A00(64), "mTimestamp", arrayListA0t14), "mNetworkType", arrayListA0t14, 32), "mLinkDownstreamBandwidth", arrayListA0t14, 32), "mLinkUpstreamBandwidth", arrayListA0t14, 32), "mCsiRsrp", arrayListA0t14, 32), "mCsiRsrq", arrayListA0t14, 32), "mCsiSinr", arrayListA0t14, 32), "mSsRsrp", arrayListA0t14, 32), "mSsRsrq", arrayListA0t14, 32), "mSsSinr", arrayListA0t14, 32), "mRsrp", arrayListA0t14, 32), "mRsrq", arrayListA0t14, 32), "mRssnr", arrayListA0t14, 32), "mRssi", arrayListA0t14, 32), "mCqi", arrayListA0t14, null);
        S9X s9xA0314 = A03("CellSignalStrength", arrayListA0t14);
        c57281SkF.A0F = s9xA0314;
        c57281SkF.A0H = new C56479S9r(A04(s9xA0314), 13);
        S9X s9x13 = c57281SkF.A0F;
        c57281SkF.A0F = s9x13;
        ArrayList arrayListA0013 = S9X.A00(s9x13);
        c57281SkF.A01 = AbstractC56225RyY.A0b(arrayListA0013, 0);
        c57281SkF.A0G = AbstractC56225RyY.A0d(arrayListA0013, 1);
        c57281SkF.A06 = AbstractC56225RyY.A0c(arrayListA0013, 2);
        c57281SkF.A07 = AbstractC56225RyY.A0c(arrayListA0013, 3);
        c57281SkF.A03 = AbstractC56225RyY.A0c(arrayListA0013, 4);
        c57281SkF.A04 = AbstractC56225RyY.A0c(arrayListA0013, 5);
        c57281SkF.A05 = AbstractC56225RyY.A0c(arrayListA0013, 6);
        c57281SkF.A0C = AbstractC56225RyY.A0c(arrayListA0013, 7);
        c57281SkF.A0D = AbstractC56225RyY.A0c(arrayListA0013, 8);
        c57281SkF.A0E = AbstractC56225RyY.A0c(arrayListA0013, 9);
        c57281SkF.A08 = AbstractC56225RyY.A0c(arrayListA0013, 10);
        c57281SkF.A09 = AbstractC56225RyY.A0c(arrayListA0013, 11);
        c57281SkF.A0B = AbstractC56225RyY.A0c(arrayListA0013, 12);
        c57281SkF.A0A = AbstractC56225RyY.A0c(arrayListA0013, 13);
        c57281SkF.A02 = AbstractC56225RyY.A0c(arrayListA0013, 14);
        c57281SkF.A0K = arrayListA0013;
        c57281SkF.A0K = arrayListA0013;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c57281SkF;
        C57200Sid c57200Sid = new C57200Sid();
        c57200Sid.A06 = AnonymousClass001.A0S();
        c57200Sid.A05 = this;
        c57200Sid.A08 = A08();
        ArrayList arrayListA0t15 = AnonymousClass001.A0t();
        SUZ suz2 = SUZ.DOUBLE;
        C56463S9b c56463S9b2 = new C56463S9b();
        c56463S9b2.A00 = suz2;
        A05(new C58438TFl(c56463S9b2, null, true), "mLatitude", arrayListA0t15, null);
        C56463S9b c56463S9b3 = new C56463S9b();
        c56463S9b3.A00 = suz2;
        A05(new C58438TFl(c56463S9b3, null, true), "mLongitude", arrayListA0t15, null);
        C56463S9b c56463S9b4 = new C56463S9b();
        c56463S9b4.A00 = suz;
        A05(new C58438TFl(c56463S9b4, null, true), "mSpeed", arrayListA0t15, null);
        S9X s9xA0315 = A03("DeviceLocation", arrayListA0t15);
        c57200Sid.A03 = s9xA0315;
        c57200Sid.A04 = new C56479S9r(A04(s9xA0315), 14);
        S9X s9x14 = c57200Sid.A03;
        c57200Sid.A03 = s9x14;
        ArrayList arrayListA0014 = S9X.A00(s9x14);
        c57200Sid.A01 = (C56472S9k) arrayListA0014.get(0);
        c57200Sid.A02 = (C56472S9k) arrayListA0014.get(1);
        c57200Sid.A00 = (C56471S9j) arrayListA0014.get(2);
        c57200Sid.A07 = arrayListA0014;
        c57200Sid.A07 = arrayListA0014;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = c57200Sid;
        if (this.A00 == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C57277SkA c57277SkA2 = this.A0C;
            A07(c57277SkA2.A05, c57277SkA2.A06, linkedHashMap);
            C57276Sk9 c57276Sk92 = this.A0D;
            A07(c57276Sk92.A04, c57276Sk92.A05, linkedHashMap);
            C57201Sie c57201Sie2 = this.A0A;
            A07(c57201Sie2.A03, c57201Sie2.A04, linkedHashMap);
            C57273Sk6 c57273Sk62 = this.A03;
            A07(c57273Sk62.A02, c57273Sk62.A04, linkedHashMap);
            C57275Sk8 c57275Sk82 = this.A0B;
            A07(c57275Sk82.A03, c57275Sk82.A05, linkedHashMap);
            C57274Sk7 c57274Sk72 = this.A04;
            A07(c57274Sk72.A02, c57274Sk72.A05, linkedHashMap);
            C57283SkH c57283SkH2 = this.A08;
            A07(c57283SkH2.A0W, c57283SkH2.A0g, linkedHashMap);
            C57282SkG c57282SkG2 = this.A06;
            A07(c57282SkG2.A0A, c57282SkG2.A0N, linkedHashMap);
            C57292Ske c57292Ske2 = this.A07;
            A07(c57292Ske2.A08, c57292Ske2.A0C, linkedHashMap);
            C57279SkD c57279SkD2 = this.A09;
            A07(c57279SkD2.A06, c57279SkD2.A07, linkedHashMap);
            C57278SkC c57278SkC2 = this.A01;
            A07(c57278SkC2.A04, c57278SkC2.A07, linkedHashMap);
            C57281SkF c57281SkF2 = this.A02;
            A07(c57281SkF2.A0F, c57281SkF2.A0H, linkedHashMap);
            C57200Sid c57200Sid2 = this.A05;
            A07(c57200Sid2.A03, c57200Sid2.A04, linkedHashMap);
            C57247SjZ c57247SjZ = new C57247SjZ();
            c57247SjZ.A00 = linkedHashMap;
            c57247SjZ.A01 = new LinkedHashMap();
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                C18N.A1N(it.next(), c57247SjZ.A01, 0);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A00 = c57247SjZ;
        }
    }

    public static C58438TFl A00(int i) {
        C56464S9c c56464S9c = new C56464S9c();
        c56464S9c.A00 = i;
        c56464S9c.A01 = true;
        return new C58438TFl(c56464S9c, null, true);
    }

    public static C58438TFl A01(C58438TFl c58438TFl, String str, AbstractCollection abstractCollection) {
        abstractCollection.add(new C58455TGw(c58438TFl, str, null));
        return new C58438TFl(new C56468S9g(), null, true);
    }

    public static C58438TFl A02(C58438TFl c58438TFl, String str, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(new C58455TGw(c58438TFl, str, null));
        C56464S9c c56464S9c = new C56464S9c();
        c56464S9c.A00 = i;
        c56464S9c.A01 = true;
        return new C58438TFl(c56464S9c, null, true);
    }

    public static S9X A03(String str, List list) {
        S9X s9x = new S9X(new C58438TFl(C56462S9a.A00, null, true), str);
        s9x.BU0(list);
        return s9x;
    }

    public static List A04(S9X s9x) {
        return Collections.singletonList(s9x.Aog());
    }

    public static void A05(C58438TFl c58438TFl, String str, AbstractCollection abstractCollection, List list) {
        abstractCollection.add(new C58455TGw(c58438TFl, str, list));
    }

    public static void A06(C58574TVu c58574TVu, String str, StringBuilder sb, Throwable th) {
        sb.append(str);
        sb.append(th.getMessage());
        c58574TVu.A0C(sb.toString());
    }

    public static void A07(Object obj, Object obj2, Map map) {
        map.put(obj2, Collections.singletonList(obj));
    }

    public static List[] A08() {
        return new List[]{new ArrayList(), new ArrayList()};
    }

    public synchronized C57247SjZ A09() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x00f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A0A() {
        Handler handler;
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        C57200Sid c57200Sid;
        C58574TVu c58574TVu2;
        StringBuilder sbA0k2;
        String str2;
        int size;
        C58574TVu c58574TVu3;
        C56479S9r c56479S9r;
        int size2;
        C58574TVu c58574TVu4;
        C56479S9r c56479S9r2;
        long j = 250;
        int i = 0;
        while (true) {
            try {
                handler = this.A0E;
                if (!handler.hasMessages(0) || i >= 3) {
                    break;
                }
                SystemClock.sleep(j);
                i++;
                j *= 2;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (handler.hasMessages(0)) {
            A0C("Not all contents flushed!");
        }
        C57277SkA c57277SkA = this.A0C;
        c57277SkA.A00();
        c57277SkA.A05.clear();
        C57276Sk9 c57276Sk9 = this.A0D;
        c57276Sk9.A00();
        c57276Sk9.A04.clear();
        C57201Sie c57201Sie = this.A0A;
        synchronized (c57201Sie.A06) {
            try {
                List list = c57201Sie.A08[0];
                try {
                    size2 = list.size();
                    c58574TVu4 = c57201Sie.A05;
                    C57247SjZ c57247SjZA09 = c58574TVu4.A09();
                    c56479S9r2 = c57201Sie.A04;
                    c57247SjZA09.A00(c56479S9r2, size2);
                    c57201Sie.A03.D00(size2);
                    c57201Sie.A03.A8D();
                    c57201Sie.A03.D64(size2);
                } catch (C56839SYc e) {
                    e = e;
                    c58574TVu = c57201Sie.A05;
                    sbA0k = AnonymousClass001.A0k();
                    str = "ServerRetransmit: ";
                    A06(c58574TVu, str, sbA0k, e);
                    list.clear();
                    c57201Sie.A03.clear();
                    C57273Sk6 c57273Sk6 = this.A03;
                    c57273Sk6.A00();
                    c57273Sk6.A02.clear();
                    C57275Sk8 c57275Sk8 = this.A0B;
                    c57275Sk8.A00();
                    c57275Sk8.A03.clear();
                    C57274Sk7 c57274Sk7 = this.A04;
                    c57274Sk7.A00();
                    c57274Sk7.A02.clear();
                    C57283SkH c57283SkH = this.A08;
                    c57283SkH.A00();
                    c57283SkH.A0W.clear();
                    C57282SkG c57282SkG = this.A06;
                    c57282SkG.A00();
                    c57282SkG.A0A.clear();
                    C57292Ske c57292Ske = this.A07;
                    c57292Ske.A00();
                    c57292Ske.A08.clear();
                    C57279SkD c57279SkD = this.A09;
                    c57279SkD.A00();
                    c57279SkD.A06.clear();
                    C57278SkC c57278SkC = this.A01;
                    c57278SkC.A00();
                    c57278SkC.A04.clear();
                    C57281SkF c57281SkF = this.A02;
                    c57281SkF.A00();
                    c57281SkF.A0F.clear();
                    c57200Sid = this.A05;
                    synchronized (c57200Sid.A06) {
                    }
                } catch (IOException e2) {
                    e = e2;
                    c58574TVu = c57201Sie.A05;
                    sbA0k = AnonymousClass001.A0k();
                    str = "ServerRetransmit:IOException: ";
                    A06(c58574TVu, str, sbA0k, e);
                    list.clear();
                    c57201Sie.A03.clear();
                    C57273Sk6 c57273Sk62 = this.A03;
                    c57273Sk62.A00();
                    c57273Sk62.A02.clear();
                    C57275Sk8 c57275Sk82 = this.A0B;
                    c57275Sk82.A00();
                    c57275Sk82.A03.clear();
                    C57274Sk7 c57274Sk72 = this.A04;
                    c57274Sk72.A00();
                    c57274Sk72.A02.clear();
                    C57283SkH c57283SkH2 = this.A08;
                    c57283SkH2.A00();
                    c57283SkH2.A0W.clear();
                    C57282SkG c57282SkG2 = this.A06;
                    c57282SkG2.A00();
                    c57282SkG2.A0A.clear();
                    C57292Ske c57292Ske2 = this.A07;
                    c57292Ske2.A00();
                    c57292Ske2.A08.clear();
                    C57279SkD c57279SkD2 = this.A09;
                    c57279SkD2.A00();
                    c57279SkD2.A06.clear();
                    C57278SkC c57278SkC2 = this.A01;
                    c57278SkC2.A00();
                    c57278SkC2.A04.clear();
                    C57281SkF c57281SkF2 = this.A02;
                    c57281SkF2.A00();
                    c57281SkF2.A0F.clear();
                    c57200Sid = this.A05;
                    synchronized (c57200Sid.A06) {
                    }
                }
                if (0 < size2) {
                    list.get(0);
                    c57201Sie.A03.A02(0);
                    throw AnonymousClass001.A0R("mTime");
                }
                c58574TVu4.A0B(c56479S9r2);
                list.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        c57201Sie.A03.clear();
        C57273Sk6 c57273Sk622 = this.A03;
        c57273Sk622.A00();
        c57273Sk622.A02.clear();
        C57275Sk8 c57275Sk822 = this.A0B;
        c57275Sk822.A00();
        c57275Sk822.A03.clear();
        C57274Sk7 c57274Sk722 = this.A04;
        c57274Sk722.A00();
        c57274Sk722.A02.clear();
        C57283SkH c57283SkH22 = this.A08;
        c57283SkH22.A00();
        c57283SkH22.A0W.clear();
        C57282SkG c57282SkG22 = this.A06;
        c57282SkG22.A00();
        c57282SkG22.A0A.clear();
        C57292Ske c57292Ske22 = this.A07;
        c57292Ske22.A00();
        c57292Ske22.A08.clear();
        C57279SkD c57279SkD22 = this.A09;
        c57279SkD22.A00();
        c57279SkD22.A06.clear();
        C57278SkC c57278SkC22 = this.A01;
        c57278SkC22.A00();
        c57278SkC22.A04.clear();
        C57281SkF c57281SkF22 = this.A02;
        c57281SkF22.A00();
        c57281SkF22.A0F.clear();
        c57200Sid = this.A05;
        synchronized (c57200Sid.A06) {
            try {
                List list2 = c57200Sid.A08[0];
                try {
                    size = list2.size();
                    c58574TVu3 = c57200Sid.A05;
                    C57247SjZ c57247SjZA092 = c58574TVu3.A09();
                    c56479S9r = c57200Sid.A04;
                    c57247SjZA092.A00(c56479S9r, size);
                    c57200Sid.A03.D00(size);
                    c57200Sid.A03.A8D();
                    c57200Sid.A03.D64(size);
                } catch (C56839SYc e3) {
                    e = e3;
                    c58574TVu2 = c57200Sid.A05;
                    sbA0k2 = AnonymousClass001.A0k();
                    str2 = "DeviceLocation: ";
                    A06(c58574TVu2, str2, sbA0k2, e);
                    list2.clear();
                    c57200Sid.A03.clear();
                } catch (IOException e4) {
                    e = e4;
                    c58574TVu2 = c57200Sid.A05;
                    sbA0k2 = AnonymousClass001.A0k();
                    str2 = "DeviceLocation:IOException: ";
                    A06(c58574TVu2, str2, sbA0k2, e);
                    list2.clear();
                    c57200Sid.A03.clear();
                }
                if (0 < size) {
                    list2.get(0);
                    c57200Sid.A03.A02(0);
                    throw AnonymousClass001.A0R("mLatitude");
                }
                c58574TVu3.A0B(c56479S9r);
                list2.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        c57200Sid.A03.clear();
    }

    public synchronized void A0B(C56479S9r c56479S9r) throws C56839SYc {
        Iterator itA0u = C18O.A0u(this.A0J);
        while (itA0u.hasNext()) {
            TMK tmk = (TMK) itA0u.next();
            TMK.A01(tmk);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            C57247SjZ c57247SjZ = tmk.A00;
            Map map = c57247SjZ.A00;
            Iterator it = (map.containsKey(c56479S9r) ? (List) map.get(c56479S9r) : Collections.emptyList()).iterator();
            while (it.hasNext()) {
                TMK.A00((InterfaceC60179UCj) it.next(), tmk, arrayListA0t, arrayListA0t2);
            }
            int i = c56479S9r.A00;
            Map map2 = c57247SjZ.A01;
            int iA02 = map2.containsKey(c56479S9r) ? AnonymousClass001.A02(map2.get(c56479S9r)) : 0;
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            Iterator it2 = arrayListA0t2.iterator();
            long j = 0;
            while (it2.hasNext()) {
                long jPosition = ((Buffer) it2.next()).position();
                C58792Tck c58792Tck = new C58792Tck();
                c58792Tck.A00 = j;
                c58792Tck.A01 = jPosition;
                arrayListA0t3.add(c58792Tck);
                j += jPosition;
                if (j % 8 != 0) {
                    j += 8 - (j % 8);
                }
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayListA0t3);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Sl3 sl3 = tmk.A02;
            long j2 = sl3.A00;
            if (arrayListA0t2.size() != listUnmodifiableList.size()) {
                throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(arrayListA0t2.size(), listUnmodifiableList.size(), "the layout does not match: ", " != "));
            }
            int iPosition = 0;
            for (int i2 = 0; i2 < arrayListA0t2.size(); i2++) {
                long j3 = iPosition;
                iPosition = ((int) (j3 + (((C58792Tck) listUnmodifiableList.get(i2)).A00 - j3))) + ((Buffer) arrayListA0t2.get(i2)).position();
                if (iPosition % 8 != 0) {
                    iPosition += 8 - (iPosition % 8);
                }
            }
            if (iPosition % 8 != 0) {
                throw new C56839SYc("Body length not a multiple of 8");
            }
            C1EN c1en = new C1EN();
            Iterator itA13 = AbstractC56226RyZ.A13(c1en, arrayListA0t, 16, arrayListA0t.size());
            while (itA13.hasNext()) {
                ((InterfaceC60100U7w) itA13.next()).DMe(c1en);
            }
            int iA03 = c1en.A03();
            Iterator itA132 = AbstractC56226RyZ.A13(c1en, listUnmodifiableList, 16, arrayListA0t2.size());
            while (itA132.hasNext()) {
                ((InterfaceC60100U7w) itA132.next()).DMe(c1en);
            }
            int iA032 = c1en.A03();
            c1en.A08(4);
            c1en.A0C(0, i, 0);
            c1en.A0G(iA02, 1);
            c1en.A0A(2, iA03);
            c1en.A0A(3, iA032);
            int iA022 = c1en.A02();
            c1en.A08(5);
            c1en.A09(1, (byte) 3);
            c1en.A0A(2, iA022);
            C1EN.A01(c1en, (short) 3);
            C1EN.A00(c1en, 0);
            c1en.A0G(iPosition, 3);
            c1en.A07(c1en.A02());
            ByteBuffer byteBuffer = c1en.A06;
            int iRemaining = byteBuffer.remaining();
            int i3 = (int) (((iRemaining + j2) + 4) % 8);
            if (i3 != 0) {
                iRemaining += 8 - i3;
            }
            sl3.A01(iRemaining);
            sl3.A02(byteBuffer);
            sl3.A00();
            long j4 = sl3.A00;
            for (int i4 = 0; i4 < arrayListA0t2.size(); i4++) {
                ByteBuffer byteBuffer2 = (ByteBuffer) arrayListA0t2.get(i4);
                C58792Tck c58792Tck2 = (C58792Tck) listUnmodifiableList.get(i4);
                long j5 = c58792Tck2.A00 + j4;
                long j6 = sl3.A00;
                if (j5 != j6) {
                    sl3.A02(ByteBuffer.wrap(new byte[(int) (j5 - j6)]));
                }
                sl3.A02(ByteBuffer.wrap(Arrays.copyOfRange(byteBuffer2.array(), 0, byteBuffer2.position())));
                long j7 = sl3.A00;
                long j8 = c58792Tck2.A01;
                if (j7 != j8 + j5) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("wrong buffer size: ");
                    sbA0k.append(j7);
                    sbA0k.append(" != ");
                    sbA0k.append(j5);
                    sbA0k.append(j8);
                    throw AbstractC50864Ofz.A0q(sbA0k);
                }
            }
            sl3.A00();
            long j9 = sl3.A00 - j4;
            if (j9 % 8 != 0) {
                throw new C56839SYc("Body length not a multiple of 8");
            }
            C58791Tcj c58791Tcj = new C58791Tcj();
            c58791Tcj.A02 = j2;
            c58791Tcj.A00 = iRemaining + 4;
            c58791Tcj.A01 = j9;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tmk.A06.add(c58791Tcj);
        }
    }

    public synchronized void A0C(String str) {
        Iterator it = this.A0K.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Map map = this.A0G;
            if (map.containsKey(strA0h)) {
                ((List) map.get(strA0h)).add(str);
            } else {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.add(str);
                map.put(strA0h, arrayListA0t);
            }
        }
    }
}
