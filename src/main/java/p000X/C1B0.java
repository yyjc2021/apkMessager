package p000X;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.facebook.analytics.mobileconfigreliability.MobileConfigSampledAccessListenerImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.mobileconfig.MobileConfigCxxChangeListener;
import com.facebook.mobileconfig.MobileConfigEmergencyPushChangeListener;
import com.facebook.mobileconfig.MobileConfigManagerHolderImpl;
import com.facebook.mobileconfig.MobileConfigUpdateOverridesTableCallback;
import com.facebook.mobileconfig.factory.MobileConfigValueSource;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.privacy.e2ee.genericimpl.store.PublicKeyStoreImplKt;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.facebook.proxygen.LigerHttpResponseHandler;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.1B0 */
/* loaded from: classes2.dex */
public final class C1B0 implements C49Q, MobileConfigCxxChangeListener, MobileConfigEmergencyPushChangeListener, InterfaceC76703fo {
    public InterfaceC09560Li A00;
    public String A01;
    public InterfaceC12750aj A02;
    public int[][] A04;
    public final int A05;
    public final InterfaceC75853dk A06;
    public final C4DD A07;
    public final C4K6 A08;
    public final C1Ao A09;
    public final C4M5 A0A;
    public final boolean A0D;
    public final boolean A0E;
    public final AssetManager A0F;
    public final C1B7 A0G;
    public final C1B7 A0H;
    public final C1B7 A0I;
    public final InterfaceC88874Ck A0J;
    public final C1D4 A0K;
    public final LightweightQuickPerformanceLogger A0L;
    public final File A0M;
    public final Set A0Q;
    public final boolean A0T;
    public final boolean A0U;
    public volatile AtomicReferenceArray A0V;
    public volatile AtomicReferenceArray A0W;
    public volatile InterfaceC12750aj A0X;
    public volatile InterfaceC12750aj A0Y;
    public volatile InterfaceC88754Bt A0Z;
    public volatile AtomicIntegerArray A0a;
    public C3LT A03 = null;
    public final AtomicBoolean A0S = new AtomicBoolean(false);
    public final AtomicBoolean A0B = new AtomicBoolean(true);
    public final AtomicBoolean A0R = new AtomicBoolean(false);
    public final Object A0N = new Object();
    public final AtomicBoolean A0C = new AtomicBoolean(false);
    public final Set A0P = new HashSet();
    public final Random A0O = new Random();

    public C1B0(AssetManager assetManager, InterfaceC75853dk interfaceC75853dk, C4DD c4dd, InterfaceC88874Ck interfaceC88874Ck, C4K6 c4k6, C1Ao c1Ao, C4M5 c4m5, C1D4 c1d4, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, File file, String str, Set set, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, int[][] iArr, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A09 = c1Ao;
        this.A0K = c1d4;
        this.A05 = i;
        this.A0U = z;
        this.A0M = file;
        this.A0F = assetManager;
        this.A0Q = set;
        this.A0X = interfaceC12750aj;
        this.A0E = z2;
        this.A0D = z3;
        this.A02 = interfaceC12750aj2;
        this.A04 = iArr;
        this.A06 = interfaceC75853dk;
        this.A0L = lightweightQuickPerformanceLogger;
        this.A07 = c4dd;
        this.A0J = interfaceC88874Ck;
        C4K6 c1b3 = c4m5 == null ? c4k6 : new C4K6(c4k6, c4m5) { // from class: X.1B3
            public final C4K6 A00;
            public final C4M5 A01;

            public C1B3(C4K6 c4k62, C4M5 c4m52) {
                this.A00 = c4k62;
                this.A01 = c4m52;
            }

            @Override // p000X.C4K6
            public boolean Ac2(long j) {
                return this.A00.Ac2(this.A01.DFq(j));
            }

            @Override // p000X.C4K6
            public int AcB(int i2) {
                return this.A00.AcB(i2);
            }

            @Override // p000X.C4K6
            public double AkO(long j) {
                return this.A00.AkO(this.A01.DFq(j));
            }

            @Override // p000X.C4K6
            public int AkQ(int i2) {
                return this.A00.AkQ(i2);
            }

            @Override // p000X.C4K6
            public long AxN(long j) {
                return this.A00.AxN(this.A01.DFq(j));
            }

            @Override // p000X.C4K6
            public int AxP(int i2) {
                return this.A00.AxP(i2);
            }

            @Override // p000X.C4K6
            public String BBu(int i2) {
                return this.A00.BBu(i2);
            }

            @Override // p000X.C4K6
            public String BGM(long j) {
                return this.A00.BGM(this.A01.DFq(j));
            }

            @Override // p000X.C4K6
            public int BGS(int i2) {
                return this.A00.BGS(i2);
            }
        };
        this.A08 = c1b3;
        InterfaceC09560Li orCreateOverridesTable = c1Ao.A01.getOrCreateOverridesTable();
        this.A00 = orCreateOverridesTable;
        this.A0G = new C45N(orCreateOverridesTable, MobileConfigValueSource.DEFAULT__ACCESSED_AFTER_MC_DISPOSE, c1b3) { // from class: X.1B7
            public final C1B8 A00;

            public C1B7(InterfaceC09560Li orCreateOverridesTable2, MobileConfigValueSource mobileConfigValueSource, C4K6 c1b32) {
                super(orCreateOverridesTable2, c1b32);
                this.A00 = new C1B8(mobileConfigValueSource);
            }

            @Override // p000X.C45N
            public double A04(long j, double d, boolean z5) {
                return d;
            }

            @Override // p000X.C45N
            public long A05(long j, long j2, boolean z5) {
                return j2;
            }

            @Override // p000X.C45N
            public C1B8 A06(long j) {
                return this.A00;
            }

            @Override // p000X.C45N
            public String A07(long j, String str2, boolean z5) {
                return str2;
            }

            @Override // p000X.C45N
            public boolean A08(long j, boolean z5, boolean z6) {
                return z5;
            }

            @Override // p000X.InterfaceC88924Cq
            public Map Ala() {
                return AnonymousClass001.A0w();
            }

            @Override // p000X.InterfaceC76713fp
            public String AxB(long j) {
                return null;
            }

            @Override // p000X.InterfaceC76713fp
            public int AxE(long j) {
                return 0;
            }

            @Override // p000X.InterfaceC76713fp
            public List BLu() {
                return AnonymousClass001.A0t();
            }

            @Override // p000X.InterfaceC88924Cq
            public boolean BV7(long j) {
                return false;
            }

            @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
            public void Bfl(long j) {
            }
        };
        this.A0H = new C45N(orCreateOverridesTable2, MobileConfigValueSource.DEFAULT__INVALID_CONFIG_PARAM_NAME, c1b32) { // from class: X.1B7
            public final C1B8 A00;

            public C1B7(InterfaceC09560Li orCreateOverridesTable2, MobileConfigValueSource mobileConfigValueSource, C4K6 c1b32) {
                super(orCreateOverridesTable2, c1b32);
                this.A00 = new C1B8(mobileConfigValueSource);
            }

            @Override // p000X.C45N
            public double A04(long j, double d, boolean z5) {
                return d;
            }

            @Override // p000X.C45N
            public long A05(long j, long j2, boolean z5) {
                return j2;
            }

            @Override // p000X.C45N
            public C1B8 A06(long j) {
                return this.A00;
            }

            @Override // p000X.C45N
            public String A07(long j, String str2, boolean z5) {
                return str2;
            }

            @Override // p000X.C45N
            public boolean A08(long j, boolean z5, boolean z6) {
                return z5;
            }

            @Override // p000X.InterfaceC88924Cq
            public Map Ala() {
                return AnonymousClass001.A0w();
            }

            @Override // p000X.InterfaceC76713fp
            public String AxB(long j) {
                return null;
            }

            @Override // p000X.InterfaceC76713fp
            public int AxE(long j) {
                return 0;
            }

            @Override // p000X.InterfaceC76713fp
            public List BLu() {
                return AnonymousClass001.A0t();
            }

            @Override // p000X.InterfaceC88924Cq
            public boolean BV7(long j) {
                return false;
            }

            @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
            public void Bfl(long j) {
            }
        };
        this.A0I = new C45N(orCreateOverridesTable2, MobileConfigValueSource.DEFAULT__SERVICE_NOT_FOUND, c1b32) { // from class: X.1B7
            public final C1B8 A00;

            public C1B7(InterfaceC09560Li orCreateOverridesTable2, MobileConfigValueSource mobileConfigValueSource, C4K6 c1b32) {
                super(orCreateOverridesTable2, c1b32);
                this.A00 = new C1B8(mobileConfigValueSource);
            }

            @Override // p000X.C45N
            public double A04(long j, double d, boolean z5) {
                return d;
            }

            @Override // p000X.C45N
            public long A05(long j, long j2, boolean z5) {
                return j2;
            }

            @Override // p000X.C45N
            public C1B8 A06(long j) {
                return this.A00;
            }

            @Override // p000X.C45N
            public String A07(long j, String str2, boolean z5) {
                return str2;
            }

            @Override // p000X.C45N
            public boolean A08(long j, boolean z5, boolean z6) {
                return z5;
            }

            @Override // p000X.InterfaceC88924Cq
            public Map Ala() {
                return AnonymousClass001.A0w();
            }

            @Override // p000X.InterfaceC76713fp
            public String AxB(long j) {
                return null;
            }

            @Override // p000X.InterfaceC76713fp
            public int AxE(long j) {
                return 0;
            }

            @Override // p000X.InterfaceC76713fp
            public List BLu() {
                return AnonymousClass001.A0t();
            }

            @Override // p000X.InterfaceC88924Cq
            public boolean BV7(long j) {
                return false;
            }

            @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
            public void Bfl(long j) {
            }
        };
        this.A0A = c4m52;
        this.A0Z = null;
        this.A0Y = interfaceC12750aj3;
        this.A0W = new AtomicReferenceArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        this.A0V = new AtomicReferenceArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        this.A0a = new AtomicIntegerArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
        this.A0T = z4;
        this.A01 = str;
    }

