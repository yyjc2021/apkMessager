package androidx.compose.p002ui.scrollcapture;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import android.view.View;
import androidx.compose.runtime.MutableState;
import java.util.function.Consumer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC066207a;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AbstractC42831uN;
import p000X.AbstractC50864Ofz;
import p000X.AnonymousClass001;
import p000X.C09670Ly;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C42701u9;
import p000X.C4D0;
import p000X.C58572TUr;
import p000X.C58644TaH;
import p000X.C58733Tbk;
import p000X.C59963U2b;
import p000X.C74783br;
import p000X.CZV;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60093U7n;
import p000X.TN4;
import p000X.U0J;
import p000X.U3P;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class ComposeScrollCaptureCallback implements ScrollCaptureCallback {
    public final View A00;
    public final RelativeScroller A01;
    public final TN4 A02;
    public final InterfaceC60093U7n A03;
    public final C58572TUr A04;
    public final C4D0 A05;

    @DebugMetadata(m488c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1", m489f = "ComposeScrollCaptureCallback.android.kt", i = {}, m490l = {186}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureEnd$1 */
    public final class C00031 extends C0NU implements Function2 {
        public final /* synthetic */ Runnable $onReady;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00031(Runnable runnable, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.$onReady = runnable;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            return ComposeScrollCaptureCallback.this.new C00031(this.$onReady, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C00031) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                RelativeScroller relativeScroller = ComposeScrollCaptureCallback.this.A01;
                this.label = 1;
                if (RelativeScroller.A00(relativeScroller, this, 0.0f - relativeScroller.A00) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            ComposeScrollCaptureCallback.this.A03.CTi();
            this.$onReady.run();
            return C0Es.A00;
        }
    }

    @DebugMetadata(m488c = "androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1", m489f = "ComposeScrollCaptureCallback.android.kt", i = {}, m490l = {119}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.compose.ui.scrollcapture.ComposeScrollCaptureCallback$onScrollCaptureImageRequest$1 */
    public final class C00041 extends C0NU implements Function2 {
        public final /* synthetic */ Rect $captureArea;
        public final /* synthetic */ Consumer $onComplete;
        public final /* synthetic */ ScrollCaptureSession $session;
        public int label;
        public final /* synthetic */ ComposeScrollCaptureCallback this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C00041(Rect rect, ScrollCaptureSession scrollCaptureSession, ComposeScrollCaptureCallback composeScrollCaptureCallback, Consumer consumer, InterfaceC09350Kg interfaceC09350Kg) {
            super(2, interfaceC09350Kg);
            this.this$0 = composeScrollCaptureCallback;
            this.$session = scrollCaptureSession;
            this.$captureArea = rect;
            this.$onComplete = consumer;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
            ComposeScrollCaptureCallback composeScrollCaptureCallback = this.this$0;
            return new C00041(this.$captureArea, this.$session, composeScrollCaptureCallback, this.$onComplete, interfaceC09350Kg);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return ((C00041) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
        }

        @Override // p000X.AbstractC09620Lt
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                ComposeScrollCaptureCallback composeScrollCaptureCallback = this.this$0;
                ScrollCaptureSession scrollCaptureSession = this.$session;
                Rect rect = this.$captureArea;
                TN4 tn4 = new TN4(rect.left, rect.top, rect.right, rect.bottom);
                this.label = 1;
                obj = ComposeScrollCaptureCallback.A03(scrollCaptureSession, composeScrollCaptureCallback, tn4, this);
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            TN4 tn42 = (TN4) obj;
            this.$onComplete.accept(new Rect(tn42.A01, tn42.A03, tn42.A02, tn42.A00));
            return C0Es.A00;
        }
    }

    public ComposeScrollCaptureCallback(View view, InterfaceC60093U7n interfaceC60093U7n, C58572TUr c58572TUr, TN4 tn4, C4D0 c4d0) {
        this.A04 = c58572TUr;
        this.A02 = tn4;
        this.A03 = interfaceC60093U7n;
        this.A00 = view;
        this.A05 = AbstractC42831uN.A03(C58644TaH.A00, c4d0);
        int i = tn4.A00 - tn4.A03;
        ComposeScrollCaptureCallback$scrollTracker$1 composeScrollCaptureCallback$scrollTracker$1 = new ComposeScrollCaptureCallback$scrollTracker$1(this, null);
        RelativeScroller relativeScroller = new RelativeScroller();
        relativeScroller.A01 = i;
        relativeScroller.A02 = composeScrollCaptureCallback$scrollTracker$1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = relativeScroller;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object A03(ScrollCaptureSession scrollCaptureSession, ComposeScrollCaptureCallback composeScrollCaptureCallback, TN4 tn4, InterfaceC09350Kg interfaceC09350Kg) {
        U0J u0j;
        int i;
        int i2;
        int iA02;
        int iA022;
        if (interfaceC09350Kg instanceof U0J) {
            u0j = (U0J) interfaceC09350Kg;
            int i3 = u0j.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                u0j.label = i3 - Integer.MIN_VALUE;
            } else {
                u0j = new U0J(composeScrollCaptureCallback, interfaceC09350Kg);
            }
        }
        Object obj = u0j.result;
        Object obj2 = C0AY.A02;
        int i4 = u0j.label;
        if (i4 == 0) {
            C0AX.A01(obj);
            i = tn4.A03;
            i2 = tn4.A00;
            RelativeScroller relativeScroller = composeScrollCaptureCallback.A01;
            u0j.L$0 = scrollCaptureSession;
            u0j.L$1 = tn4;
            u0j.I$0 = i;
            u0j.I$1 = i2;
            u0j.label = 1;
            int i5 = i;
            if (i > i2) {
                throw AbstractC50864Ofz.A0p("Expected min=", " \u2264 max=", i, i2);
            }
            int i6 = i2 - i;
            int i7 = relativeScroller.A01;
            if (i6 > i7) {
                throw AbstractC50864Ofz.A0p("Expected range (", ") to be \u2264 viewportSize=", i6, i7);
            }
            float f = i;
            float f2 = relativeScroller.A00;
            if (f < f2 || i2 > i7 + f2) {
                if (f >= f2) {
                    i5 = i2 - i7;
                }
                Object objA00 = RelativeScroller.A00(relativeScroller, u0j, i5 - f2);
                if (objA00 != obj2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 != obj2) {
                    objA00 = C0Es.A00;
                }
                if (objA00 == obj2) {
                    return obj2;
                }
            }
            RelativeScroller relativeScroller2 = composeScrollCaptureCallback.A01;
            iA02 = AbstractC066207a.A02(i - C09670Ly.A01(relativeScroller2.A00), 0, relativeScroller2.A01);
            iA022 = AbstractC066207a.A02(i2 - C09670Ly.A01(relativeScroller2.A00), 0, relativeScroller2.A01);
            int i8 = tn4.A01;
            int i9 = tn4.A02;
            if (iA02 == iA022) {
            }
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw AnonymousClass001.A0N();
                }
                i2 = u0j.I$1;
                i = u0j.I$0;
                tn4 = (TN4) u0j.L$1;
                scrollCaptureSession = (ScrollCaptureSession) u0j.L$0;
                C0AX.A01(obj);
                RelativeScroller relativeScroller22 = composeScrollCaptureCallback.A01;
                iA02 = AbstractC066207a.A02(i - C09670Ly.A01(relativeScroller22.A00), 0, relativeScroller22.A01);
                iA022 = AbstractC066207a.A02(i2 - C09670Ly.A01(relativeScroller22.A00), 0, relativeScroller22.A01);
                int i82 = tn4.A01;
                int i92 = tn4.A02;
                if (iA02 == iA022) {
                    return TN4.A04;
                }
                Canvas canvasLockHardwareCanvas = scrollCaptureSession.getSurface().lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.save();
                    canvasLockHardwareCanvas.translate(-i82, -iA02);
                    TN4 tn42 = composeScrollCaptureCallback.A02;
                    canvasLockHardwareCanvas.translate(-tn42.A01, -tn42.A03);
                    composeScrollCaptureCallback.A00.getRootView().draw(canvasLockHardwareCanvas);
                    scrollCaptureSession.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                    int iA01 = C09670Ly.A01(relativeScroller22.A00);
                    return new TN4(i82, iA02 + iA01, i92, iA022 + iA01);
                } catch (Throwable th) {
                    scrollCaptureSession.getSurface().unlockCanvasAndPost(canvasLockHardwareCanvas);
                    throw th;
                }
            }
            i2 = u0j.I$1;
            i = u0j.I$0;
            tn4 = (TN4) u0j.L$1;
            scrollCaptureSession = (ScrollCaptureSession) u0j.L$0;
            C0AX.A01(obj);
        }
        C59963U2b c59963U2b = C59963U2b.A00;
        u0j.L$0 = scrollCaptureSession;
        u0j.L$1 = tn4;
        u0j.I$0 = i;
        u0j.I$1 = i2;
        u0j.label = 2;
        if (CZV.A00(u0j, c59963U2b) == obj2) {
            return obj2;
        }
        RelativeScroller relativeScroller222 = composeScrollCaptureCallback.A01;
        iA02 = AbstractC066207a.A02(i - C09670Ly.A01(relativeScroller222.A00), 0, relativeScroller222.A01);
        iA022 = AbstractC066207a.A02(i2 - C09670Ly.A01(relativeScroller222.A00), 0, relativeScroller222.A01);
        int i822 = tn4.A01;
        int i922 = tn4.A02;
        if (iA02 == iA022) {
        }
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureEnd(Runnable runnable) {
        AbstractC42681u7.A02(null, C74783br.A00, new C00031(runnable, null), this.A05, 2);
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        final C42701u9 c42701u9A02 = AbstractC42681u7.A02(null, null, new C00041(rect, scrollCaptureSession, this, consumer, null), this.A05, 3);
        c42701u9A02.BUu(U3P.A00(cancellationSignal, 39));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: X.TWb
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                c42701u9A02.ADv(null);
            }
        });
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        TN4 tn4 = this.A02;
        consumer.accept(new Rect(tn4.A01, tn4.A03, tn4.A02, tn4.A00));
    }

    @Override // android.view.ScrollCaptureCallback
    public void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.A01.A00 = 0.0f;
        MutableState.A01(((C58733Tbk) this.A03).A00, true);
        runnable.run();
    }
}
