package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.WindowManager;
import com.facebook.cameracore.mediapipeline.arengineservices.interfaces.EffectServiceHost;
import com.facebook.cameracore.mediapipeline.services.audio.interfaces.AudioPlatformComponentHost;
import com.facebook.orca.R;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.tigon.tigonhuc.HucClient;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.8D2 */
/* loaded from: classes5.dex */
public final class C8D2 {
    public int A00;
    public long A01;
    public WindowManager A02;
    public C8E2 A03;
    public InterfaceC22159Agn A04;
    public C8D6 A05;
    public A6J A06;
    public A6J A07;
    public A6J A08;
    public C54352R1z A09;
    public InterfaceC55790Rpg A0A;
    public QHH A0B;
    public InterfaceC22256Aic A0C;
    public TGW A0D;
    public C174978Eu A0E;
    public InterfaceC55935Rsm A0F;
    public Integer A0G;
    public Integer A0H;
    public Integer A0I;
    public WeakReference A0J;
    public HashMap A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public C174568Da A0O;
    public C58796Tco A0P;
    public final Context A0Q;
    public final Handler A0R;
    public final C53937QjI A0S;
    public final C174648Di A0T;
    public final InterfaceC21929Acn A0U;
    public final C174668Dk A0V;
    public final InterfaceC22225Ai3 A0W;
    public final C174698Dn A0X;
    public final C174348Cb A0Y;
    public final C174348Cb A0Z;
    public final C8D7 A0a;
    public final C8DP A0b;
    public final C8D3 A0c;
    public final InterfaceC55907Rs9 A0d;
    public final InterfaceC56158Rwx A0e;
    public final InterfaceC22331Ajs A0f;
    public final InterfaceC22205Ahf A0g;
    public final ArrayList A0j;
    public final Map A0k;
    public final ExecutorService A0l;
    public final C174678Dl A0m;
    public final InterfaceC55641Rm4 A0n;
    public final InterfaceC22229Ai7 A0o;
    public volatile boolean A0q;
    public final Object A0h = new Object();
    public volatile boolean A0r = false;
    public volatile WeakReference A0p = new WeakReference(null);
    public final Object A0i = new Object();

