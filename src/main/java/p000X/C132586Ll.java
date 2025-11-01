package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.6Ll */
/* loaded from: classes4.dex */
public final class C132586Ll extends C7AQ implements InterfaceC165147nR {
    public static final C132586Ll $redex_init_class = null;
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04 = 0;
    public int A05;
    public long A06;
    public long A07;
    public Surface A08;
    public C6MT A09;
    public C132756Mc A0A;
    public C132526Lf A0B;
    public C132526Lf A0C;
    public C132686Lv A0D;
    public C6MG A0E;
    public C6P2 A0F;
    public C132716Ly A0G;
    public InterfaceC161787hg A0H;
    public Object A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public int A0Q;
    public C132346Kn A0R;
    public C132526Lf A0S;
    public C6KV A0T;
    public C6MU A0U;
    public C132556Li A0V;
    public C116795eF A0W;
    public InterfaceC161827hk A0X;
    public ImmutableSet A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public final Looper A0e;
    public final C132686Lv A0f;
    public final C6LS A0g;
    public final InterfaceC111315Jt A0h;
    public final InterfaceC165097nK A0i;
    public final C6LQ A0j;
    public final C6ML A0k;
    public final InterfaceC161167gg A0l;
    public final C6M7 A0m;
    public final C6MN A0n;
    public final InterfaceC165137nQ A0o;
    public final C132666Lt A0p;
    public final List A0q;
    public final CopyOnWriteArraySet A0r;
    public final boolean A0s;
    public final boolean A0t;
    public final boolean A0u;
    public final boolean A0v;
    public final long A0w;
    public final Context A0x;
    public final InterfaceC165017nC A0y;
    public final C6JR A0z;
    public final C6MJ A10;
    public final TextureViewSurfaceTextureListenerC132596Lm A11;
    public final C132606Ln A12;
    public final C6MP A13;
    public final C6MR A14;
    public final C6LL A15;
    public final C7B9 A16;
    public final C5Jz A17;
    public final boolean A18;
    public final boolean A19;
    public final boolean A1A;
    public final boolean A1B;
    public final InterfaceC56110RwA[] A1C;

