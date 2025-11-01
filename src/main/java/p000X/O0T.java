package p000X;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import com.facebook.litho.ComponentTree;
import java.util.BitSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O0T implements InterfaceC163837l8 {
    public static final Handler A0Z = AnonymousClass001.A09();
    public int A00;
    public int A01;
    public ComponentTree A02;
    public final InterfaceC50849OfL A04;
    public final C142556le A05;
    public final C46135Lrp A06;
    public final InterfaceC162807jP A07;
    public final C4CM A08;
    public final List A0C;
    public final AtomicReference A0G;
    public final Looper A0J;
    public final C47K A0K;
    public final boolean A0N;
    public volatile int A0O;
    public volatile int A0P;
    public volatile AbstractC49534NqB A0Q;
    public volatile AbstractC120455m1 A0R;
    public volatile InterfaceC164817mo A0S;
    public volatile boolean A0X;
    public final AtomicBoolean A0D = AbstractC36435HSq.A1K(false);
    public final AtomicBoolean A0F = AbstractC36435HSq.A1K(false);
    public final Runnable A0B = new RunnableC50029O8x(this);
    public final Runnable A0A = new RunnableC50030O8y(this);
    public final Runnable A0M = new RunnableC50031O8z(this);
    public final Runnable A0L = new O90(this);
    public final Object A09 = AnonymousClass001.A0S();
    public final AtomicReference A0I = new AtomicReference();
    public final AtomicReference A0H = new AtomicReference();
    public volatile boolean A0T = false;
    public volatile boolean A0U = false;
    public volatile boolean A0Y = true;
    public volatile boolean A0W = false;
    public volatile boolean A0V = false;
    public boolean A03 = true;
    public final AtomicBoolean A0E = AbstractC36435HSq.A1K(false);

    /* JADX WARN: Removed duplicated region for block: B:14:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public O0T(InterfaceC50849OfL interfaceC50849OfL, AbstractC49534NqB abstractC49534NqB, C46135Lrp c46135Lrp, InterfaceC162807jP interfaceC162807jP, AbstractC120455m1 abstractC120455m1, InterfaceC164817mo interfaceC164817mo, int i, int i2) {
        char c;
        C4CM c4cmA02;
        Looper looper;
        C46135Lrp c46135Lrp2 = new C46135Lrp(c46135Lrp.A0C);
        c46135Lrp2.A00 = c46135Lrp.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46135Lrp2.A02 = this;
        this.A06 = c46135Lrp2;
        this.A0G = new AtomicReference();
        this.A0C = AnonymousClass001.A0t();
        this.A05 = new C142556le();
        this.A0Q = abstractC49534NqB;
        AbstractC49534NqB abstractC49534NqB2 = this.A0Q;
        AbstractC49534NqB abstractC49534NqB3 = this.A0Q;
        int i3 = c46135Lrp2.A00;
        C46135Lrp c46135Lrp3 = new C46135Lrp(c46135Lrp2.A0C);
        c46135Lrp3.A00 = i3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c46135Lrp3.A01 = abstractC49534NqB3;
        c46135Lrp3.A02 = c46135Lrp2.A02;
        abstractC49534NqB2.A02 = c46135Lrp3;
        this.A0Q.A06();
        this.A01 = i2;
        this.A00 = i;
        this.A0R = abstractC120455m1;
        AbstractC120455m1 abstractC120455m12 = this.A0R;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(abstractC120455m12.A02("use_stories_render_thread"))) {
            c = 1;
            looper = AbstractC29461Jl.A02;
        } else {
            c = 0;
            if (!bool.equals(abstractC120455m12.A02("use_videos_render_thread"))) {
                c4cmA02 = AbstractC29461Jl.A02();
                this.A08 = c4cmA02;
                this.A0J = c == 1 ? c != 2 ? AbstractC29461Jl.A01 : AbstractC29461Jl.A03 : AbstractC29461Jl.A02;
                this.A04 = interfaceC50849OfL;
                this.A0N = bool.equals(this.A0R.A02("allow_offscreen_ui_update"));
                this.A0X = false;
                this.A07 = interfaceC162807jP;
                this.A0S = interfaceC164817mo;
                this.A0K = new C58930TfD(this, 0);
                this.A0R.A02("disable_litho_lifecycle_provider");
                this.A02 = A00(this, i2, i);
                this.A0S.D1s(this);
            }
            c = 2;
            looper = AbstractC29461Jl.A03;
        }
        c4cmA02 = AbstractC29461Jl.A03(new HandlerC29471Jm(looper));
        this.A08 = c4cmA02;
        this.A0J = c == 1 ? c != 2 ? AbstractC29461Jl.A01 : AbstractC29461Jl.A03 : AbstractC29461Jl.A02;
        this.A04 = interfaceC50849OfL;
        this.A0N = bool.equals(this.A0R.A02("allow_offscreen_ui_update"));
        this.A0X = false;
        this.A07 = interfaceC162807jP;
        this.A0S = interfaceC164817mo;
        this.A0K = new C58930TfD(this, 0);
        this.A0R.A02("disable_litho_lifecycle_provider");
        this.A02 = A00(this, i2, i);
        this.A0S.D1s(this);
    }

    public static ComponentTree A00(O0T o0t, int i, int i2) {
        C1279160u.A00();
        C46135Lrp c46135Lrp = o0t.A06;
        C41681s6 c41681s6 = new C41681s6(c46135Lrp, c46135Lrp.A07);
        Object objA02 = o0t.A0R.A02("components_configuration");
        AnonymousClass050 anonymousClass050 = (objA02 == null || !(objA02 instanceof AnonymousClass050)) ? c46135Lrp.A03.A01 : (AnonymousClass050) objA02;
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(A01(new C479929i(), c41681s6, o0t), c41681s6);
        anonymousClass209A01.A05 = null;
        Looper looper = o0t.A0J;
        if (looper != null) {
            anonymousClass209A01.A0A = new HandlerC44511xU(looper);
        }
        anonymousClass209A01.A08 = anonymousClass050;
        anonymousClass209A01.A04 = o0t.A0K;
        ComponentTree componentTreeA00 = anonymousClass209A01.A00();
        if (i != -1 && i2 != -1) {
            if (Looper.getMainLooper() != Looper.myLooper()) {
                componentTreeA00.A0Q(null, i, i2);
            } else {
                componentTreeA00.A0K(i, i2);
            }
        }
        C1279160u.A00();
        return componentTreeA00;
    }

    public static ITJ A01(C1GB c1gb, C41681s6 c41681s6, O0T o0t) {
        ITJ itj = new ITJ();
        C46129Lrj c46129Lrj = new C46129Lrj(itj, c41681s6, 0, 0);
        c46129Lrj.A03 = new String[]{"changeSetThreadLooper", "component", "lifecycleEventAdapter", "props"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c46129Lrj.A02 = bitSetA1D;
        c46129Lrj.A01 = itj;
        c46129Lrj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        itj.A01 = c1gb.makeShallowCopy();
        BitSet bitSet = c46129Lrj.A02;
        bitSet.set(1);
        Looper looper = o0t.A0J;
        ITJ itj2 = c46129Lrj.A01;
        itj2.A00 = looper;
        bitSet.set(0);
        itj2.A02 = o0t.A05;
        bitSet.set(2);
        c46129Lrj.A01.A03 = o0t.A0R;
        BitSet bitSet2 = c46129Lrj.A02;
        bitSet2.set(3);
        AbstractC88894Cm.A02(bitSet2, c46129Lrj.A03);
        c46129Lrj.A0D();
        return c46129Lrj.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074 A[Catch: all -> 0x00e3, TRY_ENTER, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027 A[Catch: all -> 0x00e3, TryCatch #0 {all -> 0x00e3, blocks: (B:4:0x000a, B:6:0x0016, B:7:0x0027, B:9:0x0030, B:12:0x0036, B:14:0x003a, B:15:0x0040, B:16:0x0041, B:18:0x0049, B:20:0x0051, B:23:0x0057, B:25:0x005d, B:33:0x0074, B:35:0x0078, B:37:0x007e, B:39:0x0086, B:41:0x00a3, B:42:0x00b0, B:44:0x00b8, B:45:0x00c0, B:47:0x00c8, B:48:0x00db), top: B:54:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(Object obj, String str) {
        int i;
        boolean z;
        C02M.A05("SurfaceManager.maybeRenderResult", -645284453);
        if (obj != null) {
            try {
                if (obj.equals(this.A0I.get())) {
                    this.A04.AQK(this.A0R, AbstractC10760Rg.A0Z("end_render_early_from_", str));
                    i = -809813182;
                } else {
                    this.A0I.set(obj);
                    if ((!this.A0Y && !this.A0N) || obj == null) {
                        i = -20156293;
                    } else {
                        if (this.A0Q == null) {
                            throw AnonymousClass001.A0P("Surface instance is not expected to be null.");
                        }
                        AtomicBoolean atomicBoolean = this.A0E;
                        if (atomicBoolean.get() || this.A0G.get() != null) {
                            z = false;
                            boolean zA02 = !(obj instanceof C112265Nr) ? ((C112265Nr) obj).A02(this.A0X) : true;
                            if (z || zA02) {
                                if (!this.A0U && ((!atomicBoolean.get() && this.A0G.get() == null) || !this.A0X)) {
                                    this.A04.AQK(this.A0R, AbstractC10760Rg.A0Z("render_from_", str));
                                    if (Boolean.TRUE.equals(this.A0R.A02("should_enqueue_render_task"))) {
                                        C4CM c4cm = this.A08;
                                        if (c4cm.BZf()) {
                                            AtomicBoolean atomicBoolean2 = this.A0D;
                                            atomicBoolean2.set(false);
                                            Runnable runnable = this.A0B;
                                            c4cm.Co1(runnable);
                                            atomicBoolean2.set(true);
                                            runnable.run();
                                        }
                                    } else {
                                        this.A0D.set(false);
                                        this.A08.Co1(this.A0B);
                                    }
                                    if (AbstractC44812L6r.A1Y(this.A0D)) {
                                        this.A08.Chr(this.A0B, str);
                                    }
                                }
                                i = -1391524488;
                            } else {
                                i = 262494555;
                            }
                        } else {
                            z = true;
                            if (!this.A0X) {
                            }
                            if (!(obj instanceof C112265Nr)) {
                            }
                            if (z) {
                                if (!this.A0U) {
                                    this.A04.AQK(this.A0R, AbstractC10760Rg.A0Z("render_from_", str));
                                    if (Boolean.TRUE.equals(this.A0R.A02("should_enqueue_render_task"))) {
                                    }
                                    if (AbstractC44812L6r.A1Y(this.A0D)) {
                                    }
                                }
                                i = -1391524488;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                C02M.A00(-97882068);
                throw th;
            }
        }
        C02M.A00(i);
    }

    public static boolean A03(O0T o0t) {
        if (!o0t.A0U && ((o0t.A0Y || o0t.A0N) && (o0t.A0F.get() || !o0t.A0E.get() || o0t.A0H.get() != o0t.A0I.get()))) {
            return false;
        }
        o0t.A0D.set(false);
        return true;
    }

    public void A04() {
        this.A08.Chr(this.A0L, "SurfaceManager_postOnDestroy");
        InterfaceC50849OfL interfaceC50849OfL = this.A04;
        interfaceC50849OfL.AQK(this.A0R, "SurfaceManager_postOnDestroy");
        interfaceC50849OfL.ADy(this.A0R, "");
    }

    public void A05() {
        ComponentTree componentTree;
        if (this.A0U) {
            return;
        }
        this.A0U = true;
        this.A0T = false;
        this.A0H.set(null);
        this.A0I.set(null);
        synchronized (this.A09) {
            componentTree = this.A02;
            this.A02 = null;
        }
        if (componentTree != null) {
            if (AbstractC42311tU.A01()) {
                componentTree.A0J();
            } else {
                A0Z.post(new OCK(componentTree, this));
            }
        }
        this.A0D.set(false);
        C4CM c4cm = this.A08;
        c4cm.Co1(this.A0B);
        c4cm.Chr(this.A0M, "SurfaceManager_postOnDestroyView");
        this.A04.AQK(this.A0R, "SurfaceManager_postOnDestroyView");
    }

    public boolean A06(Context context) {
        ComponentTree componentTree;
        synchronized (this.A09) {
            componentTree = this.A02;
        }
        if (componentTree == null) {
            return false;
        }
        Context contextA0R = componentTree.A0V.A0C;
        while ((context instanceof ContextWrapper) && !(context instanceof Activity) && !(context instanceof Application) && !(context instanceof Service)) {
            context = AbstractC36435HSq.A0R(context);
        }
        while ((contextA0R instanceof ContextWrapper) && !(contextA0R instanceof Activity) && !(contextA0R instanceof Application) && !(contextA0R instanceof Service)) {
            contextA0R = AbstractC36435HSq.A0R(contextA0R);
        }
        return context == contextA0R;
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        this.A04.ClD(this.A0R);
        A02(obj, "SurfaceManager_receiveAdditional");
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(Object obj) {
        this.A04.ClH(this.A0R, "");
        A02(obj, "SurfaceManager_receiveInitial");
    }
}