    /* JADX WARN: Type inference failed for: r0v26, types: [X.8Dl] */
    public C8D2(Context context, Handler handler, HandlerThread handlerThread, InterfaceC21929Acn interfaceC21929Acn, InterfaceC22225Ai3 interfaceC22225Ai3, C174348Cb c174348Cb, InterfaceC56158Rwx interfaceC56158Rwx, ExecutorService executorService, int i, boolean z) {
        InterfaceC56158Rwx c174988Ev = interfaceC56158Rwx;
        this.A0R = handler;
        C8D3 c8d3 = new C8D3();
        this.A0c = c8d3;
        this.A0g = new InterfaceC22205Ahf(this) { // from class: X.8D4
            public final WeakReference A00;

            {
                this.A00 = new WeakReference(this);
            }

            @Override // p000X.InterfaceC22205Ahf
            public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
                C8D2 c8d2 = (C8D2) this.A00.get();
                if (c8d2 == null || interfaceC55820RqG.BLR() != C8F8.A07) {
                    return;
                }
                c8d2.A0K = ((AHL) interfaceC55820RqG).A00;
            }

            @Override // p000X.InterfaceC22205Ahf
            public void CmM(InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
                InterfaceC55820RqG ahr;
                C8D2 c8d2 = (C8D2) this.A00.get();
                if (c8d2 != null) {
                    if (!(interfaceC55821RqH != null)) {
                        throw AnonymousClass001.A0L("Null listener registered");
                    }
                    C8D3 c8d32 = c8d2.A0c;
                    Map map = c8d32.A00;
                    synchronized (map) {
                        C8F9 c8f9 = (C8F9) map.get(c8f8);
                        if (c8f9 == null) {
                            c8f9 = new C8F9();
                            map.put(c8f8, c8f9);
                        }
                        if (C8D3.A00(c8d32, interfaceC55821RqH, c8f8) == null) {
                            c8f9.A01(new WeakReference(interfaceC55821RqH));
                        }
                    }
                    C8D2.A04(c8d2);
                    InterfaceC22256Aic interfaceC22256Aic = c8d2.A0C;
                    if (interfaceC22256Aic != null) {
                        AbstractC201849hz abstractC201849hz = AbstractC201849hz.$redex_init_class;
                        switch (c8f8.ordinal()) {
                            case 5:
                                ahr = new AHR(interfaceC22256Aic.B7D(), interfaceC22256Aic.B73());
                                break;
                            case 6:
                                A6J a6j = c8d2.A07;
                                ahr = new AHQ((a6j == null || a6j.A0B.ordinal() == 1) ? C0RG.A01 : C0RG.A00);
                                break;
                            case 7:
                                A6J a6j2 = c8d2.A07;
                                if (a6j2 == null || (ahr = a6j2.A08()) == null) {
                                    ahr = new AHS(0, 0);
                                    break;
                                }
                                break;
                            case 13:
                                ahr = C8D2.A00(c8d2.A0G);
                                if (ahr == null) {
                                    return;
                                }
                                break;
                            case 14:
                                InterfaceC22159Agn interfaceC22159Agn = c8d2.A04;
                                if (interfaceC22159Agn != null) {
                                    ahr = new AHT(interfaceC22159Agn.getWidth(), c8d2.A04.getHeight(), c8d2.A04.AjX());
                                    break;
                                } else {
                                    return;
                                }
                            case 23:
                                ahr = new AHK(c8d2.A0D);
                                break;
                            default:
                                return;
                        }
                        c8d32.A01(c8d2.A0b, ahr);
                    }
                }
            }

            @Override // p000X.InterfaceC22205Ahf
            public void DGt(InterfaceC55821RqH interfaceC55821RqH) {
                C8D2 c8d2 = (C8D2) this.A00.get();
                if (c8d2 != null) {
                    C8D3 c8d32 = c8d2.A0c;
                    Map map = c8d32.A00;
                    synchronized (map) {
                        Iterator itA0v = C18O.A0v(map);
                        while (itA0v.hasNext()) {
                            c8d32.A02(interfaceC55821RqH, (C8F8) itA0v.next());
                        }
                    }
                    C8D2.A04(c8d2);
                }
            }

            @Override // p000X.InterfaceC22205Ahf
            public void DGv(InterfaceC55821RqH interfaceC55821RqH, C8F8 c8f8) {
                C8D2 c8d2 = (C8D2) this.A00.get();
                if (c8d2 != null) {
                    AnonymousClass066.A06(AnonymousClass001.A1S(interfaceC55821RqH), "Null listener unregistered");
                    c8d2.A0c.A02(interfaceC55821RqH, c8f8);
                    C8D2.A04(c8d2);
                }
            }
        };
        this.A0Y = c174348Cb;
        this.A0Q = context;
        this.A0W = interfaceC22225Ai3;
        this.A0k = new HashMap();
        C8D5 c8d5 = new C8D5(context.getResources());
        this.A0d = c8d5;
        boolean z2 = true;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            z2 = false;
        }
        String strA0V = AbstractC10760Rg.A0V("Invalid value passed as device rotation, must be a Surface rotation enum value. Value = ", i);
        if (!z2) {
            throw AnonymousClass001.A0L(strA0V);
        }
        this.A00 = i;
        c174988Ev = interfaceC56158Rwx == null ? new C174988Ev() : c174988Ev;
        this.A0e = c174988Ev;
        this.A05 = new C8D6(this);
        C8D7 c8d7 = new C8D7();
        this.A0a = c8d7;
        InterfaceC22331Ajs interfaceC22331Ajs = c174348Cb.A01;
        c8d7.A04 = interfaceC22331Ajs.BXU(76);
        if (c8d7.A04) {
            if (c8d7.A00 == null) {
                c8d7.A00 = new C21058A0l();
            }
            if (c8d7.A02 == null) {
                c8d7.A02 = new C205219oR();
            }
            if (c8d7.A01 == null) {
                C21068A0z c21068A0z = new C21068A0z();
                c8d7.A01 = c21068A0z;
                c21068A0z.A03 = new Object() { // from class: X.9oQ
                    public C205209oQ() {
                    }
                };
            }
        } else {
            c8d7.A00 = null;
            c8d7.A02 = null;
            C21068A0z c21068A0z2 = c8d7.A01;
            if (c21068A0z2 != null) {
                C21068A0z.A00(c21068A0z2);
                c8d7.A01 = null;
            }
        }
        this.A0b = new C8DP(handlerThread, this.A05, c174348Cb, c8d7, new C8DD(c174348Cb, c8d7, c8d5, new C8D8(false)), c8d3, C8DM.A01(interfaceC22331Ajs.BXU(75) ? 3 : 2), c174988Ev, new C8D8(false), Collections.emptyList(), i, z);
        this.A0U = interfaceC21929Acn;
        this.A0j = new ArrayList();
        A08(C0RG.A00);
        this.A0n = new InterfaceC55641Rm4() { // from class: X.8Dh
            @Override // p000X.InterfaceC55641Rm4
            public AudioPlatformComponentHost Aa6() {
                EffectServiceHost effectServiceHostA02;
                C174978Eu c174978Eu = this.A00.A0E;
                if (c174978Eu == null) {
                    return null;
                }
                C174938Ep c174938Ep = c174978Eu.A0X;
                if (c174938Ep.A0D == null || (effectServiceHostA02 = c174938Ep.A02()) == null) {
                    return null;
                }
                return effectServiceHostA02.getAudioPlatformComponentHost();
            }
        };
        this.A0T = new C174648Di(this);
        this.A0V = new C174668Dk(new C174658Dj(this));
        this.A0m = new Object() { // from class: X.8Dl
        };
        this.A0o = new InterfaceC22229Ai7() { // from class: X.8Dm
            @Override // p000X.InterfaceC22229Ai7
            public void A8h(String str, String str2) {
                this.A00.A0e.BpH(19, str, str2);
            }

            @Override // p000X.InterfaceC22229Ai7
            public InterfaceC56158Rwx Any() {
                return this.A00.A0e;
            }

            @Override // p000X.InterfaceC22229Ai7
            public void Bgh(String str) {
                this.A00.A0e.C3f(19, str);
            }

            @Override // p000X.InterfaceC22229Ai7
            public void Bgm(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, Map map, long j) {
                this.A00.A0e.Bgm(abstractC52316PkX, str, str2, str3, str4, map, j);
            }

            @Override // p000X.InterfaceC22229Ai7
            public void Bgo(AbstractC52316PkX abstractC52316PkX, String str, String str2, String str3, String str4, String str5, long j) {
                this.A00.A0e.Bgo(abstractC52316PkX, str, str2, str3, str4, str5, j);
            }

            @Override // p000X.InterfaceC22229Ai7
            public void D3s(String str) {
                this.A00.A0e.Adl().D6T(str);
            }

            @Override // p000X.InterfaceC22229Ai7
            public void DBQ(String str, Throwable th) {
                this.A00.A0e.DBO(str, th, false);
            }
        };
        this.A02 = (WindowManager) this.A0Q.getSystemService("window");
        this.A0Z = c174348Cb;
        this.A0l = executorService;
        this.A0f = interfaceC22331Ajs;
        if (interfaceC22225Ai3 == null) {
            AnonymousClass066.A00(interfaceC22225Ai3);
            throw C0RU.createAndThrow();
        }
        InterfaceC56158Rwx interfaceC56158Rwx2 = this.A0e;
        this.A0X = new C174698Dn(interfaceC56158Rwx2);
        A0F();
        this.A0S = C174808Dy.A00(context, interfaceC56158Rwx2, interfaceC22331Ajs, interfaceC56158Rwx2.B7f());
        this.A03 = new C8E2(this);
        A06(this);
        this.A0B = null;
    }

    public static AHF A00(Integer num) {
        if (num == null) {
            return null;
        }
        AHF ahf = new AHF();
        ahf.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ahf;
    }

    public static void A01(SurfaceView surfaceView, C8D2 c8d2) {
        Map map = c8d2.A0k;
        AnonymousClass066.A06(AnonymousClass001.A1T(map.get(surfaceView)), "SurfaceView already added");
        C9C9 c9c9 = new C9C9();
        c9c9.A00 = surfaceView;
        c9c9.A01 = C8DT.A06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC190668yN) c9c9).A02.set(null);
        map.put(surfaceView, c9c9);
        c8d2.A0M(c9c9);
    }

    public static void A02(TextureView textureView, C8D2 c8d2, EnumC52169Pdz enumC52169Pdz, C206119q6 c206119q6, C8DT c8dt) {
        Map map = c8d2.A0k;
        AnonymousClass066.A06(AnonymousClass001.A1T(map.get(textureView)), "TextureView already added");
        TextureViewSurfaceTextureListenerC190698yQ textureViewSurfaceTextureListenerC190698yQ = new TextureViewSurfaceTextureListenerC190698yQ();
        textureViewSurfaceTextureListenerC190698yQ.A04 = C8DT.A06;
        textureViewSurfaceTextureListenerC190698yQ.A02 = textureView;
        textureViewSurfaceTextureListenerC190698yQ.A01 = textureView.getSurfaceTextureListener();
        textureViewSurfaceTextureListenerC190698yQ.A00 = textureView.isAvailable() ? new Surface(textureView.getSurfaceTexture()) : null;
        textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC190698yQ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC190668yN) textureViewSurfaceTextureListenerC190698yQ).A02.set(c206119q6);
        if (enumC52169Pdz != null) {
            textureViewSurfaceTextureListenerC190698yQ.A03 = enumC52169Pdz;
        }
        if (c8dt != null) {
            textureViewSurfaceTextureListenerC190698yQ.A04 = c8dt;
        }
        map.put(textureView, textureViewSurfaceTextureListenerC190698yQ);
        c8d2.A0M(textureViewSurfaceTextureListenerC190698yQ);
    }

    public static void A03(PeY peY, C8D2 c8d2) {
        C53568QOk c53568QOk = new C53568QOk(null, null, peY, null, null, null, null, null, null, null, null, Collections.emptyMap(), 0.0f, false, false);
        if (A09(c8d2)) {
            c8d2.A06.A09(c53568QOk);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(C8D2 c8d2) {
        A6J a6j;
        WeakReference weakReferenceA1C;
        C190628yJ c190628yJ;
        C8D3 c8d3 = c8d2.A0c;
        boolean zA03 = c8d3.A03(C8F8.A0L);
        boolean zA032 = c8d3.A03(C8F8.A0M);
        boolean zA033 = c8d3.A03(C8F8.A0A);
        if (c8d2.A0M != zA03) {
            c8d2.A0M = zA03;
            A6J a6j2 = c8d2.A08;
            if (a6j2 != null && A6J.A07(a6j2) && a6j2.A0a != zA03) {
                a6j2.A0a = zA03;
                boolean z = false;
                if (zA03) {
                    A6J.A01(a6j2);
                    if (a6j2.A0O != null) {
                        if ((a6j2.A0V == C0RG.A00 && a6j2.A0K.A01.BXU(88)) || (a6j2.A0V == C0RG.A01 && a6j2.A0K.A01.BXU(91))) {
                            z = true;
                        }
                        c190628yJ = a6j2.A0O;
                        if (c190628yJ.A0M != z) {
                            c190628yJ.A03 = 0L;
                            c190628yJ.A01 = 0;
                            c190628yJ.A00 = 0;
                            c190628yJ.A0M = z;
                            if (!c190628yJ.A0M && c190628yJ.A0A.get() > 0) {
                                C190628yJ.A00(c190628yJ);
                            }
                        }
                    }
                } else {
                    InterfaceC22263Aij interfaceC22263Aij = a6j2.A07;
                    if (interfaceC22263Aij != null) {
                        interfaceC22263Aij.Coj(a6j2.A0H);
                    }
                    c190628yJ = a6j2.A0O;
                    if (c190628yJ != null) {
                        if (c190628yJ.A0M != z) {
                        }
                    }
                }
            }
        }
        if (c8d2.A0L != zA033) {
            c8d2.A0L = zA033;
            HashMap map = c8d2.A0K;
            if (map != null && (a6j = c8d2.A08) != null && a6j.A0V == C0RG.A01 && a6j.A0Z != zA033) {
                a6j.A0Z = zA033;
                a6j.A0W = map;
                if (a6j.A07 != null) {
                    a6j.A07.BkQ(new C53568QOk(null, null, null, null, null, Boolean.valueOf(a6j.A0Z), null, null, null, null, map, Collections.emptyMap(), 0.0f, false, false));
                    C200009cx c200009cx = a6j.A0H.A00;
                    C205199oP c205199oP = c200009cx.A00;
                    if (zA033) {
                        weakReferenceA1C = AbstractC93734aB.A1C(c200009cx);
                    } else {
                        WeakReference weakReference = c205199oP.A00;
                        if (weakReference != null) {
                            weakReference.clear();
                            weakReferenceA1C = null;
                        }
                    }
                    c205199oP.A00 = weakReferenceA1C;
                }
            }
        }
        if (c8d2.A0N != zA032) {
            c8d2.A0N = zA032;
            A6J a6j3 = c8d2.A08;
            if (a6j3 == null || a6j3.A0V != C0RG.A01 || a6j3.A0b == zA032) {
                return;
            }
            a6j3.A0b = zA032;
            InterfaceC22263Aij interfaceC22263Aij2 = a6j3.A07;
            if (interfaceC22263Aij2 != null) {
                interfaceC22263Aij2.BkQ(new C53568QOk(null, null, null, null, null, null, Boolean.valueOf(zA032), null, null, null, null, Collections.emptyMap(), 0.0f, false, false));
            }
        }
    }

    public static void A05(C8D2 c8d2) {
        synchronized (c8d2.A0h) {
            c8d2.A0q = false;
            c8d2.A09 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(final C8D2 c8d2) {
        C8E3 c8e3;
        Handler handler;
        InterfaceC22210Ahn c8ee;
        C8E8 c8e8;
        InterfaceC55790Rpg interfaceC55790Rpg;
        InterfaceC55935Rsm r72;
        InterfaceC55790Rpg interfaceC55790Rpg2;
        InterfaceC55935Rsm interfaceC55935Rsm = c8d2.A0F;
        if (interfaceC55935Rsm != null) {
            interfaceC55935Rsm.release();
            c8d2.A0F = null;
        }
        if (c8d2.A0B != null) {
            WeakReference weakReference = c8d2.A0J;
            if (weakReference != null) {
                boolean z = weakReference.get() != null;
                AnonymousClass066.A04(z);
                c8d2.A0J.get();
                Context context = c8d2.A0Q;
                QHH qhh = c8d2.A0B;
                synchronized (c8d2) {
                    interfaceC55790Rpg2 = c8d2.A0A;
                    if (interfaceC55790Rpg2 == null) {
                        interfaceC55790Rpg2 = new InterfaceC55790Rpg() { // from class: X.8EN
                            @Override // p000X.InterfaceC55790Rpg
                            public /* bridge */ /* synthetic */ void A7D(InterfaceC55622Rlk interfaceC55622Rlk, Object obj) {
                                InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
                                if (interfaceC22252AiY != null) {
                                    this.A00.A0M(interfaceC22252AiY);
                                }
                            }

                            @Override // p000X.InterfaceC55790Rpg
                            public /* bridge */ /* synthetic */ void CpL(Object obj) {
                                InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
                                if (interfaceC22252AiY != null) {
                                    this.A00.A0b.A04(interfaceC22252AiY);
                                }
                            }
                        };
                        c8d2.A0A = interfaceC55790Rpg2;
                    }
                }
                C174348Cb c174348Cb = c8d2.A0Z;
                Handler handler2 = c8d2.A0R;
                InterfaceC22229Ai7 interfaceC22229Ai7 = c8d2.A0o;
                C24750yX.A0G(context, 0);
                C24750yX.A0G(qhh, 1);
                C24750yX.A0G(c174348Cb, 3);
                C24750yX.A0G(handler2, 4);
                C24750yX.A0G(interfaceC22229Ai7, 5);
                r72 = new R72(context, handler2, interfaceC55790Rpg2, qhh, c174348Cb.A01, interfaceC22229Ai7);
            }
        } else {
            C53937QjI c53937QjI = c8d2.A0S;
            Handler handler3 = c8d2.A0R;
            InterfaceC55641Rm4 interfaceC55641Rm4 = c8d2.A0n;
            InterfaceC22229Ai7 interfaceC22229Ai72 = c8d2.A0o;
            InterfaceC22331Ajs interfaceC22331Ajs = c8d2.A0Z.A01;
            if (c53937QjI != null) {
                C24750yX.A0G(handler3, 0);
                C24750yX.A0G(interfaceC55641Rm4, 1);
                C24750yX.A0G(interfaceC22229Ai72, 2);
                C24750yX.A0G(interfaceC22331Ajs, 5);
                c8e3 = new C8E3();
                C8E8 c8e82 = new C8E8(c8e3, interfaceC22229Ai72, new C8E4(handler3, interfaceC22331Ajs, interfaceC22229Ai72));
                handler = c8e82.A08;
                c8e82.A0B.A04 = new C8EC(handler, interfaceC22331Ajs, interfaceC22229Ai72);
                c8ee = c53937QjI.A02(interfaceC55641Rm4);
                c8e8 = c8e82;
            } else {
                C24750yX.A0G(handler3, 0);
                C24750yX.A0G(interfaceC22229Ai72, 2);
                C24750yX.A0G(interfaceC22331Ajs, 4);
                c8e3 = new C8E3();
                C8E8 c8e83 = new C8E8(c8e3, interfaceC22229Ai72, new C8E4(handler3, interfaceC22331Ajs, interfaceC22229Ai72));
                handler = c8e83.A08;
                c8e83.A0B.A04 = new C8EC(handler, interfaceC22331Ajs, interfaceC22229Ai72);
                C24750yX.A0C(handler);
                c8ee = new C8EE(handler, interfaceC55641Rm4, interfaceC22331Ajs, interfaceC22229Ai72);
                c8e8 = c8e83;
            }
            c8e8.A01(new C8EH(handler, c8ee, interfaceC22331Ajs, c8e3, interfaceC22229Ai72));
            synchronized (c8d2) {
                interfaceC55790Rpg = c8d2.A0A;
                if (interfaceC55790Rpg == null) {
                    interfaceC55790Rpg = new InterfaceC55790Rpg() { // from class: X.8EN
                        @Override // p000X.InterfaceC55790Rpg
                        public /* bridge */ /* synthetic */ void A7D(InterfaceC55622Rlk interfaceC55622Rlk, Object obj) {
                            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
                            if (interfaceC22252AiY != null) {
                                this.A00.A0M(interfaceC22252AiY);
                            }
                        }

                        @Override // p000X.InterfaceC55790Rpg
                        public /* bridge */ /* synthetic */ void CpL(Object obj) {
                            InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) obj;
                            if (interfaceC22252AiY != null) {
                                this.A00.A0b.A04(interfaceC22252AiY);
                            }
                        }
                    };
                    c8d2.A0A = interfaceC55790Rpg;
                }
            }
            c8e8.A01(new C8EO(handler, interfaceC55790Rpg, interfaceC22331Ajs, c8e3, interfaceC22229Ai72));
            r72 = c8e8;
        }
        c8d2.A0F = r72;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r5v0 X.8D2) */
    public static synchronized void A07(C8D2 c8d2) {
        InterfaceC22222Ahz interfaceC22222Ahz;
        synchronized (c8d2) {
            InterfaceC22256Aic interfaceC22256Aic = c8d2.A0C;
            if (interfaceC22256Aic != null) {
                if (interfaceC22256Aic.Cq7()) {
                    InterfaceC22222Ahz interfaceC22222Ahz2 = c8d2.A0O;
                    interfaceC22222Ahz = interfaceC22222Ahz2;
                    if (interfaceC22222Ahz2 == null) {
                        C174568Da c174568Da = new C174568Da();
                        c8d2.A0O = c174568Da;
                        interfaceC22222Ahz = c174568Da;
                    }
                } else {
                    C58796Tco c58796Tco = c8d2.A0P;
                    if (c58796Tco == null) {
                        c58796Tco = new C58796Tco();
                        c8d2.A0P = c58796Tco;
                    }
                    c58796Tco.A02 = Long.valueOf(TimeUnit.NANOSECONDS.convert(1L, TimeUnit.SECONDS) / 30);
                    interfaceC22222Ahz = c8d2.A0P;
                }
                C8DP.A00(c8d2.A0b, interfaceC22222Ahz, 19);
            }
        }
    }

    private void A08(Integer num) {
        synchronized (this.A0i) {
            this.A0H = num;
        }
    }

    public static boolean A09(C8D2 c8d2) {
        return c8d2.A0I == C0RG.A00 && c8d2.A06 != null;
    }

    public TGW A0A(View view) {
        TGW tgw = this.A0D;
        if (tgw == null) {
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(view);
            TGW tgw2 = new TGW();
            tgw2.A00 = weakReferenceA1C;
            this.A0D = tgw2;
        } else {
            tgw.A02(AbstractC93734aB.A1C(view));
        }
        this.A04 = new A9X(this);
        return this.A0D;
    }

    public void A0B() {
        if (A0S(C0RG.A0C) && A09(this)) {
            A6J a6j = this.A06;
            synchronized (a6j) {
                CountDownLatch countDownLatch = a6j.A0X;
                InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
                if (interfaceC22263Aij != null) {
                    interfaceC22263Aij.AGH(new C90T(a6j, countDownLatch, 1), null, false);
                    a6j.A07.CwZ(null);
                    a6j.A0f = false;
                    a6j.A0e = false;
                    a6j.A0Y.set(false);
                }
            }
        }
    }

    public void A0C() {
        Integer num = C0RG.A0C;
        synchronized (this.A0i) {
            if (this.A0H != num) {
                this.A0H = num;
                C8DP c8dp = this.A0b;
                synchronized (c8dp.A05) {
                    Handler handler = c8dp.A00;
                    handler.removeMessages(3);
                    handler.removeMessages(4);
                    C8DP.A01(c8dp, C18N.A1Z(), 14);
                    c8dp.A08 = true;
                }
                this.A0C = null;
                this.A04 = null;
                this.A05 = null;
                InterfaceC56158Rwx interfaceC56158Rwx = this.A0e;
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.destroy();
                }
            }
        }
        C53937QjI c53937QjI = this.A0S;
        if (c53937QjI != null) {
            c53937QjI.A0G.A05.A01("d");
            c53937QjI.A09.post(new RLZ(c53937QjI));
        }
        InterfaceC55935Rsm interfaceC55935Rsm = this.A0F;
        if (interfaceC55935Rsm != null) {
            interfaceC55935Rsm.release();
            this.A0F = null;
        }
    }

    public void A0D() {
        C54352R1z c54352R1z;
        A08(C0RG.A01);
        C8DP c8dp = this.A0b;
        Handler handler = c8dp.A00;
        handler.removeMessages(3);
        handler.removeMessages(4);
        C8DP.A01(c8dp, C18N.A1Z(), 5);
        A03(PeY.A03, this);
        InterfaceC55935Rsm interfaceC55935Rsm = this.A0F;
        if (interfaceC55935Rsm != null) {
            interfaceC55935Rsm.DDN(true);
        }
        synchronized (this.A0h) {
            if (this.A0q && (c54352R1z = this.A09) != null) {
                c54352R1z.A02.post(new RunnableC54734RLe(c54352R1z));
            }
        }
        C53937QjI c53937QjI = this.A0S;
        if (c53937QjI != null) {
            c53937QjI.A05();
        }
    }

    public void A0E() {
        A08(C0RG.A00);
        C8DP.A01(this.A0b, new Object[0], 6);
    }

    public void A0F() {
        ArrayList arrayList = new ArrayList();
        C174708Do c174708Do = new C174708Do();
        C174728Dq c174728Dq = c174708Do.A02;
        c174728Dq.A01 = 480;
        c174728Dq.A02(c174728Dq.A03, c174728Dq.A00);
        arrayList.add(c174708Do);
        arrayList.add(new InterfaceC22239AiJ() { // from class: X.8Dw
            public final C174728Dq A02 = new C174728Dq(new InterfaceC22087AfU() { // from class: X.8Dx
                @Override // p000X.InterfaceC22087AfU
                public C174378Ce AVb(int i, int i2) {
                    return new C174378Ce(i, i2);
                }

                @Override // p000X.InterfaceC22087AfU
                public C174378Ce AVc(int i, int i2, int i3) {
                    return AbstractC174778Dv.A00(new C174378Ce(i, i2), i3, i3);
                }
            }, 1);
            public int A01 = 1;
            public int A00 = 1;

            @Override // p000X.InterfaceC22239AiJ
            public C8F7 ApW() {
                return C8F7.A04;
            }

            @Override // p000X.InterfaceC22239AiJ
            public boolean BRn() {
                C174728Dq c174728Dq2 = this.A02;
                C8F7 c8f7 = C8F7.A04;
                ArrayList arrayList2 = c174728Dq2.A06.A00;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    if (((C8DH) arrayList2.get(i)).BXF(c8f7)) {
                        return true;
                    }
                }
                return false;
            }

            @Override // p000X.InterfaceC22239AiJ
            public void BTV(InterfaceC55907Rs9 interfaceC55907Rs9) {
                release();
                C174728Dq c174728Dq2 = this.A02;
                C208149uP c208149uP = new C208149uP(interfaceC55907Rs9, R.raw.rgba_vs, R.raw.rgba_fs, false);
                if (c174728Dq2.A0B != null) {
                    C208149uP c208149uP2 = c174728Dq2.A0B;
                    QZg qZg = c208149uP2.A02;
                    if (qZg != null) {
                        qZg.A01();
                        c208149uP2.A02 = null;
                    }
                    c208149uP2.A03.A02();
                }
                c174728Dq2.A0B = c208149uP;
                c174728Dq2.A02(this.A01, this.A00);
            }

            @Override // p000X.InterfaceC22239AiJ
            public boolean CjD(C8DF c8df, boolean z) {
                C174728Dq c174728Dq2 = this.A02;
                if (c174728Dq2.A04(c8df, z)) {
                    return true;
                }
                Iterator it = c174728Dq2.A06.A00.iterator();
                while (it.hasNext()) {
                    if (((C8DH) it.next()).AVN()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // p000X.InterfaceC22239AiJ
            public void Cv1() {
                this.A02.A01();
            }

            @Override // p000X.InterfaceC22239AiJ
            public void Czu(boolean z) {
                this.A02.A04 = z;
            }

            @Override // p000X.InterfaceC22239AiJ
            public void D3r(List list) {
                this.A02.A03(this, list);
            }

            @Override // p000X.InterfaceC22239AiJ
            public void D4j(int i, int i2) {
                this.A01 = i;
                this.A00 = i2;
                this.A02.A02(i, i2);
            }

            @Override // p000X.InterfaceC22239AiJ
            public void release() {
                this.A02.A00();
            }
        });
        C8DP.A00(this.A0b, arrayList, 26);
    }

    public void A0G() {
        InterfaceC55935Rsm interfaceC55935Rsm = this.A0F;
        Integer numB93 = interfaceC55935Rsm != null ? interfaceC55935Rsm.B93() : C0RG.A0u;
        if (numB93 == C0RG.A0Y || numB93 == C0RG.A0N || numB93 == C0RG.A0C) {
            A03(PeY.A03, this);
        }
        this.A0e.C3f(19, "recording_camera_stop_finished");
        InterfaceC55935Rsm interfaceC55935Rsm2 = this.A0F;
        if (interfaceC55935Rsm2 != null) {
            interfaceC55935Rsm2.DDN(false);
        }
    }

    public void A0H(int i) {
        InterfaceC55935Rsm interfaceC55935Rsm;
        if (this.A00 == i || (interfaceC55935Rsm = this.A0F) == null) {
            return;
        }
        interfaceC55935Rsm.DDN(false);
        this.A00 = i;
        C8DP c8dp = this.A0b;
        if (c8dp != null) {
            Integer numValueOf = Integer.valueOf(i);
            Handler handler = c8dp.A00;
            if (handler.getLooper() == Looper.myLooper()) {
                C8DP.A00(c8dp, numValueOf, 24);
            } else {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                synchronized (c8dp.A05) {
                    if (!c8dp.A08) {
                        boolean zSendMessage = handler.sendMessage(handler.obtainMessage(24, 1, 0, new Pair(numValueOf, new C21118A9a(countDownLatch, c8dp, 0))));
                        if (zSendMessage) {
                            try {
                                if (!countDownLatch.await(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS)) {
                                    c8dp.A04.DBO("MediaPipeline::sendBlockingMessage", new Exception("Camera wants to DEADLOCK. Contact @akuszczak (or Camera SDK) with steps and rageshake"), true);
                                }
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        }
        if (!A09(this)) {
            if (c8dp != null) {
                C8DP.A01(c8dp, new Object[0], 25);
                return;
            }
            return;
        }
        A6J a6j = this.A06;
        int i2 = this.A00;
        A9C a9c = new A9C(this);
        synchronized (a6j) {
            InterfaceC22263Aij interfaceC22263Aij = a6j.A07;
            if (interfaceC22263Aij != null) {
                C208129uN c208129uN = a6j.A0C;
                if (c208129uN != null) {
                    int i3 = c208129uN.A04;
                    int i4 = c208129uN.A03;
                    int i5 = c208129uN.A01;
                    int i6 = c208129uN.A00;
                    int i7 = c208129uN.A07;
                    int i8 = c208129uN.A06;
                    int i9 = c208129uN.A02;
                    C207269sa c207269sa = c208129uN.A08;
                    C208129uN c208129uN2 = new C208129uN();
                    c208129uN2.A04 = i3;
                    c208129uN2.A03 = i4;
                    c208129uN2.A01 = i5;
                    c208129uN2.A00 = i6;
                    c208129uN2.A07 = i7;
                    c208129uN2.A06 = i8;
                    c208129uN2.A02 = i9;
                    c208129uN2.A05 = i2;
                    c208129uN2.A08 = c207269sa;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    a6j.A0C = c208129uN2;
                }
                interfaceC22263Aij.D4D(new A9F(a9c, a6j, i2), i2);
            }
        }
    }

    public void A0I(RectF rectF, InterfaceC22296AjJ interfaceC22296AjJ, C174378Ce c174378Ce, File file, boolean z, boolean z2) {
        if (this.A0C == null) {
            interfaceC22296AjJ.BtW(new C9TT(HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, "Cannot take snapshot. mInput is null"));
            return;
        }
        synchronized (this.A0h) {
            if (this.A0r) {
                interfaceC22296AjJ.BtW(new C51784P2p(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS, "Already taking preview photo."));
                return;
            }
            this.A0r = true;
            if (z2) {
                this.A0e.C3h(z ? 16 : 7);
            }
            C9CC c9cc = (C9CC) this.A0p.get();
            if (c9cc == null) {
                c9cc = new C9CC(this.A0W);
            }
            this.A0p = AbstractC93734aB.A1C(c9cc);
            C174378Ce c174378CeA00 = AbstractC174778Dv.A00(c174378Ce, this.A0C.AtR(), this.A0C.AtG());
            int i = c174378CeA00.A01;
            int i2 = c174378CeA00.A00;
            c9cc.A02 = i;
            c9cc.A01 = i2;
            c9cc.A09 = false;
            C8DP c8dp = this.A0b;
            ArrayList arrayListA0u = AnonymousClass001.A0u(1);
            arrayListA0u.add(c9cc);
            C8DP.A00(c8dp, arrayListA0u, 8);
            C209389xU c209389xU = new C209389xU(interfaceC22296AjJ, this, c9cc, z2, z);
            if (c9cc.A06 != null) {
                c209389xU.A01(AnonymousClass001.A0P("savePhoto called while already in the process of saving"));
            } else {
                RectF rectF2 = c9cc.A04;
                if (rectF2 != null ? rectF == null || (!rectF2.equals(rectF) && (AbstractC165607oQ.A01(rectF2.bottom, rectF.bottom) >= 1.0E-5f || AbstractC165607oQ.A01(rectF2.left, rectF.left) >= 1.0E-5f || AbstractC165607oQ.A01(rectF2.right, rectF.right) >= 1.0E-5f || AbstractC165607oQ.A01(rectF2.top, rectF.top) >= 1.0E-5f)) : rectF != null) {
                    c9cc.A08 = AbstractC93734aB.A1C(null);
                }
                c9cc.A04 = rectF;
                C199729cI c199729cI = new C199729cI();
                c199729cI.A01 = file;
                c199729cI.A00 = c209389xU;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c9cc.A06 = c199729cI;
            }
            interfaceC22296AjJ.Btj();
        }
    }

    public void A0J(SurfaceView surfaceView) {
        Map map = this.A0k;
        Object obj = map.get(surfaceView);
        if (obj != null) {
            AnonymousClass066.A07(obj instanceof C9C8, "addOrientationLockedOutput SurfaceView already added unoriented");
            return;
        }
        C24750yX.A0G(surfaceView, 1);
        C9C8 c9c8 = new C9C8();
        ((C9C9) c9c8).A00 = surfaceView;
        ((C9C9) c9c8).A01 = C8DT.A06;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(surfaceView, c9c8);
        A0M(c9c8);
    }

    public void A0K(View view) {
        Map map = this.A0k;
        InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) map.get(view);
        if (interfaceC22252AiY != null) {
            this.A0b.A04(interfaceC22252AiY);
            map.remove(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0L(A6J a6j, InterfaceC22256Aic interfaceC22256Aic) {
        boolean z;
        InterfaceC55820RqG ahs;
        if (this.A0C != interfaceC22256Aic) {
            this.A0C = interfaceC22256Aic;
            C8DP.A00(this.A0b, interfaceC22256Aic, 7);
            A07(this);
        }
        this.A07 = a6j;
        if (interfaceC22256Aic != null) {
            z = interfaceC22256Aic.Cq8();
        }
        AHG ahg = new AHG();
        ahg.A00 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0N(ahg);
        if (interfaceC22256Aic != null) {
            A0N(new AHR(interfaceC22256Aic.B7D(), interfaceC22256Aic.B73()));
            if (a6j == null || (ahs = a6j.A08()) == null) {
                ahs = new AHS(0, 0);
            }
            A0N(ahs);
            A0N(new AHQ((a6j == null || a6j.A0B.ordinal() == 1) ? C0RG.A01 : C0RG.A00));
        }
    }

    public void A0M(InterfaceC22252AiY interfaceC22252AiY) {
        if (interfaceC22252AiY instanceof InterfaceC55821RqH) {
            ((InterfaceC55821RqH) interfaceC22252AiY).D42(this.A0g);
        }
        C8DP c8dp = this.A0b;
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(interfaceC22252AiY);
        C8DP.A00(c8dp, arrayListA0u, 8);
    }

    public void A0N(InterfaceC55820RqG interfaceC55820RqG) {
        this.A0c.A01(this.A0b, interfaceC55820RqG);
    }

    public void A0O(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C1921093p c1921093pA02;
        C8D3 c8d3 = this.A0c;
        C8DP c8dp = this.A0b;
        AnonymousClass066.A06(AnonymousClass001.A1S(interfaceC55821RqH), "Null param(s) passed in");
        Map map = c8d3.A00;
        synchronized (map) {
            WeakReference weakReferenceA00 = C8D3.A00(c8d3, interfaceC55821RqH, interfaceC55820RqG.BLR());
            if (weakReferenceA00 == null) {
                C18960nH.A0F("RendererEventHelper", "Received an event for a renderer that wasn't registered");
                return;
            }
            InterfaceC55821RqH interfaceC55821RqH2 = (InterfaceC55821RqH) weakReferenceA00.get();
            if (interfaceC55821RqH2 != null) {
                c1921093pA02 = c8dp.A02();
                c1921093pA02.A00 = interfaceC55820RqG;
                c1921093pA02.A01 = interfaceC55821RqH2;
            } else {
                ((C8F9) map.get(interfaceC55820RqG.BLR())).A02(weakReferenceA00);
                c1921093pA02 = null;
            }
            if (c1921093pA02 != null) {
                c8dp.A03(c1921093pA02);
            }
        }
    }

    public synchronized void A0P(List list) {
        ArrayList arrayList = this.A0j;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C8DG c8dg = (C8DG) it.next();
            if (list == null || !list.contains(c8dg)) {
                InterfaceC22205Ahf interfaceC22205Ahf = c8dg.A02;
                if (interfaceC22205Ahf != null) {
                    interfaceC22205Ahf.DGt((InterfaceC55821RqH) c8dg.A04);
                }
                InterfaceC22245AiP interfaceC22245AiP = c8dg.A04;
                if (interfaceC22245AiP instanceof InterfaceC55821RqH) {
                    ((InterfaceC55821RqH) interfaceC22245AiP).D42(null);
                }
            }
        }
        arrayList.clear();
        this.A0E = null;
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                C8DG c8dg2 = (C8DG) it2.next();
                InterfaceC22205Ahf interfaceC22205Ahf2 = this.A0g;
                InterfaceC22245AiP interfaceC22245AiP2 = c8dg2.A04;
                if (interfaceC22245AiP2 instanceof InterfaceC55821RqH) {
                    c8dg2.A02 = interfaceC22205Ahf2;
                    ((InterfaceC55821RqH) interfaceC22245AiP2).D42(interfaceC22205Ahf2);
                }
                if (interfaceC22245AiP2 instanceof C174978Eu) {
                    this.A0E = (C174978Eu) interfaceC22245AiP2;
                }
            }
            arrayList.addAll(list);
        }
        C8DP.A00(this.A0b, new ArrayList(arrayList), 15);
    }

    public boolean A0Q() {
        InterfaceC22263Aij interfaceC22263Aij;
        return A09(this) && (interfaceC22263Aij = this.A06.A07) != null && interfaceC22263Aij.isOpen();
    }

    public boolean A0R() {
        InterfaceC22263Aij interfaceC22263Aij;
        return A09(this) && (interfaceC22263Aij = this.A06.A07) != null && interfaceC22263Aij.BaF();
    }

    public boolean A0S(Integer num) {
        boolean zA1X;
        synchronized (this.A0i) {
            zA1X = AbstractC93744aC.A1X(this.A0H, num);
        }
        return zA1X;
    }
}