    private int A00(long j) {
        if (((j >>> 62) & 1) == 1) {
            return ((int) ((j >>> 16) & KeyPairVersion.UINT32MAX)) >>> 12;
        }
        int i = (int) ((j >>> 54) & 63);
        if (i == 2) {
            i = 1;
        }
        int i2 = (int) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK);
        int[][] iArr = this.A04;
        if (iArr == null || i2 < 0 || i >= iArr.length) {
            return -1;
        }
        int[] iArr2 = iArr[i];
        if (i2 < iArr2.length) {
            return iArr2[i2];
        }
        return -1;
    }

    public static InterfaceC88754Bt A01(C1B0 c1b0, int i) {
        if (c1b0.A09()) {
            return c1b0.A0G;
        }
        if (!c1b0.A0C.get()) {
            c1b0.A0O(false);
        }
        InterfaceC88754Bt c1du = c1b0.A0Z;
        AtomicReferenceArray atomicReferenceArray = c1b0.A0V;
        if (c1du == null) {
            synchronized (c1b0) {
                InterfaceC88754Bt interfaceC88754Bt = c1b0.A0Z;
                if (interfaceC88754Bt != null) {
                    if (i >= 0 && i < atomicReferenceArray.length()) {
                        atomicReferenceArray.set(i, interfaceC88754Bt);
                    }
                    return interfaceC88754Bt;
                }
                C1Ao c1Ao = c1b0.A09;
                AbstractC68683Cp latestHandle = c1Ao.A01.getLatestHandle();
                if (latestHandle == null || latestHandle.getJavaByteBuffer() == null) {
                    C1B9.A00(c1b0.A05);
                }
                InterfaceC90144Im interfaceC90144ImAxm = c1b0.Axm();
                while (interfaceC90144ImAxm instanceof C1Ao) {
                    interfaceC90144ImAxm = ((C1Ao) interfaceC90144ImAxm).A01();
                }
                if (!C1BA.class.isInstance(interfaceC90144ImAxm)) {
                    interfaceC90144ImAxm = null;
                }
                C1BA c1ba = (C1BA) interfaceC90144ImAxm;
                final long[][] jArr = c1ba != null ? c1ba.A01 : null;
                InterfaceC76713fp c1du2 = c1dr;
                C1DR c1dr = new C1DR(latestHandle, c1Ao, c1b0.A00, c1b0.A08, c1b0.A0Y);
                if (jArr != null) {
                    c1du2 = new C1DU(c1dr, new C4M5(jArr) { // from class: X.2vP
                        public final long[][] A00;

                        {
                            this.A00 = jArr;
                        }

                        @Override // p000X.C4M5
                        public Integer Aej() {
                            return C0RG.A00;
                        }

                        @Override // p000X.C4M5
                        public long DFq(long j) {
                            return AbstractC32601aJ.A02(this.A00, j);
                        }
                    });
                }
                C4M5 c4m5 = c1b0.A0A;
                c1du = c4m5 != null ? new C1DU(c1du2, c4m5) : c1du2;
                c1b0.A0Z = c1du;
                c1b0.A0P.add(c1du);
                C1B9.A00(c1b0.A05);
            }
        }
        if (i < 0 || i >= atomicReferenceArray.length()) {
            return c1du;
        }
        atomicReferenceArray.set(i, c1du);
        return c1du;
    }

    @NeverInline
    public static C1DR A02(InterfaceC88754Bt interfaceC88754Bt) {
        while (interfaceC88754Bt != null) {
            if (!(interfaceC88754Bt instanceof C1DR)) {
                if (!(interfaceC88754Bt instanceof C1DU)) {
                    break;
                }
                interfaceC88754Bt = ((C1DU) interfaceC88754Bt).A00;
            } else {
                return (C1DR) interfaceC88754Bt;
            }
        }
        return null;
    }

    public static File A03(C1B0 c1b0) {
        String dataDirPath = c1b0.A09.A01.getDataDirPath();
        if (dataDirPath == null || dataDirPath.isEmpty()) {
            File file = c1b0.A0M;
            dataDirPath = file == null ? null : file.getPath();
        }
        return new File(new File(dataDirPath, "mobileconfig"), "mc_overrides.json");
    }

    public static String A04(ByteBuffer byteBuffer) {
        String str;
        if (byteBuffer == null) {
            str = "Invalid ByteBuffer passed. Forcing C++ manager creation.";
        } else {
            Charset charsetForName = Charset.forName("UTF-8");
            int iLimit = byteBuffer.limit() - byteBuffer.position();
            byte[] bArr = new byte[iLimit];
            byteBuffer.get(bArr);
            if (iLimit == 32 || iLimit == 65) {
                int i = 0;
                do {
                    byte b = bArr[i];
                    if (b >= 97) {
                        if (b > 102) {
                        }
                        i++;
                    } else {
                        if (b < 48 || (b > 57 && b != 58)) {
                        }
                        i++;
                    }
                } while (i < iLimit);
                return new String(bArr, 0, iLimit, charsetForName);
            }
            str = "Invalid schema hash in flatbuffer. Forcing C++ manager creation.";
        }
        C18960nH.A0F("FBConfigUtils", str);
        return null;
    }

    private Set A05() {
        Set setEmptySet = Collections.emptySet();
        for (Object obj : this.A0Q) {
            if (this.A0O.nextInt(HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_BITRATE) == 0) {
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new HashSet();
                }
                setEmptySet.add(obj);
            }
        }
        return setEmptySet;
    }

    @NeverInline
    private void A06(long j, String str) {
        A08("wrongParamType", StringFormatUtil.formatStrLocaleSafe("Invalid param type used for %d:%d(configKey:paramKey), %d(paramSpecifier); return value: %s.", Integer.valueOf(A00(j)), Integer.valueOf(AbstractC32601aJ.A00(j)), Long.valueOf(j), str));
    }

    private void A07(InterfaceC88754Bt interfaceC88754Bt, C24M c24m, C1DO c1do, Object obj, Object obj2, String str, long j) {
        String strA0n;
        if ((!c24m.A03 || Math.random() >= 1.0d - c24m.A00) && !obj.equals(obj2)) {
            if (interfaceC88754Bt == null) {
                strA0n = "Context is null";
            } else if (interfaceC88754Bt instanceof InterfaceC76713fp) {
                InterfaceC76713fp interfaceC76713fp = (InterfaceC76713fp) interfaceC88754Bt;
                String strBBt = interfaceC76713fp.BBt();
                String strBAH = interfaceC76713fp.BAH();
                String strValueOf = String.valueOf(interfaceC76713fp.BAR());
                int iAgy = interfaceC76713fp.Agy();
                C1DO c1doA02 = AbstractC62132rj.A02();
                ((AbstractC62132rj) c1doA02).A00 = true;
                C1DO c1doA01 = C1DO.A01(c1doA02);
                c1doA01.A06 = true;
                int iA00 = C18P.A00(j);
                String strValueOf2 = iA00 != 1 ? iA00 != 2 ? iA00 != 3 ? iA00 != 4 ? "" : String.valueOf(interfaceC76713fp.AkV(c1doA01, j)) : String.valueOf(interfaceC76713fp.BGU(c1doA01, j)) : String.valueOf(interfaceC76713fp.AxU(c1doA01, j)) : String.valueOf(interfaceC76713fp.AcD(c1doA01, j));
                InterfaceC90144Im interfaceC90144ImAxm = interfaceC76713fp.Axm();
                InterfaceC90144Im interfaceC90144ImA01 = interfaceC90144ImAxm;
                while (interfaceC90144ImA01 instanceof C1Ao) {
                    interfaceC90144ImA01 = ((C1Ao) interfaceC90144ImA01).A01();
                }
                if (!C1BA.class.isInstance(interfaceC90144ImA01)) {
                    interfaceC90144ImA01 = null;
                }
                C1BA c1ba = (C1BA) interfaceC90144ImA01;
                MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(interfaceC90144ImAxm);
                String strA00 = c1ba != null ? c1ba.A00() : mobileConfigManagerHolderImplA00 != null ? mobileConfigManagerHolderImplA00.getSchemaHash() : LigerHttpResponseHandler.DEFAULT_REASON;
                boolean z = false;
                if (interfaceC88754Bt instanceof C1DU) {
                    z = (c1ba == null || c1ba.A01 == null) ? false : true;
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Config: ");
                sbA0k.append(str);
                sbA0k.append(" Specifier: ");
                sbA0k.append(j);
                sbA0k.append(" origSpecifier: ");
                sbA0k.append(c1do.A01);
                sbA0k.append(" upgradeTranSpecfier: ");
                sbA0k.append(c1do.A00);
                sbA0k.append(" stableTranSpecfier: ");
                sbA0k.append(c1do.A02);
                sbA0k.append(" expected value: ");
                sbA0k.append(String.valueOf(obj));
                sbA0k.append(" actual value: ");
                sbA0k.append(String.valueOf(obj2));
                sbA0k.append(" latest value: ");
                sbA0k.append(strValueOf2);
                sbA0k.append(" value source: ");
                sbA0k.append(c1doA01.A04.A00.name());
                sbA0k.append(" For schema hash: ");
                sbA0k.append(strBBt);
                sbA0k.append(" app version: ");
                sbA0k.append(strBAH);
                sbA0k.append(" request time stamp: ");
                sbA0k.append(strValueOf);
                sbA0k.append(" creation source: ");
                sbA0k.append(iAgy);
                sbA0k.append(" isTranslationTableEnabled: ");
                sbA0k.append(z);
                sbA0k.append(" managerClass: ");
                sbA0k.append(interfaceC76713fp.Axl());
                strA0n = C18P.A0n(" managerSchemaHash: ", strA00, sbA0k);
            } else {
                strA0n = "Internal API not available";
            }
            if (AbstractC97404hB.A00 != null) {
                AbstractC97404hB.A00.logEventImmediately("mobile_config_error", new C74713be("AdvancedDebugOptions", "logUnexpectedValueIfApplicable", strA0n));
            }
        }
    }

    @NeverInline
    private void A08(String str, String str2) {
        C1072952e c1072952e;
        if (this.A0Y != null && (c1072952e = (C1072952e) this.A0Y.get()) != null) {
            c1072952e.A00(13639536, str, str2);
        }
        C18960nH.A0F("MobileConfigFactoryImpl", str2);
    }

    private boolean A09() {
        String strBMS;
        int i = this.A05;
        if (i != 2 && i != 4) {
            return false;
        }
        InterfaceC75853dk interfaceC75853dk = this.A06;
        String str = "";
        if (interfaceC75853dk != null && (strBMS = interfaceC75853dk.BMS()) != null) {
            str = strBMS;
        }
        return "".equals(str);
    }

    private boolean A0A(long j) {
        int i = this.A05;
        int i2 = (int) ((j >>> 54) & 63);
        if (i == i2) {
            return true;
        }
        A08("wrongUnitType", StringFormatUtil.formatStrLocaleSafe("%s factory used for %s param %d:%d(configKey:paramKey), %d(paramSpecifier)", C1B9.A00(i), C1B9.A00(i2), Integer.valueOf(A00(j)), Integer.valueOf(AbstractC32601aJ.A00(j)), Long.valueOf(j)));
        return false;
    }

    public static boolean A0B(C28471Ev c28471Ev, InterfaceC88754Bt interfaceC88754Bt, C4K6 c4k6, String str, boolean z) {
        boolean zAc2 = c4k6.Ac2(c28471Ev.A00);
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A06 = true;
        return A0E(c1doA02, Boolean.valueOf(zAc2), Boolean.valueOf(interfaceC88754Bt.AcC(c28471Ev, c1doA02)), str, z);
    }

    public static boolean A0C(C28471Ev c28471Ev, InterfaceC88754Bt interfaceC88754Bt, C4K6 c4k6, String str, boolean z) {
        double dAkO = c4k6.AkO(c28471Ev.A00);
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A06 = true;
        return A0E(c1doA02, Double.valueOf(dAkO), Double.valueOf(interfaceC88754Bt.AkT(c28471Ev, c1doA02)), str, z);
    }

    public static boolean A0D(C28471Ev c28471Ev, InterfaceC88754Bt interfaceC88754Bt, C4K6 c4k6, String str, boolean z) {
        long jAxN = c4k6.AxN(c28471Ev.A00);
        C1DO c1doA02 = AbstractC62132rj.A02();
        c1doA02.A06 = true;
        return A0E(c1doA02, Long.valueOf(jAxN), Long.valueOf(interfaceC88754Bt.AxS(c28471Ev, c1doA02)), str, z);
    }

    public static boolean A0E(C1DO c1do, Object obj, Object obj2, String str, boolean z) {
        MobileConfigValueSource mobileConfigValueSource;
        if (obj.equals(obj2) || (mobileConfigValueSource = c1do.A04.A00) == MobileConfigValueSource.OVERRIDE) {
            return true;
        }
        C18960nH.A0P("MobileConfigTranslationTableVerifier", "Failed to verify mobileconfig_verify_tt.%s, expected:%s, actual:%s. actual_src:%s, using new resource file:%s", str, obj, obj2, mobileConfigValueSource, Boolean.valueOf(z));
        return false;
    }

    public static boolean A0F(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty()) {
            return false;
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
        }
        int iIndexOf2 = str2.indexOf(58);
        if (iIndexOf2 != -1) {
            str2 = str2.substring(0, iIndexOf2);
        }
        return str.equals(str2);
    }

    public static final int[] A0G(List list) {
        int[] iArr;
        if (list instanceof RandomAccess) {
            int size = list.size();
            iArr = new int[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = ((Number) list.get(i)).intValue();
            }
        } else {
            iArr = new int[list.size()];
            Iterator it = list.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                iArr[i2] = C18P.A08(it);
                i2++;
            }
        }
        return iArr;
    }

    public InterfaceC88754Bt A0H(long j) {
        long jDFq = j;
        C4M5 c4m5 = this.A0A;
        if (c4m5 != null) {
            jDFq = c4m5.DFq(j);
        }
        return A0J(Long.valueOf(j), (int) ((jDFq >>> 32) & QplEventsProvider.ACTION_ID_MASK));
    }

    public InterfaceC88754Bt A0I(long j) {
        C4M5 c4m5 = this.A0A;
        if (c4m5 != null) {
            j = c4m5.DFq(j);
        }
        return A01(this, (int) ((j >>> 32) & QplEventsProvider.ACTION_ID_MASK));
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x0133, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) == false) goto L204;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public InterfaceC88754Bt A0J(Long l, int i) throws JSONException {
        InterfaceC88754Bt interfaceC88754BtA01;
        Map mapA0w;
        boolean z;
        List listA01;
        String strA01;
        String strA0G;
        String strBMS;
        String str;
        String strBMS2;
        AtomicReferenceArray atomicReferenceArray = this.A0W;
        if (i < 0 || i >= atomicReferenceArray.length()) {
            C18960nH.A0O("MobileConfigFactoryImpl", "contextForConfig - Attempt to read invalid config index(%d) from config caches, unitType: %s", Integer.valueOf(i), C1B9.A00(this.A05));
            return this.A0H;
        }
        InterfaceC88754Bt interfaceC88754Bt = (InterfaceC88754Bt) atomicReferenceArray.get(i);
        if (interfaceC88754Bt == null) {
            if (A09()) {
                return this.A0G;
            }
            if (this.A0X == null || !(this.A0E || this.A0D)) {
                interfaceC88754BtA01 = A01(this, i);
                mapA0w = null;
            } else {
                Map mapA0w2 = AnonymousClass001.A0w();
                C4DD c4dd = this.A07;
                if (c4dd != null) {
                    int i2 = this.A05;
                    if (i2 == 1) {
                        str = "";
                    } else {
                        InterfaceC75853dk interfaceC75853dk = this.A06;
                        str = "";
                        if (interfaceC75853dk != null && (strBMS2 = interfaceC75853dk.BMS()) != null) {
                            str = strBMS2;
                        }
                    }
                    mapA0w2 = c4dd.getContextData(i2, str, 0L);
                }
                mapA0w2.put("accessTime", String.valueOf(System.currentTimeMillis()));
                InterfaceC88754Bt interfaceC88754BtA012 = A01(this, i);
                C1DR c1drA02 = A02(interfaceC88754BtA012);
                if (c1drA02 != null) {
                    String strBAH = c1drA02.BAH();
                    mapA0w2.put(AbstractC50862Ofx.A00(216), String.valueOf(c1drA02.Agy()));
                    mapA0w2.put("requestAppVersion", strBAH != null ? strBAH : "");
                    mapA0w2.put("requestTime", String.valueOf(c1drA02.BAR()));
                    mapA0w2.put("manager", c1drA02.Axl());
                    InterfaceC90144Im interfaceC90144Im = c1drA02.A05;
                    String string = ConstantsKt.CAMERA_ID_FRONT;
                    try {
                        String consistencyLoggingFlagsJSON = interfaceC90144Im.getConsistencyLoggingFlagsJSON();
                        if (consistencyLoggingFlagsJSON != null) {
                            string = C18N.A18(consistencyLoggingFlagsJSON).getString("usingTigonMobileConfig");
                        }
                    } catch (JSONException unused) {
                    }
                    mapA0w2.put("usingTigonMobileConfig", string);
                }
                Pair pair = new Pair(interfaceC88754BtA012, mapA0w2);
                interfaceC88754BtA01 = (InterfaceC88754Bt) pair.first;
                mapA0w = (Map) pair.second;
            }
            if (!C1DV.A00(interfaceC88754Bt, interfaceC88754BtA01, atomicReferenceArray, i)) {
                interfaceC88754BtA01 = (InterfaceC88754Bt) atomicReferenceArray.get(i);
            }
            interfaceC88754Bt = interfaceC88754BtA01;
            InterfaceC12750aj interfaceC12750aj = this.A0X;
            if (interfaceC88754BtA01 != null && interfaceC12750aj != null && ((z = this.A0E) || (this.A0D && l != null && interfaceC88754BtA01.BV7(l.longValue())))) {
                C1Ao c1Ao = this.A09;
                c1Ao.syncFetchReason();
                MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00 = C1Ao.A00(c1Ao);
                String familyDeviceId = mobileConfigManagerHolderImplA00 != null ? mobileConfigManagerHolderImplA00.getFamilyDeviceId() : "";
                C3LT c3ltA0K = A0K();
                if (c3ltA0K != null && (listA01 = c3ltA0K.A01(i)) != null && !listA01.isEmpty() && (strA01 = C3MX.A01(new C3SS(interfaceC88754BtA01), listA01, false)) != null && !TextUtils.isEmpty(strA01)) {
                    if (this.A05 != 1) {
                        InterfaceC75853dk interfaceC75853dk2 = this.A06;
                        String str2 = "";
                        if (interfaceC75853dk2 != null && (strBMS = interfaceC75853dk2.BMS()) != null) {
                            str2 = strBMS;
                        }
                    }
                    ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                    if (mapA0w == null) {
                        mapA0w = AnonymousClass001.A0w();
                    }
                    builder.putAll(mapA0w);
                    builder.put("isRN", "NO");
                    builder.put("loggedDueToAdvancedLogging", (z || !this.A0D) ? ConstantsKt.CAMERA_ID_FRONT : ConstantsKt.CAMERA_ID_BACK);
                    ImmutableMap immutableMapBuild = builder.build();
                    N0U n0u = (N0U) interfaceC12750aj.get();
                    C24750yX.A0G(familyDeviceId, 3);
                    C24750yX.A0G(strA01, 4);
                    C02M.A05("MobileConfigApi2LoggerImpl_log", -604821564);
                    try {
                        AbstractC272018e.A05(111);
                        TreeMap treeMap = new TreeMap();
                        if (immutableMapBuild != null) {
                            C4GG c4ggA0e = C18N.A0e((ImmutableSet) immutableMapBuild.entrySet());
                            while (c4ggA0e.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
                                Object key = entryA13.getKey();
                                C24750yX.A0C(key);
                                Object value = entryA13.getValue();
                                C24750yX.A0C(value);
                                treeMap.put(key, value);
                            }
                        }
                        treeMap.put("useAddedParamsMapResource", "");
                        if (familyDeviceId.length() > 0) {
                            treeMap.put("familyDeviceId", familyDeviceId);
                        }
                        try {
                            C06T c06tA02 = C3MX.A06.A02();
                            Iterator itA10 = AnonymousClass001.A10(treeMap);
                            while (itA10.hasNext()) {
                                Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                                C06T.A00(c06tA02, entryA132.getValue().toString(), AnonymousClass001.A0j(entryA132));
                            }
                            if (interfaceC88754BtA01 instanceof InterfaceC76713fp) {
                                InterfaceC76713fp interfaceC76713fp = (InterfaceC76713fp) interfaceC88754BtA01;
                                long jBAR = interfaceC76713fp.BAR();
                                if (jBAR > 0) {
                                    C06T.A00(c06tA02, String.valueOf(jBAR), PublicKeyStoreImplKt.KEYS_UPDATE_TIMESTAMP);
                                }
                                List listBLu = interfaceC76713fp.BLu();
                                if (!listBLu.isEmpty()) {
                                    C06T.A00(c06tA02, TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listBLu), "unitIds");
                                }
                            }
                            strA0G = C18Q.A0G(c06tA02);
                        } catch (IOException unused2) {
                            strA0G = "{}";
                        }
                        ((C28371Dz) C273418w.A0D(n0u.A01)).execute(new RunnableC50121ODh(n0u, strA01, strA0G));
                        C02M.A00(-1633867286);
                        return interfaceC88754BtA01;
                    } catch (Throwable th) {
                        C02M.A00(824653236);
                        throw th;
                    }
                }
            }
        }
        return interfaceC88754Bt;
    }

    public C3LT A0K() {
        File file;
        if (this.A03 == null) {
            InterfaceC12750aj interfaceC12750aj = this.A02;
            C3LT c3lt = interfaceC12750aj != null ? (C3LT) interfaceC12750aj.get() : null;
            this.A03 = c3lt;
            if (c3lt != null && (file = this.A0M) != null) {
                C3LT c3ltA00 = C3ML.A00(this.A03, file.getPath());
                if (c3ltA00 != null) {
                    this.A03 = c3ltA00;
                }
            }
        }
        return this.A03;
    }

    public void A0L() {
        String strBMS;
        AtomicBoolean atomicBoolean = this.A0R;
        if (atomicBoolean.get()) {
            return;
        }
        InterfaceC75853dk interfaceC75853dk = this.A06;
        String str = "";
        if (interfaceC75853dk != null && (strBMS = interfaceC75853dk.BMS()) != null) {
            str = strBMS;
        }
        synchronized (this.A0N) {
            if (atomicBoolean.compareAndSet(false, true)) {
                InterfaceC88874Ck interfaceC88874Ck = this.A0J;
                int i = this.A05;
                if ((i != 2 && i != 4) || (!str.isEmpty() && !str.equals(ConstantsKt.CAMERA_ID_FRONT))) {
                    C02M.A07("MobileConfigFactoryImpl.initCppManager %s", C1B9.A00(i), -1185965697);
                    try {
                        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplAIz = interfaceC88874Ck.AIz(this.A0M, str);
                        if (mobileConfigManagerHolderImplAIz != null) {
                            AtomicReferenceArray atomicReferenceArray = this.A0W;
                            ArrayList arrayList = new ArrayList();
                            for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                                if (atomicReferenceArray.get(i2) != null) {
                                    arrayList.add(Integer.valueOf(i2));
                                }
                            }
                            int[] iArrA0G = A0G(arrayList);
                            synchronized (this) {
                                this.A0C.set(true);
                                A0N(mobileConfigManagerHolderImplAIz);
                                A0M();
                            }
                            for (int i3 : iArrA0G) {
                                A0J(null, i3);
                            }
                        }
                        C02M.A00(-1266389828);
                    } catch (Throwable th) {
                        C02M.A00(621182700);
                        throw th;
                    }
                }
            }
        }
    }

    public void A0M() {
        boolean zA09 = A09();
        synchronized (this) {
            this.A00 = this.A09.A01.getOrCreateOverridesTable();
            this.A0P.clear();
            this.A0W = new AtomicReferenceArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            this.A0V = new AtomicReferenceArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            this.A0Z = null;
            this.A0a = new AtomicIntegerArray(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
            if (zA09) {
                C1JK c1jkA00 = C1JJ.A00(null);
                synchronized (c1jkA00) {
                    c1jkA00.A00.clear();
                }
                this.A0C.set(false);
                this.A0S.set(false);
                this.A0B.set(true);
                this.A0R.set(false);
                this.A0X = null;
            }
        }
    }

    public synchronized void A0N(InterfaceC90144Im interfaceC90144Im) {
        Set setUnmodifiableSet;
        Set<C28571Fh> setUnmodifiableSet2;
        Set<C28571Fh> setUnmodifiableSet3;
        C1Ao c1Ao = this.A09;
        synchronized (c1Ao) {
            try {
                InterfaceC90144Im interfaceC90144ImA01 = c1Ao.A01();
                c1Ao.A01 = interfaceC90144Im;
                c1Ao.A00 = this;
                if ((interfaceC90144ImA01 instanceof C1BA) && (c1Ao.A01 instanceof MobileConfigManagerHolderImpl)) {
                    C1BA c1ba = (C1BA) interfaceC90144ImA01;
                    Set set = c1ba.A0A;
                    synchronized (set) {
                        try {
                            setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(set));
                        } finally {
                        }
                    }
                    C1B0 c1b0A00 = AbstractC98824jb.A00(this);
                    if (setUnmodifiableSet != null && c1b0A00 != null) {
                        InterfaceC88754Bt interfaceC88754BtA0J = c1b0A00.A0J(null, 0);
                        Iterator it = setUnmodifiableSet.iterator();
                        while (it.hasNext()) {
                            interfaceC88754BtA0J.Bfl(((Long) it.next()).longValue());
                        }
                    }
                    Set set2 = c1ba.A09;
                    synchronized (set2) {
                        try {
                            setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(set2));
                        } finally {
                        }
                    }
                    for (C28571Fh c28571Fh : setUnmodifiableSet2) {
                        interfaceC90144Im.logExposure(c28571Fh.A02, c28571Fh.A00, c28571Fh.A03, c28571Fh.A01);
                    }
                    Set set3 = c1ba.A08;
                    synchronized (set3) {
                        try {
                            setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(set3));
                        } finally {
                        }
                    }
                    for (C28571Fh c28571Fh2 : setUnmodifiableSet3) {
                        interfaceC90144Im.logAccessWithoutExposure(c28571Fh2.A02, c28571Fh2.A01);
                    }
                    interfaceC90144Im.isValid();
                } else {
                    interfaceC90144Im.isValid();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (interfaceC90144Im instanceof MobileConfigManagerHolderImpl) {
            MobileConfigManagerHolderImpl mobileConfigManagerHolderImpl = (MobileConfigManagerHolderImpl) interfaceC90144Im;
            mobileConfigManagerHolderImpl.mOverridesTableCallback = new MobileConfigUpdateOverridesTableCallback() { // from class: X.4c7
                @Override // com.facebook.mobileconfig.MobileConfigUpdateOverridesTableCallback
                public final void onOverridesFileUpdated() {
                    C1B4.A01(C1B0.A03(this.A00)).A03();
                }
            };
            mobileConfigManagerHolderImpl.registerConfigChangeListener(this);
            C1B9.A00(this.A05);
            mobileConfigManagerHolderImpl.setEpHandler(this);
        }
        this.A00 = c1Ao.A01.getOrCreateOverridesTable();
        if (A03(this).exists()) {
            C1B4.A01(A03(this)).A03();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:382:0x0143 A[Catch: all -> 0x052c, TryCatch #8 {all -> 0x052c, blocks: (B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:595:0x009c, outer: #11, inners: #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:390:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0168 A[Catch: all -> 0x052c, TryCatch #8 {all -> 0x052c, blocks: (B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:595:0x009c, outer: #11, inners: #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x03b4 A[Catch: all -> 0x03c9, TRY_ENTER, TryCatch #4 {all -> 0x03c9, blocks: (B:444:0x02bc, B:493:0x03b4, B:501:0x03c8, B:500:0x03c5, B:498:0x03c0, B:445:0x02c0, B:447:0x02ce, B:448:0x02d8, B:449:0x02dd, B:451:0x02e9, B:452:0x02f2, B:454:0x02f6, B:456:0x02fa, B:458:0x0320, B:459:0x0334, B:461:0x0337, B:463:0x033a, B:465:0x034a, B:468:0x0350, B:473:0x0373, B:475:0x037a, B:486:0x0393, B:487:0x0395, B:488:0x0398, B:476:0x037d, B:479:0x0385, B:480:0x0388, B:482:0x038c, B:483:0x038e, B:490:0x03ab, B:457:0x030f), top: B:591:0x02bc, inners: #0, #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:495:0x03b9 A[Catch: IOException -> 0x03d5, IOException -> 0x03f4, all -> 0x03fe, TRY_ENTER, TRY_LEAVE, TryCatch #1 {IOException -> 0x03d5, blocks: (B:443:0x02b1, B:495:0x03b9, B:507:0x03d4, B:506:0x03d1), top: B:589:0x02b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x03e2 A[Catch: IOException -> 0x03f4, all -> 0x03fe, TRY_LEAVE, TryCatch #3 {IOException -> 0x03f4, blocks: (B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208), top: B:590:0x0177, outer: #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:524:0x040f A[Catch: all -> 0x052c, TryCatch #8 {all -> 0x052c, blocks: (B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:595:0x009c, outer: #11, inners: #17, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x041f A[Catch: all -> 0x0534, TRY_ENTER, TryCatch #11 {all -> 0x0534, blocks: (B:355:0x008c, B:530:0x042c, B:532:0x0431, B:534:0x0435, B:536:0x043b, B:538:0x0441, B:540:0x0453, B:542:0x045d, B:544:0x0467, B:546:0x0471, B:548:0x047b, B:550:0x0485, B:552:0x048f, B:554:0x0499, B:556:0x04a3, B:558:0x04ad, B:560:0x04b7, B:562:0x04d4, B:564:0x04f1, B:566:0x050e, B:528:0x041f, B:573:0x052d, B:574:0x0533, B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:600:0x008c, outer: #14, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:532:0x0431 A[Catch: all -> 0x0534, TryCatch #11 {all -> 0x0534, blocks: (B:355:0x008c, B:530:0x042c, B:532:0x0431, B:534:0x0435, B:536:0x043b, B:538:0x0441, B:540:0x0453, B:542:0x045d, B:544:0x0467, B:546:0x0471, B:548:0x047b, B:550:0x0485, B:552:0x048f, B:554:0x0499, B:556:0x04a3, B:558:0x04ad, B:560:0x04b7, B:562:0x04d4, B:564:0x04f1, B:566:0x050e, B:528:0x041f, B:573:0x052d, B:574:0x0533, B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:600:0x008c, outer: #14, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0453 A[Catch: all -> 0x0534, TryCatch #11 {all -> 0x0534, blocks: (B:355:0x008c, B:530:0x042c, B:532:0x0431, B:534:0x0435, B:536:0x043b, B:538:0x0441, B:540:0x0453, B:542:0x045d, B:544:0x0467, B:546:0x0471, B:548:0x047b, B:550:0x0485, B:552:0x048f, B:554:0x0499, B:556:0x04a3, B:558:0x04ad, B:560:0x04b7, B:562:0x04d4, B:564:0x04f1, B:566:0x050e, B:528:0x041f, B:573:0x052d, B:574:0x0533, B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:600:0x008c, outer: #14, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x051d A[Catch: all -> 0x053c, TryCatch #14 {all -> 0x053c, blocks: (B:354:0x0080, B:568:0x0515, B:570:0x051d, B:576:0x0535, B:577:0x053b, B:355:0x008c, B:530:0x042c, B:532:0x0431, B:534:0x0435, B:536:0x043b, B:538:0x0441, B:540:0x0453, B:542:0x045d, B:544:0x0467, B:546:0x0471, B:548:0x047b, B:550:0x0485, B:552:0x048f, B:554:0x0499, B:556:0x04a3, B:558:0x04ad, B:560:0x04b7, B:562:0x04d4, B:564:0x04f1, B:566:0x050e, B:528:0x041f, B:573:0x052d, B:574:0x0533, B:356:0x009c, B:358:0x00b7, B:360:0x00bd, B:362:0x00dd, B:364:0x00e5, B:366:0x00ef, B:368:0x00fd, B:370:0x0105, B:371:0x0125, B:380:0x013d, B:382:0x0143, B:384:0x014c, B:385:0x0150, B:387:0x015a, B:388:0x015c, B:395:0x016f, B:514:0x03e6, B:521:0x0406, B:519:0x03ff, B:520:0x0405, B:522:0x0409, B:524:0x040f, B:391:0x0165, B:392:0x0168, B:376:0x012f, B:378:0x0136, B:396:0x0177, B:402:0x0188, B:403:0x0196, B:404:0x0197, B:407:0x01dc, B:410:0x01f6, B:412:0x01fe, B:415:0x0213, B:418:0x021b, B:420:0x0221, B:422:0x0227, B:424:0x0247, B:426:0x024f, B:428:0x0259, B:430:0x0267, B:432:0x026f, B:433:0x028f, B:436:0x0297, B:438:0x029e, B:439:0x02a3, B:441:0x02ab, B:443:0x02b1, B:495:0x03b9, B:511:0x03dd, B:513:0x03e2, B:507:0x03d4, B:506:0x03d1, B:509:0x03d6, B:414:0x0208, B:517:0x03f5), top: B:601:0x0080, outer: #5, inners: #11 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0O(boolean z) {
        File file;
        String strSubstring;
        Integer num;
        int i;
        long[][] jArr;
        AbstractC68683Cp latestHandle;
        int i2;
        int[] iArr;
        int i3;
        long[][] jArr2;
        FileChannel channel;
        ReadableByteChannel readableByteChannelNewChannel;
        C32381Zq c32381ZqA00;
        Object[] objArr;
        String str;
        int[] iArrA05;
        int[] iArrA052;
        int i4;
        int i5;
        ByteBuffer javaByteBuffer;
        short s;
        ByteBuffer byteBufferOrder;
        short s2;
        ByteBuffer javaByteBuffer2;
        ByteOrder byteOrder;
        int i6;
        int i7;
        short s3;
        ByteBuffer byteBufferOrder2;
        short s4;
        String strBMS;
        if (z || !this.A0S.get()) {
            InterfaceC75853dk interfaceC75853dk = this.A06;
            String str2 = "";
            String strA04 = "";
            if (interfaceC75853dk != null && (strBMS = interfaceC75853dk.BMS()) != null) {
                str2 = strBMS;
            }
            int i8 = this.A05;
            if ((i8 == 2 || i8 == 4) && (str2.isEmpty() || str2.equals(ConstantsKt.CAMERA_ID_FRONT))) {
                AtomicBoolean atomicBoolean = this.A0B;
                if (atomicBoolean.get()) {
                    synchronized (this) {
                        if (atomicBoolean.compareAndSet(true, false)) {
                            InterfaceC90144Im interfaceC90144ImA01 = this.A09.A01();
                            if (interfaceC90144ImA01 instanceof C27681Ap) {
                                ((C27681Ap) interfaceC90144ImA01).A00.set("Logout");
                            }
                        }
                    }
                    return;
                }
                return;
            }
            synchronized (this) {
                if (this.A0S.compareAndSet(false, true) && (file = this.A0M) != null) {
                    C02M.A07("MobileConfigFactoryImpl.initLightweightManage %s", C1B9.A00(i8), -773988717);
                    try {
                        AssetManager assetManager = this.A0F;
                        boolean z2 = this.A0U;
                        C02M.A05("MobileConfigFactoryImpl.createLightweightJavaManager", -1619319498);
                        try {
                            C4K6 c4k6 = this.A08;
                            InterfaceC12750aj interfaceC12750aj = this.A02;
                            String str3 = this.A01;
                            C02M.A05("MobileConfigJavaManager.createJavaManager", 673554118);
                            try {
                                C1BA c1ba = new C1BA(c4k6, file, str2, str3, i8);
                                c1ba.A00 = interfaceC12750aj;
                                AbstractC68683Cp latestHandle2 = c1ba.getLatestHandle();
                                if (latestHandle2 != null && (javaByteBuffer2 = latestHandle2.getJavaByteBuffer()) != null) {
                                    try {
                                        byteOrder = ByteOrder.LITTLE_ENDIAN;
                                        javaByteBuffer2.order(byteOrder);
                                        i6 = javaByteBuffer2.getInt(javaByteBuffer2.position()) + javaByteBuffer2.position();
                                        i7 = i6 - javaByteBuffer2.getInt(i6);
                                    } catch (IllegalArgumentException e) {
                                        C18960nH.A0S("MobileConfigJavaManager", e, "getConfigTableSchemaHash: IllegalArgumentException");
                                    } catch (IndexOutOfBoundsException | OutOfMemoryError | BufferUnderflowException e2) {
                                        AbstractC19000nL.A05("MobileConfigJavaManager", e2, "Failed to read config table schema hash due to buffer/memory error");
                                    }
                                    if (28 < javaByteBuffer2.getShort(i7) && (s3 = javaByteBuffer2.getShort(i7 + 28)) != 0 && javaByteBuffer2.getInt(s3 + i6) == 123456) {
                                        int i9 = i6 - javaByteBuffer2.getInt(i6);
                                        if (4 >= javaByteBuffer2.getShort(i9) || (s4 = javaByteBuffer2.getShort(i9 + 4)) == 0) {
                                            byteBufferOrder2 = null;
                                        } else {
                                            byteBufferOrder2 = javaByteBuffer2.duplicate().order(byteOrder);
                                            int i10 = s4 + i6;
                                            int i11 = javaByteBuffer2.getInt(i10) + i10 + 4;
                                            byteBufferOrder2.position(i11);
                                            byteBufferOrder2.limit(i11 + javaByteBuffer2.getInt(i10 + javaByteBuffer2.getInt(i10)));
                                        }
                                        strSubstring = A04(byteBufferOrder2);
                                        if (strSubstring != null) {
                                        }
                                        num = C0RG.A00;
                                        if (1 - num.intValue() == 0) {
                                            i = 1012458971;
                                        } else if (assetManager != null && z2) {
                                            try {
                                                C02M.A05("MobileConfigJavaManager.createTranslationTable", 1793828548);
                                                try {
                                                    iArr = new int[]{0, 0, 0, 0};
                                                    i3 = c1ba.A03;
                                                } catch (IOException e3) {
                                                    C18960nH.A0Q("MobileConfigJavaManager", e3, "Failed to populate translation table");
                                                    i2 = -1116506192;
                                                }
                                                if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
                                                    throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("%d is not a MobileConfigUnitType", Integer.valueOf(i3)));
                                                }
                                                C4K6 c4k62 = c1ba.A04;
                                                iArr[0] = c4k62.AcB(i3);
                                                iArr[1] = c4k62.AxP(i3);
                                                iArr[2] = c4k62.BGS(i3);
                                                iArr[3] = c4k62.AkQ(i3);
                                                File file2 = new File(AbstractC10760Rg.A0Z(C1BB.A01(file), C1BB.A00(i8, str2, str3)));
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(file2);
                                                sb.append(file2.getName().endsWith("/") ? strA04 : "/");
                                                sb.append(C1ZM.A02(i8));
                                                String string = sb.toString();
                                                if (!new File(string).exists()) {
                                                    string = null;
                                                }
                                                InputStream inputStreamOpen = null;
                                                if (!TextUtils.isEmpty(string)) {
                                                    try {
                                                        inputStreamOpen = assetManager.open(C1ZM.A02(i8));
                                                    } catch (IOException e4) {
                                                        AbstractC19000nL.A05("MobileConfigJavaManager", e4, AbstractC10760Rg.A0V("Failed to read V4 params map from asset for unit type: ", i8));
                                                    }
                                                }
                                                if (!TextUtils.isEmpty(string) && inputStreamOpen != null) {
                                                    AbstractC68683Cp latestHandle3 = c1ba.getLatestHandle();
                                                    if (latestHandle3 != null && (javaByteBuffer = latestHandle3.getJavaByteBuffer()) != null) {
                                                        try {
                                                            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                                            javaByteBuffer.order(byteOrder2);
                                                            int i12 = javaByteBuffer.getInt(javaByteBuffer.position()) + javaByteBuffer.position();
                                                            int i13 = i12 - javaByteBuffer.getInt(i12);
                                                            if (28 < javaByteBuffer.getShort(i13) && (s = javaByteBuffer.getShort(i13 + 28)) != 0 && javaByteBuffer.getInt(s + i12) == 123456) {
                                                                int i14 = i12 - javaByteBuffer.getInt(i12);
                                                                if (4 >= javaByteBuffer.getShort(i14) || (s2 = javaByteBuffer.getShort(i14 + 4)) == 0) {
                                                                    byteBufferOrder = null;
                                                                } else {
                                                                    byteBufferOrder = javaByteBuffer.duplicate().order(byteOrder2);
                                                                    int i15 = s2 + i12;
                                                                    int i16 = javaByteBuffer.getInt(i15) + i15 + 4;
                                                                    byteBufferOrder.position(i16);
                                                                    byteBufferOrder.limit(i16 + javaByteBuffer.getInt(i15 + javaByteBuffer.getInt(i15)));
                                                                }
                                                                strA04 = A04(byteBufferOrder);
                                                            }
                                                        } catch (IllegalArgumentException e5) {
                                                            C18960nH.A0S("MobileConfigJavaManager", e5, "getConfigTableSchemaHash: IllegalArgumentException");
                                                        } catch (IndexOutOfBoundsException | OutOfMemoryError | BufferUnderflowException e6) {
                                                            AbstractC19000nL.A05("MobileConfigJavaManager", e6, "Failed to read config table schema hash due to buffer/memory error");
                                                        }
                                                    }
                                                    String strA00 = c1ba.A00();
                                                    if (strA04 == null || strA04.isEmpty()) {
                                                        jArr2 = null;
                                                        inputStreamOpen.close();
                                                        if (jArr2 != null) {
                                                            c1ba.A01 = jArr2;
                                                            C02M.A00(-617256729);
                                                            i = -279152115;
                                                        }
                                                    } else {
                                                        try {
                                                            channel = new RandomAccessFile(string, "r").getChannel();
                                                            try {
                                                                readableByteChannelNewChannel = Channels.newChannel(inputStreamOpen);
                                                                try {
                                                                    c32381ZqA00 = C1ZM.A00(channel);
                                                                } finally {
                                                                }
                                                            } catch (Throwable th) {
                                                                if (channel != null) {
                                                                    try {
                                                                        channel.close();
                                                                    } catch (Throwable th2) {
                                                                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                                                    }
                                                                }
                                                                throw th;
                                                            }
                                                        } catch (IOException e7) {
                                                            C18960nH.A0H("MobileConfigFileParser", "Failed to populate translation table due to exception", e7);
                                                        }
                                                        if (A0F(c32381ZqA00.A07, strA04)) {
                                                            C32381Zq c32381ZqA002 = C1ZM.A00(readableByteChannelNewChannel);
                                                            if (A0F(c32381ZqA002.A07, strA00)) {
                                                                int i17 = c32381ZqA00.A05;
                                                                if (i17 <= 0 || c32381ZqA002.A05 <= 0) {
                                                                    objArr = new Object[]{Integer.valueOf(i17), Integer.valueOf(c32381ZqA002.A05)};
                                                                    str = "Populating translation table failed with unexpected param count, old: %d, new: %d";
                                                                } else {
                                                                    jArr2 = new long[][]{new long[iArr[0]], new long[iArr[1]], new long[iArr[2]], new long[iArr[3]]};
                                                                    try {
                                                                        iArrA05 = C1ZM.A05(channel, i17 * 2);
                                                                        iArrA052 = C1ZM.A05(readableByteChannelNewChannel, c32381ZqA002.A05 * 2);
                                                                        i4 = 0;
                                                                        i5 = 0;
                                                                    } catch (BufferUnderflowException e8) {
                                                                        C18960nH.A0S("MobileConfigFileParser", e8, "buildTranslationTableFromParamsMapV4Pairs: BufferUnderflowException");
                                                                    }
                                                                    while (i4 < iArrA05.length && i5 < iArrA052.length) {
                                                                        int i18 = iArrA05[i4];
                                                                        int i19 = iArrA05[i4 + 1];
                                                                        int i20 = iArrA052[i5];
                                                                        int i21 = iArrA052[i5 + 1];
                                                                        if ((i18 & 1) == 1 && (i20 & 1) == 1) {
                                                                            if (i19 == i21) {
                                                                                int i22 = (i18 & 14336) >> 11;
                                                                                long jA01 = AbstractC32601aJ.A01(i22, 1, (i18 & (-65536)) >> 16, 0, false, false);
                                                                                int i23 = (i20 & (-65536)) >> 16;
                                                                                if (i22 > 0 && i22 <= 4 && i23 >= 0) {
                                                                                    long[] jArr3 = jArr2[i22 - 1];
                                                                                    if (i23 < jArr3.length) {
                                                                                        jArr3[i23] = jA01;
                                                                                        i4 += 2;
                                                                                    }
                                                                                }
                                                                                C18960nH.A0P("MobileConfigFileParser", "populateTranslationTableNewToNew: Type/slot ids out of bound type_id: %d slot_id: %d", Integer.valueOf(i22), Integer.valueOf(i23));
                                                                                jArr2 = null;
                                                                                break;
                                                                            }
                                                                            int i24 = i19 - Integer.MIN_VALUE;
                                                                            int i25 = i21 - Integer.MIN_VALUE;
                                                                            if (i24 != i25 && i24 < i25) {
                                                                                i4 += 2;
                                                                            }
                                                                            i5 += 2;
                                                                        } else {
                                                                            if ((i18 & 1) != 1) {
                                                                                i4 += 2;
                                                                            }
                                                                            if ((i20 & 1) != 1) {
                                                                                i5 += 2;
                                                                            }
                                                                        }
                                                                    }
                                                                    if (readableByteChannelNewChannel != null) {
                                                                        readableByteChannelNewChannel.close();
                                                                    }
                                                                    if (channel != null) {
                                                                        channel.close();
                                                                    }
                                                                    inputStreamOpen.close();
                                                                    if (jArr2 != null) {
                                                                    }
                                                                }
                                                            } else {
                                                                objArr = new Object[]{c32381ZqA002.A07, strA00};
                                                                str = "Populating translation table failed: new hash: %s, new codegen hash: %s";
                                                            }
                                                        } else {
                                                            objArr = new Object[]{c32381ZqA00.A07, strA04};
                                                            str = "Populating translation table failed: old hash: %s, config table hash %s";
                                                        }
                                                        C18960nH.A0P("MobileConfigFileParser", str, objArr);
                                                        jArr2 = null;
                                                        if (readableByteChannelNewChannel != null) {
                                                        }
                                                        if (channel != null) {
                                                        }
                                                        inputStreamOpen.close();
                                                        if (jArr2 != null) {
                                                        }
                                                    }
                                                }
                                                i2 = -684570914;
                                                C02M.A00(i2);
                                                if (num != C0RG.A00) {
                                                }
                                            } catch (Throwable th3) {
                                                C02M.A00(1404033633);
                                                throw th3;
                                            }
                                        } else if (num != C0RG.A00) {
                                            if (!c1ba.getOrCreateOverridesTable().hasOverridesFile()) {
                                                c1ba = null;
                                            }
                                            i = -906133596;
                                        } else {
                                            C02M.A00(2005602024);
                                            c1ba = null;
                                            C1B9.A00(i8);
                                            C02M.A00(60931861);
                                            if (c1ba != null) {
                                                A0N(c1ba);
                                                this.A0C.set(true);
                                                A0M();
                                            }
                                            C02M.A00(-477885585);
                                        }
                                        C02M.A00(i);
                                        if (c1ba != null && (jArr = c1ba.A01) != null && (latestHandle = c1ba.getLatestHandle()) != null && latestHandle.getJavaByteBuffer() != null) {
                                            C64122vO c64122vO = new C1DR(latestHandle, c1ba, this.A00, c4k6, this.A0Y, jArr) { // from class: X.2vO
                                                public final long[][] A00;

                                                public C64122vO(AbstractC68683Cp latestHandle4, InterfaceC90144Im c1ba2, InterfaceC09560Li interfaceC09560Li, C4K6 c4k63, InterfaceC12750aj interfaceC12750aj2, long[][] jArr4) {
                                                    super(latestHandle4, c1ba2, interfaceC09560Li, c4k63, interfaceC12750aj2);
                                                    this.A00 = jArr4;
                                                }

                                                @Override // p000X.C1DR, p000X.C45N
                                                public double A04(long j, double d, boolean z3) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    return jA02 == 0 ? d : super.A04(jA02, d, z3);
                                                }

                                                @Override // p000X.C1DR, p000X.C45N
                                                public long A05(long j, long j2, boolean z3) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    return jA02 == 0 ? j2 : super.A05(jA02, j2, z3);
                                                }

                                                @Override // p000X.C1DR, p000X.C45N
                                                public C1B8 A06(long j) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    return jA02 == 0 ? new C1B8(MobileConfigValueSource.DEFAULT__INVALID_CONFIG_PARAM_NAME) : super.A06(jA02);
                                                }

                                                @Override // p000X.C1DR, p000X.C45N
                                                public String A07(long j, String str4, boolean z3) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    return jA02 == 0 ? str4 : super.A07(jA02, str4, z3);
                                                }

                                                @Override // p000X.C1DR, p000X.C45N
                                                public boolean A08(long j, boolean z3, boolean z4) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    return jA02 == 0 ? z3 : super.A08(jA02, z3, z4);
                                                }

                                                @Override // p000X.C45N, p000X.InterfaceC88924Cq
                                                public void A5Y(C4EA c4ea) {
                                                }

                                                @Override // p000X.C1DR, p000X.InterfaceC76713fp
                                                public String AxB(long j) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    if (jA02 == 0) {
                                                        return null;
                                                    }
                                                    return super.AxB(jA02);
                                                }

                                                @Override // p000X.C1DR, p000X.InterfaceC76713fp
                                                public int AxE(long j) {
                                                    long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                    if (jA02 == 0) {
                                                        return 0;
                                                    }
                                                    return super.AxE(jA02);
                                                }
                                            };
                                            if (c4k63 instanceof C27751Aw) {
                                                if (A0B(C3G6.A00, c64122vO, c4k63, "bool1", z2) && A0B(C3G6.A01, c64122vO, c4k63, "bool2", z2) && A0B(C3G6.A02, c64122vO, c4k63, "bool3", z2) && A0B(C3G6.A03, c64122vO, c4k63, "bool4", z2) && A0D(C3G6.A07, c64122vO, c4k63, "int1", z2) && A0D(C3G6.A08, c64122vO, c4k63, "int2", z2) && A0D(C3G6.A09, c64122vO, c4k63, "int3", z2) && A0C(C3G6.A04, c64122vO, c4k63, "double1", z2) && A0C(C3G6.A05, c64122vO, c4k63, "double2", z2) && A0C(C3G6.A06, c64122vO, c4k63, "double3", z2)) {
                                                    C28471Ev c28471Ev = C3G6.A0A;
                                                    String strBGM = c4k63.BGM(36874695123599788L);
                                                    C1DO c1doA02 = AbstractC62132rj.A02();
                                                    c1doA02.A06 = true;
                                                    if (A0E(c1doA02, strBGM, c64122vO.BGT(c28471Ev, c1doA02), "string1", z2)) {
                                                        C28471Ev c28471Ev2 = C3G6.A0B;
                                                        String strBGM2 = c4k63.BGM(36874695123665325L);
                                                        C1DO c1doA022 = AbstractC62132rj.A02();
                                                        c1doA022.A06 = true;
                                                        if (A0E(c1doA022, strBGM2, c64122vO.BGT(c28471Ev2, c1doA022), "string2", z2)) {
                                                            C28471Ev c28471Ev3 = C3G6.A0C;
                                                            String strBGM3 = c4k63.BGM(36874695123730862L);
                                                            C1DO c1doA023 = AbstractC62132rj.A02();
                                                            c1doA023.A06 = true;
                                                            if (!A0E(c1doA023, strBGM3, c64122vO.BGT(c28471Ev3, c1doA023), "string3", z2)) {
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    c1ba2 = null;
                                                }
                                            }
                                        }
                                        C1B9.A00(i8);
                                        C02M.A00(60931861);
                                        if (c1ba2 != null) {
                                        }
                                        C02M.A00(-477885585);
                                    }
                                    if (strSubstring.isEmpty()) {
                                        int iIndexOf = strSubstring.indexOf(58);
                                        if (iIndexOf != -1) {
                                            strSubstring = strSubstring.substring(0, iIndexOf);
                                        }
                                        num = !strSubstring.equals(c1ba2.A00()) ? C0RG.A0C : C0RG.A01;
                                    } else {
                                        num = C0RG.A00;
                                    }
                                    if (1 - num.intValue() == 0) {
                                    }
                                    C02M.A00(i);
                                    if (c1ba2 != null) {
                                        C64122vO c64122vO2 = new C1DR(latestHandle4, c1ba2, this.A00, c4k63, this.A0Y, jArr4) { // from class: X.2vO
                                            public final long[][] A00;

                                            public C64122vO(AbstractC68683Cp latestHandle4, InterfaceC90144Im c1ba2, InterfaceC09560Li interfaceC09560Li, C4K6 c4k63, InterfaceC12750aj interfaceC12750aj2, long[][] jArr4) {
                                                super(latestHandle4, c1ba2, interfaceC09560Li, c4k63, interfaceC12750aj2);
                                                this.A00 = jArr4;
                                            }

                                            @Override // p000X.C1DR, p000X.C45N
                                            public double A04(long j, double d, boolean z3) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                return jA02 == 0 ? d : super.A04(jA02, d, z3);
                                            }

                                            @Override // p000X.C1DR, p000X.C45N
                                            public long A05(long j, long j2, boolean z3) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                return jA02 == 0 ? j2 : super.A05(jA02, j2, z3);
                                            }

                                            @Override // p000X.C1DR, p000X.C45N
                                            public C1B8 A06(long j) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                return jA02 == 0 ? new C1B8(MobileConfigValueSource.DEFAULT__INVALID_CONFIG_PARAM_NAME) : super.A06(jA02);
                                            }

                                            @Override // p000X.C1DR, p000X.C45N
                                            public String A07(long j, String str4, boolean z3) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                return jA02 == 0 ? str4 : super.A07(jA02, str4, z3);
                                            }

                                            @Override // p000X.C1DR, p000X.C45N
                                            public boolean A08(long j, boolean z3, boolean z4) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                return jA02 == 0 ? z3 : super.A08(jA02, z3, z4);
                                            }

                                            @Override // p000X.C45N, p000X.InterfaceC88924Cq
                                            public void A5Y(C4EA c4ea) {
                                            }

                                            @Override // p000X.C1DR, p000X.InterfaceC76713fp
                                            public String AxB(long j) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                if (jA02 == 0) {
                                                    return null;
                                                }
                                                return super.AxB(jA02);
                                            }

                                            @Override // p000X.C1DR, p000X.InterfaceC76713fp
                                            public int AxE(long j) {
                                                long jA02 = AbstractC32601aJ.A02(this.A00, j);
                                                if (jA02 == 0) {
                                                    return 0;
                                                }
                                                return super.AxE(jA02);
                                            }
                                        };
                                        if (c4k63 instanceof C27751Aw) {
                                        }
                                    }
                                    C1B9.A00(i8);
                                    C02M.A00(60931861);
                                    if (c1ba2 != null) {
                                    }
                                    C02M.A00(-477885585);
                                }
                                strSubstring = strA04;
                                if (strSubstring.isEmpty()) {
                                }
                                if (1 - num.intValue() == 0) {
                                }
                                C02M.A00(i);
                                if (c1ba2 != null) {
                                }
                                C1B9.A00(i8);
                                C02M.A00(60931861);
                                if (c1ba2 != null) {
                                }
                                C02M.A00(-477885585);
                            } catch (Throwable th4) {
                                C02M.A00(-1479646459);
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            C02M.A00(95770229);
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        C02M.A00(482624188);
                        throw th6;
                    }
                }
            }
        }
    }

    public int[] A0P() {
        AtomicReferenceArray atomicReferenceArray = this.A0V;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (int i = 0; i < atomicReferenceArray.length(); i++) {
            if (atomicReferenceArray.get(i) != null) {
                AnonymousClass001.A1J(arrayListA0t, i);
            }
        }
        return A0G(arrayListA0t);
    }

    @Override // p000X.InterfaceC88924Cq
    public synchronized void A5Y(C4EA c4ea) {
        C1JJ.A00(null).A00(c4ea, this);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac4(long j) {
        return AcD(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean Ac5(long j, boolean z) {
        if (A0A(j)) {
            if (1 == ((int) ((j >>> 48) & 63))) {
                return A0H(j).Ac5(j, z);
            }
            A06(j, String.valueOf(z));
        }
        return z;
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac6(C28471Ev c28471Ev) {
        return AcD(C1DO.A09, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean Ac9(C28471Ev c28471Ev) {
        return Ac5(c28471Ev.A00, false);
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean AcC(C28471Ev c28471Ev, C1DO c1do) {
        return AcD(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcD(C1DO c1do, long j) {
        return AcE(c1do, j, this.A08.Ac2(j));
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public boolean AcE(C1DO c1do, long j, boolean z) {
        InterfaceC88754Bt interfaceC88754BtA0I;
        MobileConfigValueSource mobileConfigValueSource;
        boolean zAcE = z;
        C1DO c1doA01 = c1do;
        Set<MobileConfigSampledAccessListenerImpl> setA05 = A05();
        if (!setA05.isEmpty()) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A06 = true;
        }
        if (c1doA01.A03 != null) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A01 = j;
        }
        if (!A0A(j)) {
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_UNIT_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else if (1 != ((int) ((j >>> 48) & 63))) {
            A06(j, String.valueOf(zAcE));
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_PARAM_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else {
            interfaceC88754BtA0I = c1doA01.A05 ? A0I(j) : A0H(j);
            zAcE = interfaceC88754BtA0I.AcE(c1doA01, j, zAcE);
        }
        if (!setA05.isEmpty()) {
            MobileConfigValueSource mobileConfigValueSource2 = c1doA01.A04.A00;
            String strSyncFetchReason = this.A09.A01.syncFetchReason();
            String str = zAcE ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
            for (MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl : setA05) {
                long jDFq = j;
                C4M5 c4m5 = this.A0A;
                if (c4m5 != null) {
                    jDFq = c4m5.DFq(j);
                }
                boolean z2 = false;
                if (mobileConfigValueSource2.getSource() > 1) {
                    z2 = true;
                }
                mobileConfigSampledAccessListenerImpl.A02(mobileConfigValueSource2.name(), jDFq, strSyncFetchReason, str, z2);
            }
        }
        C24M c24m = c1doA01.A03;
        if (c24m != null) {
            A07(interfaceC88754BtA0I, c24m, c1doA01, c24m.A01, Boolean.valueOf(zAcE), c24m.A02, j);
        }
        return zAcE;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkJ(long j) {
        return AkV(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkK(long j, double d) {
        if (A0A(j)) {
            if (4 == ((int) ((j >>> 48) & 63))) {
                return A0H(j).AkK(j, d);
            }
            A06(j, String.valueOf(d));
        }
        return d;
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkN(C28471Ev c28471Ev) {
        return AkK(c28471Ev.A00, 0.0d);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkT(C28471Ev c28471Ev, C1DO c1do) {
        return AkV(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkU(C1DO c1do, double d, long j) {
        InterfaceC88754Bt interfaceC88754BtA0I;
        MobileConfigValueSource mobileConfigValueSource;
        double dAkU = d;
        C1DO c1doA01 = c1do;
        Set<MobileConfigSampledAccessListenerImpl> setA05 = A05();
        if (!setA05.isEmpty()) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A06 = true;
        }
        if (c1doA01.A03 != null) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A01 = j;
        }
        if (!A0A(j)) {
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_UNIT_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else if (4 != ((int) ((j >>> 48) & 63))) {
            A06(j, String.valueOf(dAkU));
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_PARAM_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else {
            interfaceC88754BtA0I = c1doA01.A05 ? A0I(j) : A0H(j);
            dAkU = interfaceC88754BtA0I.AkU(c1doA01, dAkU, j);
        }
        if (!setA05.isEmpty()) {
            MobileConfigValueSource mobileConfigValueSource2 = c1doA01.A04.A00;
            String strSyncFetchReason = this.A09.A01.syncFetchReason();
            for (MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl : setA05) {
                long jDFq = j;
                C4M5 c4m5 = this.A0A;
                if (c4m5 != null) {
                    jDFq = c4m5.DFq(j);
                }
                boolean z = false;
                if (mobileConfigValueSource2.getSource() > 1) {
                    z = true;
                }
                mobileConfigSampledAccessListenerImpl.A02(mobileConfigValueSource2.name(), jDFq, strSyncFetchReason, Double.toString(dAkU), z);
            }
        }
        C24M c24m = c1doA01.A03;
        if (c24m != null) {
            A07(interfaceC88754BtA0I, c24m, c1doA01, c24m.A01, Double.valueOf(dAkU), c24m.A02, j);
        }
        return dAkU;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public double AkV(C1DO c1do, long j) {
        return AkU(c1do, this.A08.AkO(j), j);
    }

    @Override // p000X.InterfaceC88924Cq
    public double AkW(C28471Ev c28471Ev, C1DO c1do, double d) {
        return AkU(c1do, d, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public Map Ala() {
        return A01(this, -1).Ala();
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxI(long j) {
        return AxU(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxJ(long j, long j2) {
        if (A0A(j)) {
            if (2 == ((int) ((j >>> 48) & 63))) {
                return A0H(j).AxJ(j, j2);
            }
            A06(j, String.valueOf(j2));
        }
        return j2;
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxK(C28471Ev c28471Ev) {
        return AxU(C1DO.A09, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxL(C28471Ev c28471Ev, long j) {
        return AxJ(c28471Ev.A00, j);
    }

    @Override // p000X.InterfaceC88924Cq
    public long AxS(C28471Ev c28471Ev, C1DO c1do) {
        return AxU(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxT(C1DO c1do, long j, long j2) {
        InterfaceC88754Bt interfaceC88754BtA0I;
        MobileConfigValueSource mobileConfigValueSource;
        long jAxT = j2;
        C1DO c1doA01 = c1do;
        Set<MobileConfigSampledAccessListenerImpl> setA05 = A05();
        if (!setA05.isEmpty()) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A06 = true;
        }
        if (c1doA01.A03 != null) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A01 = j;
        }
        if (!A0A(j)) {
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_UNIT_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else if (2 != ((int) ((j >>> 48) & 63))) {
            A06(j, String.valueOf(jAxT));
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_PARAM_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else {
            interfaceC88754BtA0I = c1doA01.A05 ? A0I(j) : A0H(j);
            jAxT = interfaceC88754BtA0I.AxT(c1doA01, j, jAxT);
        }
        if (!setA05.isEmpty()) {
            MobileConfigValueSource mobileConfigValueSource2 = c1doA01.A04.A00;
            String strSyncFetchReason = this.A09.A01.syncFetchReason();
            for (MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl : setA05) {
                long jDFq = j;
                C4M5 c4m5 = this.A0A;
                if (c4m5 != null) {
                    jDFq = c4m5.DFq(j);
                }
                boolean z = false;
                if (mobileConfigValueSource2.getSource() > 1) {
                    z = true;
                }
                mobileConfigSampledAccessListenerImpl.A02(mobileConfigValueSource2.name(), jDFq, strSyncFetchReason, Long.toString(jAxT), z);
            }
        }
        C24M c24m = c1doA01.A03;
        if (c24m != null) {
            A07(interfaceC88754BtA0I, c24m, c1doA01, c24m.A01, Long.valueOf(jAxT), c24m.A02, j);
        }
        return jAxT;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public long AxU(C1DO c1do, long j) {
        return AxT(c1do, j, this.A08.AxN(j));
    }

    @Override // p000X.C49Q
    public synchronized InterfaceC90144Im Axm() {
        return this.A09;
    }

    @Override // p000X.C49Q
    public String BBv() {
        InterfaceC88754Bt interfaceC88754BtA01 = A01(this, -1);
        if (interfaceC88754BtA01 instanceof InterfaceC76713fp) {
            return ((InterfaceC76713fp) interfaceC88754BtA01).BBt();
        }
        return null;
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGD(long j) {
        return BGU(C1DO.A09, j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGE(long j, String str) {
        if (A0A(j)) {
            if (3 == ((int) ((j >>> 48) & 63))) {
                return A0H(j).BGE(j, str);
            }
            A06(j, str);
        }
        return str;
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGF(C28471Ev c28471Ev) {
        return BGU(C1DO.A09, c28471Ev.A00);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGG(C28471Ev c28471Ev, String str) {
        return BGE(c28471Ev.A00, str);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGK(Resources resources, int i, long j) {
        if (A0A(j)) {
            if (3 == C18P.A00(j)) {
                return A0H(j).BGK(resources, i, j);
            }
            A06(j, "FBT CALLSITE UNKNOWN");
        }
        return resources.getString(i);
    }

    @Override // p000X.InterfaceC88924Cq
    public String BGT(C28471Ev c28471Ev, C1DO c1do) {
        return BGU(c1do, c28471Ev.A00);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGU(C1DO c1do, long j) {
        return BGV(c1do, this.A08.BGM(j), j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public String BGV(C1DO c1do, String str, long j) {
        InterfaceC88754Bt interfaceC88754BtA0I;
        MobileConfigValueSource mobileConfigValueSource;
        String strBGV = str;
        C1DO c1doA01 = c1do;
        Set<MobileConfigSampledAccessListenerImpl> setA05 = A05();
        if (!setA05.isEmpty()) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A06 = true;
        }
        if (c1doA01.A03 != null) {
            c1doA01 = C1DO.A01(c1doA01);
            c1doA01.A01 = j;
        }
        if (!A0A(j)) {
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_UNIT_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else if (3 != ((int) ((j >>> 48) & 63))) {
            A06(j, strBGV);
            if (c1doA01.A06) {
                mobileConfigValueSource = MobileConfigValueSource.DEFAULT__MISMATCH_PARAM_TYPE;
                c1doA01.A03(mobileConfigValueSource);
            }
            interfaceC88754BtA0I = null;
        } else {
            interfaceC88754BtA0I = c1doA01.A05 ? A0I(j) : A0H(j);
            strBGV = interfaceC88754BtA0I.BGV(c1doA01, strBGV, j);
        }
        if (!setA05.isEmpty()) {
            MobileConfigValueSource mobileConfigValueSource2 = c1doA01.A04.A00;
            String strSyncFetchReason = this.A09.A01.syncFetchReason();
            for (MobileConfigSampledAccessListenerImpl mobileConfigSampledAccessListenerImpl : setA05) {
                long jDFq = j;
                C4M5 c4m5 = this.A0A;
                if (c4m5 != null) {
                    jDFq = c4m5.DFq(j);
                }
                boolean z = mobileConfigValueSource2.getSource() > 1;
                String strName = mobileConfigValueSource2.name();
                String strA0k = strBGV;
                if (strBGV == null) {
                    strA0k = "<null>";
                } else {
                    int length = strBGV.length();
                    if (length > 12) {
                        strA0k = AbstractC10760Rg.A0k(strBGV.substring(0, 5), "..", strBGV.substring(length - 5, length));
                    }
                }
                mobileConfigSampledAccessListenerImpl.A02(strName, jDFq, strSyncFetchReason, strA0k, z);
            }
        }
        C24M c24m = c1doA01.A03;
        if (c24m != null) {
            A07(interfaceC88754BtA0I, c24m, c1doA01, c24m.A01, strBGV, c24m.A02, j);
        }
        return strBGV;
    }

    @Override // p000X.InterfaceC88924Cq
    public boolean BV7(long j) {
        return A0H(j).BV7(j);
    }

    @Override // com.facebook.mobileconfig.factory.MobileConfigUnsafeContext
    public void Bfl(long j) {
        if (A0A(j)) {
            A0H(j).Bfl(j);
        }
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public void onConfigChanged(String[] strArr) {
        String strGroup;
        int i;
        File[] fileArrListFiles;
        MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA00;
        String strGroup2;
        int i2;
        if (this.A0T) {
            C1Ao c1Ao = this.A09;
            AbstractC68683Cp latestHandle = c1Ao.A01.getLatestHandle();
            if (latestHandle != null) {
                String filename = latestHandle.getFilename();
                Pattern pattern = C1BB.A00;
                Matcher matcher = pattern.matcher(filename);
                if (matcher.find() && (strGroup = matcher.group(1)) != null && (i = Integer.parseInt(strGroup)) >= 0) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    AtomicReferenceArray atomicReferenceArray = this.A0W;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        C1DR c1drA02 = A02((InterfaceC88754Bt) atomicReferenceArray.get(i3));
                        if (c1drA02 != null) {
                            AbstractC68683Cp abstractC68683Cp = c1drA02.A04;
                            hashSetA0x.add(abstractC68683Cp == null ? "" : abstractC68683Cp.getFilename());
                        }
                    }
                    MobileConfigManagerHolderImpl mobileConfigManagerHolderImplA002 = C1Ao.A00(c1Ao);
                    if (mobileConfigManagerHolderImplA002 != null && (fileArrListFiles = AnonymousClass001.A0G(mobileConfigManagerHolderImplA002.getDirectoryPathForSession()).listFiles()) != null) {
                        HashSet hashSetA0x2 = AnonymousClass001.A0x();
                        for (File file : fileArrListFiles) {
                            if (file.isFile() && file.getName().endsWith(".mctable")) {
                                Matcher matcher2 = pattern.matcher(file.getAbsolutePath());
                                if (matcher2.find() && (strGroup2 = matcher2.group(1)) != null && (i2 = Integer.parseInt(strGroup2)) > -1 && i2 < i) {
                                    hashSetA0x2.add(file.getAbsolutePath());
                                }
                            }
                        }
                        Iterator it = hashSetA0x2.iterator();
                        while (it.hasNext()) {
                            File fileA0G = AnonymousClass001.A0G(AnonymousClass001.A0h(it));
                            if (!hashSetA0x.contains(fileA0G.getPath()) && (mobileConfigManagerHolderImplA00 = C1Ao.A00(c1Ao)) != null) {
                                mobileConfigManagerHolderImplA00.deleteTableFromStorage(fileA0G.getPath());
                            }
                        }
                    }
                }
            }
        }
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        this.A0Z = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0393  */
    @Override // com.facebook.mobileconfig.MobileConfigEmergencyPushChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onEpConfigChanged(String[] strArr, String[] strArr2) throws Exception {
        int length;
        boolean z;
        String strA0G;
        int iA01;
        C70003Ip c70003Ip;
        int i;
        int i2;
        int i3;
        int i4;
        if (strArr != null && (strArr.length) != 0 && strArr2 != null && (length = strArr2.length) != 0) {
            SparseArray sparseArray = new SparseArray();
            for (String str : strArr) {
                String[] strArrSplit = str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                if (strArrSplit.length == 7) {
                    String str2 = strArrSplit[0];
                    if (str2.matches("\\d+") && (i2 = Integer.parseInt(str2)) != -1) {
                        String str3 = strArrSplit[1];
                        if (str3.matches("\\d+") && (i3 = Integer.parseInt(str3)) > 0) {
                            String str4 = strArrSplit[2];
                            if (str4.matches("\\d+") && (i4 = Integer.parseInt(str4)) != -1) {
                                String str5 = strArrSplit[3];
                                if (str5.matches("\\d+")) {
                                    boolean z2 = Integer.parseInt(str5) != 0;
                                    String str6 = strArrSplit[4];
                                    int i5 = (z2 && str6.matches("\\d+")) ? Integer.parseInt(str6) : -1;
                                    String str7 = strArrSplit[5];
                                    if (str7.matches("\\d+")) {
                                        boolean z3 = Integer.parseInt(str7) != 0;
                                        String str8 = strArrSplit[6];
                                        if (str8.matches("\\d+")) {
                                            Integer.parseInt(str8);
                                        }
                                        C3Bx c3Bx = new C3Bx();
                                        c3Bx.A00 = i3;
                                        c3Bx.A02 = i4;
                                        c3Bx.A01 = i5;
                                        c3Bx.A05 = z2;
                                        c3Bx.A04 = z3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        sparseArray.put(i2, c3Bx);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i6 = 0;
            do {
                String[] strArrSplit2 = strArr2[i6].split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                String str9 = strArrSplit2[0];
                if (str9.matches("\\d+") && (i = Integer.parseInt(str9)) != -1) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    for (int i7 = 1; i7 < strArrSplit2.length; i7++) {
                        String str10 = strArrSplit2[i7];
                        if (str10.matches("\\d+")) {
                            long j = Long.parseLong(str10);
                            if (j != -1) {
                                C18N.A1R(hashSetA0x, j);
                            }
                        }
                    }
                    if (sparseArray.indexOfKey(i) >= 0) {
                        ((C3Bx) sparseArray.get(i)).A03 = hashSetA0x;
                    } else {
                        sparseArray.remove(i);
                    }
                }
                i6++;
            } while (i6 < length);
            C1D4 c1d4 = this.A0K;
            if (c1d4 != null) {
                try {
                    AtomicReferenceArray atomicReferenceArray = this.A0W;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (int i8 = 0; i8 < atomicReferenceArray.length(); i8++) {
                        if (atomicReferenceArray.get(i8) != null) {
                            AnonymousClass001.A1J(arrayListA0t, i8);
                        }
                    }
                    int[] iArrA0G = A0G(arrayListA0t);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (int i9 : iArrA0G) {
                        AnonymousClass001.A1J(arrayListA0t2, i9);
                    }
                    HashSet hashSetA0x2 = AnonymousClass001.A0x();
                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    int size = sparseArray.size();
                    int i10 = Integer.MAX_VALUE;
                    int i11 = Integer.MAX_VALUE;
                    boolean z4 = false;
                    boolean z5 = true;
                    for (int i12 = 0; i12 < size; i12++) {
                        int iKeyAt = sparseArray.keyAt(i12);
                        C3Bx c3Bx2 = (C3Bx) sparseArray.get(iKeyAt);
                        if (c3Bx2 != null) {
                            int i13 = c3Bx2.A00;
                            if (i13 != 4620 && i13 != 4623) {
                                z5 = false;
                            }
                            boolean zA1Z = C18O.A1Z(arrayListA0t2, iKeyAt);
                            int i14 = c3Bx2.A02;
                            InterfaceC88754Bt interfaceC88754BtA01 = A01(this, iKeyAt);
                            if (zA1Z) {
                                InterfaceC88754Bt interfaceC88754BtA0J = A0J(null, iKeyAt);
                                Map mapAla = interfaceC88754BtA0J.Ala();
                                if (mapAla != null) {
                                    Integer numValueOf = Integer.valueOf(i13);
                                    if (mapAla.containsKey(numValueOf)) {
                                        Object obj = mapAla.get(numValueOf);
                                        C24750yX.A0F(obj);
                                        iA01 = AnonymousClass001.A01(obj);
                                    } else {
                                        iA01 = 0;
                                    }
                                    if (iA01 >= i14) {
                                        c70003Ip = new C70003Ip(interfaceC88754BtA0J, interfaceC88754BtA01, i13, c3Bx2.A01, iA01, i14, iKeyAt, c3Bx2.A05, zA1Z, c3Bx2.A04, false);
                                    } else {
                                        boolean z6 = true;
                                        for (Long l : c3Bx2.A03) {
                                            if (!z6) {
                                                break;
                                            }
                                            C24750yX.A0F(l);
                                            long jLongValue = l.longValue();
                                            int iA00 = C18P.A00(jLongValue);
                                            if (iA00 == 1) {
                                                C1DO c1do = C1DO.A0A;
                                                if (interfaceC88754BtA0J.AcD(c1do, jLongValue) != interfaceC88754BtA01.AcD(c1do, jLongValue)) {
                                                    z6 = false;
                                                }
                                            } else if (iA00 == 2) {
                                                C1DO c1do2 = C1DO.A0A;
                                                if (interfaceC88754BtA0J.AxU(c1do2, jLongValue) != interfaceC88754BtA01.AxU(c1do2, jLongValue)) {
                                                    z6 = false;
                                                }
                                            } else if (iA00 == 3) {
                                                C1DO c1do3 = C1DO.A0A;
                                                if (!C24750yX.areEqual(interfaceC88754BtA0J.BGU(c1do3, jLongValue), interfaceC88754BtA01.BGU(c1do3, jLongValue))) {
                                                    z6 = false;
                                                }
                                            } else if (iA00 == 4) {
                                                C1DO c1do4 = C1DO.A0A;
                                                if (interfaceC88754BtA0J.AkV(c1do4, jLongValue) != interfaceC88754BtA01.AkV(c1do4, jLongValue)) {
                                                    z6 = false;
                                                }
                                            }
                                        }
                                        int i15 = i11;
                                        boolean z7 = c3Bx2.A05;
                                        i11 = c3Bx2.A01;
                                        boolean z8 = c3Bx2.A04;
                                        arrayListA0t3.add(new C70003Ip(interfaceC88754BtA0J, interfaceC88754BtA01, i13, i11, iA01, i14, iKeyAt, z7, zA1Z, z8, !z6));
                                        if (z6) {
                                            i11 = i15;
                                        } else if (z7) {
                                            hashSetA0x2.add(numValueOf);
                                            if (i11 >= i15) {
                                                i11 = i15;
                                            }
                                            if (i13 != 4620 && i13 != 4623 && i11 < i10) {
                                                i10 = i11;
                                            }
                                            z4 = true;
                                        } else {
                                            i11 = i15;
                                            if (z8) {
                                                if (iKeyAt < 0 || iKeyAt >= this.A0W.length()) {
                                                    C18960nH.A0O("MobileConfigFactoryImpl", "Cannot refresh config index(%d) from config caches", Integer.valueOf(iKeyAt));
                                                } else {
                                                    synchronized (this) {
                                                        try {
                                                            this.A0W.set(iKeyAt, null);
                                                            this.A0V.set(iKeyAt, null);
                                                        } finally {
                                                        }
                                                    }
                                                }
                                                hashSetA0x3.add(numValueOf);
                                            } else {
                                                continue;
                                            }
                                        }
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                c70003Ip = new C70003Ip(null, interfaceC88754BtA01, i13, c3Bx2.A01, 0, i14, iKeyAt, c3Bx2.A05, zA1Z, c3Bx2.A04, false);
                            }
                            arrayListA0t3.add(c70003Ip);
                        }
                    }
                    if (hashSetA0x2.size() > 0) {
                        z4 = true;
                    }
                    Iterator it = hashSetA0x2.iterator();
                    boolean z9 = false;
                    while (it.hasNext()) {
                        int iA08 = C18P.A08(it);
                        if (iA08 != 4620 && iA08 != 4623) {
                            z9 = true;
                        }
                    }
                    if (i10 == Integer.MAX_VALUE) {
                        i10 = 0;
                    }
                    if (i11 == Integer.MAX_VALUE) {
                        i11 = 0;
                    }
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    Iterator it2 = hashSetA0x2.iterator();
                    int i16 = 0;
                    int i17 = 0;
                    while (it2.hasNext()) {
                        sbA0k.append(String.valueOf(((Integer) it2.next()).intValue()));
                        if (i17 < hashSetA0x2.size() - 1) {
                            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                        i17++;
                    }
                    String string = sbA0k.toString();
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    Iterator it3 = hashSetA0x3.iterator();
                    while (it3.hasNext()) {
                        sbA0k2.append(String.valueOf(((Integer) it3.next()).intValue()));
                        if (i16 < hashSetA0x3.size() - 1) {
                            sbA0k2.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                        }
                        i16++;
                    }
                    String string2 = sbA0k2.toString();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C3HX c3hx = (C3HX) C273418w.A0D(c1d4.A00);
                    boolean z10 = true;
                    if (!z9) {
                        z = Math.random() <= 0.01d;
                    }
                    if (string2 == null || string2.equals("")) {
                        z10 = false;
                    }
                    if (z9 || z || z10) {
                        synchronized (c3hx.A01) {
                            try {
                                C34I c34i = (C34I) c3hx;
                                C63082tI c63082tIA05 = ((C1MV) C273418w.A0D(c34i.A01)).A05(c34i.A00);
                                C24750yX.A0C(c63082tIA05);
                                C3LT c3lt = (C3LT) C273418w.A0D(((C3HX) c34i).A00);
                                long jA09 = ((C1GO) C273418w.A0D(c34i.A02)).A09();
                                Long lValueOf = Long.valueOf(jA09);
                                C24750yX.A0G(c3lt, 3);
                                if (c63082tIA05.A0F()) {
                                    c63082tIA05.A0D("relogin_enabled", "No");
                                    c63082tIA05.A0C("restart_delay", Integer.valueOf(i10));
                                    c63082tIA05.A0C("restart_delay_including_shadow", Integer.valueOf(i11));
                                    c63082tIA05.A0D("configs_causing_restart", string);
                                    c63082tIA05.A0D("configs_force_refreshed", string2);
                                    c63082tIA05.A0D("restart_needed", z9 ? "Yes" : "No");
                                    c63082tIA05.A0D("restart_needed_including_shadow", z4 ? "Yes" : "No");
                                    c63082tIA05.A0D("shadowing", z5 ? "Yes" : "No");
                                    c63082tIA05.A0D("is_background", C19510oB.A09() ? "No" : "Yes");
                                    c63082tIA05.A0D("handler_language", "Java");
                                    if (lValueOf != null) {
                                        c63082tIA05.A0C("time_since_launch", Double.valueOf(jA09 / 1000.0d));
                                    }
                                    c63082tIA05.A0C("time_since_foreground", Double.valueOf((C19510oB.A04 == null ? 0L : C19510oB.A04.A02.A00()) / 1000.0d));
                                    if (Math.random() <= 0.05d) {
                                        try {
                                            C06T c06tA02 = C3MX.A06.A02();
                                            C06T c06tA0D = c06tA02.A0D("configs");
                                            Iterator it4 = arrayListA0t3.iterator();
                                            while (it4.hasNext()) {
                                                C70003Ip c70003Ip2 = (C70003Ip) it4.next();
                                                List listA01 = c3lt.A01(c70003Ip2.A03);
                                                c70003Ip2.A01 = C3MX.A01(new C3SS(c70003Ip2.A08), listA01, true);
                                                InterfaceC88754Bt interfaceC88754Bt = c70003Ip2.A07;
                                                c70003Ip2.A00 = interfaceC88754Bt != null ? C3MX.A01(new C3SS(interfaceC88754Bt), listA01, true) : "";
                                                C06T c06tA0D2 = c06tA0D.A0D(String.valueOf(c70003Ip2.A04));
                                                C06T.A00(c06tA0D2, Boolean.valueOf(c70003Ip2.A0C), "restart");
                                                C06T.A00(c06tA0D2, Integer.valueOf(c70003Ip2.A05), "delay_restart");
                                                C06T.A00(c06tA0D2, Boolean.valueOf(c70003Ip2.A0A), "force_refresh");
                                                C06T.A00(c06tA0D2, Integer.valueOf(c70003Ip2.A02), "cached_version");
                                                C06T.A00(c06tA0D2, Integer.valueOf(c70003Ip2.A06), "latest_version");
                                                C06T.A00(c06tA0D2, Boolean.valueOf(c70003Ip2.A0B), "param_values_changed");
                                                C06T.A00(c06tA0D2, Boolean.valueOf(c70003Ip2.A09), "exists_in_cache");
                                                C06T.A00(c06tA0D2, c70003Ip2.A01, "latest_values");
                                                C06T.A00(c06tA0D2, c70003Ip2.A00, "cached_values");
                                            }
                                            strA0G = C18Q.A0G(c06tA02);
                                        } catch (IOException e) {
                                            C18960nH.A0H("MobileConfigDebugUtil", "Failed to generate ep per config JSON", e);
                                            strA0G = "Unknown";
                                        }
                                    } else {
                                        strA0G = "";
                                    }
                                    c63082tIA05.A0D("debug_string", strA0G);
                                    c63082tIA05.A09();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z9) {
                            final C94884cN c94884cN = (C94884cN) C273418w.A0D(c1d4.A02);
                            synchronized (c94884cN.A04) {
                                boolean z11 = true;
                                c94884cN.A02 = true;
                                c94884cN.A01 = string;
                                C273418w.A0G(c94884cN.A03);
                                boolean zA09 = C19510oB.A09();
                                if (i10 == 0 || !zA09) {
                                    c94884cN.A00 = System.currentTimeMillis();
                                    C94884cN.A00(c94884cN, AbstractC10760Rg.A0Z("Emergency Push resets app immediately in ", zA09 ? "foreground" : "background"));
                                    return z4;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis() + (i10 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                if (jCurrentTimeMillis < c94884cN.A00) {
                                    c94884cN.A00 = jCurrentTimeMillis;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    AbstractC272018e.A05(68925);
                                    ((AnonymousClass451) C272118f.A01(16965)).schedule(new Runnable() { // from class: X.3Wy
                                        public static final String __redex_internal_original_name = "MobileConfigEmergencyPushResetHandlerImpl$scheduleRestart$2";

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C94884cN.A00(c94884cN, "Delayed Foreground Emergency Push Restart");
                                        }
                                    }, TimeUnit.SECONDS, i10);
                                    return z4;
                                }
                            }
                        }
                    }
                    return z4;
                } catch (Exception e2) {
                    ((C1072952e) C273418w.A0D(c1d4.A01)).A00(13644459, "MobileConfigEmergencyPush", AnonymousClass001.A0Z(e2, " | ", AnonymousClass001.A0n("Exception thrown in onEpConfigChanged")));
                    throw e2;
                }
            }
        }
        return false;
    }

    @Override // com.facebook.mobileconfig.MobileConfigCxxChangeListener
    public /* synthetic */ void onConfigChanged(String[] strArr, String str) {
        onConfigChanged(strArr);
    }
}