    static {
        C115885cg.A00("goog.exo.exoplayer");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02d9 A[Catch: all -> 0x061e, TryCatch #4 {all -> 0x061e, blocks: (B:142:0x0019, B:143:0x0138, B:145:0x0141, B:148:0x01fa, B:151:0x022f, B:152:0x023d, B:159:0x02b0, B:160:0x02bd, B:161:0x02c1, B:163:0x02d9, B:165:0x02e4, B:168:0x0300, B:170:0x0316, B:172:0x0320, B:173:0x0322, B:176:0x0343, B:179:0x035e, B:181:0x03a7, B:183:0x03b1, B:185:0x03b7, B:186:0x03bc, B:189:0x03d7, B:205:0x041a, B:206:0x041b, B:260:0x061d, B:207:0x0421, B:209:0x0453, B:210:0x0455, B:212:0x045f, B:213:0x0461, B:234:0x0503, B:236:0x050e, B:237:0x0510, B:239:0x051d, B:240:0x051f, B:241:0x0543, B:249:0x056f, B:250:0x0572, B:252:0x05c2, B:253:0x05da, B:243:0x0545, B:244:0x054d, B:214:0x0469, B:215:0x048a, B:218:0x049f, B:219:0x04b4, B:221:0x04bb, B:217:0x0490, B:223:0x04c5, B:259:0x0616, B:164:0x02df, B:155:0x028f, B:157:0x0293, B:158:0x029a), top: B:272:0x0019, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02df A[Catch: all -> 0x061e, TryCatch #4 {all -> 0x061e, blocks: (B:142:0x0019, B:143:0x0138, B:145:0x0141, B:148:0x01fa, B:151:0x022f, B:152:0x023d, B:159:0x02b0, B:160:0x02bd, B:161:0x02c1, B:163:0x02d9, B:165:0x02e4, B:168:0x0300, B:170:0x0316, B:172:0x0320, B:173:0x0322, B:176:0x0343, B:179:0x035e, B:181:0x03a7, B:183:0x03b1, B:185:0x03b7, B:186:0x03bc, B:189:0x03d7, B:205:0x041a, B:206:0x041b, B:260:0x061d, B:207:0x0421, B:209:0x0453, B:210:0x0455, B:212:0x045f, B:213:0x0461, B:234:0x0503, B:236:0x050e, B:237:0x0510, B:239:0x051d, B:240:0x051f, B:241:0x0543, B:249:0x056f, B:250:0x0572, B:252:0x05c2, B:253:0x05da, B:243:0x0545, B:244:0x054d, B:214:0x0469, B:215:0x048a, B:218:0x049f, B:219:0x04b4, B:221:0x04bb, B:217:0x0490, B:223:0x04c5, B:259:0x0616, B:164:0x02df, B:155:0x028f, B:157:0x0293, B:158:0x029a), top: B:272:0x0019, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0316 A[Catch: all -> 0x061e, TryCatch #4 {all -> 0x061e, blocks: (B:142:0x0019, B:143:0x0138, B:145:0x0141, B:148:0x01fa, B:151:0x022f, B:152:0x023d, B:159:0x02b0, B:160:0x02bd, B:161:0x02c1, B:163:0x02d9, B:165:0x02e4, B:168:0x0300, B:170:0x0316, B:172:0x0320, B:173:0x0322, B:176:0x0343, B:179:0x035e, B:181:0x03a7, B:183:0x03b1, B:185:0x03b7, B:186:0x03bc, B:189:0x03d7, B:205:0x041a, B:206:0x041b, B:260:0x061d, B:207:0x0421, B:209:0x0453, B:210:0x0455, B:212:0x045f, B:213:0x0461, B:234:0x0503, B:236:0x050e, B:237:0x0510, B:239:0x051d, B:240:0x051f, B:241:0x0543, B:249:0x056f, B:250:0x0572, B:252:0x05c2, B:253:0x05da, B:243:0x0545, B:244:0x054d, B:214:0x0469, B:215:0x048a, B:218:0x049f, B:219:0x04b4, B:221:0x04bb, B:217:0x0490, B:223:0x04c5, B:259:0x0616, B:164:0x02df, B:155:0x028f, B:157:0x0293, B:158:0x029a), top: B:272:0x0019, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0616 A[Catch: all -> 0x061e, TRY_ENTER, TryCatch #4 {all -> 0x061e, blocks: (B:142:0x0019, B:143:0x0138, B:145:0x0141, B:148:0x01fa, B:151:0x022f, B:152:0x023d, B:159:0x02b0, B:160:0x02bd, B:161:0x02c1, B:163:0x02d9, B:165:0x02e4, B:168:0x0300, B:170:0x0316, B:172:0x0320, B:173:0x0322, B:176:0x0343, B:179:0x035e, B:181:0x03a7, B:183:0x03b1, B:185:0x03b7, B:186:0x03bc, B:189:0x03d7, B:205:0x041a, B:206:0x041b, B:260:0x061d, B:207:0x0421, B:209:0x0453, B:210:0x0455, B:212:0x045f, B:213:0x0461, B:234:0x0503, B:236:0x050e, B:237:0x0510, B:239:0x051d, B:240:0x051f, B:241:0x0543, B:249:0x056f, B:250:0x0572, B:252:0x05c2, B:253:0x05da, B:243:0x0545, B:244:0x054d, B:214:0x0469, B:215:0x048a, B:218:0x049f, B:219:0x04b4, B:221:0x04bb, B:217:0x0490, B:223:0x04c5, B:259:0x0616, B:164:0x02df, B:155:0x028f, B:157:0x0293, B:158:0x029a), top: B:272:0x0019, inners: #2, #3 }] */
    /* JADX WARN: Type inference failed for: r4v22, types: [X.6MP] */
    /* JADX WARN: Type inference failed for: r4v23, types: [X.6ML] */
    /* JADX WARN: Type inference failed for: r57v0, types: [X.6Ll, X.7nC, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.6MN] */
    /* JADX WARN: Type inference failed for: r62v0, types: [X.5Jt, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C132586Ll(Context context, Looper looper, Looper looper2, C132346Kn c132346Kn, InterfaceC111315Jt interfaceC111315Jt, InterfaceC132566Lj interfaceC132566Lj, C132556Li c132556Li, C116795eF c116795eF, Function function, Supplier supplier, Supplier supplier2, Supplier supplier3, Supplier supplier4, Supplier supplier5, String str, int i, int i2, long j, boolean z, boolean z2, boolean z3) {
        Looper looper3;
        Looper looper4;
        Object obj;
        C158287ba c158287ba;
        int streamMaxVolume;
        C158297bb c158297bb;
        int i3;
        C21098A8f c21098A8f;
        boolean zEquals;
        AudioManager audioManager;
        C6JR c6jr = new C6JR();
        this.A0z = c6jr;
        try {
            AbstractC116545dq.A02(AbstractC10760Rg.A15("Init ", Integer.toHexString(System.identityHashCode(this)), " [", "ExoPlayerLib/2.8.1", "] [", Util.A02, "]"));
            Context applicationContext = context.getApplicationContext();
            this.A0x = applicationContext;
            InterfaceC165137nQ interfaceC165137nQ = (InterfaceC165137nQ) function.apply(interfaceC111315Jt);
            this.A0o = interfaceC165137nQ;
            this.A0R = c132346Kn;
            this.A0Q = 1;
            this.A0P = i2;
            this.A0L = false;
            this.A0w = 2000L;
            TextureViewSurfaceTextureListenerC132596Lm textureViewSurfaceTextureListenerC132596Lm = new TextureViewSurfaceTextureListenerC132596Lm(this);
            this.A11 = textureViewSurfaceTextureListenerC132596Lm;
            final C132606Ln c132606Ln = new C132606Ln();
            this.A12 = c132606Ln;
            Handler handler = new Handler(looper);
            InterfaceC56110RwA[] interfaceC56110RwAArrALb = ((InterfaceC55598RlL) supplier4.get()).ALb(handler, textureViewSurfaceTextureListenerC132596Lm);
            this.A1C = interfaceC56110RwAArrALb;
            int length = interfaceC56110RwAArrALb.length;
            C7B9 c7b9 = (C7B9) supplier5.get();
            this.A16 = c7b9;
            this.A15 = (C6LL) supplier3.get();
            C5Jz c5Jz = (C5Jz) supplier.get();
            this.A17 = c5Jz;
            this.A1B = z3;
            this.A0W = c116795eF;
            this.A0V = c132556Li;
            this.A0e = looper;
            this.A0h = interfaceC111315Jt;
            this.A0y = this;
            this.A0j = new C6LQ(looper, interfaceC111315Jt, new InterfaceC161717hZ() { // from class: X.6Lo
                @Override // p000X.InterfaceC161717hZ
                public final void BUm(C132696Lw c132696Lw, Object obj2) {
                    C132586Ll c132586Ll = C132586Ll.$redex_init_class;
                }
            });
            this.A0r = new CopyOnWriteArraySet();
            this.A0q = new ArrayList();
            this.A0H = new C132626Lp(new Random(), new int[0]);
            C132666Lt c132666Lt = new C132666Lt(C132656Ls.A01, null, new C132636Lq[length], new InterfaceC132646Lr[length]);
            this.A0p = c132666Lt;
            this.A0g = new C6LS();
            C132676Lu c132676Lu = new C132676Lu();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            int i4 = 0;
            do {
                c132676Lu.A01(iArr[i4]);
                i4++;
            } while (i4 < 21);
            c132676Lu.A01(29);
            C132686Lv c132686Lv = C132686Lv.A01;
            C132686Lv c132686Lv2 = new C132686Lv(c132676Lu.A00());
            this.A0f = c132686Lv2;
            C132676Lu c132676Lu2 = new C132676Lu();
            c132676Lu2.A02(c132686Lv2.A00);
            c132676Lu2.A01(4);
            c132676Lu2.A01(10);
            this.A0D = new C132686Lv(c132676Lu2.A00());
            this.A0i = interfaceC111315Jt.AKX(null, looper);
            C132706Lx c132706Lx = new C132706Lx(this);
            this.A0l = c132706Lx;
            this.A0G = C132716Ly.A00(c132666Lt);
            interfaceC165137nQ.D34(looper, this);
            C6M5 c6m5 = new C6M5(str);
            InterfaceC164887mv interfaceC164887mv = (InterfaceC164887mv) supplier2.get();
            int i5 = this.A0O;
            C116795eF c116795eF2 = this.A0W;
            final C6M7 c6m7 = new C6M7();
            c6m7.A0h = C0RG.A00;
            c6m7.A07 = -9223372036854775807L;
            c6m7.A08 = 1000000000000L;
            c6m7.A06 = -1L;
            c6m7.A0c = interfaceC165137nQ;
            c6m7.A0Q = c132706Lx;
            c6m7.A1H = interfaceC56110RwAArrALb;
            c6m7.A0e = c7b9;
            c6m7.A0f = c132666Lt;
            c6m7.A0U = interfaceC164887mv;
            c6m7.A0g = c5Jz;
            c6m7.A04 = i5;
            c6m7.A1G = false;
            c6m7.A0a = c116795eF2;
            c6m7.A0T = interfaceC132566Lj;
            c6m7.A0B = 500L;
            c6m7.A17 = false;
            c6m7.A0p = z;
            int iA00 = AbstractC116625dy.A00(EnumC116635dz.A02);
            c6m7.A00 = iA00 <= 0 ? 10 : iA00;
            c6m7.A0J = interfaceC111315Jt;
            c6m7.A0d = c6m5;
            c6m7.A0A = -9223372036854775807L;
            c6m7.A09 = -9223372036854775807L;
            c6m7.A05 = interfaceC164887mv.Aan(c6m5);
            c6m7.A1B = interfaceC164887mv.Csf(c6m5);
            C132716Ly c132716LyA00 = C132716Ly.A00(c132666Lt);
            c6m7.A0X = c132716LyA00;
            C6M8 c6m8 = new C6M8();
            c6m8.A03 = c132716LyA00;
            c6m7.A0P = c6m8;
            InterfaceC55898Rs0[] interfaceC55898Rs0Arr = new InterfaceC55898Rs0[length];
            c6m7.A1I = interfaceC55898Rs0Arr;
            c6m7.A1J = new boolean[length];
            for (int i6 = 0; i6 < length; i6++) {
                InterfaceC56110RwA interfaceC56110RwA = interfaceC56110RwAArrALb[i6];
                interfaceC56110RwA.BTW(interfaceC111315Jt, c6m5, i6);
                interfaceC55898Rs0Arr[i6] = interfaceC56110RwA.Ae0();
            }
            c6m7.A0M = new C6M9(interfaceC111315Jt, c6m7);
            c6m7.A0i = new ArrayList();
            c6m7.A0j = Collections.newSetFromMap(new IdentityHashMap());
            c6m7.A0I = new C6LW();
            c6m7.A0H = new C6LS();
            c7b9.A00 = c6m7;
            c7b9.A01 = c5Jz;
            c6m7.A0l = true;
            C6LR c6lrAKX = interfaceC111315Jt.AKX(null, looper);
            c6m7.A0K = c6lrAKX;
            c6m7.A0V = new C6MB(c6lrAKX, interfaceC165137nQ);
            c6m7.A0W = new C6MC(c6lrAKX, c6m7, interfaceC165137nQ, c6m5);
            boolean zA02 = AbstractC116625dy.A02(EnumC116615dx.A15);
            c6m7.A0x = zA02;
            if (zA02) {
                c6m7.A0F = null;
                C7ZO c7zo = new C7ZO();
                c6m7.A0Y = c7zo;
                looper3 = c7zo.A00();
            } else {
                c6m7.A0Y = null;
                if (looper2 != null) {
                    c6m7.A0F = null;
                    looper4 = looper2;
                    c6m7.A0G = looper4;
                    C6LR c6lrAKX2 = interfaceC111315Jt.AKX(c6m7, looper4);
                    c6m7.A0L = c6lrAKX2;
                    c6lrAKX2.Bmz(new InterfaceC161827hk() { // from class: X.R0L
                        @Override // p000X.InterfaceC161827hk
                        public final void Cda(MediaFormat mediaFormat, C132756Mc c132756Mc, long j2, long j3) {
                            C6M7 c6m72 = c6m7;
                            c132606Ln.Cda(mediaFormat, c132756Mc, j2, j3);
                            c6m72.Cda(mediaFormat, c132756Mc, j2, j3);
                        }
                    }, 31).A01();
                    c6m7.A0b = !z2 ? new C6MD(interfaceC111315Jt) : new C6MA(interfaceC111315Jt);
                    c6m7.A0m = AbstractC116625dy.A02(EnumC116615dx.A0D);
                    c6m7.A0y = AbstractC116625dy.A02(EnumC116615dx.A16);
                    c6m7.A11 = j > 0;
                    c6m7.A0E = j;
                    c6m7.A0t = AbstractC116625dy.A02(EnumC116615dx.A1O);
                    obj = AbstractC116625dy.A01.get(EnumC116645e0.A02);
                    if (obj != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    long jLongValue = ((Number) obj).longValue();
                    if (jLongValue > -1) {
                        c6m7.A08 = jLongValue;
                    }
                    c6m7.A0r = AbstractC116625dy.A02(EnumC116615dx.A0d);
                    c6m7.A02 = i;
                    AbstractC116625dy.A02(EnumC116615dx.A04);
                    EnumC116615dx enumC116615dx = EnumC116615dx.A0L;
                    c6m7.A0q = AbstractC116625dy.A02(enumC116615dx);
                    c6m7.A14 = interfaceC132566Lj != InterfaceC132566Lj.A00;
                    c6m7.A0k = AbstractC116625dy.A02(EnumC116615dx.A03);
                    EnumC116615dx enumC116615dx2 = EnumC116615dx.A0H;
                    c6m7.A0o = AbstractC116625dy.A02(enumC116615dx2);
                    c6m7.A0w = AbstractC116625dy.A00(EnumC116635dz.A03) < 0;
                    c6m7.A1E = AbstractC116625dy.A02(EnumC116615dx.A1o);
                    c6m7.A0n = AbstractC116625dy.A02(EnumC116615dx.A0G);
                    c6m7.A13 = AbstractC116625dy.A02(EnumC116615dx.A0c);
                    c6m7.A12 = AbstractC116625dy.A02(EnumC116615dx.A0b);
                    c6m7.A0z = AbstractC116625dy.A02(EnumC116615dx.A1I);
                    c6m7.A0s = AbstractC116625dy.A02(EnumC116615dx.A0g);
                    AbstractC116625dy.A02(EnumC116615dx.A1C);
                    c6m7.A0v = AbstractC116625dy.A02(EnumC116615dx.A14);
                    c6m7.A0u = AbstractC116625dy.A02(EnumC116615dx.A0l);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0m = c6m7;
                    if (!AbstractC116625dy.A02(EnumC116615dx.A0I) && Build.VERSION.SDK_INT >= 31) {
                        C6ME.A00(applicationContext, this, c6m5);
                    }
                    this.A00 = 1.0f;
                    this.A0O = 0;
                    C132526Lf c132526Lf = C132526Lf.A0Y;
                    this.A0B = c132526Lf;
                    this.A0S = c132526Lf;
                    this.A0C = c132526Lf;
                    this.A01 = -1;
                    boolean zA022 = AbstractC116625dy.A02(EnumC116615dx.A0A);
                    if (!zA022) {
                        synchronized (QBI.class) {
                            try {
                                final Context applicationContext2 = applicationContext.getApplicationContext();
                                if (null != applicationContext2) {
                                    QBI.A00 = null;
                                }
                                audioManager = QBI.A00;
                                if (audioManager == null) {
                                    Looper looperMyLooper = Looper.myLooper();
                                    if (looperMyLooper == null || looperMyLooper == Looper.getMainLooper()) {
                                        audioManager = (AudioManager) applicationContext2.getSystemService("audio");
                                        QBI.A00 = audioManager;
                                    } else {
                                        final C6JR c6jr2 = new C6JR();
                                        C6N6.A00().execute(new Runnable() { // from class: X.RPM
                                            public static final String __redex_internal_original_name = "AudioManagerCompat$$ExternalSyntheticLambda0";

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                Context context2 = applicationContext2;
                                                C6JR c6jr3 = c6jr2;
                                                QBI.A00 = (AudioManager) context2.getSystemService("audio");
                                                c6jr3.A03();
                                            }
                                        });
                                        c6jr2.A01();
                                        audioManager = QBI.A00;
                                    }
                                    AbstractC116205dI.A01(audioManager);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        this.A0N = audioManager.generateAudioSessionId();
                    }
                    this.A0E = C6MG.A01;
                    this.A0M = true;
                    A6F(interfaceC165137nQ);
                    c5Jz.addEventListener(new Handler(looper), interfaceC165137nQ);
                    this.A0r.add(textureViewSurfaceTextureListenerC132596Lm);
                    C6MJ c6mj = new C6MJ(context, handler, textureViewSurfaceTextureListenerC132596Lm);
                    this.A10 = c6mj;
                    c6mj.A00(false);
                    if (AbstractC116625dy.A02(EnumC116615dx.A0N)) {
                        c158287ba = C6ML.A00;
                    } else {
                        C158287ba c158287ba2 = new C158287ba();
                        c158287ba2.A00 = 1.0f;
                        Object systemService = context.getApplicationContext().getSystemService("audio");
                        AbstractC116205dI.A01(systemService);
                        c158287ba2.A02 = (AudioManager) systemService;
                        c158287ba2.A04 = textureViewSurfaceTextureListenerC132596Lm;
                        c158287ba2.A03 = new Qpe(handler, c158287ba2);
                        c158287ba2.A01 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c158287ba = c158287ba2;
                    }
                    this.A0k = c158287ba;
                    if (AbstractC116625dy.A02(EnumC116615dx.A1G)) {
                        c158297bb = C6MN.A00;
                    } else {
                        C158297bb c158297bb2 = new C158297bb();
                        Context applicationContext3 = context.getApplicationContext();
                        c158297bb2.A02 = applicationContext3;
                        c158297bb2.A04 = handler;
                        c158297bb2.A05 = textureViewSurfaceTextureListenerC132596Lm;
                        Object systemService2 = applicationContext3.getSystemService("audio");
                        AbstractC116205dI.A02(systemService2);
                        AudioManager audioManager2 = (AudioManager) systemService2;
                        c158297bb2.A03 = audioManager2;
                        c158297bb2.A00 = 3;
                        try {
                            streamMaxVolume = audioManager2.getStreamVolume(3);
                        } catch (RuntimeException e) {
                            AbstractC116545dq.A06("StreamVolumeManager", AbstractC10760Rg.A0V("Could not retrieve stream volume for stream type ", 3), e);
                            streamMaxVolume = audioManager2.getStreamMaxVolume(3);
                        }
                        c158297bb2.A01 = streamMaxVolume;
                        c158297bb2.A07 = audioManager2.isStreamMute(3);
                        Oqs oqs = new Oqs(c158297bb2);
                        try {
                            applicationContext3.registerReceiver(oqs, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
                            c158297bb2.A06 = oqs;
                        } catch (RuntimeException e2) {
                            AbstractC116545dq.A06("StreamVolumeManager", "Error registering stream volume receiver", e2);
                        }
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c158297bb = c158297bb2;
                    }
                    this.A0n = c158297bb;
                    switch (this.A0R.A01) {
                        case 2:
                            i3 = 0;
                            break;
                        case 3:
                            i3 = 8;
                            break;
                        case 4:
                            i3 = 4;
                            break;
                        case 5:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            i3 = 5;
                            break;
                        case 6:
                            i3 = 2;
                            break;
                        case 11:
                            i3 = 10;
                            break;
                        case 12:
                        default:
                            i3 = 3;
                            break;
                        case 13:
                            i3 = 1;
                            break;
                    }
                    c158297bb.D4w(i3);
                    if (AbstractC116625dy.A02(EnumC116615dx.A1L)) {
                        c21098A8f = C6MP.A00;
                    } else {
                        C21098A8f c21098A8f2 = new C21098A8f();
                        c21098A8f2.A01 = (PowerManager) context.getApplicationContext().getSystemService("power");
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c21098A8f = c21098A8f2;
                    }
                    this.A13 = c21098A8f;
                    c21098A8f.setEnabled(false);
                    C6MR c133036Ne = AbstractC116625dy.A02(EnumC116615dx.A1N) ? C6MR.A00 : new C133036Ne(context);
                    this.A14 = c133036Ne;
                    c133036Ne.setEnabled(false);
                    C6MN c6mn = this.A0n;
                    this.A09 = new C6MT(c6mn.Ay7(), c6mn.B0W());
                    this.A0T = C6KV.A03;
                    this.A0U = C6MU.A02;
                    C132346Kn c132346Kn2 = this.A0R;
                    C6LD c6ld = (C6LD) c7b9;
                    synchronized (c6ld.A05) {
                        try {
                            zEquals = c6ld.A00.equals(c132346Kn2);
                            c6ld.A00 = c132346Kn2;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (!zEquals) {
                        C6LD.A03(c6ld);
                    }
                    this.A19 = AbstractC116625dy.A02(EnumC116615dx.A1J);
                    this.A0v = AbstractC116625dy.A02(EnumC116615dx.A1B);
                    this.A0u = AbstractC116625dy.A02(EnumC116615dx.A1A);
                    AbstractC116625dy.A02(enumC116615dx);
                    this.A0Z = AbstractC116625dy.A02(EnumC116615dx.A1l);
                    AbstractC116625dy.A02(EnumC116615dx.A1S);
                    this.A0d = AbstractC116625dy.A02(EnumC116615dx.A1r);
                    this.A0s = AbstractC116625dy.A02(EnumC116615dx.A07);
                    this.A18 = AbstractC116625dy.A02(enumC116615dx2);
                    this.A0t = AbstractC116625dy.A02(EnumC116615dx.A0B);
                    this.A1A = AbstractC116625dy.A02(EnumC116615dx.A1j);
                    if (!zA022) {
                        A0J(this, Integer.valueOf(this.A0N), 1, 10);
                        A0J(this, Integer.valueOf(this.A0N), 2, 10);
                    }
                    A0J(this, this.A0R, 1, 3);
                    A0J(this, Integer.valueOf(this.A0Q), 2, 4);
                    A0J(this, Integer.valueOf(this.A0P), 2, 5);
                    A0J(this, Boolean.valueOf(this.A0L), 1, 9);
                    A0J(this, c132606Ln, 6, 8);
                    c6jr.A03();
                    return;
                }
                HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                AbstractC11190Tg.A00(handlerThread);
                c6m7.A0F = handlerThread;
                handlerThread.start();
                looper3 = handlerThread.getLooper();
            }
            looper4 = looper3;
            c6m7.A0G = looper4;
            C6LR c6lrAKX22 = interfaceC111315Jt.AKX(c6m7, looper4);
            c6m7.A0L = c6lrAKX22;
            c6lrAKX22.Bmz(new InterfaceC161827hk() { // from class: X.R0L
                @Override // p000X.InterfaceC161827hk
                public final void Cda(MediaFormat mediaFormat, C132756Mc c132756Mc, long j2, long j3) {
                    C6M7 c6m72 = c6m7;
                    c132606Ln.Cda(mediaFormat, c132756Mc, j2, j3);
                    c6m72.Cda(mediaFormat, c132756Mc, j2, j3);
                }
            }, 31).A01();
            c6m7.A0b = !z2 ? new C6MD(interfaceC111315Jt) : new C6MA(interfaceC111315Jt);
            c6m7.A0m = AbstractC116625dy.A02(EnumC116615dx.A0D);
            c6m7.A0y = AbstractC116625dy.A02(EnumC116615dx.A16);
            c6m7.A11 = j > 0;
            c6m7.A0E = j;
            c6m7.A0t = AbstractC116625dy.A02(EnumC116615dx.A1O);
            obj = AbstractC116625dy.A01.get(EnumC116645e0.A02);
            if (obj != null) {
            }
        } catch (Throwable th3) {
            this.A0z.A03();
            throw th3;
        }
    }

    private int A00() {
        C132716Ly c132716Ly = this.A0G;
        Timeline timeline = c132716Ly.A05;
        if (timeline.A0D()) {
            return this.A01;
        }
        return timeline.A0B(this.A0g, c132716Ly.A08.A04).A00;
    }

    public static long A01(C132586Ll c132586Ll, C132716Ly c132716Ly) {
        Timeline timeline = c132716Ly.A05;
        if (timeline.A0D()) {
            return Util.A0B(c132586Ll.A07);
        }
        C132726Lz c132726Lz = c132716Ly.A08;
        boolean zA00 = c132726Lz.A00();
        long j = c132716Ly.A0I;
        if (zA00) {
            return j;
        }
        Object obj = c132726Lz.A04;
        C6LS c6ls = c132586Ll.A0g;
        timeline.A0B(c6ls, obj);
        return j + c6ls.A02;
    }

    public static long A02(C132716Ly c132716Ly) {
        C6LW c6lw = new C6LW();
        C6LS c6ls = new C6LS();
        Timeline timeline = c132716Ly.A05;
        timeline.A0B(c6ls, c132716Ly.A08.A04);
        long j = c132716Ly.A03;
        return j == -9223372036854775807L ? AbstractC93744aC.A0B(c6lw, timeline, c6ls.A00).A02 : c6ls.A02 + j;
    }

    private Pair A03(Timeline timeline, Timeline timeline2) {
        long jAgL = AgL();
        int iA00 = -1;
        if (timeline.A0D()) {
            iA00 = A00();
        } else {
            if (!timeline2.A0D()) {
                int iAhj = Ahj();
                C6LW c6lw = super.A00;
                C6LS c6ls = this.A0g;
                Pair pairA09 = timeline.A09(c6ls, c6lw, iAhj, Util.A0B(jAgL));
                Object obj = pairA09.first;
                if (timeline2.A06(obj) != -1) {
                    return pairA09;
                }
                Object objA07 = C6M7.A07(c6ls, c6lw, timeline, timeline2, obj, this.A0O, false);
                if (objA07 == null) {
                    return A04(timeline2, this, -1, -9223372036854775807L);
                }
                timeline2.A0B(c6ls, objA07);
                int i = c6ls.A00;
                return A04(timeline2, this, i, Util.A0C(AbstractC93744aC.A0B(c6lw, timeline2, i).A02));
            }
            jAgL = -9223372036854775807L;
        }
        return A04(timeline2, this, iA00, jAgL);
    }

    public static Pair A04(Timeline timeline, C132586Ll c132586Ll, int i, long j) {
        int iA07 = i;
        if (!timeline.A0D()) {
            if (i == -1 || i >= timeline.A02()) {
                iA07 = timeline.A07(false);
                j = Util.A0C(timeline.A0F(((C7AQ) c132586Ll).A00, iA07, 0L).A02);
            }
            return timeline.A09(c132586Ll.A0g, ((C7AQ) c132586Ll).A00, iA07, Util.A0B(j));
        }
        c132586Ll.A01 = i;
        c132586Ll.A07 = j == -9223372036854775807L ? 0L : j;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        c132586Ll.A06 = j;
        return null;
    }

    private C7TR A05(long j) {
        Object obj;
        Object obj2;
        C6LV c6lv;
        int iA06;
        int iAhj = Ahj();
        C132716Ly c132716Ly = this.A0G;
        Timeline timeline = c132716Ly.A05;
        if (timeline.A0D()) {
            obj = null;
            obj2 = null;
            c6lv = null;
            iA06 = -1;
        } else {
            obj = c132716Ly.A08.A04;
            timeline.A0B(this.A0g, obj);
            iA06 = this.A0G.A05.A06(obj);
            Timeline timeline2 = this.A0G.A05;
            C6LW c6lw = super.A00;
            obj2 = AbstractC93744aC.A0B(c6lw, timeline2, iAhj).A0C;
            c6lv = c6lw.A09;
        }
        long jA0C = Util.A0C(j);
        C132716Ly c132716Ly2 = this.A0G;
        long jA0C2 = c132716Ly2.A08.A00() ? Util.A0C(A02(c132716Ly2)) : jA0C;
        C132726Lz c132726Lz = this.A0G.A08;
        int i = c132726Lz.A00;
        int i2 = c132726Lz.A01;
        C7TR c7tr = new C7TR();
        c7tr.A08 = obj2;
        c7tr.A02 = iAhj;
        c7tr.A06 = c6lv;
        c7tr.A07 = obj;
        c7tr.A03 = iA06;
        c7tr.A05 = jA0C;
        c7tr.A04 = jA0C2;
        c7tr.A00 = i;
        c7tr.A01 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7tr;
    }

    private C7TR A06(C132716Ly c132716Ly, int i, int i2) {
        Object obj;
        C6LV c6lv;
        Object obj2;
        int iA06;
        long jA02;
        long jA022;
        C6LS c6ls = new C6LS();
        Timeline timeline = c132716Ly.A05;
        if (timeline.A0D()) {
            obj = null;
            c6lv = null;
            obj2 = null;
            iA06 = -1;
        } else {
            obj2 = c132716Ly.A08.A04;
            timeline.A0B(c6ls, obj2);
            i2 = c6ls.A00;
            iA06 = timeline.A06(obj2);
            C6LW c6lw = super.A00;
            obj = AbstractC93744aC.A0B(c6lw, timeline, i2).A0C;
            c6lv = c6lw.A09;
        }
        C132726Lz c132726Lz = c132716Ly.A08;
        boolean zA00 = c132726Lz.A00();
        if (i == 5) {
            if (zA00) {
                jA02 = c6ls.A01(c132726Lz.A00, c132726Lz.A01);
                jA022 = A02(c132716Ly);
            } else if (c132726Lz.A02 != -1) {
                jA02 = A02(this.A0G);
                jA022 = jA02;
            } else {
                jA022 = c6ls.A02 + c6ls.A01;
                jA02 = jA022;
            }
        } else if (zA00) {
            jA02 = c132716Ly.A0I;
            jA022 = A02(c132716Ly);
        } else {
            jA02 = c6ls.A02 + c132716Ly.A0I;
            jA022 = jA02;
        }
        long jA0C = Util.A0C(jA02);
        long jA0C2 = Util.A0C(jA022);
        int i3 = c132726Lz.A00;
        int i4 = c132726Lz.A01;
        C7TR c7tr = new C7TR();
        c7tr.A08 = obj;
        c7tr.A02 = i2;
        c7tr.A06 = c6lv;
        c7tr.A07 = obj2;
        c7tr.A03 = iA06;
        c7tr.A05 = jA0C;
        c7tr.A04 = jA0C2;
        c7tr.A00 = i3;
        c7tr.A01 = i4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7tr;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C132716Ly A07(Pair pair, Timeline timeline, C132586Ll c132586Ll, C132716Ly c132716Ly) {
        boolean z;
        C6M2 c6m2;
        C132666Lt c132666Lt;
        List listM410of;
        long jA01;
        C132716Ly c132716LyA07;
        boolean zA0D = timeline.A0D();
        if (!zA0D) {
            z = pair != null;
        }
        AbstractC116205dI.A05(z);
        Timeline timeline2 = c132716Ly.A05;
        C132716Ly c132716LyA04 = c132716Ly.A04(timeline);
        if (zA0D) {
            C132726Lz c132726Lz = C132716Ly.A0K;
            long jA0B = Util.A0B(c132586Ll.A07);
            c132716LyA07 = c132716LyA04.A07(c132726Lz, C6M2.A03, c132586Ll.A0p, ImmutableList.m410of(), jA0B, jA0B, jA0B, 0L).A06(c132726Lz);
            jA01 = c132716LyA07.A0I;
        } else {
            C132726Lz c132726Lz2 = c132716LyA04.A08;
            Object obj = c132726Lz2.A04;
            boolean zEquals = obj.equals(pair.first);
            C132726Lz c132726Lz3 = !zEquals ? new C132726Lz(pair.first) : c132726Lz2;
            long jLongValue = ((Number) pair.second).longValue();
            long jA0B2 = Util.A0B(c132586Ll.AgL());
            if (!timeline2.A0D()) {
                jA0B2 -= timeline2.A0B(c132586Ll.A0g, obj).A02;
            }
            if (!zEquals || jLongValue < jA0B2) {
                AbstractC116205dI.A06(!c132726Lz3.A00());
                if (zEquals) {
                    c6m2 = c132716LyA04.A09;
                    c132666Lt = c132716LyA04.A0A;
                    listM410of = c132716LyA04.A0C;
                } else {
                    c6m2 = C6M2.A03;
                    c132666Lt = c132586Ll.A0p;
                    listM410of = ImmutableList.m410of();
                }
                C132716Ly c132716LyA06 = c132716LyA04.A07(c132726Lz3, c6m2, c132666Lt, listM410of, jLongValue, jLongValue, jLongValue, 0L).A06(c132726Lz3);
                c132716LyA06.A0H = jLongValue;
                return c132716LyA06;
            }
            if (jLongValue == jA0B2) {
                int iA06 = timeline.A06(c132716LyA04.A07.A04);
                if (iA06 != -1) {
                    C6LS c6ls = c132586Ll.A0g;
                    if (timeline.A0E(c6ls, iA06, false).A00 == timeline.A0B(c6ls, c132726Lz3.A04).A00) {
                        return c132716LyA04;
                    }
                }
                Object obj2 = c132726Lz3.A04;
                C6LS c6ls2 = c132586Ll.A0g;
                timeline.A0B(c6ls2, obj2);
                jA01 = c132726Lz3.A00() ? c6ls2.A01(c132726Lz3.A00, c132726Lz3.A01) : c6ls2.A01;
                c132716LyA07 = c132716LyA04.A07(c132726Lz3, c132716LyA04.A09, c132716LyA04.A0A, c132716LyA04.A0C, c132716LyA04.A0I, c132716LyA04.A0I, c132716LyA04.A02, !c132586Ll.A0d ? jA01 - c132716LyA04.A0I : c132716LyA04.A0J).A06(c132726Lz3);
            } else {
                AbstractC116205dI.A06(!c132726Lz3.A00());
                long jMax = Math.max(0L, !c132586Ll.A0d ? c132716LyA04.A0J - (jLongValue - jA0B2) : c132716LyA04.A0J);
                jA01 = c132716LyA04.A0H;
                if (c132716LyA04.A07.equals(c132726Lz2)) {
                    jA01 = jLongValue + jMax;
                }
                c132716LyA07 = c132716LyA04.A07(c132726Lz3, c132716LyA04.A09, c132716LyA04.A0A, c132716LyA04.A0C, jLongValue, jLongValue, jLongValue, jMax);
            }
        }
        c132716LyA07.A0H = jA01;
        return c132716LyA07;
    }

    private C6MZ A08(InterfaceC55597RlK interfaceC55597RlK) {
        int iA00 = A00();
        C6M7 c6m7 = this.A0m;
        Timeline timeline = this.A0G.A05;
        if (iA00 == -1) {
            iA00 = 0;
        }
        return new C6MZ(c6m7.A0G, timeline, this.A0h, c6m7, interfaceC55597RlK, iA00);
    }

    private ArrayList A09(List list, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            C6NB c6nb = new C6NB((InterfaceC56006RuA) list.get(i2), this.A1B);
            arrayList.add(c6nb);
            this.A0q.add(i2 + i, new C6NE(c6nb.A02.A00, c6nb.A03));
        }
        this.A0H = this.A0H.AGB(i, arrayList.size());
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        C132686Lv c132686Lv = this.A0D;
        InterfaceC165017nC interfaceC165017nC = this.A0y;
        C132686Lv c132686Lv2 = this.A0f;
        boolean zBa6 = interfaceC165017nC.Ba6();
        C7AQ c7aq = (C7AQ) interfaceC165017nC;
        Timeline timelineAi2 = c7aq.Ai2();
        if (!timelineAi2.A0D()) {
            z = timelineAi2.A0F(c7aq.A00, c7aq.Ahj(), 0L).A0F;
        }
        Timeline timelineAi22 = c7aq.Ai2();
        if (!timelineAi22.A0D()) {
            int iAhj = c7aq.Ahj();
            int iB9s = c7aq.B9s();
            c7aq.BEA();
            z2 = timelineAi22.A03(iAhj, iB9s) != -1;
        }
        Timeline timelineAi23 = c7aq.Ai2();
        if (!timelineAi23.A0D()) {
            z3 = timelineAi23.A04(c7aq.Ahj(), c7aq.B9s(), c7aq.BEA()) != -1;
        }
        Timeline timelineAi24 = c7aq.Ai2();
        if (!timelineAi24.A0D()) {
            z4 = timelineAi24.A0F(c7aq.A00, c7aq.Ahj(), 0L).A08 != null;
        }
        Timeline timelineAi25 = c7aq.Ai2();
        if (!timelineAi25.A0D()) {
            z5 = timelineAi25.A0F(c7aq.A00, c7aq.Ahj(), 0L).A0D;
        }
        boolean zA0D = interfaceC165017nC.Ai2().A0D();
        C132676Lu c132676Lu = new C132676Lu();
        C132686Lv c132686Lv3 = C132686Lv.A01;
        c132676Lu.A02(c132686Lv2.A00);
        boolean z6 = !zBa6;
        if (z6) {
            c132676Lu.A01(4);
        }
        if (z && !zBa6) {
            c132676Lu.A01(5);
        }
        if (z2 && !zBa6) {
            c132676Lu.A01(6);
        }
        if (!zA0D && ((z2 || !z4 || z) && !zBa6)) {
            c132676Lu.A01(7);
        }
        if (z3 && !zBa6) {
            c132676Lu.A01(8);
        }
        if (!zA0D && ((z3 || (z4 && z5)) && !zBa6)) {
            c132676Lu.A01(9);
        }
        if (z6) {
            c132676Lu.A01(10);
        }
        if (z && !zBa6) {
            c132676Lu.A01(11);
            c132676Lu.A01(12);
        }
        C132686Lv c132686Lv4 = new C132686Lv(c132676Lu.A00());
        this.A0D = c132686Lv4;
        if (c132686Lv4.equals(c132686Lv)) {
            return;
        }
        this.A0j.A03(new C50884OgL(this, 5), 13);
    }

    private void A0B(int i) {
        for (int i2 = i - 1; i2 >= 0; i2--) {
            this.A0q.remove(i2);
        }
        C132626Lp c132626Lp = (C132626Lp) this.A0H;
        int[] iArr = c132626Lp.A02;
        int length = iArr.length;
        int[] iArr2 = new int[length - i];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i5 < 0 || i5 >= i) {
                int i6 = i4 - i3;
                if (i5 >= 0) {
                    i5 -= i;
                }
                iArr2[i6] = i5;
            } else {
                i3++;
            }
        }
        this.A0H = new C132626Lp(new Random(c132626Lp.A00.nextLong()), iArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0C(Ot0 ot0) {
        boolean z;
        C132716Ly c132716Ly = this.A0G;
        C132716Ly c132716LyA06 = c132716Ly.A06(c132716Ly.A08);
        c132716LyA06.A0H = c132716LyA06.A0I;
        c132716LyA06.A0J = 0L;
        C132716Ly c132716LyA01 = c132716LyA06.A01(1);
        if (ot0 != null) {
            c132716LyA01 = c132716LyA01.A05(ot0);
        }
        this.A03++;
        this.A0m.A0L.Bmx(6).A01();
        if (c132716LyA01.A05.A0D()) {
            z = this.A0G.A05.A0D() ? false : true;
        }
        A0H(this, c132716LyA01, 1, 7, -1, A01(this, c132716LyA01), z);
    }

    public static void A0D(C132586Ll c132586Ll) {
        A0E(c132586Ll);
        int i = c132586Ll.A0G.A00;
        if (i != 1) {
            if (i == 2 || i == 3) {
                A0E(c132586Ll);
                boolean z = c132586Ll.A0G.A0G;
                C6MP c6mp = c132586Ll.A13;
                A0E(c132586Ll);
                c6mp.D4u(c132586Ll.A0G.A0F && !z);
                C6MR c6mr = c132586Ll.A14;
                A0E(c132586Ll);
                c6mr.D4u(c132586Ll.A0G.A0F);
                return;
            }
            if (i != 4) {
                throw new IllegalStateException();
            }
        }
        c132586Ll.A13.D4u(false);
        c132586Ll.A14.D4u(false);
    }

    public static void A0E(C132586Ll c132586Ll) {
        c132586Ll.A0z.A01();
        Thread threadCurrentThread = Thread.currentThread();
        Looper looper = c132586Ll.A0e;
        if (threadCurrentThread != looper.getThread()) {
            String strA0k = String.format(Locale.US, "Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", threadCurrentThread.getName(), looper.getThread().getName());
            boolean z = c132586Ll.A19;
            if (z) {
                StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (int i = 2; i < Math.min(stackTrace.length, 7); i++) {
                    arrayListA0t.add(stackTrace[i].getMethodName());
                }
                strA0k = AbstractC10760Rg.A0k(strA0k, "\nCalling Method Stack Trace: ", AbstractC863840k.A00("<-", arrayListA0t));
            }
            if (c132586Ll.A0M) {
                throw AnonymousClass001.A0P(strA0k);
            }
            AbstractC116545dq.A06("ExoPlayerImpl", strA0k, c132586Ll.A0a ? null : new IllegalStateException());
            if (z) {
                return;
            }
            c132586Ll.A0a = true;
        }
    }

    public static void A0F(C132586Ll c132586Ll, int i, int i2) {
        C6MU c6mu = c132586Ll.A0U;
        if (i == c6mu.A01 && i2 == c6mu.A00) {
            return;
        }
        c132586Ll.A0U = new C6MU(i, i2);
        C6LQ c6lq = c132586Ll.A0j;
        c6lq.A03(new C54229Qyh(i, i2, 1), 24);
        c6lq.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0008  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x001f  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0G(C132586Ll c132586Ll, int i, int i2, boolean z) {
        ?? r2;
        int i3;
        int i4 = i2;
        if (z) {
            r2 = i == -1 ? 0 : 1;
        }
        if (c132586Ll.A0c) {
            i3 = 4;
        } else if (r2 != 0) {
            i3 = 1;
            if (i == 1) {
                i3 = 0;
            }
        }
        C132716Ly c132716Ly = c132586Ll.A0G;
        if (c132716Ly.A0F == r2 && c132716Ly.A01 == i3) {
            return;
        }
        c132586Ll.A03++;
        boolean z2 = c132586Ll.A0s;
        if (z2) {
            c132586Ll.A04++;
        }
        C132716Ly c132716LyA02 = c132716Ly.A02(i3, r2);
        C6M7 c6m7 = c132586Ll.A0m;
        if (z2) {
            c6m7.A0L.Bmy(28, r2, i3).A01();
            if (r2 != 0) {
                c132586Ll.A0G = c132716LyA02;
                return;
            } else {
                c132586Ll.A0K = r2;
                i4 = 7;
            }
        } else {
            c6m7.A0L.Bmy(1, r2, i3).A01();
        }
        A0H(c132586Ll, c132716LyA02, i4, 4, -1, -9223372036854775807L, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0139 A[PHI: r15
      0x0139: PHI (r15v2 boolean) = (r15v1 boolean), (r15v4 boolean) binds: [B:178:0x0134, B:180:0x0137] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x02af A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0H(C132586Ll c132586Ll, final C132716Ly c132716Ly, int i, final int i2, int i3, long j, boolean z) {
        boolean z2;
        int iValueOf;
        Pair pair;
        boolean zEquals;
        boolean z3;
        int i4;
        int i5;
        boolean z4;
        boolean z5;
        Ot0 ot0;
        Ot0 ot02;
        C132666Lt c132666Lt;
        C132666Lt c132666Lt2;
        boolean z6;
        final boolean z7;
        int i6;
        int i7;
        boolean z8;
        boolean z9;
        C132716Ly c132716Ly2 = c132586Ll.A0G;
        c132586Ll.A0G = c132716Ly;
        Timeline timeline = c132716Ly2.A05;
        Timeline timeline2 = c132716Ly.A05;
        boolean zEquals2 = timeline.equals(timeline2);
        boolean z10 = !zEquals2;
        boolean zA0D = timeline2.A0D();
        if (zA0D && timeline.A0D()) {
            pair = new Pair(false, -1);
        } else {
            int i8 = 3;
            if (zA0D == timeline.A0D()) {
                C132726Lz c132726Lz = c132716Ly2.A08;
                Object obj = c132726Lz.A04;
                C6LS c6ls = c132586Ll.A0g;
                int i9 = timeline.A0B(c6ls, obj).A00;
                C6LW c6lw = ((C7AQ) c132586Ll).A00;
                Object obj2 = timeline.A0F(c6lw, i9, 0L).A0C;
                C132726Lz c132726Lz2 = c132716Ly.A08;
                if (obj2.equals(timeline2.A0F(c6lw, timeline2.A0B(c6ls, c132726Lz2.A04).A00, 0L).A0C)) {
                    if (z && i2 == 5 && c132726Lz.A03 < c132726Lz2.A03) {
                        z2 = true;
                        iValueOf = 0;
                        pair = new Pair(z2, iValueOf);
                    }
                    pair = new Pair(false, -1);
                } else if (z) {
                    if (i2 == 5) {
                        i8 = 1;
                    } else if (i2 == 1) {
                        i8 = 2;
                    }
                    z2 = true;
                    iValueOf = Integer.valueOf(i8);
                    pair = new Pair(z2, iValueOf);
                } else {
                    if (!z10) {
                        throw new IllegalStateException();
                    }
                    z2 = true;
                    iValueOf = Integer.valueOf(i8);
                    pair = new Pair(z2, iValueOf);
                }
            } else {
                z2 = true;
                iValueOf = Integer.valueOf(i8);
                pair = new Pair(z2, iValueOf);
            }
        }
        boolean zBooleanValue = ((Boolean) pair.first).booleanValue();
        ((Number) pair.second).intValue();
        C132526Lf c132526Lf = c132586Ll.A0B;
        if (!zBooleanValue) {
            if (!c132716Ly2.A0C.equals(c132716Ly.A0C)) {
            }
            zEquals = c132526Lf.equals(c132586Ll.A0B);
            c132586Ll.A0B = c132526Lf;
            boolean z11 = c132716Ly2.A0F;
            boolean z12 = c132716Ly.A0F;
            z3 = z11 != z12;
            i4 = c132716Ly2.A00;
            i5 = c132716Ly.A00;
            z4 = true;
            if (i4 != i5) {
                z4 = false;
                if (z3) {
                    A0D(c132586Ll);
                }
            }
            z5 = c132716Ly2.A0E != c132716Ly.A0E;
            if (!zEquals2) {
                c132586Ll.A0j.A03(new C50884OgL(c132716Ly, 6), 0);
            }
            if (z) {
                final C7TR c7trA06 = c132586Ll.A06(c132716Ly2, i2, i3);
                final C7TR c7trA05 = c132586Ll.A05(j);
                c132586Ll.A0j.A03(new InterfaceC161707hY() { // from class: X.Qyd
                    @Override // p000X.InterfaceC161707hY
                    public final void BUk(Object obj3) {
                        int i10 = i2;
                        C7TR c7tr = c7trA06;
                        C7TR c7tr2 = c7trA05;
                        InterfaceC56027RuY interfaceC56027RuY = (InterfaceC56027RuY) obj3;
                        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
                        interfaceC56027RuY.CLE(i10);
                        interfaceC56027RuY.CLF(c7tr, c7tr2, i10);
                    }
                }, 11);
            }
            if (zBooleanValue) {
                c132586Ll.A0j.A03(new C50884OgL(c6lv), 1);
            }
            ot0 = c132716Ly2.A06;
            ot02 = c132716Ly.A06;
            if (ot0 != ot02) {
                C6LQ c6lq = c132586Ll.A0j;
                c6lq.A03(new C50884OgL((Object) c132716Ly, 12), 10);
                if (ot02 != null) {
                    c6lq.A03(new C50884OgL((Object) c132716Ly, 0), 10);
                }
            }
            c132666Lt = c132716Ly2.A0A;
            c132666Lt2 = c132716Ly.A0A;
            if (c132666Lt != c132666Lt2) {
                ((Ok2) c132586Ll.A16).A00 = (C133446Ov) c132666Lt2.A02;
                c132586Ll.A0j.A03(new C50884OgL((Object) c132716Ly, 1), 2);
            }
            if (!zEquals) {
                c132586Ll.A0j.A03(new C50884OgL(c132586Ll.A0B, 2), 14);
            }
            if (z5) {
                c132586Ll.A0j.A03(new C50884OgL((Object) c132716Ly, 3), 3);
            }
            if (c132586Ll.A0s) {
                z7 = z12;
                z6 = z3;
            } else {
                z6 = !c132586Ll.A1A ? !(i == 7 || i == 8) : !(i == 7 || (i == 8 && c132586Ll.A0K));
                z7 = c132586Ll.A0K;
            }
            if (!z4 || z6) {
                C6LQ c6lq2 = c132586Ll.A0j;
                c6lq2.A03(new InterfaceC161707hY() { // from class: X.6NU
                    @Override // p000X.InterfaceC161707hY
                    public final void BUk(Object obj3) {
                        boolean z13 = z7;
                        C132716Ly c132716Ly3 = c132716Ly;
                        C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
                        ((InterfaceC56027RuY) obj3).CL2(z13, c132716Ly3.A00);
                    }
                }, -1);
                if (z4) {
                    c6lq2.A03(new C50884OgL((Object) c132716Ly, 4), 4);
                }
            }
            if (z3) {
                c132586Ll.A0j.A03(new C50884OgL(c132716Ly, 7), 5);
            }
            i6 = c132716Ly2.A01;
            i7 = c132716Ly.A01;
            if (i6 != i7) {
                c132586Ll.A0j.A03(new C50884OgL((Object) c132716Ly, 8), 6);
            }
            if (i4 == 3 || !z11) {
                z8 = false;
            } else {
                z8 = true;
                if (i6 != 0) {
                }
            }
            if (i5 == 3 || !z12) {
                z9 = false;
            } else {
                z9 = true;
                if (i7 != 0) {
                }
            }
            if (z8 != z9) {
                c132586Ll.A0j.A03(new C50884OgL((Object) c132716Ly, 9), 7);
            }
            if (!c132716Ly2.A04.equals(c132716Ly.A04)) {
                c132586Ll.A0j.A03(new C50884OgL((Object) c132716Ly, 10), 12);
            }
            c132586Ll.A0A();
            c132586Ll.A0j.A01();
            if (c132716Ly2.A0G == c132716Ly.A0G) {
                Iterator it = c132586Ll.A0r.iterator();
                while (it.hasNext()) {
                    A0D(((TextureViewSurfaceTextureListenerC132596Lm) ((InterfaceC161157gf) it.next())).A00);
                }
                return;
            }
            return;
        }
        c6lv = timeline2.A0D() ? null : timeline2.A0F(((C7AQ) c132586Ll).A00, timeline2.A0B(c132586Ll.A0g, c132716Ly.A08.A04).A00, 0L).A09;
        c132586Ll.A0C = C132526Lf.A0Y;
        C132536Lg c132536Lg = new C132536Lg(c132586Ll.A0C);
        List list = c132716Ly.A0C;
        for (int i10 = 0; i10 < list.size(); i10++) {
            C6OY c6oy = (C6OY) list.get(i10);
            for (int i11 = 0; i11 < c6oy.A01.length; i11++) {
                c6oy.A01[i11].Chk(c132536Lg);
            }
        }
        c132586Ll.A0C = new C132526Lf(c132536Lg);
        A0E(c132586Ll);
        Timeline timeline3 = c132586Ll.A0G.A05;
        if (timeline3.A0D()) {
            c132526Lf = c132586Ll.A0C;
        } else {
            C6LV c6lv = timeline3.A0F(((C7AQ) c132586Ll).A00, c132586Ll.Ahj(), 0L).A09;
            C132536Lg c132536Lg2 = new C132536Lg(c132586Ll.A0C);
            c132536Lg2.A00(c6lv.A06);
            c132526Lf = new C132526Lf(c132536Lg2);
        }
        zEquals = c132526Lf.equals(c132586Ll.A0B);
        c132586Ll.A0B = c132526Lf;
        boolean z112 = c132716Ly2.A0F;
        boolean z122 = c132716Ly.A0F;
        if (z112 != z122) {
        }
        i4 = c132716Ly2.A00;
        i5 = c132716Ly.A00;
        z4 = true;
        if (i4 != i5) {
        }
        if (c132716Ly2.A0E != c132716Ly.A0E) {
        }
        if (!zEquals2) {
        }
        if (z) {
        }
        if (zBooleanValue) {
        }
        ot0 = c132716Ly2.A06;
        ot02 = c132716Ly.A06;
        if (ot0 != ot02) {
        }
        c132666Lt = c132716Ly2.A0A;
        c132666Lt2 = c132716Ly.A0A;
        if (c132666Lt != c132666Lt2) {
        }
        if (!zEquals) {
        }
        if (z5) {
        }
        if (c132586Ll.A0s) {
        }
        if (!z4) {
            C6LQ c6lq22 = c132586Ll.A0j;
            c6lq22.A03(new InterfaceC161707hY() { // from class: X.6NU
                @Override // p000X.InterfaceC161707hY
                public final void BUk(Object obj3) {
                    boolean z13 = z7;
                    C132716Ly c132716Ly3 = c132716Ly;
                    C132586Ll c132586Ll2 = C132586Ll.$redex_init_class;
                    ((InterfaceC56027RuY) obj3).CL2(z13, c132716Ly3.A00);
                }
            }, -1);
            if (z4) {
            }
        }
        if (z3) {
        }
        i6 = c132716Ly2.A01;
        i7 = c132716Ly.A01;
        if (i6 != i7) {
        }
        if (i4 == 3) {
            z8 = false;
        }
        if (i5 == 3) {
            z9 = false;
        }
        if (z8 != z9) {
        }
        if (!c132716Ly2.A04.equals(c132716Ly.A04)) {
        }
        c132586Ll.A0A();
        c132586Ll.A0j.A01();
        if (c132716Ly2.A0G == c132716Ly.A0G) {
        }
    }

    public static void A0I(C132586Ll c132586Ll, Object obj) {
        boolean z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        InterfaceC56110RwA[] interfaceC56110RwAArr = c132586Ll.A1C;
        int length = interfaceC56110RwAArr.length;
        int i = 0;
        while (true) {
            z = true;
            if (i >= length) {
                break;
            }
            InterfaceC56110RwA interfaceC56110RwA = interfaceC56110RwAArr[i];
            if (interfaceC56110RwA.BKj() == 2) {
                C6MZ c6mzA08 = c132586Ll.A08(interfaceC56110RwA);
                C6MZ.A00(c6mzA08, obj, 1);
                arrayListA0t.add(c6mzA08);
            }
            i++;
        }
        Object obj2 = c132586Ll.A0I;
        if (obj2 == null || obj2 == obj) {
            z = false;
        } else {
            try {
                Iterator it = arrayListA0t.iterator();
                while (it.hasNext()) {
                    C6MZ c6mz = (C6MZ) it.next();
                    long jElapsedRealtime = c132586Ll.A0w;
                    synchronized (c6mz) {
                        AbstractC116205dI.A06(c6mz.A07);
                        AbstractC116205dI.A06(AbstractC93744aC.A1X(c6mz.A03.getThread(), Thread.currentThread()));
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() + jElapsedRealtime;
                        while (!c6mz.A06) {
                            if (jElapsedRealtime <= 0) {
                                throw new TimeoutException("Message delivery timed out.");
                            }
                            c6mz.wait(jElapsedRealtime);
                            jElapsedRealtime = jElapsedRealtime2 - SystemClock.elapsedRealtime();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                AnonymousClass001.A16();
            } catch (TimeoutException unused2) {
            }
            z = false;
            Object obj3 = c132586Ll.A0I;
            Surface surface = c132586Ll.A08;
            if (obj3 == surface) {
                surface.release();
                c132586Ll.A08 = null;
            }
        }
        c132586Ll.A0I = obj;
        if (z) {
            C160177f3 c160177f3 = new C160177f3("Detaching surface timed out.");
            c160177f3.timeoutOperation = 3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c132586Ll.A0C(Ot0.A02(c160177f3, 1003));
        }
    }

    public static void A0J(C132586Ll c132586Ll, Object obj, int i, int i2) {
        for (InterfaceC56110RwA interfaceC56110RwA : c132586Ll.A1C) {
            if (interfaceC56110RwA.BKj() == i) {
                C6MZ c6mzA08 = c132586Ll.A08(interfaceC56110RwA);
                c6mzA08.A02(i2);
                c6mzA08.A03(obj);
                c6mzA08.A01();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0K(C132586Ll c132586Ll, List list, boolean z) {
        A0E(c132586Ll);
        int iA00 = c132586Ll.A00();
        long jAho = c132586Ll.Aho();
        c132586Ll.A03++;
        List list2 = c132586Ll.A0q;
        if (!list2.isEmpty()) {
            c132586Ll.A0B(list2.size());
        }
        ArrayList arrayListA09 = c132586Ll.A09(list, 0);
        C6MV c6mv = new C6MV(c132586Ll.A0H, list2);
        boolean zA0D = c6mv.A0D();
        if (!zA0D && -1 >= c6mv.A02) {
            throw new C52326Pkh(c6mv, -1, -9223372036854775807L);
        }
        if (z) {
            iA00 = c6mv.A07(false);
            jAho = -9223372036854775807L;
        }
        C132716Ly c132716LyA07 = A07(A04(c6mv, c132586Ll, iA00, jAho), c6mv, c132586Ll, c132586Ll.A0G);
        int i = c132716LyA07.A00;
        if (iA00 != -1 && i != 1) {
            if (!zA0D) {
                i = 2;
                if (iA00 >= c6mv.A02) {
                    i = 4;
                }
            }
        }
        C132716Ly c132716LyA01 = c132716LyA07.A01(i);
        c132586Ll.A0m.A0L.Bmz(new C6NG(c132586Ll.A0H, arrayListA09, iA00, Util.A0B(jAho)), 17).A01();
        A0H(c132586Ll, c132716LyA01, 1, 7, -1, A01(c132586Ll, c132716LyA01), (c132586Ll.A0G.A08.A04.equals(c132716LyA01.A08.A04) || c132586Ll.A0G.A05.A0D()) ? false : true);
    }

    @Override // p000X.InterfaceC165147nR
    public void A5I(InterfaceC55964RtM interfaceC55964RtM) {
        this.A0o.A6G(interfaceC55964RtM);
    }

    @Override // p000X.InterfaceC165017nC
    public void A6F(InterfaceC56027RuY interfaceC56027RuY) {
        C6LQ c6lq = this.A0j;
        if (interfaceC56027RuY != null) {
            c6lq.A04(interfaceC56027RuY);
        } else {
            AbstractC116205dI.A01(interfaceC56027RuY);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC165147nR
    public void A6g(InterfaceC56006RuA interfaceC56006RuA) {
        A0E(this);
        List listSingletonList = Collections.singletonList(interfaceC56006RuA);
        A0E(this);
        List list = this.A0q;
        int size = list.size();
        A0E(this);
        AbstractC116205dI.A05(size >= 0);
        int iMin = Math.min(size, list.size());
        A0E(this);
        Timeline timeline = this.A0G.A05;
        this.A03++;
        ArrayList arrayListA09 = A09(listSingletonList, iMin);
        C6MV c6mv = new C6MV(this.A0H, list);
        C132716Ly c132716LyA07 = A07(A03(timeline, c6mv), c6mv, this, this.A0G);
        C6M7 c6m7 = this.A0m;
        InterfaceC161787hg interfaceC161787hg = this.A0H;
        InterfaceC165097nK interfaceC165097nK = c6m7.A0L;
        C6NG c6ng = new C6NG(interfaceC161787hg, arrayListA09, -1, -9223372036854775807L);
        C6LR c6lr = (C6LR) interfaceC165097nK;
        C132736Ma c132736MaA00 = C6LR.A00();
        c132736MaA00.A00 = c6lr.A00.obtainMessage(18, iMin, 0, c6ng);
        c132736MaA00.A01 = c6lr;
        c132736MaA00.A01();
        A0H(this, c132716LyA07, 1, 4, -1, -9223372036854775807L, false);
    }

    @Override // p000X.InterfaceC165147nR
    public C6MZ AL6(InterfaceC55597RlK interfaceC55597RlK) {
        A0E(this);
        return A08(interfaceC55597RlK);
    }

    @Override // p000X.InterfaceC165017nC
    public long Ace() {
        long j;
        A0E(this);
        if (Ba6()) {
            C132716Ly c132716Ly = this.A0G;
            if (!c132716Ly.A07.equals(c132716Ly.A08)) {
                return Aki();
            }
            j = this.A0G.A0H;
        } else {
            A0E(this);
            C132716Ly c132716Ly2 = this.A0G;
            Timeline timeline = c132716Ly2.A05;
            if (timeline.A0D()) {
                return this.A07;
            }
            if (c132716Ly2.A07.A03 != c132716Ly2.A08.A03) {
                j = AbstractC93744aC.A0B(super.A00, timeline, Ahj()).A03;
            } else {
                long j2 = c132716Ly2.A0H;
                C132716Ly c132716Ly3 = this.A0G;
                C132726Lz c132726Lz = c132716Ly3.A07;
                if (c132726Lz.A00()) {
                    c132716Ly3.A05.A0B(this.A0g, c132726Lz.A04);
                    c132716Ly3 = this.A0G;
                    c132726Lz = c132716Ly3.A07;
                    j2 = 0;
                }
                Timeline timeline2 = c132716Ly3.A05;
                Object obj = c132726Lz.A04;
                C6LS c6ls = this.A0g;
                timeline2.A0B(c6ls, obj);
                j = j2 + c6ls.A02;
            }
        }
        return Util.A0C(j);
    }

    @Override // p000X.InterfaceC165017nC
    public long AgL() {
        A0E(this);
        if (!Ba6()) {
            return Aho();
        }
        C132716Ly c132716Ly = this.A0G;
        Timeline timeline = c132716Ly.A05;
        Object obj = c132716Ly.A08.A04;
        C6LS c6ls = this.A0g;
        timeline.A0B(c6ls, obj);
        C132716Ly c132716Ly2 = this.A0G;
        long j = c132716Ly2.A03;
        if (j != -9223372036854775807L) {
            return Util.A0C(c6ls.A02) + Util.A0C(j);
        }
        return Util.A0C(AbstractC93744aC.A0B(super.A00, c132716Ly2.A05, Ahj()).A02);
    }

    @Override // p000X.InterfaceC165017nC
    public int AhX() {
        A0E(this);
        if (Ba6()) {
            return this.A0G.A08.A00;
        }
        return -1;
    }

    @Override // p000X.InterfaceC165017nC
    public int AhY() {
        A0E(this);
        if (Ba6()) {
            return this.A0G.A08.A01;
        }
        return -1;
    }

    @Override // p000X.InterfaceC165017nC
    public int Ahj() {
        A0E(this);
        int iA00 = A00();
        if (iA00 == -1) {
            return 0;
        }
        return iA00;
    }

    @Override // p000X.InterfaceC165017nC
    public int Ahm() {
        A0E(this);
        C132716Ly c132716Ly = this.A0G;
        Timeline timeline = c132716Ly.A05;
        if (timeline.A0D()) {
            return 0;
        }
        return timeline.A06(c132716Ly.A08.A04);
    }

    @Override // p000X.InterfaceC165017nC
    public long Aho() {
        A0E(this);
        return Util.A0C(A01(this, this.A0G));
    }

    @Override // p000X.InterfaceC165017nC
    public Timeline Ai2() {
        A0E(this);
        return this.A0G.A05;
    }

    @Override // p000X.InterfaceC165147nR
    public C6M2 Ai5() {
        A0E(this);
        return this.A0G.A09;
    }

    @Override // p000X.InterfaceC165147nR
    public C6NT Ai6() {
        A0E(this);
        return new C6NT(this.A0G.A0A.A04);
    }

    @Override // p000X.InterfaceC165017nC
    public long Aki() {
        long jA01;
        A0E(this);
        if (Ba6()) {
            C132716Ly c132716Ly = this.A0G;
            C132726Lz c132726Lz = c132716Ly.A08;
            Timeline timeline = c132716Ly.A05;
            Object obj = c132726Lz.A04;
            C6LS c6ls = this.A0g;
            timeline.A0B(c6ls, obj);
            jA01 = c6ls.A01(c132726Lz.A00, c132726Lz.A01);
        } else {
            A0E(this);
            Timeline timeline2 = this.A0G.A05;
            if (timeline2.A0D()) {
                return -9223372036854775807L;
            }
            jA01 = timeline2.A0F(super.A00, Ahj(), 0L).A03;
        }
        return Util.A0C(jA01);
    }

    @Override // p000X.InterfaceC165147nR
    public HandlerThread Au9() {
        return this.A0m.A0F;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean B5x() {
        A0E(this);
        return this.A0G.A0F;
    }

    @Override // p000X.InterfaceC165017nC
    public int B67() {
        A0E(this);
        return this.A0G.A00;
    }

    @Override // p000X.InterfaceC165017nC
    public int B68() {
        A0E(this);
        return this.A0G.A01;
    }

    @Override // p000X.InterfaceC165017nC
    public long B9N() {
        return this.A0m.A0b.B6f() / 1000;
    }

    @Override // p000X.InterfaceC165017nC
    public int B9s() {
        A0E(this);
        return this.A0O;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean BEA() {
        A0E(this);
        return false;
    }

    @Override // p000X.InterfaceC165017nC
    public long BKN() {
        A0E(this);
        return Util.A0C(this.A0G.A0J);
    }

    @Override // p000X.InterfaceC165017nC
    public boolean BYo() {
        A0E(this);
        return this.A0G.A0E;
    }

    @Override // p000X.InterfaceC165017nC
    public boolean Ba6() {
        A0E(this);
        return this.A0G.A08.A00();
    }

    @Override // p000X.InterfaceC165017nC
    public void CiR() {
        A0E(this);
        A0E(this);
        boolean z = this.A0G.A0F;
        int iDHb = this.A0k.DHb(z);
        int i = 1;
        if (z && iDHb != 1) {
            i = 2;
        }
        A0G(this, iDHb, i, z);
        C132716Ly c132716Ly = this.A0G;
        if (c132716Ly.A00 == 1) {
            C132716Ly c132716LyA05 = c132716Ly.A05(null);
            C132716Ly c132716LyA01 = c132716LyA05.A01(c132716LyA05.A05.A0D() ? 4 : 2);
            this.A03++;
            this.A0m.A0L.Bmx(0).A01();
            A0H(this, c132716LyA01, 1, 4, -1, -9223372036854775807L, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0072  */
    @Override // p000X.InterfaceC165147nR
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cib(InterfaceC56006RuA interfaceC56006RuA, boolean z) {
        A0E(this);
        if (!this.A0Z) {
            A0E(this);
            A0K(this, Collections.singletonList(interfaceC56006RuA), false);
            CiR();
            return;
        }
        A0E(this);
        int iA00 = A00();
        long jMax = this.A0G.A05.A0D() ? Math.max(0L, Math.max(this.A07, this.A06)) : Aho();
        this.A03++;
        List list = this.A0q;
        boolean z2 = false;
        if (!list.isEmpty()) {
            A0B(list.size());
        }
        ArrayList arrayListA09 = A09(Collections.singletonList(interfaceC56006RuA), 0);
        if (this.A0G.A00 == 1) {
            C6MV c6mv = new C6MV(this.A0H, list);
            C132716Ly c132716LyA07 = A07(A04(c6mv, this, iA00, jMax), c6mv, this, this.A0G);
            int i = c132716LyA07.A00;
            if (iA00 != -1 && i != 1) {
                if (!c6mv.A0D()) {
                    i = 2;
                    if (iA00 >= c6mv.A02) {
                        i = 4;
                    }
                }
            }
            C132716Ly c132716LyA01 = c132716LyA07.A01(i);
            if (!this.A0G.A08.A04.equals(c132716LyA01.A08.A04) && !this.A0G.A05.A0D()) {
                z2 = true;
            }
            C132716Ly c132716LyA012 = c132716LyA01.A05(null).A01(2);
            C6M7 c6m7 = this.A0m;
            long jA0B = Util.A0B(jMax);
            c6m7.A0L.Bmz(new C6NG(this.A0H, arrayListA09, iA00, jA0B), 27).A01();
            A0H(this, c132716LyA012, 1, 4, -1, jA0B, z2);
        }
    }

    @Override // p000X.InterfaceC165017nC
    public void Cor(InterfaceC56027RuY interfaceC56027RuY) {
        A0E(this);
        C6LQ c6lq = this.A0j;
        if (c6lq.A00) {
            C6LQ.A00(c6lq);
        }
        CopyOnWriteArraySet copyOnWriteArraySet = c6lq.A05;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            C6MI c6mi = (C6MI) it.next();
            Object obj = c6mi.A03;
            if (obj.equals(interfaceC56027RuY)) {
                InterfaceC161717hZ interfaceC161717hZ = c6lq.A04;
                c6mi.A02 = true;
                if (c6mi.A01) {
                    c6mi.A01 = false;
                    interfaceC161717hZ.BUm(c6mi.A00.A00(), obj);
                }
                copyOnWriteArraySet.remove(c6mi);
            }
        }
    }

    @Override // p000X.InterfaceC165017nC
    public void Cp3() {
        A0E(this);
        List list = this.A0q;
        int size = list.size();
        int iMin = Math.min(Integer.MAX_VALUE, size);
        if (0 >= size || 0 == iMin) {
            return;
        }
        int iAhj = Ahj();
        A0E(this);
        Timeline timeline = this.A0G.A05;
        int size2 = list.size();
        this.A03++;
        A0B(iMin);
        C6MV c6mv = new C6MV(this.A0H, list);
        C132716Ly c132716LyA07 = A07(A03(timeline, c6mv), c6mv, this, this.A0G);
        int i = c132716LyA07.A00;
        if (i != 1 && i != 4 && 0 < iMin && iMin == size2 && iAhj >= c132716LyA07.A05.A02()) {
            c132716LyA07 = c132716LyA07.A01(4);
        }
        C6M7 c6m7 = this.A0m;
        InterfaceC161787hg interfaceC161787hg = this.A0H;
        C6LR c6lr = (C6LR) c6m7.A0L;
        C132736Ma c132736MaA00 = C6LR.A00();
        c132736MaA00.A00 = c6lr.A00.obtainMessage(20, 0, iMin, interfaceC161787hg);
        c132736MaA00.A01 = c6lr;
        c132736MaA00.A01();
        A0H(this, c132716LyA07, 1, 7, -1, A01(this, c132716LyA07), !c132716LyA07.A08.A04.equals(this.A0G.A08.A04));
    }

    @Override // p000X.InterfaceC165147nR
    @Deprecated
    public void Csj() {
        A0E(this);
        CiR();
    }

    @Override // p000X.InterfaceC165147nR
    public void Czb(boolean z) {
        A0E(this);
        if (this.A0b) {
            return;
        }
        C6MJ c6mj = this.A10;
        if (z || c6mj.A00) {
            c6mj.A00(z);
        }
    }

    @Override // p000X.InterfaceC165147nR
    public void Czw(InterfaceC56037Rul interfaceC56037Rul) {
        A0E(this);
        A0J(this, interfaceC56037Rul, 4, 15);
    }

    @Override // p000X.InterfaceC165017nC
    public void D2s(boolean z) {
        A0E(this);
        C6ML c6ml = this.A0k;
        A0E(this);
        int iDHb = c6ml.DHb(z);
        int i = 1;
        if (z && iDHb != 1) {
            i = 2;
        }
        A0G(this, iDHb, i, z);
    }

    @Override // p000X.InterfaceC165017nC
    public void D2u(C6K1 c6k1) {
        A0E(this);
        C132716Ly c132716Ly = this.A0G;
        if (c132716Ly.A04.equals(c6k1)) {
            return;
        }
        if (this.A18) {
            this.A0m.A0L.Bmz(c6k1, 4).A01();
            return;
        }
        C132716Ly c132716LyA03 = c132716Ly.A03(c6k1);
        this.A03++;
        this.A0m.A0L.Bmz(c6k1, 4).A01();
        A0H(this, c132716LyA03, 1, 4, -1, -9223372036854775807L, false);
    }

    @Override // p000X.InterfaceC165017nC
    public void D3w(long j) {
        this.A0m.A0b.A02(j * 1000);
    }

    @Override // p000X.InterfaceC165017nC
    public void D45(int i) {
        A0E(this);
        if (this.A0O != i) {
            this.A0O = i;
            this.A0m.A0L.Bmy(11, i, 0).A01();
            C6LQ c6lq = this.A0j;
            c6lq.A03(new C54229Qyh(), 8);
            A0A();
            c6lq.A01();
        }
    }

    @Override // p000X.InterfaceC165147nR
    public void D4N(boolean z) {
        C6LA c6la;
        A0E(this);
        if (z != this.A0c) {
            this.A0c = z;
            ImmutableSet immutableSet = this.A0V.A00;
            if (!immutableSet.isEmpty()) {
                C6LD c6ld = (C6LD) this.A16;
                C6LA c6laA07 = c6ld.A07();
                if (z) {
                    this.A0Y = c6laA07.A0N;
                    C6LC c6lc = new C6LC(c6laA07);
                    C4GG it = immutableSet.iterator();
                    while (it.hasNext()) {
                        c6lc.A03(C18P.A08(it));
                    }
                    c6la = new C6LA(c6lc);
                } else {
                    C6LC c6lc2 = new C6LC(c6laA07);
                    c6lc2.A04(this.A0Y);
                    c6la = new C6LA(c6lc2);
                    this.A0Y = null;
                }
                if (!c6la.equals(c6laA07)) {
                    C6LD.A02(c6la, c6ld);
                    C6LC c6lc3 = new C6LC(c6ld.A07());
                    S0S.A02(c6lc3, c6la);
                    C6LD.A02(new C6LA(c6lc3), c6ld);
                }
            }
            this.A0m.A0L.Bmz(Boolean.valueOf(z), 29).A01();
            A0E(this);
            boolean z2 = this.A0G.A0F;
            C6ML c6ml = this.A0k;
            A0E(this);
            int iDHb = c6ml.DHb(z2);
            int i = 1;
            if (z2 && iDHb != 1) {
                i = 2;
            }
            A0G(this, iDHb, i, z2);
        }
    }

    @Override // p000X.InterfaceC165147nR
    public void D4R(C116795eF c116795eF) {
        A0E(this);
        if (c116795eF == null) {
            c116795eF = C116795eF.A03;
        }
        if (this.A0W.equals(c116795eF)) {
            return;
        }
        this.A0W = c116795eF;
        this.A0m.A0L.Bmz(c116795eF, 5).A01();
    }

    @Override // p000X.InterfaceC165147nR
    public void D6E(List list) {
        A0E(this);
        A0J(this, list, 2, 13);
    }

    @Override // p000X.InterfaceC165147nR
    public void D6G(InterfaceC161827hk interfaceC161827hk) {
        A0E(this);
        this.A0X = interfaceC161827hk;
        C6MZ.A00(A08(this.A12), interfaceC161827hk, 7);
    }

    @Override // p000X.InterfaceC165147nR
    public void D6X() {
        A0E(this);
        this.A0Q = 2;
        A0J(this, 2, 2, 4);
    }

    @Override // p000X.InterfaceC165147nR
    public int getAudioSessionId() {
        A0E(this);
        return this.A0N;
    }

    @Override // p000X.InterfaceC165017nC
    public void release() {
        String str;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        String str2 = Util.A02;
        synchronized (C115885cg.class) {
            str = C115885cg.A00;
        }
        AbstractC116545dq.A02(AbstractC10760Rg.A18("Release ", hexString, " [", "ExoPlayerLib/2.8.1", "] [", str2, "] [", str, "]"));
        A0E(this);
        this.A10.A00(false);
        this.A0n.release();
        this.A13.D4u(false);
        this.A14.D4u(false);
        this.A0k.release();
        C6M7 c6m7 = this.A0m;
        synchronized (c6m7) {
            if (!c6m7.A19 && c6m7.A0G.getThread().isAlive()) {
                ((C6LR) c6m7.A0L).A00.sendEmptyMessage(7);
                long jElapsedRealtime = c6m7.A0B;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() + jElapsedRealtime;
                boolean z = false;
                while (!c6m7.A19 && jElapsedRealtime > 0) {
                    try {
                        c6m7.wait(jElapsedRealtime);
                    } catch (InterruptedException unused) {
                        z = true;
                    }
                    jElapsedRealtime = jElapsedRealtime2 - SystemClock.elapsedRealtime();
                }
                if (z) {
                    AnonymousClass001.A16();
                }
                boolean z2 = c6m7.A19;
                if (!z2) {
                    C6LQ c6lq = this.A0j;
                    c6lq.A03(new C54229Qyh(2), 10);
                    c6lq.A01();
                }
            }
        }
        this.A0j.A02();
        ((C6LR) this.A0i).A00.removeCallbacksAndMessages(null);
        C5Jz c5Jz = this.A17;
        InterfaceC165137nQ interfaceC165137nQ = this.A0o;
        c5Jz.removeEventListener(interfaceC165137nQ);
        C132716Ly c132716LyA01 = this.A0G.A01(1);
        this.A0G = c132716LyA01;
        C132716Ly c132716LyA06 = c132716LyA01.A06(c132716LyA01.A08);
        this.A0G = c132716LyA06;
        c132716LyA06.A0H = c132716LyA06.A0I;
        this.A0G.A0J = 0L;
        interfaceC165137nQ.release();
        this.A16.A05();
        Surface surface = this.A08;
        if (surface != null) {
            surface.release();
            this.A08 = null;
        }
        this.A0E = C6MG.A01;
        this.A0b = true;
    }

    @Override // p000X.InterfaceC165017nC
    public void stop() {
        A0E(this);
        A0E(this);
        C6ML c6ml = this.A0k;
        A0E(this);
        c6ml.DHb(this.A0G.A0F);
        A0C(null);
        AbstractC40221pF abstractC40221pF = C6MG.A02;
        this.A0E = new C6MG(ImmutableList.m410of());
    }
}
