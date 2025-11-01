package p000X;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.WindowManager;
import com.deidentified.ohai.tigon.TigonOhaiServiceHolder;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.analytics.NetworkDataCategorizer;
import com.facebook.animated.gif.GifImageDecoder;
import com.facebook.animated.webp.WebPImageDecoder;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fury.context.ReqContext;
import com.facebook.graphservice.config.GraphQLServiceConfig;
import com.facebook.http.networkstatelogger.NetworkStateLogger;
import com.facebook.imagepipeline.internal.CacheEmergencyDeleter;
import com.facebook.inject.FbInjector;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.memory.fbmemorymanager.FBMemoryManager;
import com.facebook.memorytimeline.nativeheap.NativeHeapMemoryTimelineMetricSource;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messenger.msystrace.metadataprovider.MsysQPLMetadataProvider;
import com.facebook.messenger.msystrace.metadataprovider.MsysQPLMetadataSnapshot;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p014gk.store.GatekeeperWriter;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.proxygen.TraceEventType;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.nna.NNABroadcastReceiver;
import com.facebook.push.nna.NNAService;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickEventImpl;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.realtime.config.RealtimeConfigSourceProxy;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.TigonRequest;
import com.facebook.tigon.nativeservice.authed.p114fb.NativeFBAuthedTigonServiceHolder;
import com.facebook.tigon.nativeservice.authed.p114fb.NativeFBAuthedWithUserSessionTigonServiceHolder;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.facebook.wearlistener.DataLayerListenerService;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FilenameFilter;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.4MG, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4MG {
    public static Object A00(int i, int i2, final C45U c45u, Object obj) {
        switch (i) {
            case 8:
                return new C78423ke();
            case 15:
                return new C2BC();
            case 200:
                C2A3 c2a3 = C2A1.A00;
                return new C49002Eb(((C2EZ) C272118f.A01(16768)).A00("logged_out_image_file"));
            case 201:
                C2A3 c2a32 = C2A1.A00;
                Context contextA00 = FbInjector.A00();
                InterfaceC89704Gj interfaceC89704Gj = (InterfaceC89704Gj) C272118f.A01(65994);
                AbstractC63482u7 abstractC63482u7 = (AbstractC63482u7) C272118f.A01(65993);
                InterfaceC90494Kf interfaceC90494Kf = (InterfaceC90494Kf) C272118f.A01(32968);
                contextA00.getClass();
                C4MN c4mn = new C4MN(contextA00, 0);
                C49222Ey c49222Ey = new C49222Ey(contextA00);
                c49222Ey.A08 = "logged_out_image";
                c49222Ey.A07 = c4mn;
                c49222Ey.A02 = 262144L;
                c49222Ey.A01 = 4194304L;
                c49222Ey.A00 = 4194304L;
                c49222Ey.A03 = interfaceC89704Gj;
                c49222Ey.A04 = interfaceC90494Kf;
                c49222Ey.A06 = abstractC63482u7;
                c49222Ey.A05 = new C49232Ez();
                return new C2F0(c49222Ey);
            case 202:
                C2A3 c2a33 = C2A1.A00;
                return ((C2CI) C272118f.A01(32795)).A08();
            case 203:
                C2A3 c2a34 = C2A1.A00;
                FbUserSession fbUserSessionA01 = C1BN.A01();
                if (!C18N.A1X(C1CO.A03(), 72343209363580633L)) {
                    return (InterfaceC163357kK) C272118f.A01(115321);
                }
                C24750yX.A0G(fbUserSessionA01, 1);
                RGu rGu = new RGu();
                rGu.A00 = fbUserSessionA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return rGu;
            case 204:
                return new C3OH();
            case 205:
                C2A3 c2a35 = C2A1.A00;
                return ((C4E1) C272118f.A01(32797)).A01();
            case 206:
                C2A3 c2a36 = C2A1.A00;
                return ((C4E1) C272118f.A01(32797)).A07.getValue();
            case 207:
                return new C78733lG();
            case 208:
                return new C78743lH();
            case 209:
                return ((C1AX) C272118f.A01(16450)).A03(EnumC275319x.A07, "whistle");
            case 210:
                return new C83933vB();
            case 211:
                return new InterfaceC163497kY(c45u) { // from class: X.43B
                    public InterfaceC76673fl A00;
                    public final C42K A01;
                    public final C0M4[] A02;

                    {
                        this.A00 = c45u.BBz();
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(null, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        C1BN.A06(interfaceC90234Iy);
                        C0M4[] c0m4Arr = {new C271918d((InterfaceC76673fl) null, 131104), new C271918d((InterfaceC76673fl) null, 132323), new C271818c(32915), new C271818c(32917), new C271918d((InterfaceC76673fl) null, 32925), new C271918d((InterfaceC76673fl) null, 32926), new C271918d((InterfaceC76673fl) null, 32929), new C271918d((InterfaceC76673fl) null, 32930)};
                        this.A02 = c0m4Arr;
                        this.A01 = new C42K((C02P) C272118f.A01(131141), new C02P[]{null, null, null, null, null, null, null, null}, c0m4Arr, new Integer[]{null, null, null, null, null, null, null, null}, new boolean[]{true, true, true, true, true, true, true, true}, new boolean[]{false, false, false, false, false, false, false, false});
                    }

                    @Override // p000X.InterfaceC163497kY
                    public int Bj3() {
                        return this.A01.A04.length;
                    }

                    @Override // p000X.InterfaceC163497kY
                    public C45X BlS() {
                        C0M4 c0m4A00 = this.A01.A00();
                        if (c0m4A00 != null) {
                            return (C45X) c0m4A00.get();
                        }
                        return null;
                    }
                };
            default:
                throw new RuntimeException(AnonymousClass000.A00(5).concat(String.valueOf(i2)));
        }
    }

    public static Object A01(int i, final C45U c45u, Object obj) throws Throwable {
        C80733oq c80733oq;
        int i2;
        int i3;
        int i4 = i & DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER;
        switch (i4) {
            case 53:
                C2A3 c2a3 = C2A1.A00;
                C4E1 c4e1 = (C4E1) C272118f.A01(32797);
                C272118f.A01(32798);
                C2D0 c2d0 = (C2D0) C272118f.A01(32803);
                C24750yX.A0G(c4e1, 0);
                C24750yX.A0G(c2d0, 2);
                return new C48972Dx(c2d0, c4e1.A00());
            case 54:
                C2A3 c2a32 = C2A1.A00;
                return C272118f.A01(32809);
            case 55:
                C2A3 c2a33 = C2A1.A00;
                return C272118f.A01(32805);
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                C2A3 c2a34 = C2A1.A00;
                return C272118f.A01(32811);
            case 57:
                C2A3 c2a35 = C2A1.A00;
                return C272118f.A01(32786);
            case 58:
                C2A3 c2a36 = C2A1.A00;
                final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                if (mobileConfigUnsafeContext.Ac4(2342153697822311634L)) {
                    return new C71543Qp(new InterfaceC76153ea() { // from class: X.4WW
                        public int A00;
                        public List A01;
                        public boolean A02;

                        @Override // p000X.InterfaceC76153ea
                        public synchronized int AqP() {
                            if (!this.A02) {
                                this.A00 = C1Vd.A00(C4Tc.A00, interfaceC90164IoA08, 5);
                                this.A02 = true;
                            }
                            return this.A00;
                        }

                        @Override // p000X.InterfaceC76153ea
                        public List BBq() {
                            List listM412of = this.A01;
                            if (listM412of == null) {
                                listM412of = C18N.A1X(interfaceC90164IoA08, 2342153697828537579L) ? ImmutableList.m412of((Object) 2, (Object) Integer.valueOf(AqP())) : ImmutableList.m411of((Object) Integer.valueOf(AqP()));
                                this.A01 = listM412of;
                            }
                            return listM412of;
                        }
                    });
                }
                final boolean zAc4 = mobileConfigUnsafeContext.Ac4(36310688614974701L);
                return new InterfaceC878947p() { // from class: X.2ED
                    @Override // p000X.InterfaceC878947p
                    public boolean AN7() {
                        return !zAc4;
                    }

                    @Override // p000X.InterfaceC878947p
                    public int B22(int i5) {
                        return Integer.MAX_VALUE;
                    }

                    @Override // p000X.InterfaceC878947p
                    public C54572by B8K(int i5) {
                        C54572by c54572by = new C54572by();
                        c54572by.A00 = i5;
                        c54572by.A02 = false;
                        c54572by.A01 = false;
                        return c54572by;
                    }
                };
            case 59:
                return new InterfaceC88644Bd() { // from class: X.2DM
                    public final C0M4 A00 = new C271818c(32784);
                    public final C0M4 A02 = new C271818c(131128);
                    public final C0M4 A01 = new C271818c(32787);
                    public final HashMap A03 = new HashMap();
                    public final AtomicInteger A04 = new AtomicInteger(0);

                    private void A00(InterfaceC90034Hy interfaceC90034Hy) {
                        int iIncrementAndGet = this.A04.incrementAndGet();
                        HashMap map = this.A03;
                        C3AK c3ak = new C3AK();
                        c3ak.A00 = iIncrementAndGet;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(interfaceC90034Hy, c3ak);
                        C0M4 c0m4 = this.A02;
                        C18N.A0U(c0m4).markerStart(58982401, iIncrementAndGet);
                        C18N.A0U(c0m4).markerAnnotate(58982401, iIncrementAndGet, TraceFieldType.Uri, interfaceC90034Hy.BMF());
                    }

                    @Override // p000X.InterfaceC88644Bd
                    public /* bridge */ /* synthetic */ void C3s(Object obj2, boolean z) {
                        InterfaceC90034Hy interfaceC90034Hy = (InterfaceC90034Hy) obj2;
                        if (((C50642Kz) this.A00.get()).A03) {
                            if (z) {
                                A00(interfaceC90034Hy);
                                return;
                            }
                            C3AK c3ak = (C3AK) this.A03.remove(interfaceC90034Hy);
                            if (c3ak != null) {
                                int i5 = c3ak.A00;
                                C0M4 c0m4 = this.A01;
                                if (c0m4.get() != null) {
                                    int sizeInBytes = ((InterfaceC88864Cj) c0m4.get()).getSizeInBytes();
                                    int count = ((InterfaceC88864Cj) c0m4.get()).getCount();
                                    C0M4 c0m42 = this.A02;
                                    C18N.A0U(c0m42).markerAnnotate(58982401, i5, "totalBytes", sizeInBytes);
                                    C18N.A0U(c0m42).markerAnnotate(58982401, i5, "totalCount", count);
                                }
                                C18N.A0U(this.A02).markerEnd(58982401, i5, (short) 2);
                            }
                        }
                    }
                };
            case 60:
                return new C2F3();
            case 61:
                return new C2FA();
            case 62:
                return new C2LX((FbUserSession) obj);
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new InterfaceC90054Ia() { // from class: X.2Ky
                    public final C273418w A01 = C273518x.A00(16494);
                    public final C273418w A00 = C273518x.A00(32784);

                    @NeverInline
                    private final void A00(String str, String str2, short s) {
                        C273418w.A0C(this.A01).markerEnd(33357825, (str.hashCode() * 31) + str2.hashCode(), s);
                    }

                    private final boolean A01(String str) {
                        if (((C50642Kz) this.A00.A00.get()).A05) {
                            return "DecodeProducer".equals(str) || "PostprocessorProducer".equals(str);
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC876145y
                    public void CMZ(String str, String str2, String str3) {
                    }

                    @Override // p000X.InterfaceC876145y
                    public void CMb(String str, String str2, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (A01(str2)) {
                            A00(str, str2, (short) 4);
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public void CMd(String str, String str2, Throwable th, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (A01(str2)) {
                            A00(str, str2, (short) 3);
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public void CMf(String str, String str2, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (A01(str2)) {
                            A00(str, str2, (short) 2);
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public void CMh(String str, String str2) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (A01(str2)) {
                            int iHashCode = (str.hashCode() * 31) + str2.hashCode();
                            C0M4 c0m4 = this.A01.A00;
                            ((QuickPerformanceLogger) c0m4.get()).markerStart(33357825, iHashCode);
                            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(33357825, iHashCode, "producer-name", str2);
                        }
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public void CPX(String str) {
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public void CPq(C2CD c2cd, Object obj2, String str, boolean z) {
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public void CPs(C2CD c2cd, String str, boolean z) {
                    }

                    @Override // p000X.InterfaceC876145y
                    public void Cbt(String str, String str2, boolean z) {
                    }

                    @Override // p000X.InterfaceC876145y
                    public boolean Cri(String str) {
                        return false;
                    }
                };
            case 64:
                C2A3 c2a37 = C2A1.A00;
                final C54L c54l = (C54L) C272118f.A01(32802);
                return new InterfaceC90694Lb() { // from class: X.54M
                    @Override // p000X.InterfaceC90694Lb
                    public AnonymousClass667 AWY(Rect rect, C110695Gz c110695Gz) {
                        return new AnonymousClass667(rect, c110695Gz, c54l, false);
                    }
                };
            case 65:
                C2A3 c2a38 = C2A1.A00;
                return ((C2CI) C272118f.A01(32795)).A09();
            case 66:
            case 67:
                C2A3 c2a39 = C2A1.A00;
                return C272118f.A01(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312432366851263L) ? 67708 : 67709);
            case 68:
                return new C78823lP();
            case 69:
                return new C79473mf();
            case 70:
                return new FBMemoryManager();
            case 71:
                return new C80433oK();
            case 72:
                return new C80483oQ();
            case 73:
                return new C80533oV();
            case 74:
                return new C80593ob();
            case 75:
                return new InterfaceC24060wq() { // from class: X.3ok
                    public final Runtime A00 = Runtime.getRuntime();

                    @Override // p000X.InterfaceC24060wq
                    public Collection getDataPoints() {
                        ArrayList arrayList = new ArrayList(2);
                        C0G0 c0g0 = C0G0.A0X;
                        Runtime runtime = this.A00;
                        arrayList.add(new C10460Pt(c0g0, runtime.maxMemory() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED, (runtime.totalMemory() - runtime.freeMemory()) / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED));
                        arrayList.add(new C10460Pt(C0G0.A0W, runtime.maxMemory() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED, runtime.totalMemory() / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED));
                        return arrayList;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ Map getIndexedDataPoints() {
                        return null;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public boolean shouldCollectMetrics(int i5) {
                        return (i5 & 1) != 0;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean supportsIndexedDataPoints() {
                        return false;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean shouldCollectMetrics(int i5, EnumC10440Pr enumC10440Pr) {
                        return AbstractC10450Ps.A00(enumC10440Pr, this, i5);
                    }
                };
            case 76:
                return new NativeHeapMemoryTimelineMetricSource();
            case 77:
                return AbstractC80623oe.A01();
            case 78:
                return new InterfaceC24060wq() { // from class: X.3on
                    public boolean A01 = false;
                    public boolean A00 = false;

                    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
                    @Override // p000X.InterfaceC24060wq
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public Collection getDataPoints() {
                        boolean z;
                        long j = 0;
                        long j2 = 0;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        Pair pairA00 = AbstractC17930lJ.A00("/proc/pressure/memory");
                        if (AnonymousClass001.A01(pairA00.second) == 0) {
                            String str = (String) pairA00.first;
                            try {
                                int iIndexOf = str.indexOf(61);
                                int iIndexOf2 = str.indexOf(46);
                                if (iIndexOf > 0 && iIndexOf2 > iIndexOf) {
                                    AbstractC76803hP.A0W(C0G0.A0r, arrayListA0t, Long.parseLong(str.substring(iIndexOf + 1, iIndexOf2)));
                                }
                            } catch (NumberFormatException unused) {
                            }
                            if (C03O.A00) {
                                z = false;
                                if (z) {
                                }
                            } else {
                                int[] iArr = {Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED};
                                long[] jArr = new long[1];
                                if (AbstractC17930lJ.A01("/dev/memcg/memory.usage_in_bytes", iArr, jArr)) {
                                    j2 = jArr[0];
                                    if (AbstractC17930lJ.A01("/dev/memcg/memory.memsw.usage_in_bytes", iArr, jArr)) {
                                        j = jArr[0];
                                        z = true;
                                        if (z) {
                                            AbstractC76803hP.A0W(C0G0.A0q, arrayListA0t, j2 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
                                            AbstractC76803hP.A0W(C0G0.A0p, arrayListA0t, j / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
                                            return arrayListA0t;
                                        }
                                    }
                                }
                                C03O.A00 = true;
                                z = false;
                                if (z) {
                                }
                            }
                        }
                        return arrayListA0t;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ Map getIndexedDataPoints() {
                        return null;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
                    @Override // p000X.InterfaceC24060wq
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean shouldCollectMetrics(int i5) {
                        if (!this.A01) {
                            this.A01 = true;
                            File file = new File("/proc/pressure/memory");
                            if (file.exists()) {
                                boolean z = file.canRead();
                                this.A00 = z;
                            }
                        }
                        return this.A00 && (i5 & 512) != 0;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean supportsIndexedDataPoints() {
                        return false;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean shouldCollectMetrics(int i5, EnumC10440Pr enumC10440Pr) {
                        return AbstractC10450Ps.A00(enumC10440Pr, this, i5);
                    }
                };
            case 79:
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                int[] iArr = C80713oo.A02;
                C24750yX.A0G(contextA00, 0);
                return new C80713oo(C16320gt.A01(contextA00).A3o);
            case 80:
                return new InterfaceC24060wq() { // from class: X.3op
                    {
                        String str = AbstractC12520aD.A02;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public Collection getDataPoints() {
                        ArrayList arrayList = new ArrayList();
                        C03W c03wA00 = AbstractC12520aD.A00(null);
                        arrayList.add(new C10460Pt(C0G0.A0w, c03wA00.mOomAdj));
                        arrayList.add(new C10460Pt(C0G0.A0x, c03wA00.mOomScore));
                        arrayList.add(new C10460Pt(C0G0.A0y, c03wA00.mOomScoreAdj));
                        return arrayList;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ Map getIndexedDataPoints() {
                        return null;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public boolean shouldCollectMetrics(int i5) {
                        return (i5 & Constants.LOAD_RESULT_PGO) != 0;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean supportsIndexedDataPoints() {
                        return false;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean shouldCollectMetrics(int i5, EnumC10440Pr enumC10440Pr) {
                        return AbstractC10450Ps.A00(enumC10440Pr, this, i5);
                    }
                };
            case 81:
                synchronized (C80733oq.class) {
                    c80733oq = C80733oq.A02;
                    if (c80733oq == null) {
                        c80733oq = new C80733oq();
                        C80733oq.A02 = c80733oq;
                    }
                }
                return c80733oq;
            case 82:
                return new C80743or();
            case 83:
                C7TG c7tg = (C7TG) C272118f.A01(114749);
                if (c7tg.A00() == 2) {
                    C24040wn.A00().A01 = new InterfaceC24020wl() { // from class: X.4WZ
                    };
                }
                final int iA00 = c7tg.A00();
                return new InterfaceC24060wq(iA00) { // from class: X.3os
                    public final Integer A00;

                    {
                        Integer[] numArrA00 = C0RG.A00(3);
                        this.A00 = numArrA00[(iA00 < 0 || iA00 >= numArrA00.length) ? 0 : iA00];
                    }

                    @Override // p000X.InterfaceC24060wq
                    public Collection getDataPoints() {
                        int iIntValue = this.A00.intValue();
                        if (iIntValue == 1) {
                            C24040wn c24040wnA00 = C24040wn.A00();
                            HashMap mapA0w = AnonymousClass001.A0w();
                            Map map = c24040wnA00.A00;
                            synchronized (map) {
                                Iterator itA0u = C18O.A0u(map);
                                if (itA0u.hasNext()) {
                                    itA0u.next();
                                    throw AnonymousClass001.A0R("mModificationCount");
                                }
                            }
                            if (!mapA0w.isEmpty()) {
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                Iterator itA10 = AnonymousClass001.A10(mapA0w);
                                if (!itA10.hasNext()) {
                                    return arrayListA0t;
                                }
                                AnonymousClass001.A13(itA10).getValue();
                                throw AnonymousClass001.A0R("mTotalSizeBytes");
                            }
                        } else if (iIntValue == 2) {
                            C24040wn c24040wnA002 = C24040wn.A00();
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            Map map2 = c24040wnA002.A00;
                            synchronized (map2) {
                                Iterator itA0u2 = C18O.A0u(map2);
                                if (itA0u2.hasNext()) {
                                    itA0u2.next();
                                    throw AnonymousClass001.A0R("mEndpoint");
                                }
                            }
                            if (!mapA0w2.isEmpty()) {
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                Iterator itA102 = AnonymousClass001.A10(mapA0w2);
                                while (itA102.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                                    entryA13.getKey();
                                    Iterator itA12 = AnonymousClass001.A12((Map) entryA13.getValue());
                                    if (itA12.hasNext()) {
                                        AnonymousClass001.A13(itA12).getValue();
                                        throw AnonymousClass001.A0R("mTotalSizeBytes");
                                    }
                                }
                                return arrayListA0t2;
                            }
                        }
                        return Collections.EMPTY_LIST;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ Map getIndexedDataPoints() {
                        return null;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public boolean shouldCollectMetrics(int i5) {
                        return (i5 & Constants.LOAD_RESULT_WITH_VDEX_ODEX) != 0;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean supportsIndexedDataPoints() {
                        return false;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean shouldCollectMetrics(int i5, EnumC10440Pr enumC10440Pr) {
                        return AbstractC10450Ps.A00(enumC10440Pr, this, i5);
                    }
                };
            case 84:
                return new InterfaceC24060wq() { // from class: X.3ot
                    public final long[] A00 = new long[6];
                    public final C0G0[] A01;

                    {
                        C0G0[] c0g0Arr = new C0G0[6];
                        this.A01 = c0g0Arr;
                        int i5 = 0;
                        do {
                            C0G0 c0g0 = C0G0.A0L;
                            String str = i5 != 0 ? i5 != 1 ? i5 != 2 ? i5 != 3 ? i5 != 4 ? i5 != 5 ? "unknown_gc_stat" : "total_bytes_freed" : "total_bytes_allocated" : "total_time_in_blocking_gc" : "total_time_in_gc" : "total_blocking_gc_count" : "total_gc_count";
                            String str2 = c0g0.A02;
                            Integer num = c0g0.A01;
                            Integer num2 = c0g0.A00;
                            C0G0 c0g02 = new C0G0();
                            c0g02.A03 = "";
                            c0g02.A02 = str2;
                            c0g02.A01 = num;
                            c0g02.A00 = num2;
                            c0g02.A03 = str;
                            c0g0Arr[i5] = c0g02;
                            i5++;
                        } while (i5 < 6);
                    }

                    public static void A00(long[] jArr) {
                        String runtimeStat = Debug.getRuntimeStat("art.gc.gc-count");
                        if (runtimeStat != null) {
                            try {
                                jArr[0] = Long.parseLong(runtimeStat);
                            } catch (NumberFormatException e) {
                                jArr[0] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing GC count %s", e, runtimeStat);
                            }
                        }
                        String runtimeStat2 = Debug.getRuntimeStat("art.gc.blocking-gc-count");
                        if (runtimeStat2 != null) {
                            try {
                                jArr[1] = Long.parseLong(runtimeStat2);
                            } catch (NumberFormatException e2) {
                                jArr[1] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing blocking GC count %s", e2, runtimeStat2);
                            }
                        }
                        String runtimeStat3 = Debug.getRuntimeStat("art.gc.gc-time");
                        if (runtimeStat3 != null) {
                            try {
                                jArr[2] = Long.parseLong(runtimeStat3);
                            } catch (NumberFormatException e3) {
                                jArr[2] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing GC time %s", e3, runtimeStat3);
                            }
                        }
                        String runtimeStat4 = Debug.getRuntimeStat("art.gc.blocking-gc-time");
                        if (runtimeStat4 != null) {
                            try {
                                jArr[3] = Long.parseLong(runtimeStat4);
                            } catch (NumberFormatException e4) {
                                jArr[3] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing blocking GC time %s", e4, runtimeStat4);
                            }
                        }
                        String runtimeStat5 = Debug.getRuntimeStat("art.gc.bytes-allocated");
                        if (runtimeStat5 != null) {
                            try {
                                jArr[4] = Long.parseLong(runtimeStat5);
                            } catch (NumberFormatException e5) {
                                jArr[4] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing bytes allocated %s", e5, runtimeStat5);
                            }
                        }
                        String runtimeStat6 = Debug.getRuntimeStat("art.gc.bytes-freed");
                        if (runtimeStat6 != null) {
                            try {
                                jArr[5] = Long.parseLong(runtimeStat6);
                            } catch (NumberFormatException e6) {
                                jArr[5] = -1;
                                C18960nH.A0K("GarbageCollectionStatsCollector", "Error parsing bytes freed %s", e6, runtimeStat6);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC24060wq
                    public Collection getDataPoints() {
                        ArrayList arrayList = new ArrayList();
                        long[] jArr = this.A00;
                        A00(jArr);
                        int i5 = 0;
                        do {
                            arrayList.add(new C10460Pt(this.A01[i5], jArr[i5]));
                            i5++;
                        } while (i5 < 6);
                        return arrayList;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ Map getIndexedDataPoints() {
                        return null;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public boolean shouldCollectMetrics(int i5) {
                        return (i5 & 1) != 0;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public /* synthetic */ boolean supportsIndexedDataPoints() {
                        return false;
                    }

                    @Override // p000X.InterfaceC24060wq
                    public boolean shouldCollectMetrics(int i5, EnumC10440Pr enumC10440Pr) {
                        if ((i5 & 1) != 0) {
                            return true;
                        }
                        return false;
                    }
                };
            case 85:
                return new C80773ou();
            case 86:
                return new C80783ov();
            case 87:
                return AbstractC80623oe.A00();
            case 88:
                return new Handler((Looper) C272118f.A01(32857));
            case 89:
                HandlerThread handlerThreadA02 = ((C1BC) C272118f.A01(16458)).A02("MqttHandler", EnumC275419y.A08.androidThreadPriority);
                handlerThreadA02.start();
                return handlerThreadA02.getLooper();
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return AbstractC80903pJ.A00();
            case 91:
                return AbstractC272018e.A09(null, 16807);
            case 92:
                return new C80913pK();
            case 93:
                return new C80973pS();
            case 94:
                return new C80983pT();
            case 95:
                return new C81223pt((Context) obj);
            case 96:
                return new C81233pu();
            case 97:
                return new C81833qw();
            case 98:
                return new C82153rZ();
            case 99:
                return new C82403s0();
            case 100:
                return new C82413s1();
            case 101:
                return new C82423s2();
            case 102:
                return new C82433s3();
            case 103:
                return new C82863sq();
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                return new C82873sr();
            case 105:
                return new C82883ss();
            case 106:
                return new C82893st();
            case 107:
                return new C82903su();
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                return new C82913sv();
            case 109:
                return new C83233tX();
            case 110:
                return new C83303te();
            case 111:
                return new C83343tv();
            case 112:
                return new C83353tw();
            case 113:
                return new AbstractC44836L7t() { // from class: X.3tx
                    public final C0M4 A00 = C273518x.A00(131091);

                    @Override // p000X.C44837L7u, p000X.AbstractC50878OgF
                    public C83373ty A01() {
                        C0M4 c0m4 = this.A00;
                        int iA002 = C1Vd.A00(AbstractC91294Nz.A03, (InterfaceC88924Cq) c0m4.get(), HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT);
                        int iA003 = C1Vd.A00(AbstractC91294Nz.A00, (InterfaceC88924Cq) c0m4.get(), 720) * 1024;
                        return new C83373ty(C1Vd.A00(AbstractC91294Nz.A01, (InterfaceC88924Cq) c0m4.get(), 30), iA002, iA003, C1Vd.A00(AbstractC91294Nz.A02, (InterfaceC88924Cq) c0m4.get(), 2), -1, false);
                    }
                };
            case 114:
                return new C83463u8();
            case 115:
                return new C83493uC(c45u);
            case 116:
                return new C83923vA();
            case 117:
                return new C83943vC();
            case 118:
                return new C84023vM();
            case 119:
                return new C84033vN();
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                return new C84193vk();
            case 121:
                return new C84543wN();
            case 122:
                return new C84853x1();
            case 123:
                return new InterfaceC89814Gv() { // from class: X.3x2
                    public final ImmutableMap A00;

                    {
                        Object objA01 = C272118f.A01(131142);
                        ImmutableMap.Builder builder = new ImmutableMap.Builder();
                        builder.put("is_work_build", objA01);
                        this.A00 = builder.build();
                    }

                    @Override // p000X.InterfaceC89814Gv
                    public ImmutableSet B4L() {
                        return this.A00.keySet();
                    }

                    @Override // p000X.InterfaceC89814Gv
                    public Object B4M(String str) {
                        return this.A00.get(str);
                    }
                };
            case 124:
                return new C84873x3();
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                return new Object() { // from class: X.3xD
                    {
                        C272118f.A01(65663);
                    }
                };
            case 126:
                return new NativeFBAuthedWithUserSessionTigonServiceHolder((FbUserSession) obj);
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                return AbstractC85093xS.A00();
            case 128:
                return new C85113xU(C273518x.A00(65663));
            case 129:
                return new RealtimeConfigSourceProxy((C85123xV) AbstractC272018e.A05(32895));
            case 130:
                return new C85413yO();
            case 131:
                return new C85583yj();
            case 132:
                return new C85593yk();
            case 133:
                return new InterfaceC89504Fm() { // from class: X.3yv
                    public final C0M4 A00 = new C271818c(16582);

                    @Override // p000X.InterfaceC89504Fm
                    public boolean CQz(FbUserSession fbUserSession, ImmutableList immutableList) {
                        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) this.A00.get()).A00;
                        if (interfaceC78003jp == null || !((C58412TDu) interfaceC78003jp.getState()).A07) {
                            AbstractC85703yw.A04 = null;
                            if (AbstractC36871iV.A00().booleanValue()) {
                                AbstractC85703yw.A04 = new AnonymousClass404(this, immutableList);
                                return false;
                            }
                        }
                        return false;
                    }
                };
            case 134:
                return new C85873zE();
            case 135:
                return new NetworkStateLogger();
            case 136:
                return new InterfaceC75963eF() { // from class: X.3zY
                    public final boolean A03;
                    public final C86063zZ A01 = (C86063zZ) C272118f.A01(68959);
                    public final FbDataConnectionManager A00 = (FbDataConnectionManager) C272118f.A01(16831);
                    public final InterfaceC12540aG A02 = (InterfaceC12540aG) C272118f.A01(16518);

                    {
                        Context context = (Context) ((C58822kk) C272118f.A01(98394)).A00.get();
                        C24750yX.A0G(context, 0);
                        this.A03 = C16320gt.A01(context).A4r;
                    }

                    @Override // p000X.InterfaceC75963eF
                    public void Bh3(C86043zX c86043zX) throws NumberFormatException {
                        String str;
                        String strGroup;
                        String strA0c;
                        if (this.A03) {
                            return;
                        }
                        C85983zP c85983zP = c86043zX.A04;
                        C24750yX.A0G(c85983zP, 0);
                        C86013zS c86013zS = AbstractC86003zR.A03;
                        C85943zL c85943zL = (C85943zL) c85983zP.A00(c86013zS);
                        if (c85943zL == null || c85943zL.A00 <= 0) {
                            return;
                        }
                        C62112rg c62112rgA0A = C18O.A0A(this.A02, C18M.A00(1812));
                        if (c62112rgA0A.isSampled()) {
                            String str2 = c85983zP.A00;
                            String strA0Z = str2.length() == 0 ? "Tigon" : AbstractC10760Rg.A0Z("Tigon/", str2);
                            if (((C85943zL) c85983zP.A00(c86013zS)) == null) {
                                throw AnonymousClass001.A0O();
                            }
                            c62112rgA0A.A6X("weight", Long.valueOf(r0.A00));
                            c62112rgA0A.A7f("http_stack", strA0Z);
                            TigonRequest tigonRequest = c86043zX.A05;
                            TigonError tigonError = c86043zX.A03;
                            C24750yX.A0G(tigonRequest, 2);
                            C24750yX.A0G(tigonError, 3);
                            C61272qB c61272qB = (C61272qB) tigonRequest.getLayerInformation(AbstractC61222q5.A08);
                            if (c61272qB != null) {
                                c62112rgA0A.A6X("is_sampled", Long.valueOf(c61272qB.A02 ? 1L : 0L));
                                c62112rgA0A.A6X("is_triggered", Long.valueOf(c61272qB.A03 ? 1L : 0L));
                                c62112rgA0A.A7f("triggered_logging_ids", c61272qB.A00);
                            }
                            C85943zL c85943zL2 = (C85943zL) c85983zP.A00(c86013zS);
                            if (c85943zL2 != null) {
                                Map map = c85943zL2.A01;
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.TransportType, map);
                                String strA00 = AbstractC56223RyW.A00(230);
                                AbstractC76803hP.A0U(c62112rgA0A, strA00, map);
                                if (map.get(strA00) != null) {
                                    c62112rgA0A.A6X("certificate_verification_duration_ms", C4MJ.A01(AbstractC56223RyW.A00(8), map));
                                }
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.QuicResult, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.RequestExchange, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.ResponseBodyRead, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.TotalConnect, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.TcpConnect, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(89), map);
                                C4MJ.A02(c62112rgA0A, C18M.A00(698), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(88), map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.DnsConnect, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.FizzConnect, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(196), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.ProxyHost, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.QuicConnect, map);
                                C4MJ.A02(c62112rgA0A, TraceEventType.TlsSetup, map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(147), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(151), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(153), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(152), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(154), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(MapboxConstants.ANIMATION_DURATION_SHORT), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(148), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(149), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.PskUses, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.Cwnd, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.CwndBytes, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RTO, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.MSS, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.TotalRetx, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.InflightPacketLoss, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RTT, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RTTVar, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RTOCount, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(224), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.MTU, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RcvWnd, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.UpstreamCapacity, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.QuicClientCID, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.QuicServerCID, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(201), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(202), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ConnLifeSpan, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(139), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.SessionType, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(200), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.Uri, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.IsSecure, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.StatusCode, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.Protocol, map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(214), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.LocalAddr, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.LocalPort, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.ContentType, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.ServerCluster, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ReqHeaderSize, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ReqBodySize, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RspHeaderSize, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ReqHeaderCompSize, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RspHeaderCompSize, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(226), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(204), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(146), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(170), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(155), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ReplaySafe, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.RangeRequest, map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(225), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(141), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.NetworkType, map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(195), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.HTTPResponsePriority, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.H3PriorityChanges, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.HTTPMethod, map);
                                String strA002 = AbstractC56223RyW.A00(228);
                                c62112rgA0A.A5N(strA002, Boolean.valueOf(C4MJ.A00(map, strA002, 0) != 0));
                                AbstractC76803hP.A0U(c62112rgA0A, C18M.A00(1116), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(128), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(158), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(190), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RspBodySize, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.RspBodyCompSize, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(209), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.CompressionType, map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.CipherName, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.TLSVersion, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(220), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(221), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.TLSReused, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.OpenSSLVersion, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(137), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(138), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(136), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(198), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(199), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(185), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(236), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(183), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(161), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(117), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(207), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(222), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(223), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(192), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(171), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(218), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(162), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(217), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(126), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(184), map);
                                AbstractC76803hP.A0U(c62112rgA0A, C18M.A00(2109), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(118), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(119), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(210), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(211), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(212), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.ServerQuality, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(156), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.ServerUpstreamLatency, map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC93724aA.A00(9), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.ErrorStage, map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(140), map);
                                AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(197), map);
                                AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.CodecError, map);
                                AbstractC76803hP.A0U(c62112rgA0A, C18M.A00(204), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(206), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(188), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(189), map);
                                C4MJ.A02(c62112rgA0A, AbstractC56223RyW.A00(208), map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.NewSession, map);
                                C4MJ.A02(c62112rgA0A, TraceFieldType.NumWaiting, map);
                            }
                            C61502qf c61502qf = (C61502qf) c85983zP.A00(AbstractC86003zR.A0B);
                            if (c61502qf != null && (strA0c = AnonymousClass001.A0c("request_annotation", Collections.unmodifiableMap(c61502qf.A00))) != null && strA0c.length() != 0) {
                                c62112rgA0A.A7f("request_annotation", strA0c);
                            }
                            C85963zN c85963zN = (C85963zN) c85983zP.A00(AbstractC86003zR.A07);
                            if (c85963zN != null) {
                                c62112rgA0A.A7f("prioritization_context", c85963zN.A00);
                            }
                            C85913zI c85913zI = (C85913zI) c85983zP.A00(AbstractC86003zR.A0A);
                            if (c85913zI != null) {
                                Map map2 = c85913zI.A00;
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_state", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_original_hostname", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_original_server_address", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_hostname_candidates", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_error", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_url_modified_reason", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_invalid_map_reason", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_failure_reason", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_is_hardcoded_map", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_fallback_hosts_available", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_fallback_host_used", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_fallback_reason", map2);
                                AbstractC76803hP.A0U(c62112rgA0A, "rmd_fallback_previously_failed_host_health_response", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_fallback_consecutive_failures", map2);
                                C4MJ.A02(c62112rgA0A, "rmd_fallback_health_report", map2);
                            }
                            C97054gb c97054gb = (C97054gb) c85983zP.A00(AbstractC86003zR.A0E);
                            if (c97054gb != null) {
                                c62112rgA0A.A7f("rmd_fetch_reason", c97054gb.A00);
                                c62112rgA0A.A7f("rmd_network_state", c97054gb.A01);
                            }
                            C85923zJ c85923zJ = (C85923zJ) c85983zP.A00(AbstractC86003zR.A0D);
                            if (c85923zJ != null) {
                                long j = c85923zJ.A01;
                                if (j >= 0) {
                                    c62112rgA0A.A6X("retry_after_delay_ms", Long.valueOf(j));
                                }
                                c62112rgA0A.A5N("will_retry_request", Boolean.valueOf(c85923zJ.A03));
                                c62112rgA0A.A7f("error_retry_category", c85923zJ.A02);
                                c62112rgA0A.A6X("num_retry_attempt", Long.valueOf(c85923zJ.A00));
                            }
                            String strLoggingId = tigonRequest.loggingId();
                            if (strLoggingId.length() != 0) {
                                c62112rgA0A.A7f("logging_id", strLoggingId);
                            }
                            c62112rgA0A.A6X(AbstractC93724aA.A00(199), Long.valueOf(tigonRequest.requestCategory().value));
                            EnumC61312qG enumC61312qGPurpose = tigonRequest.purpose();
                            C24750yX.A0G(enumC61312qGPurpose, 0);
                            int iOrdinal = enumC61312qGPurpose.ordinal();
                            if (iOrdinal == 0) {
                                str = "none";
                            } else if (iOrdinal == 1) {
                                str = "prefetch";
                            } else if (iOrdinal == 2) {
                                str = "fetch";
                            } else if (iOrdinal == 3) {
                                str = "refresh";
                            } else {
                                if (iOrdinal != 4) {
                                    throw new C0zg();
                                }
                                str = "warmup";
                            }
                            c62112rgA0A.A7f("fetch_purpose", str);
                            c62112rgA0A.A6X("request_timeout_ms", Long.valueOf(tigonRequest.requestTimeoutMS()));
                            c62112rgA0A.A7f("request_status", C85993zQ.A01(tigonError));
                            c62112rgA0A.A6X("startup_status_on_added", Long.valueOf(tigonRequest.startupStatusOnAdded()));
                            c62112rgA0A.A5N(AbstractC50862Ofx.A00(248), Boolean.valueOf(tigonRequest.retryable()));
                            try {
                                Uri uriA04 = C0C4.A04(tigonRequest.url());
                                if (uriA04 != null && uriA04.isHierarchical()) {
                                    c62112rgA0A.A7f("cb_query_param", uriA04.getQueryParameter("cb"));
                                    c62112rgA0A.A7f("nc_cb_query_param", uriA04.getQueryParameter("_nc_cb"));
                                }
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            String str3 = tigonError.errorDomain;
                            if (str3.length() != 0) {
                                c62112rgA0A.A7f("tigon_error_domain", str3);
                            }
                            C85933zK c85933zK = (C85933zK) c85983zP.A00(AbstractC86003zR.A0C);
                            if (c85933zK != null) {
                                c62112rgA0A.A6X(AbstractC93724aA.A00(1548), Long.valueOf(c85933zK.A01 - c85933zK.A00));
                            }
                            C92064Se c92064Se = (C92064Se) c85983zP.A00(AbstractC86003zR.A02);
                            if (c92064Se != null) {
                                c62112rgA0A.A6X("delay_timeout_ms", Long.valueOf(c92064Se.A00));
                            }
                            C867942b c867942b = (C867942b) c85983zP.A00(AbstractC86003zR.A08);
                            if (c867942b != null) {
                                c62112rgA0A.A6X("tigon_queue_duration_ms", Long.valueOf(c867942b.A00));
                            }
                            if (((C85973zO) c85983zP.A00(AbstractC86003zR.A09)) != null) {
                                c62112rgA0A.A6X("num_redirect_attempt", Long.valueOf(r0.A00));
                            }
                            C61302qF c61302qF = AbstractC61222q5.A06;
                            C61532qi c61532qi = (C61532qi) tigonRequest.getLayerInformation(c61302qF);
                            if (c61532qi != null) {
                                Map mapUnmodifiableMap = Collections.unmodifiableMap(c61532qi.A00);
                                C24750yX.A0C(mapUnmodifiableMap);
                                c62112rgA0A.A7f("request_surface", AnonymousClass001.A0c("surface", mapUnmodifiableMap));
                                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(c61532qi.A00);
                                C24750yX.A0C(mapUnmodifiableMap2);
                                String strA0c2 = AnonymousClass001.A0c("is_ad", mapUnmodifiableMap2);
                                if (strA0c2 != null) {
                                    AbstractC76803hP.A0T(c62112rgA0A, strA0c2, "is_ad");
                                }
                            }
                            C61532qi c61532qi2 = (C61532qi) tigonRequest.getLayerInformation(c61302qF);
                            if (c61532qi2 != null) {
                                Map mapUnmodifiableMap3 = Collections.unmodifiableMap(c61532qi2.A00);
                                C24750yX.A0C(mapUnmodifiableMap3);
                                AbstractC76803hP.A0U(c62112rgA0A, "platform_path", mapUnmodifiableMap3);
                            }
                            C61532qi c61532qi3 = (C61532qi) tigonRequest.getLayerInformation(c61302qF);
                            if (c61532qi3 != null) {
                                Map mapUnmodifiableMap4 = Collections.unmodifiableMap(c61532qi3.A00);
                                C24750yX.A0C(mapUnmodifiableMap4);
                                AbstractC76803hP.A0U(c62112rgA0A, "fetch_reason_heuristics", mapUnmodifiableMap4);
                            }
                            String strUrl = tigonRequest.url();
                            long j2 = 0;
                            if (strUrl != null && strUrl.length() != 0) {
                                Matcher matcher = AbstractC92294Tf.A00.matcher(strUrl);
                                if (matcher.find() && (strGroup = matcher.group(2)) != null && strGroup.length() != 0) {
                                    String strGroup2 = matcher.group(2);
                                    C24750yX.A0C(strGroup2);
                                    j2 = Long.parseLong(strGroup2, 16);
                                }
                            }
                            c62112rgA0A.A6X("url_expiry_timestamp", Long.valueOf(j2));
                            C61422qU c61422qU = (C61422qU) tigonRequest.getLayerInformation(AbstractC61222q5.A09);
                            if (c61422qU != null) {
                                c62112rgA0A.A5N("zero_rated", Boolean.valueOf(c61422qU.A07));
                                c62112rgA0A.A7f("zero_balance_state", c61422qU.A03);
                                c62112rgA0A.A7f("fos_eligibility_hash", c61422qU.A01);
                                c62112rgA0A.A6X("zero_content_type_id", Long.valueOf(c61422qU.A00));
                                String str4 = c61422qU.A05;
                                C24750yX.A0C(str4);
                                if (str4.length() > 0) {
                                    c62112rgA0A.A7f("zero_rating_original_host", c61422qU.A04);
                                    c62112rgA0A.A7f("zero_rating_rewritten_host", str4);
                                    c62112rgA0A.A7f("zero_rating_rule_name", c61422qU.A06);
                                }
                            }
                            C127125yt c127125yt = (C127125yt) c85983zP.A00(AbstractC86003zR.A00);
                            if (c127125yt != null) {
                                c62112rgA0A.A7f("app_net_session_id_raw", c127125yt.A00());
                                c62112rgA0A.A7f("app_net_session_network_id", c127125yt.A05);
                                c62112rgA0A.A7f(AbstractC93724aA.A00(956), c127125yt.A06);
                            }
                            FbDataConnectionManager fbDataConnectionManager = this.A00;
                            if (fbDataConnectionManager != null) {
                                c62112rgA0A.A6X("conncls_bandwidth_bps", Long.valueOf((long) (fbDataConnectionManager.A02() * 125.0d)));
                                c62112rgA0A.A6X("conncls_latency_ms", Long.valueOf((long) fbDataConnectionManager.A03()));
                            }
                            C86063zZ c86063zZ = this.A01;
                            ReqContext reqContextA04 = C03H.A04("TigonLogUtils", 0);
                            try {
                                InterfaceC76443fK interfaceC76443fK = (InterfaceC76443fK) C273418w.A0D(c86063zZ.A05);
                                C86033zW c86033zWB1j = interfaceC76443fK != null ? interfaceC76443fK.B1j() : null;
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                if (c86033zWB1j != null) {
                                    c62112rgA0A.A6X("estimated_ttfb_ms", c86033zWB1j.A0F);
                                    c62112rgA0A.A6X("estimated_bandwidth_bps", c86033zWB1j.A0E);
                                    c62112rgA0A.A7f("network_info_app_backgrounded", String.valueOf(c86033zWB1j.A00));
                                }
                                C61462qZ c61462qZ = c86043zX.A00;
                                if (c61462qZ != null) {
                                    c62112rgA0A.A6X("connection_doz_state", Long.valueOf(c61462qZ.A09 ? 1L : 0L));
                                    c62112rgA0A.A7f("connection_type", c61462qZ.A07);
                                    c62112rgA0A.A7f("connection_subtype", AbstractC10760Rg.A0k(c61462qZ.A07, " ", c61462qZ.A06));
                                }
                                C61582qn c61582qn = c86043zX.A02;
                                if (c61582qn != null) {
                                    c62112rgA0A.A7f("request_friendly_name", c61582qn.A01);
                                    CallerContext callerContext = c61582qn.A00;
                                    c62112rgA0A.A7f("request_call_path", callerContext.A0G());
                                    String str5 = callerContext.A02;
                                    if (str5 == null) {
                                        str5 = XplatRemoteAsset.UNKNOWN;
                                    }
                                    c62112rgA0A.A7f("request_analytics_tag", str5);
                                }
                                c62112rgA0A.Beo();
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    C0GM.A00(reqContextA04, th);
                                    throw th2;
                                }
                            }
                        }
                    }
                };
            case 137:
                return new InterfaceC75963eF() { // from class: X.3za
                    public final InterfaceC12540aG A02 = (InterfaceC12540aG) C272118f.A01(16518);
                    public final C86063zZ A01 = (C86063zZ) C272118f.A01(68959);
                    public final C86093zc A00 = (C86093zc) C272118f.A01(131129);

                    @Override // p000X.InterfaceC75963eF
                    public void Bh3(C86043zX c86043zX) {
                        C85983zP c85983zP = c86043zX.A04;
                        C86013zS c86013zS = AbstractC86003zR.A04;
                        if (c85983zP.A00(c86013zS) == null) {
                            return;
                        }
                        C62112rg c62112rgA00 = C1NF.A00((C1NF) this.A02, C1OD.A02, "mobile_http_measurement");
                        if (!c62112rgA00.isSampled()) {
                            return;
                        }
                        C85943zL c85943zL = (C85943zL) c85983zP.A00(AbstractC86003zR.A03);
                        c62112rgA00.A6X("weight", Long.valueOf(c86043zX.A06.mhrFbcWeight));
                        c62112rgA00.A6X("ram_size", Long.valueOf(this.A00.A00().A00));
                        c62112rgA00.A6X("storage_size", Long.valueOf(C05E.A01().A06()));
                        C86063zZ c86063zZ = this.A01;
                        ReqContext reqContextA04 = C03H.A04("TigonLogUtils", 0);
                        try {
                            reqContextA04 = C03H.A04("TigonLogUtils", 0);
                            try {
                                FbNetworkManager fbNetworkManager = (FbNetworkManager) c86063zZ.A03.A00.get();
                                boolean zA0P = fbNetworkManager != null ? fbNetworkManager.A0P() : false;
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                String strA03 = null;
                                if (zA0P && C86063zZ.A01(c86063zZ)) {
                                    strA03 = ((C8ov) c86063zZ.A06.A00.get()).A00().A03();
                                }
                                if (reqContextA04 != null) {
                                    reqContextA04.close();
                                }
                                if (strA03 != null) {
                                    c62112rgA00.A7f("hardware_address", strA03);
                                }
                                C61462qZ c61462qZ = c86043zX.A00;
                                FbDataConnectionManager fbDataConnectionManager = c86063zZ.A00;
                                c62112rgA00.A6X("conncls_bandwidth_bps", fbDataConnectionManager == null ? null : Long.valueOf((long) (fbDataConnectionManager.A02() * 125.0d)));
                                c62112rgA00.A6X("conncls_latency_ms", fbDataConnectionManager == null ? null : Long.valueOf((long) fbDataConnectionManager.A03()));
                                if (c61462qZ != null) {
                                    c62112rgA00.A7f("request_status", c61462qZ.A08);
                                    c62112rgA00.A7f("connection_type", c61462qZ.A07);
                                    c62112rgA00.A7f("connection_subtype", AbstractC10760Rg.A0k(c61462qZ.A07, " ", c61462qZ.A06));
                                }
                                C61582qn c61582qn = c86043zX.A02;
                                c62112rgA00.A7f("request_friendly_name", c61582qn != null ? c61582qn.A01 : null);
                                if (c85943zL != null) {
                                    Map map = c85943zL.A01;
                                    if (map.get(TraceFieldType.TotalPackets) != null) {
                                        c62112rgA00.A6X(TraceFieldType.TotalPackets, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.TotalPackets))));
                                    }
                                    if (map.get(TraceFieldType.TotalPacketsLost) != null) {
                                        c62112rgA00.A6X(TraceFieldType.TotalPacketsLost, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.TotalPacketsLost))));
                                    }
                                    if (map.get(TraceFieldType.ServerTotalPackets) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ServerTotalPackets, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ServerTotalPackets))));
                                    }
                                    if (map.get(TraceFieldType.ServerTotalPacketsLost) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ServerTotalPacketsLost, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ServerTotalPacketsLost))));
                                    }
                                    if (map.get(TraceFieldType.ServerUploadLatency) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ServerUploadLatency, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ServerUploadLatency))));
                                    }
                                    if (map.get(TraceFieldType.ReqHeaderSize) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ReqHeaderSize, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ReqHeaderSize))));
                                    }
                                    if (map.get(TraceFieldType.ReqHeaderCompSize) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ReqHeaderCompSize, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ReqHeaderCompSize))));
                                    }
                                    if (map.get(TraceFieldType.ReqBodySize) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ReqBodySize, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ReqBodySize))));
                                    }
                                    if (map.get(TraceFieldType.ServerCluster) != null) {
                                        c62112rgA00.A7f(TraceFieldType.ServerCluster, (String) map.get(TraceFieldType.ServerCluster));
                                    }
                                    if (map.get(TraceFieldType.Protocol) != null) {
                                        c62112rgA00.A7f(TraceFieldType.Protocol, (String) map.get(TraceFieldType.Protocol));
                                    }
                                    if (map.get(TraceFieldType.RspHeaderSize) != null) {
                                        c62112rgA00.A6X(TraceFieldType.RspHeaderSize, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.RspHeaderSize))));
                                    }
                                    if (map.get(TraceFieldType.RspHeaderCompSize) != null) {
                                        c62112rgA00.A6X(TraceFieldType.RspHeaderCompSize, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.RspHeaderCompSize))));
                                    }
                                    if (map.get(TraceFieldType.ServerQuality) != null) {
                                        c62112rgA00.A7f(TraceFieldType.ServerQuality, (String) map.get(TraceFieldType.ServerQuality));
                                    }
                                    if (map.get(TraceFieldType.ServerUpstreamLatency) != null) {
                                        c62112rgA00.A6X(TraceFieldType.ServerUpstreamLatency, Long.valueOf(Long.parseLong((String) map.get(TraceFieldType.ServerUpstreamLatency))));
                                    }
                                    if (map.get(TraceFieldType.HTTPResponsePriority) != null) {
                                        c62112rgA00.A7f(TraceFieldType.HTTPResponsePriority, (String) map.get(TraceFieldType.HTTPResponsePriority));
                                    }
                                    if (map.get(TraceFieldType.H3PriorityChanges) != null) {
                                        c62112rgA00.A7f(TraceFieldType.H3PriorityChanges, (String) map.get(TraceFieldType.H3PriorityChanges));
                                    }
                                }
                                C4D1 c4d1 = (C4D1) c85983zP.A00(c86013zS);
                                if (c4d1 != null) {
                                    Map map2 = c4d1.A00;
                                    c62112rgA00.A6X(TraceFieldType.ConnLifeSpan, C86063zZ.A00(TraceFieldType.ConnLifeSpan, map2));
                                    c62112rgA00.A7f(TraceFieldType.TransportType, (String) map2.get(TraceFieldType.TransportType));
                                    c62112rgA00.A6X(TraceFieldType.NewSession, C86063zZ.A00(TraceFieldType.NewSession, map2));
                                    c62112rgA00.A7f(TraceFieldType.ProxyHost, (String) map2.get(TraceFieldType.ProxyHost));
                                    c62112rgA00.A6X(TraceFieldType.Cwnd, C86063zZ.A00(TraceFieldType.Cwnd, map2));
                                    c62112rgA00.A6X(TraceFieldType.CwndBytes, C86063zZ.A00(TraceFieldType.CwndBytes, map2));
                                    c62112rgA00.A6X(TraceFieldType.RTO, C86063zZ.A00(TraceFieldType.RTO, map2));
                                    c62112rgA00.A6X(TraceFieldType.MSS, C86063zZ.A00(TraceFieldType.MSS, map2));
                                    c62112rgA00.A6X(TraceFieldType.TotalRetx, C86063zZ.A00(TraceFieldType.TotalRetx, map2));
                                    c62112rgA00.A6X(TraceFieldType.InflightPacketLoss, C86063zZ.A00(TraceFieldType.InflightPacketLoss, map2));
                                    c62112rgA00.A6X(TraceFieldType.RTT, C86063zZ.A00(TraceFieldType.RTT, map2));
                                    c62112rgA00.A6X(TraceFieldType.RTTVar, C86063zZ.A00(TraceFieldType.RTTVar, map2));
                                    c62112rgA00.A6X(TraceFieldType.MTU, C86063zZ.A00(TraceFieldType.MTU, map2));
                                    c62112rgA00.A6X(TraceFieldType.RcvWnd, C86063zZ.A00(TraceFieldType.RcvWnd, map2));
                                    c62112rgA00.A6X(TraceFieldType.UpstreamCapacity, C86063zZ.A00(TraceFieldType.UpstreamCapacity, map2));
                                    c62112rgA00.A6X(TraceEventType.RequestExchange, C86063zZ.A00(TraceEventType.RequestExchange, map2));
                                    c62112rgA00.A6X(TraceEventType.ResponseBodyRead, C86063zZ.A00(TraceEventType.ResponseBodyRead, map2));
                                    c62112rgA00.A6X(TraceEventType.TotalConnect, C86063zZ.A00(TraceEventType.TotalConnect, map2));
                                    c62112rgA00.A7f(TraceFieldType.Uri, (String) map2.get(TraceFieldType.Uri));
                                    c62112rgA00.A6X(TraceFieldType.StatusCode, C86063zZ.A00(TraceFieldType.StatusCode, map2));
                                    c62112rgA00.A7f(TraceFieldType.ContentType, (String) map2.get(TraceFieldType.ContentType));
                                    c62112rgA00.A6X(TraceFieldType.RspBodySize, C86063zZ.A00(TraceFieldType.RspBodySize, map2));
                                    c62112rgA00.A6X(TraceFieldType.RspBodyCompSize, C86063zZ.A00(TraceFieldType.RspBodyCompSize, map2));
                                }
                                c62112rgA00.Beo();
                            } finally {
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                };
            case 138:
                return new InterfaceC75963eF() { // from class: X.3zd
                    public final C86063zZ A00 = (C86063zZ) C272118f.A01(68959);
                    public final InterfaceC12540aG A01 = (InterfaceC12540aG) C272118f.A01(16518);

                    @Override // p000X.InterfaceC75963eF
                    public void Bh3(C86043zX c86043zX) {
                        C85983zP c85983zP = c86043zX.A04;
                        C24750yX.A0G(c85983zP, 0);
                        C86013zS c86013zS = AbstractC86003zR.A01;
                        C86113ze c86113ze = (C86113ze) c85983zP.A00(c86013zS);
                        if (c86113ze == null || c86113ze.A00.isEmpty()) {
                            return;
                        }
                        C62112rg c62112rgA0A = C18O.A0A(this.A01, AbstractC56223RyW.A00(8));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A6X("weight", Long.valueOf(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT));
                            C86113ze c86113ze2 = (C86113ze) c85983zP.A00(c86013zS);
                            if (c86113ze2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            Map map = c86113ze2.A00;
                            AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(233), map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedChain, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedHostname, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedSuccess, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedTime, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedReason, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedError, map);
                            AbstractC76803hP.A0U(c62112rgA0A, AbstractC56223RyW.A00(232), map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.VerifiedTimeMerge, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningSuccess, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningExcludedFound, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningHost, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningRequiredFound, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningUserHash, map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.PinningTimePin, map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.PinningUserInstalledCount, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningUserInstalledFound, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningRequiredHash, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.PinningReason, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.RevokeSuccess, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.SignatureAlgorithmCertSHA1, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.CipherName, map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.TLSVersion, map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.OpenSSLVersion, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.FailureVerifiedCertDepthInChain, map);
                            C4MJ.A02(c62112rgA0A, TraceFieldType.VerifiedChainFailureVerificationTime, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedChainFailuresOverridden, map);
                            C4MJ.A02(c62112rgA0A, "verified_time_verify_setup", map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.TimestampVerifiedCertNotAfterTime, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.TimestampVerifiedCertNotBeforeTime, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.TimestampVerifiedClientTimeOverride, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.TimestampVerifiedTrustedTime, map);
                            AbstractC76803hP.A0U(c62112rgA0A, TraceFieldType.VerifiedKeyLengthSuccess, map);
                            InterfaceC76443fK interfaceC76443fK = (InterfaceC76443fK) C273418w.A0D(this.A00.A05);
                            C24750yX.A0F(interfaceC76443fK);
                            if (interfaceC76443fK.BJe() != null) {
                                c62112rgA0A.A6X("device_auto_time_setting", Long.valueOf(r2.A00.intValue()));
                                c62112rgA0A.A6X("device_auto_time_zone_setting", Long.valueOf(r2.A01.intValue()));
                            }
                            c62112rgA0A.Beo();
                        }
                    }
                };
            case 139:
                return new C86123zf();
            case 140:
                return new NetworkDataCategorizer();
            case 141:
                return new C86153zj();
            case 142:
                return new AbstractC63452u2() { // from class: X.3zn
                    @Override // p000X.AbstractC63452u2
                    public String A03() {
                        return "analytic_counters";
                    }
                };
            case 143:
                return new AbstractC63452u2() { // from class: X.3zo
                    @Override // p000X.AbstractC63452u2
                    public String A03() {
                        return "network_usage_counters";
                    }
                };
            case 144:
                return new C864940w();
            case 145:
                return new C866641o();
            case 146:
                return new C868742j();
            case 147:
                return new C45X() { // from class: X.43E
                    public final Context A00;

                    {
                        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    }

                    @Override // p000X.C45X
                    public String BEC() {
                        return "PgoProfilerCleaner";
                    }

                    @Override // p000X.C45X
                    public void init() {
                        int iA03 = C0DX.A03(-721076977);
                        final C0JJ c0jjA00 = C0JJ.A00(this.A00);
                        File filesDir = c0jjA00.A02.getFilesDir();
                        final String strA01 = C0JJ.A01(c0jjA00);
                        File[] fileArrListFiles = filesDir.listFiles(new FilenameFilter() { // from class: X.0JK
                            @Override // java.io.FilenameFilter
                            public boolean accept(File file, String str) {
                                return str.startsWith("art_pgo_profile") && str.endsWith(".prof") && !str.equals(strA01);
                            }
                        });
                        for (File file : fileArrListFiles) {
                            file.delete();
                            file.getAbsolutePath();
                        }
                        C0DX.A09(1934734822, iA03);
                    }
                };
            case 148:
                return new C62982t8() { // from class: X.43F
                    {
                        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                        ImmutableList.m411of(C272118f.A01(32919));
                    }
                };
            case 149:
                return new C43G();
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
                return new C43I();
            case 151:
                return new C44x() { // from class: X.43J
                    @Override // p000X.C44x
                    public void A09(SQLiteDatabase sQLiteDatabase, int i5, int i6) throws SQLException {
                        AbstractC058503g.A00(1243458320);
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS user_values");
                        AbstractC058503g.A00(-1001293297);
                        A05(sQLiteDatabase);
                    }
                };
            case 152:
                return new C43K();
            case 153:
                return new C43M();
            case 154:
                return new C43N();
            case 155:
                return new InterfaceC864040m() { // from class: X.43Q
                    public static final String __redex_internal_original_name = "FetchMobileGatekeepersMethod";
                    public String A00;
                    public final C45H A01;
                    public final C45H A02;
                    public final C0M4 A03 = new C271818c(131140);
                    public final C0M4 A04;
                    public final C28441Es A05;
                    public final FbSharedPreferences A06;
                    public final InterfaceC12750aj A07;

                    {
                        C90884Ma c90884Ma = new C90884Ma(this, 1);
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                        C271818c c271818c = new C271818c(100313);
                        C28441Es c28441Es = (C28441Es) C272118f.A01(98396);
                        C45H c45h = (C45H) C272118f.A01(66217);
                        C45H c45h2 = (C45H) C272118f.A01(66222);
                        this.A07 = c90884Ma;
                        this.A06 = fbSharedPreferences;
                        this.A04 = c271818c;
                        this.A05 = c28441Es;
                        this.A01 = c45h;
                        this.A02 = c45h2;
                    }

                    @Override // p000X.InterfaceC864040m
                    public /* bridge */ /* synthetic */ C864740u B5G(Object obj2) {
                        return null;
                    }

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ C864740u BAG(Object obj2) {
                        boolean z;
                        C45H c45h;
                        if (((C43P) obj2).A01 == C0RG.A00) {
                            z = true;
                            c45h = this.A02;
                        } else {
                            z = false;
                            c45h = this.A01;
                        }
                        String strAq8 = c45h.Aq8();
                        this.A00 = strAq8;
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new BasicNameValuePair("format", "json"));
                        arrayList.add(new BasicNameValuePair("query_hash", strAq8));
                        if (!this.A06.BGI(z ? C51C.A01 : AbstractC870243a.A03, "").equalsIgnoreCase(strAq8)) {
                            arrayList.add(new BasicNameValuePair("query", Joiner.m405on(',').join(c45h.Aq7())));
                        }
                        if (z) {
                            String str = (String) this.A07.get();
                            if (!AbstractC29281Ij.A0A(str)) {
                                arrayList.add(new BasicNameValuePair("hash_id", str));
                            }
                            C0M4 c0m4 = this.A03;
                            c0m4.get();
                            c0m4.get();
                            arrayList.add(new BasicNameValuePair("access_token", AbstractC10760Rg.A0k("256002347743983", "|", "374e60f8b9bb6b8cbb30f78030438895")));
                        }
                        C864640t c864640t = new C864640t();
                        if (z) {
                            c864640t.A0D = "fetchSessionlessGKInfo";
                            c864640t.A0L = true;
                        } else {
                            c864640t.A0D = "fetchGKInfo";
                        }
                        c864640t.A0E = "POST";
                        c864640t.A0F = "mobile_gatekeepers";
                        c864640t.A0J = arrayList;
                        c864640t.A06 = C0RG.A01;
                        return new C864740u(c864640t);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:49:0x00f8 A[PHI: r0
                      0x00f8: PHI (r0v9 X.1kx) = (r0v8 X.1kx), (r0v11 X.1kx) binds: [B:10:0x0026, B:12:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.InterfaceC93664a3
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj2) throws C79183m8 {
                        boolean z = ((C43P) obj2).A01 == C0RG.A00;
                        try {
                            AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
                            String str = this.A00;
                            FbSharedPreferences fbSharedPreferences = this.A06;
                            C48c c48cEdit = fbSharedPreferences.edit();
                            c48cEdit.CkF(z ? C51C.A01 : AbstractC870243a.A03, str);
                            c48cEdit.commit();
                            AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA01.A0G("result");
                            if (abstractC38141kxA0G != null) {
                                String strA0L = abstractC38141kxA0G.A0L();
                                abstractC38141kxA0G = abstractC38141kxA01.A0G("hash");
                                if (abstractC38141kxA0G != null) {
                                    String strA0L2 = abstractC38141kxA0G.A0L();
                                    String string = "";
                                    try {
                                        byte[] bArrDigest = MessageDigest.getInstance("SHA-1").digest(strA0L.getBytes("UTF-8"));
                                        StringBuilder sb = new StringBuilder();
                                        for (byte b : bArrDigest) {
                                            sb.append(StringFormatUtil.formatStrLocaleSafe("%02X", Byte.valueOf(b)));
                                        }
                                        string = sb.toString();
                                    } catch (UnsupportedEncodingException | NoSuchAlgorithmException unused) {
                                    }
                                    Bundle bundle = new Bundle();
                                    if (strA0L2.equalsIgnoreCase(string)) {
                                        char[] charArray = strA0L.toCharArray();
                                        int length = charArray.length;
                                        boolean z2 = length == (z ? this.A02 : this.A01).B2l();
                                        if (z2) {
                                            boolean[] zArr = new boolean[length];
                                            for (int i5 = 0; i5 < length; i5++) {
                                                boolean z3 = false;
                                                if (charArray[i5] == '1') {
                                                    z3 = true;
                                                }
                                                zArr[i5] = z3;
                                            }
                                            bundle.putBooleanArray("gatekeepers", zArr);
                                            if (!z) {
                                                C28441Es c28441Es = this.A05;
                                                if (c28441Es.A00 == null) {
                                                    C28441Es.A00(c28441Es);
                                                }
                                                if (c28441Es.A00 == C0RG.A0C) {
                                                    C28051Cd c28051Cd = AbstractC870243a.A02;
                                                    int iAtr = fbSharedPreferences.Atr(c28051Cd, 0);
                                                    C120135lR c120135lR = new C120135lR();
                                                    c120135lR.A00(string);
                                                    c120135lR.A00(strA0L);
                                                    int iHashCode = c120135lR.hashCode();
                                                    C0M4 c0m4 = this.A04;
                                                    ((AbstractC63452u2) c0m4.get()).A06("gatekeepes_fetches", 1L);
                                                    if (iAtr != iHashCode) {
                                                        C48c c48cEdit2 = fbSharedPreferences.edit();
                                                        c48cEdit2.Ck8(c28051Cd, iHashCode);
                                                        c48cEdit2.commit();
                                                        return bundle;
                                                    }
                                                    ((AbstractC63452u2) c0m4.get()).A06("gatekeepes_unchanged", 1L);
                                                }
                                            }
                                        } else {
                                            AnonymousClass066.A04(z2);
                                        }
                                    }
                                    return bundle;
                                }
                                AnonymousClass066.A00(abstractC38141kxA0G);
                            }
                            throw C0RU.createAndThrow();
                        } catch (C79183m8 e) {
                            C48c c48cEdit3 = this.A06.edit();
                            c48cEdit3.CkF(z ? C51C.A01 : AbstractC870243a.A03, "");
                            c48cEdit3.commit();
                            throw e;
                        }
                    }
                };
            case 156:
                return new C43T();
            case 157:
                return new C43W();
            case 158:
                return new C45X(c45u) { // from class: X.43X
                    public InterfaceC76673fl A00;
                    public final C0M4 A05 = new C271818c(131141);
                    public final C0M4 A02 = new C271818c(65663);
                    public final C0M4 A04 = new C271818c(65648);
                    public final C0M4 A01 = new C271818c(65727);
                    public final InterfaceC12750aj A03 = new C91054Mw(AbstractC272018e.A09(null, 65552), this, 1);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.C45X
                    public String BEC() {
                        return "ServerMutedUntilPostUpgradeInit";
                    }

                    @Override // p000X.C45X
                    public void init() {
                        int i5;
                        int iA03 = C0DX.A03(1527189207);
                        if (this.A05.get() == C02P.A0X || !((C4BJ) this.A04.get()).BYw()) {
                            i5 = -1913727259;
                        } else {
                            C0M4 c0m4 = this.A02;
                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
                            C28051Cd c28051Cd = C1DM.A4a;
                            if (fbSharedPreferences.BRj(c28051Cd)) {
                                i5 = -515358057;
                            } else {
                                SQLiteDatabase sQLiteDatabaseAVx = ((C44A) this.A03.get()).A00.AVx();
                                C38171l0 c38171l0 = new C38171l0("key", "server_muted_until");
                                Cursor cursorQuery = null;
                                long j = 0;
                                try {
                                    try {
                                        cursorQuery = sQLiteDatabaseAVx.query("properties", new String[]{"value"}, c38171l0.A01(), c38171l0.A02(), null, null, null);
                                        if (cursorQuery.moveToFirst()) {
                                            j = cursorQuery.getLong(0);
                                            sQLiteDatabaseAVx.delete("properties", c38171l0.A01(), c38171l0.A02());
                                        }
                                    } catch (IllegalStateException e) {
                                        C18N.A0I(this.A01).softReport("ServerMutedUntilPostUpgradeInit", AbstractC10760Rg.A0W("Caught exception when migrating server mute settings. Migrating with: ", j), e);
                                    }
                                    C48c c48cA0V = C18P.A0V(c0m4);
                                    c48cA0V.CkB(c28051Cd, j);
                                    c48cA0V.commit();
                                    i5 = 1982219464;
                                } finally {
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            }
                        }
                        C0DX.A09(i5, iA03);
                    }
                };
            case 159:
                return new C43Y();
            case 160:
                return new C43Z();
            case 161:
                return new C45X() { // from class: X.43b
                    public final PackageManager A00 = (PackageManager) C272118f.A01(131194);
                    public final String A01 = (String) C272118f.A01(131198);
                    public final Set A02 = AbstractC272018e.A0A(148);
                    public final Set A03 = AbstractC272018e.A0A(149);
                    public final Set A04 = AbstractC272018e.A0A(MapboxConstants.ANIMATION_DURATION_SHORT);

                    @Override // p000X.C45X
                    public String BEC() {
                        return "WearListenerInit";
                    }

                    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
                    @Override // p000X.C45X
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void init() {
                        int i5;
                        int iA03 = C0DX.A03(-908423328);
                        try {
                            if (this.A02.isEmpty() && this.A03.isEmpty()) {
                                i5 = 2;
                                if (!this.A04.isEmpty()) {
                                }
                                this.A00.setComponentEnabledSetting(new ComponentName(this.A01, DataLayerListenerService.class.getName()), i5, 1);
                            } else {
                                i5 = 1;
                                this.A00.setComponentEnabledSetting(new ComponentName(this.A01, DataLayerListenerService.class.getName()), i5, 1);
                            }
                        } catch (IllegalArgumentException e) {
                            C18960nH.A0I("WearListenerInit", e.getMessage(), e);
                        }
                        C0DX.A09(-1405584494, iA03);
                    }
                };
            case 162:
                C870443d c870443d = new C870443d();
                c870443d.A00 = c45u.BBz();
                return c870443d;
            case 163:
                return new C870943i();
            case 164:
                return new HOH() { // from class: X.43t
                    public final GatekeeperWriter A00;
                    public final FbSharedPreferences A01;

                    {
                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                        C1A9 c1a9 = (C1A9) C272118f.A01(66218);
                        this.A01 = fbSharedPreferences;
                        this.A00 = c1a9;
                    }

                    @Override // p000X.HOH
                    public void C7T(Bundle bundle) {
                        if (bundle != null) {
                            C48c c48cEdit = this.A01.edit();
                            c48cEdit.CkB(AbstractC870243a.A04, System.currentTimeMillis());
                            c48cEdit.commit();
                            boolean[] booleanArray = bundle.getBooleanArray("gatekeepers");
                            C1A9 c1a9 = (C1A9) this.A00;
                            int iB2l = c1a9.A06.B2l();
                            TriState[] triStateArr = new TriState[iB2l];
                            TriState[] triStateArr2 = new TriState[iB2l];
                            if (booleanArray.length == iB2l) {
                                for (int i5 = 0; i5 < iB2l; i5++) {
                                    triStateArr[i5] = TriState.valueOf(booleanArray[i5]);
                                }
                            }
                            C1A9.A02(c1a9, triStateArr, triStateArr2, true);
                        }
                    }
                };
            case 165:
                return new C44A((FbUserSession) obj);
            case 166:
                return new C45A((FbUserSession) obj);
            case 167:
                return new InterfaceC164867mt() { // from class: X.45F
                    public final C0M4 A01 = new C271818c(132528);
                    public final C0M4 A00 = new C271818c(49268);
                    public final C83233tX A02 = (C83233tX) C272118f.A01(32877);

                    @Override // p000X.InterfaceC164867mt
                    public void AEu() {
                        if (BbZ()) {
                            FbUserSession fbUserSessionA01 = C1BN.A01();
                            if (((FbUserSessionImpl) fbUserSessionA01).A04) {
                                return;
                            }
                            ((NyK) this.A01.get()).A01(fbUserSessionA01, false);
                        }
                    }

                    @Override // p000X.InterfaceC164867mt
                    public void AQW() {
                        if (BbZ()) {
                            this.A02.A04("com.nokia.pushnotifications.service", NNABroadcastReceiver.class, NNAService.class);
                        }
                    }

                    @Override // p000X.InterfaceC164867mt
                    public void AVQ() {
                    }

                    @Override // p000X.InterfaceC164867mt
                    public EnumC32161Yh BDM() {
                        return EnumC32161Yh.NNA;
                    }

                    @Override // p000X.InterfaceC164867mt
                    public boolean BbZ() {
                        return this.A02.A05(EnumC32161Yh.NNA);
                    }

                    @Override // p000X.InterfaceC164867mt
                    public void Cmd() {
                        if (BbZ()) {
                            ((NyK) this.A01.get()).A01(C1BN.A01(), true);
                        }
                    }

                    @Override // p000X.InterfaceC164867mt
                    public void Cr0(String str) {
                        if (BbZ()) {
                            C1BN.A0B();
                            NyK nyK = (NyK) this.A01.get();
                            nyK.A01.A05(FbInjector.A00(), nyK.A02, EnumC32161Yh.NNA, nyK.A04).A02(str, 604800L, 172800L);
                        }
                    }

                    @Override // p000X.InterfaceC164867mt
                    public void DH5(String str, boolean z) {
                        if (BbZ()) {
                            ((C5JA) this.A00.get()).A0A(EnumC32161Yh.NNA, str, z);
                        }
                    }
                };
            case 168:
                return new C46I();
            case 169:
                return new C876846i();
            case 170:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) obj;
                C02M.A05("FBGraphServiceModule.provideGraphQLTigonServiceHolder", -33491193);
                try {
                    NativeFBAuthedTigonServiceHolder nativeFBAuthedTigonServiceHolder = (NativeFBAuthedTigonServiceHolder) C1C7.A03(null, anonymousClass473, 16851);
                    GraphQLServiceConfig graphQLServiceConfig = (GraphQLServiceConfig) AbstractC272018e.A09(null, 98326);
                    C85183xk c85183xk = TigonOhaiServiceHolder.Companion;
                    TigonOhaiServiceHolder tigonOhaiServiceHolder = new TigonOhaiServiceHolder(nativeFBAuthedTigonServiceHolder, graphQLServiceConfig.ohaiAllowedQueries, graphQLServiceConfig.ohaiProxyUrl, graphQLServiceConfig.ohaiProxyChunkedUrl);
                    C02M.A00(1257565024);
                    return tigonOhaiServiceHolder;
                } catch (Throwable th) {
                    th = th;
                    i2 = -1690048335;
                    C02M.A00(i2);
                    throw th;
                }
            case 171:
                AnonymousClass473 anonymousClass4732 = (AnonymousClass473) obj;
                C02M.A05("FBGraphServiceModule.provideUserSessionGraphQLTigonServiceHolder", 348984202);
                try {
                    NativeFBAuthedWithUserSessionTigonServiceHolder nativeFBAuthedWithUserSessionTigonServiceHolder = (NativeFBAuthedWithUserSessionTigonServiceHolder) C1C7.A03(null, anonymousClass4732, 32894);
                    GraphQLServiceConfig graphQLServiceConfig2 = (GraphQLServiceConfig) AbstractC272018e.A09(null, 98326);
                    C85183xk c85183xk2 = TigonOhaiServiceHolder.Companion;
                    TigonOhaiServiceHolder tigonOhaiServiceHolder2 = new TigonOhaiServiceHolder(nativeFBAuthedWithUserSessionTigonServiceHolder, graphQLServiceConfig2.ohaiAllowedQueries, graphQLServiceConfig2.ohaiProxyUrl, graphQLServiceConfig2.ohaiProxyChunkedUrl);
                    C02M.A00(1887298933);
                    return tigonOhaiServiceHolder2;
                } catch (Throwable th2) {
                    th = th2;
                    i2 = 992750804;
                    C02M.A00(i2);
                    throw th;
                }
            case 172:
                return new C880448g();
            case 173:
                return new C880748k((FbUserSession) obj);
            case 174:
                return new C88504Al();
            case 175:
                return new C4BB();
            case 176:
                return new C4BF();
            case 177:
                return new C88904Cn();
            case 178:
                return new InterfaceC93664a3() { // from class: X.4Dr
                    public static final String __redex_internal_original_name = "FetchZeroIndicatorMethod";
                    public final C4IV A02 = (C4IV) AbstractC272018e.A05(32954);
                    public final C4GE A01 = (C4GE) AbstractC272018e.A05(66239);
                    public final C1D3 A00 = (C1D3) C272118f.A01(16469);

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ C864740u BAG(Object obj2) {
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        arrayListA0t.add(new BasicNameValuePair("megaphone_location", "MESSENGER_BOTTOM"));
                        arrayListA0t.add(new BasicNameValuePair("zero_campaign", (String) obj2));
                        arrayListA0t.add(new BasicNameValuePair("format", "json"));
                        arrayListA0t.add(new BasicNameValuePair("locale", this.A00.A01()));
                        return new C864740u(C0RG.A01, "fetchZeroIndicator", "GET", "me/megaphone_top_stories", arrayListA0t);
                    }

                    @Override // p000X.InterfaceC93664a3
                    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj2) {
                        AbstractC38141kx abstractC38141kxA0E;
                        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("data");
                        if (abstractC38141kxA0G == null || (abstractC38141kxA0E = abstractC38141kxA0G.A0E(0)) == null) {
                            return null;
                        }
                        return C4IV.A00(abstractC38141kxA0E.toString());
                    }
                };
            case 179:
                return new C4E2();
            case 180:
                return new C4FR((Context) obj);
            case 181:
                return new C89514Fn();
            case 182:
                return new C4G7();
            case 183:
                return new C4H1();
            case 184:
                return new C4ZZ() { // from class: X.4HO
                    public final C0M4 A00 = new C271818c(16494);
                    public final Set A02 = new HashSet();
                    public final Set A01 = new HashSet();

                    @Override // p000X.C4ZZ
                    public void BoS(Set set) {
                        TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, set);
                        this.A01.addAll(set);
                    }

                    @Override // p000X.C4ZZ
                    public void BoV() {
                        boolean z = !this.A01.isEmpty();
                        C0M4 c0m4 = this.A00;
                        C18N.A0V(c0m4).markerTag(5505206, AbstractC10760Rg.A0Z("did_drop_data:", Boolean.toString(z)));
                        C18N.A0V(c0m4).markerEnd(5505206, (short) 2);
                    }

                    @Override // p000X.C4ZZ
                    public void BzP(String str, boolean z) {
                        C0M4 c0m4 = this.A00;
                        C18N.A0V(c0m4).markerTag(5505207, AbstractC10760Rg.A0Z("data_migrator:", str));
                        C18N.A0V(c0m4).markerTag(5505207, AbstractC10760Rg.A0Z("data_migrated:", Boolean.toString(z)));
                        C18N.A0V(c0m4).markerEnd(5505207, (short) 2);
                    }

                    @Override // p000X.C4ZZ
                    public void BzQ() {
                        C18N.A0V(this.A00).markerStart(5505207);
                    }

                    @Override // p000X.C4ZZ
                    public void BzW() {
                        C18N.A0V(this.A00).markerStart(5505206);
                        this.A01.clear();
                        this.A02.clear();
                    }

                    @Override // p000X.C4ZZ
                    public void BzX(Exception exc, String str) {
                        this.A02.add(AnonymousClass001.A0Z(exc, ":", AnonymousClass001.A0n(str)));
                    }
                };
            case 185:
                return new C89884He();
            case 186:
                return new C4IV();
            case 187:
                return new C90094Ih();
            case 188:
                return new C4JK();
            case 189:
                return new C4JM(c45u);
            case 190:
                return new C90774Ll(c45u);
            case 191:
                i3 = 7;
                return new C4M7(c45u, i3);
            case 192:
                i3 = 9;
                return new C4M7(c45u, i3);
            case 193:
                i3 = 8;
                return new C4M7(c45u, i3);
            case 194:
                C2A3 c2a310 = C2A1.A00;
                return new C114525Zv((ActivityManager) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131196));
            case 195:
                C2A3 c2a311 = C2A1.A00;
                return new C114535Zw();
            case 196:
                return new CacheEmergencyDeleter();
            case 197:
                return new AbstractC882549g() { // from class: X.4L6
                    public final C0M4 A01 = new C271818c(114734);
                    public final C0M4 A00 = C273518x.A00(131091);

                    @Override // p000X.C4J1
                    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj2, Object obj3) {
                        C0M4 c0m4;
                        if (obj2 != null && obj3 != null && (c0m4 = this.A01) != null) {
                            C0M4 c0m42 = this.A00;
                            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(36322967919414845L)) {
                                C0EF c0efB04 = quickEventImpl.B04();
                                C41801sJ c41801sJ = (C41801sJ) ((AbstractC90794Lp) c0m4.get());
                                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(c41801sJ.A04, 65552);
                                FbUserSession fbUserSession = C19p.A07;
                                C1BN.A06(interfaceC90234Iy);
                                c0efB04.A06("product_alias", ((C36881iW) c41801sJ.A0P.get()).A0D(AbstractC41861sQ.A01((String) c41801sJ.A0Q.get())));
                            }
                            quickEventImpl.B04().A06("is_free_mode", Boolean.valueOf(((AbstractC90794Lp) c0m4.get()).A0T()));
                            quickEventImpl.B04().A07("free_carrier_id", ((AbstractC90794Lp) c0m4.get()).A0E());
                            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(36322967919021626L)) {
                                quickEventImpl.B04().A07("zero_balance_state", ((AbstractC90794Lp) c0m4.get()).A0F());
                            }
                            if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) c0m42.get())).Ac4(36322967919087163L)) {
                                C0EF c0efB042 = quickEventImpl.B04();
                                String strA07 = ((C36881iW) ((C41801sJ) ((AbstractC90794Lp) c0m4.get())).A0P.get()).A07();
                                if (strA07 == null) {
                                    strA07 = "error";
                                }
                                c0efB042.A07("eligibility_hash", AbstractC41861sQ.A03(strA07));
                            }
                        }
                        return C1FJ.A01;
                    }

                    @Override // p000X.C4J1
                    public String B84() {
                        return "free_mode_stats";
                    }

                    @Override // p000X.C4J1
                    public int B85() {
                        return 43;
                    }

                    @Override // p000X.C4J1
                    public Class BEY() {
                        return C48R.class;
                    }

                    @Override // p000X.C4J1
                    public boolean BWv(C31081Rc c31081Rc) {
                        return c31081Rc.A01;
                    }
                };
            case 198:
                i3 = 0;
                return new C4M7(c45u, i3);
            case 199:
                C2A3 c2a312 = C2A1.A00;
                return ((C1AX) C272118f.A01(16450)).A04(EnumC275319x.A03, "ThumbnailProducer", Runtime.getRuntime().availableProcessors());
            default:
                return A02(obj, c45u, i4, i);
        }
    }

    public static Object A02(Object obj, final C45U c45u, int i, int i2) {
        switch (i) {
            case 0:
                return new AbstractC882549g(c45u) { // from class: X.3hw
                    public InterfaceC76673fl A00;
                    public final C0M4 A01 = new C271918d((InterfaceC76673fl) null, 65773);

                    {
                        this.A00 = c45u.BBz();
                    }

                    @Override // p000X.C4J1
                    public /* bridge */ /* synthetic */ ListenableFuture ANI(QuickEventImpl quickEventImpl, Object obj2, Object obj3) {
                        Future future = (Future) obj2;
                        Future future2 = (Future) obj3;
                        if (future != null && future2 != null) {
                            try {
                                MsysQPLMetadataSnapshot msysQPLMetadataSnapshot = (MsysQPLMetadataSnapshot) future.get();
                                MsysQPLMetadataSnapshot msysQPLMetadataSnapshot2 = (MsysQPLMetadataSnapshot) future2.get();
                                if (msysQPLMetadataSnapshot != null && msysQPLMetadataSnapshot2 != null) {
                                    for (Map.Entry entry : MsysQPLMetadataProvider.generateAnnotationMapNative(msysQPLMetadataSnapshot, msysQPLMetadataSnapshot2).entrySet()) {
                                        quickEventImpl.B04().A06((String) entry.getKey(), entry.getValue());
                                    }
                                }
                            } catch (InterruptedException | ExecutionException unused) {
                            }
                        }
                        return C1FJ.A01;
                    }

                    @Override // p000X.C4J1
                    public String B84() {
                        return "msys_info";
                    }

                    @Override // p000X.C4J1
                    public int B85() {
                        return 40;
                    }

                    @Override // p000X.C4J1
                    public Class BEY() {
                        return Future.class;
                    }

                    @Override // p000X.C4J1
                    public boolean BWv(C31081Rc c31081Rc) {
                        return c31081Rc.A05 || EndToEnd.A04() || EndToEnd.A05() || EndToEnd.isRunningEndToEndTest() || c31081Rc.A07 || EndToEnd.A05();
                    }

                    @Override // p000X.AbstractC882549g, p000X.C4J1
                    public /* bridge */ /* synthetic */ Object DBD(final int i3, final int i4) {
                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(this.A00, 65552);
                        FbUserSession fbUserSession = C19p.A07;
                        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                        return ((C1U3) this.A01.get()).A01(new Callable(fbUserSessionA06, i3, i4) { // from class: X.3hx
                            public static int A01;
                            public static int A02;
                            public final FbUserSession A00;

                            {
                                this.A00 = fbUserSessionA06;
                                A02 = i3;
                                A01 = i4;
                            }

                            @Override // java.util.concurrent.Callable
                            public /* bridge */ /* synthetic */ Object call() {
                                boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317878382769346L);
                                return MsysQPLMetadataProvider.snapshot(zAc4 ? 1L : 0L, A02, A01);
                            }
                        });
                    }
                };
            case 1:
                return new C77143i6();
            case 2:
                return new C3iD();
            case 3:
                return new C77233iG();
            case 4:
                return new C77523it();
            case 5:
                return new C77543iv();
            case 6:
                return new C77713jH();
            case 7:
                return new C77923jg();
            case 8:
            case 15:
            default:
                return A00(i, i2, c45u, obj);
            case 9:
                return new C78543ks();
            case 10:
                C2A3 c2a3 = C2A1.A00;
                return new InterfaceC90054Ia() { // from class: X.2FE
                    public final Map A00 = new HashMap();
                    public final Map A01 = new HashMap();

                    @Override // p000X.InterfaceC876145y
                    public synchronized void CMZ(String str, String str2, String str3) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        C24750yX.A0G(str3, 2);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A00.get(Pair.create(str, str2));
                            SystemClock.uptimeMillis();
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public synchronized void CMb(String str, String str2, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A00.remove(Pair.create(str, str2));
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public synchronized void CMd(String str, String str2, Throwable th, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        C24750yX.A0G(th, 2);
                        if (AbstractC17300kB.A00.BYv(5)) {
                            Long l = (Long) this.A00.remove(Pair.create(str, str2));
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            Object[] objArr = {Long.valueOf(jUptimeMillis), str, str2, Long.valueOf(l != null ? jUptimeMillis - l.longValue() : -1L), map, th.toString()};
                            InterfaceC17310kC interfaceC17310kC = AbstractC17300kB.A00;
                            if (interfaceC17310kC.BYv(5)) {
                                interfaceC17310kC.mo5w("RequestLoggingListener", String.format(null, "time %d: onProducerFinishWithFailure: {requestId: %s, stage: %s, elapsedTime: %d ms, extraMap: %s, throwable: %s}", objArr), th);
                            }
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public synchronized void CMf(String str, String str2, Map map) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A00.remove(Pair.create(str, str2));
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public synchronized void CMh(String str, String str2) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A00.put(Pair.create(str, str2), Long.valueOf(SystemClock.uptimeMillis()));
                        }
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public synchronized void CPX(String str) {
                        C24750yX.A0G(str, 0);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A01.remove(str);
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public synchronized void CPj(C2CD c2cd, String str, Throwable th, boolean z) {
                        C24750yX.A0G(str, 1);
                        C24750yX.A0G(th, 2);
                        if (AbstractC17300kB.A00.BYv(5)) {
                            Long l = (Long) this.A01.remove(str);
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            AbstractC17300kB.A0B("RequestLoggingListener", "time %d: onRequestFailure: {requestId: %s, elapsedTime: %d ms, throwable: %s}", Long.valueOf(jUptimeMillis), str, Long.valueOf(l != null ? jUptimeMillis - l.longValue() : -1L), th.toString());
                        }
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public synchronized void CPq(C2CD c2cd, Object obj2, String str, boolean z) {
                        C24750yX.A0G(obj2, 1);
                        C24750yX.A0G(str, 2);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            SystemClock.uptimeMillis();
                            this.A01.put(str, Long.valueOf(SystemClock.uptimeMillis()));
                        }
                    }

                    @Override // p000X.InterfaceC90054Ia
                    public synchronized void CPs(C2CD c2cd, String str, boolean z) {
                        C24750yX.A0G(str, 1);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A01.remove(str);
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public synchronized void Cbt(String str, String str2, boolean z) {
                        C24750yX.A0G(str, 0);
                        C24750yX.A0G(str2, 1);
                        if (AbstractC17300kB.A00.BYv(2)) {
                            this.A00.remove(Pair.create(str, str2));
                            SystemClock.uptimeMillis();
                        }
                    }

                    @Override // p000X.InterfaceC876145y
                    public boolean Cri(String str) {
                        return AbstractC17300kB.A00.BYv(2);
                    }
                };
            case 11:
                C2A3 c2a32 = C2A1.A00;
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
                C271818c c271818c = new C271818c(65824);
                C271818c c271818c2 = new C271818c(32784);
                C2FM c2fm = (C2FM) C272118f.A01(66019);
                C2FN c2fn = new C2FN(c271818c);
                C4MN c4mn = new C4MN(c271818c2, 4);
                final int i3 = 0;
                InterfaceC90384Js interfaceC90384Js = new InterfaceC90384Js(i3) { // from class: X.4MO

                    /* renamed from: $t */
                    public final int f350$t;

                    {
                        this.f350$t = i3;
                    }

                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        switch (this.f350$t) {
                            case 0:
                                return Boolean.valueOf(C18N.A1X(C1CO.A08(), 36312209026126451L));
                            case 1:
                                return C19510oB.A01();
                            case 2:
                                return C19510oB.A02();
                            default:
                                return null;
                        }
                    }
                };
                InterfaceC90384Js interfaceC90384Js2 = new InterfaceC90384Js() { // from class: X.2FO
                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        return Boolean.valueOf(AbstractC055801y.A02("qpl"));
                    }
                };
                final int i4 = 1;
                InterfaceC90384Js interfaceC90384Js3 = new InterfaceC90384Js(i4) { // from class: X.4MO

                    /* renamed from: $t */
                    public final int f350$t;

                    {
                        this.f350$t = i4;
                    }

                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        switch (this.f350$t) {
                            case 0:
                                return Boolean.valueOf(C18N.A1X(C1CO.A08(), 36312209026126451L));
                            case 1:
                                return C19510oB.A01();
                            case 2:
                                return C19510oB.A02();
                            default:
                                return null;
                        }
                    }
                };
                final int i5 = 2;
                final C2FP c2fp = new C2FP(contextA00, c4mn, interfaceC90384Js, interfaceC90384Js2, interfaceC90384Js3, new InterfaceC90384Js(i5) { // from class: X.4MO

                    /* renamed from: $t */
                    public final int f350$t;

                    {
                        this.f350$t = i5;
                    }

                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        switch (this.f350$t) {
                            case 0:
                                return Boolean.valueOf(C18N.A1X(C1CO.A08(), 36312209026126451L));
                            case 1:
                                return C19510oB.A01();
                            case 2:
                                return C19510oB.A02();
                            default:
                                return null;
                        }
                    }
                }, c2fm, c2fn, lightweightQuickPerformanceLogger);
                return new AnonymousClass446(c2fp) { // from class: X.2FQ
                    public final C2FP A00;

                    {
                        this.A00 = c2fp;
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void CMa(C4Hb c4Hb) {
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        int iHashCode = ((C46J) c4Hb).A09.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            lightweightQuickPerformanceLogger2.markerPoint(41222145, iHashCode, AbstractC10760Rg.A0k("NetworkFetchProducer", "_event_", "intermediate_result"), -1L, TimeUnit.NANOSECONDS);
                        }
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void CMc(C4Hb c4Hb, String str) {
                        C24750yX.A0G(c4Hb, 0);
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        C2FP.A01(c4Hb, c2fp2, str, "cancel", null, null);
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void CMe(C4Hb c4Hb, String str, Throwable th, Map map) {
                        C24750yX.A0G(c4Hb, 0);
                        C24750yX.A0G(th, 2);
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        C2FP.A01(c4Hb, c2fp2, str, "failure", th, map);
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void CMg(C4Hb c4Hb, String str, Map map) {
                        C24750yX.A0G(c4Hb, 0);
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        C2FP.A01(c4Hb, c2fp2, str, "success", null, map);
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void CMi(C4Hb c4Hb, String str) {
                        C24750yX.A0G(c4Hb, 0);
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        int iHashCode = ((C46J) c4Hb).A09.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            lightweightQuickPerformanceLogger2.markerPoint(41222145, iHashCode, AbstractC10760Rg.A0Z(str, "_start"), -1L, TimeUnit.NANOSECONDS);
                        }
                    }

                    @Override // p000X.AnonymousClass446
                    public void CPY(C4Hb c4Hb) {
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        int iHashCode = ((C46J) c4Hb).A09.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            C2FP.A00(c4Hb, c2fp2);
                            lightweightQuickPerformanceLogger2.markerEnd(41222145, iHashCode, (short) 4, -1L, TimeUnit.NANOSECONDS);
                        }
                    }

                    @Override // p000X.AnonymousClass446
                    public void CPk(C4Hb c4Hb, Throwable th) {
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        int iHashCode = ((C46J) c4Hb).A09.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "failure_reason", th.getMessage());
                            C2FP.A00(c4Hb, c2fp2);
                            lightweightQuickPerformanceLogger2.markerEnd(41222145, iHashCode, (short) 3, -1L, TimeUnit.NANOSECONDS);
                        }
                    }

                    @Override // p000X.AnonymousClass446
                    public void CPr(C4Hb c4Hb) {
                        Resources resources;
                        DisplayMetrics displayMetrics;
                        Map map;
                        C46J c46j = (C46J) c4Hb;
                        Object obj2 = c46j.A08;
                        CallerContext callerContext = obj2 instanceof CallerContext ? (CallerContext) obj2 : CallerContext.A08;
                        ContextChain contextChain = callerContext.A01;
                        String string = (contextChain == null || (map = contextChain.A01) == null) ? null : map.toString();
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        String str = c46j.A09;
                        int iHashCode = str.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        lightweightQuickPerformanceLogger2.markerStart(41222145, iHashCode, -1L, TimeUnit.NANOSECONDS);
                        lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "schema_ver", 14);
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "mountSurface", (String) c2fp2.A02.get());
                            boolean zBaC = c4Hb.BaC();
                            C2CD c2cd = c46j.A07;
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "prefetch", zBaC);
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "priority", c4Hb.B7Z().ordinal());
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "request_level", c46j.A06.mValue);
                            Uri uri = c2cd.A05;
                            String host = uri.getHost();
                            if (host == null || !host.endsWith(AbstractC93724aA.A00(1629)) || (!"com.facebook.orca.tam-attachment".equals(host) && !"com.facebook.wakizashi.tam-attachment".equals(host) && !"com.facebook.katana.tam-attachment".equals(host))) {
                                C2FM c2fm2 = c2fp2.A06;
                                if (c2fm2.A01((Map) c4Hb.AnW(null, "image_source_extras"))) {
                                    lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "ui_component_id", c46j.A0A);
                                    if (C18P.A1U(c2fp2.A04)) {
                                        lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "normalized_url", c2fm2.A00(uri));
                                    }
                                }
                            }
                            String str2 = callerContext.A05;
                            if (str2 == null) {
                                str2 = XplatRemoteAsset.UNKNOWN;
                            }
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, AbstractC36434HSp.A00(351), str2);
                            String str3 = callerContext.A02;
                            if (str3 == null) {
                                str3 = XplatRemoteAsset.UNKNOWN;
                            }
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "analytics_tag", str3);
                            String str4 = callerContext.A04;
                            if (str4 == null) {
                                str4 = XplatRemoteAsset.UNKNOWN;
                            }
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "feature_tag", str4);
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "calling_class", callerContext.A0G());
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, TraceFieldType.RequestID, str);
                            C0M4 c0m4 = c2fp2.A07.A00;
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, TraceFieldType.NetworkType, ((FbNetworkManager) c0m4.get()).A0J());
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "network_subtype", ((FbNetworkManager) c0m4.get()).A0I());
                            if (contextChain != null) {
                                lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "context_chain", contextChain.toString().split(String.valueOf('/')));
                                if (C18P.A1U(c2fp2.A01) && string != null) {
                                    lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "extra_data", string);
                                }
                            } else {
                                lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "context_chain", "unset");
                            }
                            Context context = c2fp2.A00;
                            if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                                lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "screen_density", displayMetrics.densityDpi);
                                lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "screen_width", displayMetrics.widthPixels);
                                lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "screen_height", displayMetrics.heightPixels);
                            }
                            lightweightQuickPerformanceLogger2.markerAnnotate(41222145, iHashCode, "session_id", (String) c2fp2.A05.get());
                        }
                    }

                    @Override // p000X.AnonymousClass446
                    public void CPt(C4Hb c4Hb) {
                        C2FP c2fp2 = this.A00;
                        if (C2FP.A03(c2fp2)) {
                            return;
                        }
                        int iHashCode = ((C46J) c4Hb).A09.hashCode();
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c2fp2.A08;
                        if (lightweightQuickPerformanceLogger2.isMarkerOn(41222145, iHashCode, true)) {
                            C2FP.A00(c4Hb, c2fp2);
                            lightweightQuickPerformanceLogger2.markerEnd(41222145, iHashCode, (short) 2, -1L, TimeUnit.NANOSECONDS);
                        }
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public void Cbu(C4Hb c4Hb, String str, boolean z) {
                    }

                    @Override // p000X.InterfaceC90394Jt
                    public boolean Crj(C4Hb c4Hb, String str) {
                        C24750yX.A0G(c4Hb, 0);
                        C2FP c2fp2 = this.A00;
                        return ((Boolean) c2fp2.A03.get()).booleanValue() && c2fp2.A08.isMarkerOn(41222145, ((C46J) c4Hb).A09.hashCode(), true);
                    }
                };
            case 12:
                return new C2FK();
            case 13:
                C2A3 c2a33 = C2A1.A00;
                final C48782De c48782De = (C48782De) AbstractC272018e.A05(32806);
                return new InterfaceC90044Hz(c48782De) { // from class: X.2Df
                    public final C48782De A00;

                    {
                        C24750yX.A0G(c48782De, 1);
                        this.A00 = c48782De;
                    }

                    @Override // p000X.InterfaceC90044Hz
                    public C4B3 ApX() {
                        return new C48812Dh();
                    }

                    @Override // p000X.InterfaceC90044Hz
                    public /* bridge */ /* synthetic */ InterfaceC75693dT AsN() {
                        return this.A00;
                    }

                    @Override // p000X.InterfaceC90044Hz
                    public C2Da AsP() {
                        return AbstractC48802Dg.A00;
                    }
                };
            case 14:
                C2A3 c2a34 = C2A1.A00;
                return new C2DK((ActivityManager) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131196), (C2DE) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 32808));
            case 16:
                C2A3 c2a35 = C2A1.A00;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                return new C50642Kz(mobileConfigUnsafeContext.AxI(36592163590767174L), mobileConfigUnsafeContext.Ac4(36310688609993941L), mobileConfigUnsafeContext.Ac4(36310688613401828L), mobileConfigUnsafeContext.Ac4(36310688613532901L), mobileConfigUnsafeContext.Ac4(36310688611960026L), mobileConfigUnsafeContext.Ac4(36310688614909164L), mobileConfigUnsafeContext.Ac4(36310688608158929L));
            case 17:
                C2A3 c2a36 = C2A1.A00;
                return ((C2CI) C272118f.A01(32795)).A0A();
            case 18:
                return new AnonymousClass459() { // from class: X.2DX
                    public final C4EU A00;
                    public final C273418w A01;

                    {
                        C272118f.A01(32794);
                        C4E1 c4e1 = (C4E1) C272118f.A01(32797);
                        C48892Dp c48892Dp = (C48892Dp) C272118f.A01(32796);
                        C44S c44s = (C44S) C272118f.A01(32783);
                        C2CI c2ci = (C2CI) C272118f.A01(32795);
                        C24750yX.A0G(c44s, 4);
                        C24750yX.A0G(c2ci, 5);
                        c2ci.A0D.AnL();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C2A3 c2a37 = (C2A3) C272118f.A01(32799);
                        C4KU c4kuA05 = c2ci.A05();
                        boolean z = c44s.AnL().A0R;
                        c44s.AnL();
                        GifImageDecoder gifImageDecoder = new GifImageDecoder(c4kuA05, z, false, true);
                        gifImageDecoder.A00 = c2a37;
                        linkedHashMap.put(C2E0.A04, gifImageDecoder);
                        C4KU c4kuA052 = c2ci.A05();
                        boolean z2 = c44s.AnL().A0R;
                        c44s.AnL();
                        WebPImageDecoder webPImageDecoder = new WebPImageDecoder(c4kuA052, z2, false, true);
                        webPImageDecoder.A00 = c2a37;
                        linkedHashMap.put(C2E0.A09, webPImageDecoder);
                        if (c48892Dp != null) {
                            linkedHashMap.putAll(c48892Dp.A01);
                        }
                        c44s.Aln();
                        C273418w c273418wA00 = C273518x.A00(131091);
                        this.A01 = C273518x.A00(32784);
                        if (c48892Dp != null) {
                            C2E4 c2e4 = (C2E4) C2E4.A04.getValue();
                            c2e4.A00 = c48892Dp.A00;
                            C2E4.A00(c2e4);
                        }
                        C24750yX.A0F(c4e1);
                        boolean zA1X = C18N.A1X((InterfaceC88924Cq) C273418w.A0D(c273418wA00), 36310688614515945L);
                        this.A00 = new C48952Dv(AbstractC48942Du.A00(c4e1, zA1X), c4e1.A00(), c44s.AnL().A07);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x002c  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    private final C2D5 A00(ColorSpace colorSpace, C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i6) {
                        boolean z;
                        C4EU c4eu = this.A00;
                        Bitmap.Config config = c2c8.A03;
                        C24750yX.A0B(config);
                        C2D2 c2d2AN1 = c4eu.AN1(config, colorSpace, c2cf, i6);
                        C5K8 c5k8 = c2c8.A05;
                        boolean zA00 = AbstractC54842cR.A00(c2d2AN1, c5k8);
                        try {
                            C0CO.A02(c2d2AN1);
                            C24750yX.A0F(c2d2AN1);
                            C2CF.A03(c2cf);
                            int i7 = c2cf.A02;
                            C2CF.A03(c2cf);
                            C2D5 c2d5A01 = AbstractC54852cS.A01(c2d2AN1, interfaceC75343ct, i7, c2cf.A00);
                            if (zA00) {
                                z = c5k8 != null;
                            }
                            c2d5A01.Ck4("is_rounded", Boolean.valueOf(z));
                            return c2d5A01;
                        } finally {
                            C2D2.A04(c2d2AN1);
                        }
                    }

                    @Override // p000X.AnonymousClass459
                    public C2D5 A02(ColorSpace colorSpace, C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i6) {
                        C24750yX.A0G(interfaceC75343ct, 2);
                        if (((c2c8 instanceof C82713sZ) && ((C82713sZ) c2c8).A00) || c2cf.A05() <= 100000 || c2cf.A03 != 1 || !c2cf.A0A(i6) || !((C50642Kz) this.A01.A00.get()).A02) {
                            return A00(colorSpace, c2c8, c2cf, interfaceC75343ct, i6);
                        }
                        c2cf.A03 = 2;
                        C2D5 c2d5A00 = A00(colorSpace, c2c8, c2cf, interfaceC75343ct, i6);
                        c2cf.A03 = 1;
                        return c2d5A00;
                    }
                };
            case 19:
                C2A3 c2a37 = C2A1.A00;
                return ((C2CI) C272118f.A01(32795)).A06();
            case 20:
                C2A3 c2a38 = C2A1.A00;
                return new C2L4();
            case 21:
                C2A3 c2a39 = C2A1.A00;
                return Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310688612615391L));
            case 22:
                C2A3 c2a310 = C2A1.A00;
                return ((C1AX) C272118f.A01(16450)).A04(EnumC275319x.A03, "ImageCache", 2);
            case 23:
                C2A3 c2a311 = C2A1.A00;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A03, "ImageDecode", ((Number) AbstractC272018e.A05(32816)).intValue());
            case 24:
                C2A3 c2a312 = C2A1.A00;
                C1AX c1ax = (C1AX) C272118f.A01(16450);
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36592163593519692L);
                if (iAxI < 0) {
                    int i6 = -iAxI;
                    iAxI = ((Runtime.getRuntime().availableProcessors() * 100) / (i6 % SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)) + (i6 / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                }
                return c1ax.A02(EnumC275319x.A03, "ImageOffUiThread", Math.max(1, iAxI));
            case 25:
                C2A3 c2a313 = C2A1.A00;
                return ((C1AX) C272118f.A01(16450)).A02(EnumC275319x.A03, "ImageTransform", 3);
            case 26:
                C2A3 c2a314 = C2A1.A00;
                return new C46K() { // from class: X.2DY
                    @Override // p000X.C46K
                    public InterfaceC163537kc AZ6() {
                        return null;
                    }
                };
            case 27:
                return AbstractC78583kw.A00();
            case 28:
                C2A3 c2a315 = C2A1.A00;
                Set<InterfaceC90044Hz> setA02 = C272118f.A02(43);
                C24750yX.A0C(setA02);
                Set<InterfaceC90044Hz> setA0A = AbstractC272018e.A0A(128);
                C24750yX.A0C(setA0A);
                C2Da c2Da = C2DZ.A00;
                C48752Db c48752Db = new C48752Db();
                C48772Dd c48772Dd = new C48772Dd();
                ArrayList arrayList = new ArrayList();
                arrayList.add(c48752Db);
                HashMap map = new HashMap();
                map.put(c2Da, c48772Dd);
                if (!setA02.isEmpty()) {
                    for (InterfaceC90044Hz interfaceC90044Hz : setA02) {
                        C2Da c2DaAsP = interfaceC90044Hz.AsP();
                        C4B3 c4b3ApX = interfaceC90044Hz.ApX();
                        InterfaceC75693dT interfaceC75693dTAsN = interfaceC90044Hz.AsN();
                        arrayList.add(c4b3ApX);
                        if (interfaceC75693dTAsN != null) {
                            map.put(c2DaAsP, interfaceC75693dTAsN);
                        }
                    }
                }
                if (!setA0A.isEmpty()) {
                    for (InterfaceC90044Hz interfaceC90044Hz2 : setA0A) {
                        C2Da c2DaAsP2 = interfaceC90044Hz2.AsP();
                        C4B3 c4b3ApX2 = interfaceC90044Hz2.ApX();
                        InterfaceC75693dT interfaceC75693dTAsN2 = interfaceC90044Hz2.AsN();
                        arrayList.add(c4b3ApX2);
                        if (interfaceC75693dTAsN2 != null) {
                            map.put(c2DaAsP2, interfaceC75693dTAsN2);
                        }
                    }
                }
                C2Da c2Da2 = AbstractC48862Dm.A00;
                C4B3 c4b3 = new C4B3() { // from class: X.2Dn
                    public final int A00 = AbstractC48862Dm.A01.length;

                    @Override // p000X.C4B3
                    public C2Da AOA(byte[] bArr, int i7) {
                        return (i7 < this.A00 || !AbstractC48762Dc.A00(bArr, 0, AbstractC48862Dm.A01)) ? C2Da.A02 : AbstractC48862Dm.A00;
                    }

                    @Override // p000X.C4B3
                    public int ArJ() {
                        return this.A00;
                    }
                };
                C48882Do c48882Do = new C48882Do();
                arrayList.add(c4b3);
                map.put(c2Da2, c48882Do);
                return new C48892Dp(arrayList, map);
            case 29:
                C2A3 c2a316 = C2A1.A00;
                AnonymousClass456 anonymousClass456 = (AnonymousClass456) C272118f.A01(65878);
                C2AW c2aw = (C2AW) C272118f.A01(32812);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                Resources resources = (FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources();
                long jMin = Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                double d = resources.getDisplayMetrics().widthPixels;
                return new C2BB(new C4MN(interfaceC90164IoA08, 3), new C2B4(anonymousClass456, c2aw, "dummy", (int) (0.5d * d * d * 4.0d), (int) (jMin * 0.5d)));
            case 30:
                C2A3 c2a317 = C2A1.A00;
                C4E1 c4e1 = (C4E1) C272118f.A01(32797);
                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                boolean zAc4 = mobileConfigUnsafeContext2.Ac4(36310688614515945L);
                C48902Dq.A00 = (int) (mobileConfigUnsafeContext2.AxI(36592163591356999L) * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
                C48612Cd c48612Cd = ((C2BC) C272118f.A01(32783)).AnL().A07;
                C24750yX.A0G(c4e1, 0);
                C24750yX.A0G(c48612Cd, 2);
                return new C48952Dv(AbstractC48942Du.A00(c4e1, zAc4), c4e1.A00(), c48612Cd);
            case 31:
                return C2A1.A00;
            case 32:
                C2A3 c2a318 = C2A1.A00;
                C2EZ c2ez = (C2EZ) C272118f.A01(16768);
                Set setA0A2 = AbstractC272018e.A0A(StringTreeSet.OFFSET_BASE_ENCODING);
                C24750yX.A0C(setA0A2);
                String str = (String) C272118f.A01(32817);
                final ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(setA0A2);
                arrayList2.add(new C49002Eb(c2ez.A00(str)));
                return new InterfaceC90494Kf(arrayList2) { // from class: X.2Ec
                    public final List A00;

                    {
                        this.A00 = arrayList2;
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void Bua() {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).Bua();
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void C3k(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).C3k(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void C8U(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).C8U(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void CFY(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).CFY(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void CO7(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).CO7(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void Cez(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).Cez(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void Cf0(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).Cf0(c54112bA);
                        }
                    }

                    @Override // p000X.InterfaceC90494Kf
                    public void Cf3(C54112bA c54112bA) {
                        List list = this.A00;
                        int size = list.size();
                        for (int i7 = 0; i7 < size; i7++) {
                            ((InterfaceC90494Kf) list.get(i7)).Cf3(c54112bA);
                        }
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C2A3 c2a319 = C2A1.A00;
                return new C49002Eb(((C2EZ) C272118f.A01(16768)).A00("profile_thumbnail_image_file"));
            case 34:
                C2A3 c2a320 = C2A1.A00;
                return new C54L();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C2A3 c2a321 = C2A1.A00;
                return new C2D0((C48622Ce) C272118f.A01(32804));
            case 36:
                C2A3 c2a322 = C2A1.A00;
                return new C48622Ce();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new InterfaceC89734Gm() { // from class: X.2EH
                    public static final Runtime A06;
                    public InterfaceC88864Cj A00;
                    public InterfaceC88864Cj A01;
                    public long A02;
                    public final C2EI A03;
                    public final C273418w A04 = C273518x.A00(131160);
                    public final List A05;

                    static {
                        Runtime runtime = Runtime.getRuntime();
                        C24750yX.A0C(runtime);
                        A06 = runtime;
                    }

                    /* JADX WARN: Type inference failed for: r0v6, types: [X.2EI] */
                    {
                        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(16921));
                        try {
                            ?? r0 = new AbstractC63452u2() { // from class: X.2EI
                            };
                            AbstractC272018e.A0D();
                            this.A03 = r0;
                            this.A05 = new LinkedList();
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    }

                    private final void A00() {
                        synchronized (this) {
                            C0M4 c0m4 = this.A04.A00;
                            if (((InterfaceC17960lN) c0m4.get()).now() - this.A02 > 300000) {
                                this.A02 = ((InterfaceC17960lN) c0m4.get()).now();
                                if (this.A00 != null) {
                                    C2EI c2ei = this.A03;
                                    c2ei.A07("bitmap_memory_cache_entries", r0.getCount());
                                    C24750yX.A0F(this.A00);
                                    c2ei.A07("bitmap_memory_cache_size", r0.getSizeInBytes());
                                    InterfaceC88864Cj interfaceC88864Cj = this.A00;
                                    if (interfaceC88864Cj instanceof InterfaceC88984Cy) {
                                        C24750yX.A0K(interfaceC88864Cj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.CountingMemoryCache<*, *>");
                                        InterfaceC88984Cy interfaceC88984Cy = (InterfaceC88984Cy) interfaceC88864Cj;
                                        c2ei.A07("bitmap_memory_cache_lru_entries", interfaceC88984Cy.An4());
                                        c2ei.A07("bitmap_memory_cache_lru_size", interfaceC88984Cy.An5());
                                    }
                                }
                                if (this.A01 != null) {
                                    C2EI c2ei2 = this.A03;
                                    c2ei2.A07("memory_cache_entries", r0.getCount());
                                    C24750yX.A0F(this.A01);
                                    c2ei2.A07("memory_cache_size", r0.getSizeInBytes());
                                    InterfaceC88864Cj interfaceC88864Cj2 = this.A01;
                                    if (interfaceC88864Cj2 instanceof InterfaceC88984Cy) {
                                        C24750yX.A0K(interfaceC88864Cj2, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.CountingMemoryCache<*, *>");
                                        InterfaceC88984Cy interfaceC88984Cy2 = (InterfaceC88984Cy) interfaceC88864Cj2;
                                        c2ei2.A07("memory_cache_lru_entries", interfaceC88984Cy2.An4());
                                        c2ei2.A07("memory_cache_lru_size", interfaceC88984Cy2.An5());
                                    }
                                }
                                C2EI c2ei3 = this.A03;
                                Runtime runtime = A06;
                                c2ei3.A07("memory_usage", runtime.totalMemory() - runtime.freeMemory());
                                this.A05.add(c2ei3.A02());
                                c2ei3.A04();
                            }
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void Brp() {
                        A00();
                        synchronized (this) {
                            A06("bitmap_cache_hit", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void Brq() {
                        A00();
                        synchronized (this) {
                            A06("bitmap_cache_miss", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void Brr() {
                        A00();
                        synchronized (this) {
                            A06("bitmap_cache_put", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void C0v() {
                        A00();
                        synchronized (this) {
                            A06("disk_cache_get_fail", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void C0w() {
                        A00();
                        synchronized (this) {
                            A06("disk_cache_hit", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void C0x() {
                        A00();
                        synchronized (this) {
                            A06("disk_cache_miss", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void CEb() {
                        A00();
                        synchronized (this) {
                            A06("memory_cache_hit", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void CEc() {
                        A00();
                        synchronized (this) {
                            A06("memory_cache_miss", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void CEd() {
                        A00();
                        synchronized (this) {
                            A06("memory_cache_put", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void CVh() {
                        A00();
                        synchronized (this) {
                            A06("staging_area_hit", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public void CVi() {
                        A00();
                        synchronized (this) {
                            A06("staging_area_miss", 1L);
                        }
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public synchronized void Cm9(InterfaceC88864Cj interfaceC88864Cj) {
                        this.A00 = interfaceC88864Cj;
                    }

                    @Override // p000X.InterfaceC89734Gm
                    public synchronized void CmI(InterfaceC88864Cj interfaceC88864Cj) {
                        this.A01 = interfaceC88864Cj;
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new InterfaceC75693dT() { // from class: X.2De
                    public final C273418w A01 = C273518x.A00(32786);
                    public final C273418w A00 = C273518x.A00(65727);

                    @Override // p000X.InterfaceC75693dT
                    public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i7) {
                        int i8 = i7;
                        C24750yX.A0G(c2cf, 0);
                        C24750yX.A0J(interfaceC75343ct, c2c8);
                        C2D2 c2d2A02 = C2D2.A02(c2cf.A0C);
                        C24750yX.A0C(c2d2A02);
                        C0NH c0nhA06 = C273418w.A06(this.A00);
                        C24750yX.A0G(c0nhA06, 4);
                        C3PX c3px = new C3PX();
                        c3px.A01 = c0nhA06;
                        if (i7 == 0) {
                            c0nhA06.DBI("FbAdImageWithHeaderPooledByteBuffer", "This byte buffer should not be used for anything other than parsing image PooledByteBuffer with <fp></fp> fingerprint format.");
                            i8 = 0;
                        } else {
                            C2D2 c2d2A07 = c2d2A02.A07();
                            int i9 = 24 >= i8 ? i8 : 24;
                            String strA0Y = "";
                            String strA0Z = "";
                            boolean z = false;
                            int i10 = 0;
                            while (i10 + i9 <= i8) {
                                byte[] bArr = new byte[i9];
                                ((InterfaceC76753fy) c2d2A07.A09()).read(i10, bArr, 0, i9);
                                String str2 = new String(bArr, AnonymousClass062.A05);
                                if (i10 == 0 && !AbstractC18130li.A0V(str2, "<fp>", false)) {
                                    break;
                                }
                                String strA0Y2 = AbstractC18140lj.A0Y(str2, "<fp>", "");
                                int iA04 = AbstractC18130li.A04(strA0Y2, '>', 0);
                                if (iA04 != -1) {
                                    int length = strA0Y2.length();
                                    z = true;
                                    if (length > iA04 + 1) {
                                        strA0Y2 = C24750yX.A05(strA0Y2, 0, length - ((length - iA04) - 1));
                                    }
                                }
                                strA0Z = AbstractC10760Rg.A0Z(strA0Z, strA0Y2);
                                i10 += i9;
                                if (z) {
                                    break;
                                }
                            }
                            strA0Y = AbstractC18140lj.A0Y(strA0Z, "</fp>", "");
                            if (z) {
                                int length2 = "<fp>".length() + strA0Y.length() + "</fp>".length();
                                i8 = i7 - length2;
                                byte[] bArr2 = new byte[i8];
                                ((InterfaceC76753fy) c2d2A07.A09()).read(length2, bArr2, 0, i8);
                                C72583Ve c72583Ve = new C72583Ve();
                                c72583Ve.A00 = i8;
                                c72583Ve.A02 = ByteBuffer.allocateDirect(i8);
                                c72583Ve.A01 = System.identityHashCode(c72583Ve);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c72583Ve.write(0, bArr2, 0, i8);
                                c3px.A02 = C2D2.A03(new C54292bT(new C54192bJ(C2D2.A05, new C4AP() { // from class: X.3PY
                                    @Override // p000X.C4AP
                                    public /* bridge */ /* synthetic */ void Cml(Object obj2) {
                                        C4JE c4je = (C4JE) obj2;
                                        C24750yX.A0G(c4je, 0);
                                        c4je.close();
                                    }
                                }, c72583Ve), i8));
                                c2d2A07.close();
                            } else {
                                c3px.A01.DBI("FbAdImageWithHeaderPooledByteBuffer", "This byte buffer should not be used for anything other than parsing image PooledByteBuffer with <fp></fp> fingerprint format.");
                            }
                        }
                        c3px.A00 = i8;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C2D2 c2d2A03 = C2D2.A03(c3px);
                        C24750yX.A0C(c2d2A03);
                        C2CF c2cf2 = new C2CF(c2d2A03);
                        AnonymousClass459 anonymousClass459 = (AnonymousClass459) C273418w.A0D(this.A01);
                        C3PX.A00(c3px);
                        return anonymousClass459.AMc(c2c8, c2cf2, interfaceC75343ct, c3px.A00);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new InterfaceC90384Js() { // from class: X.2EO
                    public final InterfaceC90164Io A00 = C1CO.A08();

                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        int iMin = (int) Math.min(2147483647L, Runtime.getRuntime().maxMemory());
                        MobileConfigUnsafeContext mobileConfigUnsafeContext3 = (MobileConfigUnsafeContext) this.A00;
                        return new C2DR((int) Math.min(2147483647L, mobileConfigUnsafeContext3.AxI(36593035463099558L)), (int) (iMin * mobileConfigUnsafeContext3.AkJ(37155985416716522L)), (int) Math.min(2147483647L, mobileConfigUnsafeContext3.AxI(36593035463165095L)), (int) Math.min(2147483647L, mobileConfigUnsafeContext3.AxI(36593035463427242L)), (int) Math.min(2147483647L, mobileConfigUnsafeContext3.AxI(36593035463361705L)), (int) Math.min(2147483647L, mobileConfigUnsafeContext3.AxI(36593035463230632L)));
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new C2DE();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new C89944Hm() { // from class: X.2ES
                    public final C273418w A00 = C273518x.A00(32788);
                    public final C273418w A01 = C273518x.A00(131091);

                    private final C2L2 A00(InterfaceC90034Hy interfaceC90034Hy, C2CD c2cd, String str2) {
                        Uri uri = c2cd.A05;
                        C24750yX.A0C(uri);
                        String string = A01(uri).toString();
                        C24750yX.A0C(string);
                        C78303kQ c78303kQ = c2cd.A09;
                        C49272Fd c49272Fd = c2cd.A0A;
                        C24750yX.A0C(c49272Fd);
                        C2C8 c2c8 = c2cd.A07;
                        C24750yX.A0C(c2c8);
                        if (((Boolean) C272118f.A01(32789)).booleanValue()) {
                            C2CA c2ca = new C2CA();
                            c2ca.A01(c2c8);
                            c2ca.A09 = true;
                            c2c8 = new C2C8(c2ca);
                        }
                        C2L2 c2l2 = new C2L2(interfaceC90034Hy, c2c8, c78303kQ, c49272Fd, string, str2);
                        this.A00.A00.get();
                        return c2l2;
                    }

                    @Override // p000X.C89944Hm
                    public Uri A01(Uri uri) {
                        C2CU c2cu;
                        C24750yX.A0G(uri, 0);
                        if (C0CP.A04(uri)) {
                            uri = C0CU.A00(uri);
                            if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A01.A00.get())).Ac4(36318355133118261L)) {
                                InterfaceC876446e interfaceC876446e = C2CW.A00;
                                if ((interfaceC876446e instanceof C2CU) && (c2cu = (C2CU) interfaceC876446e) != null) {
                                    C24750yX.A0F(uri);
                                    return c2cu.A0D(uri);
                                }
                            }
                            if (uri == null) {
                                C24750yX.A08();
                                throw C0RU.createAndThrow();
                            }
                        }
                        return uri;
                    }

                    @Override // p000X.C89944Hm, p000X.C4KP
                    public InterfaceC90034Hy AbV(C2CD c2cd, Object obj2) {
                        C24750yX.A0G(c2cd, 0);
                        return A00(null, c2cd, null);
                    }

                    @Override // p000X.C89944Hm, p000X.C4KP
                    public InterfaceC90034Hy Am1(final Uri uri, C2CD c2cd, final Object obj2) {
                        C24750yX.A0G(uri, 1);
                        Uri uriA00 = C0CU.A00(uri);
                        C24750yX.A0C(uriA00);
                        final String string = uriA00.toString();
                        return new L7M(uri, obj2, string) { // from class: X.2LV
                            public final Uri A00;
                            public final Object A01;

                            {
                                super(string);
                                this.A01 = obj2;
                                this.A00 = uri;
                            }
                        };
                    }

                    @Override // p000X.C89944Hm, p000X.C4KP
                    public InterfaceC90034Hy B6k(C2CD c2cd, Object obj2) {
                        C4ZN c4zn = c2cd.A0F;
                        return c4zn != null ? A00(c4zn.B6l(), c2cd, c4zn.getClass().getName()) : A00(null, c2cd, null);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new InterfaceC90384Js() { // from class: X.2EM
                    public final C2EN A00 = new C2EN();

                    @Override // p000X.InterfaceC90384Js
                    public /* bridge */ /* synthetic */ Object get() {
                        int i7;
                        C2DR c2dr = this.A00.get();
                        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
                        if (iMin < 16777216) {
                            i7 = Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                        } else {
                            i7 = 4194304;
                            if (iMin < 33554432) {
                                i7 = 2097152;
                            }
                        }
                        return new C2DR(c2dr.A05, i7, Integer.MAX_VALUE, c2dr.A04, Integer.MAX_VALUE, c2dr.A01);
                    }
                };
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new C4HZ() { // from class: X.2Cp
                    public final C273418w A00;
                    public final C273418w A01;
                    public final C273418w A02;
                    public final C273418w A03;
                    public final C0K4 A04;
                    public final C0K4 A05;

                    {
                        Integer num = C0RG.A01;
                        this.A04 = AnonymousClass016.A00(num, C2Cq.A00);
                        this.A01 = C273518x.A00(32791);
                        this.A05 = AnonymousClass016.A00(num, C48702Cs.A00);
                        this.A03 = C273518x.A00(32792);
                        this.A00 = C273518x.A00(32793);
                        this.A02 = C273518x.A00(65728);
                    }

                    @Override // p000X.C4HZ
                    public Executor AVD() {
                        return (Executor) this.A00.A00.get();
                    }

                    @Override // p000X.C4HZ
                    public Executor AVE() {
                        return (Executor) this.A01.A00.get();
                    }

                    @Override // p000X.C4HZ
                    public Executor AVG() {
                        return (Executor) this.A03.A00.get();
                    }

                    @Override // p000X.C4HZ
                    public Executor AVH() {
                        Object value = this.A04.getValue();
                        C24750yX.A0C(value);
                        return (Executor) value;
                    }

                    @Override // p000X.C4HZ
                    public Executor AVI() {
                        return (AbstractC89874Hd) this.A02.A00.get();
                    }

                    @Override // p000X.C4HZ
                    public Executor AVK() {
                        Object value = this.A05.getValue();
                        C24750yX.A0C(value);
                        return (Executor) value;
                    }
                };
            case 44:
                C2A3 c2a323 = C2A1.A00;
                WindowManager windowManager = (WindowManager) C28231Dh.A01(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131208);
                int iIntValue = ((Number) AbstractC272018e.A05(32816)).intValue();
                C24750yX.A0G(windowManager, 0);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                int i7 = 65536;
                if (defaultDisplay == null) {
                    C18960nH.A0P("FbFlexByteArrayPoolParams", "Window manager passed down to Fresco has no display attached! Object of class %s", AnonymousClass001.A0Y(windowManager));
                } else {
                    Point point = new Point();
                    defaultDisplay.getSize(point);
                    int i8 = point.x * point.y;
                    if (i8 >= 518400) {
                        i7 = Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                        if (i8 < 1024000) {
                            i7 = 131072;
                        }
                    }
                }
                int i9 = i7;
                SparseIntArray sparseIntArray = new SparseIntArray();
                do {
                    sparseIntArray.put(i9, iIntValue);
                    i9 *= 2;
                } while (i9 <= 4194304);
                return new C2AW(sparseIntArray, i7, iIntValue);
            case 45:
                return new C2CL((Application) obj);
            case 46:
                C2A3 c2a324 = C2A1.A00;
                return C272118f.A01(32813);
            case 47:
                C2A3 c2a325 = C2A1.A00;
                return new C2CO((C2CL) C272118f.A01(32814));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C2A3 c2a326 = C2A1.A00;
                InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                int iAxI2 = (int) ((MobileConfigUnsafeContext) interfaceC90164IoA082).AxI(36592163592798792L);
                return iAxI2 == 0 ? Integer.valueOf(iAvailableProcessors) : Integer.valueOf(Math.min(iAxI2, iAvailableProcessors));
            case 49:
                C2A3 c2a327 = C2A1.A00;
                return "image_file";
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                C2A3 c2a328 = C2A1.A00;
                Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                InterfaceC89704Gj interfaceC89704Gj = (InterfaceC89704Gj) C272118f.A01(65994);
                AbstractC63482u7 abstractC63482u7 = (AbstractC63482u7) C272118f.A01(65993);
                InterfaceC90494Kf interfaceC90494Kf = (InterfaceC90494Kf) C272118f.A01(32800);
                C49082Ek c49082Ek = (C49082Ek) C272118f.A01(65635);
                C4MN c4mn2 = new C4MN(contextA002, 1);
                C49202Ew c49202EwA00 = C49082Ek.A00(c49082Ek.A00.A00(36873221949161472L), null, c49082Ek);
                long jA02 = c49202EwA00.A02("cache_size_limit", 62914560L);
                long jA022 = c49202EwA00.A02("cache_size_limit_low_space", 15728640L);
                long jA023 = c49202EwA00.A02("cache_size_limit_min_space", 2097152L);
                if (C05E.A01().A07(C0RG.A00) - 134217728 > 2306867200L) {
                    jA02 *= 2;
                }
                C49222Ey c49222Ey = new C49222Ey(contextA002);
                c49222Ey.A08 = "image";
                c49222Ey.A07 = c4mn2;
                c49222Ey.A02 = jA023;
                c49222Ey.A01 = jA022;
                c49222Ey.A00 = jA02;
                c49222Ey.A03 = interfaceC89704Gj;
                c49222Ey.A04 = interfaceC90494Kf;
                c49222Ey.A06 = abstractC63482u7;
                c49222Ey.A05 = new C49232Ez();
                return new C2F0(c49222Ey);
            case 51:
                C2A3 c2a329 = C2A1.A00;
                Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                InterfaceC89704Gj interfaceC89704Gj2 = (InterfaceC89704Gj) C272118f.A01(65994);
                AbstractC63482u7 abstractC63482u72 = (AbstractC63482u7) C272118f.A01(65993);
                InterfaceC90494Kf interfaceC90494Kf2 = (InterfaceC90494Kf) C272118f.A01(32801);
                C49222Ey c49222Ey2 = new C49222Ey(contextA003);
                c49222Ey2.A08 = "image";
                c49222Ey2.A07 = new C4MN(contextA003, 2);
                c49222Ey2.A02 = 262144L;
                c49222Ey2.A01 = 4194304L;
                c49222Ey2.A00 = 4194304L;
                c49222Ey2.A03 = interfaceC89704Gj2;
                c49222Ey2.A04 = interfaceC90494Kf2;
                c49222Ey2.A06 = abstractC63482u72;
                return new C2F0(c49222Ey2);
            case 52:
                C2A3 c2a330 = C2A1.A00;
                return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311560486784427L) ? AbstractC272018e.A05(32807) : AbstractC272018e.A05(32810);
        }
    }
}
