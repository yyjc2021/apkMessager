package p000X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.NOj */
/* loaded from: classes9.dex */
public final class C48734NOj {
    public static final NHK A04 = new NHK();
    public Handler A00;
    public FbUserSession A01;
    public MS0 A02;
    public C48220MwF A03;

    private final Bitmap A00(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (width > 0 && height > 0) {
            try {
                return Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            } catch (OutOfMemoryError e) {
                MS0 ms0 = this.A02;
                ms0.A02.A02(new C152387Av("Insufficient memory to capture a screenshot. Sorry!"));
                InterfaceC09250Jq interfaceC09250JqACl = ms0.A01.ACl("screenshot_error", 30545840);
                interfaceC09250JqACl.CxF(e);
                interfaceC09250JqACl.A8c("message", "Out of memory while creating screenshot");
                interfaceC09250JqACl.report();
                float f = view.getResources().getDisplayMetrics().density;
                if (f >= 2.0f) {
                    float f2 = height;
                    if (f2 >= f) {
                        float f3 = width;
                        if (f3 >= f) {
                            try {
                                return Bitmap.createBitmap((int) (f3 / f), (int) (f2 / f), Bitmap.Config.ARGB_8888);
                            } catch (Exception e2) {
                                ms0.A02.A02(new C152387Av("Failed to capture a screenshot. Sorry!"));
                                InterfaceC09250Jq interfaceC09250JqACl2 = ms0.A01.ACl("screenshot_error", 30545840);
                                interfaceC09250JqACl2.CxF(e2);
                                interfaceC09250JqACl2.A8c("message", "Exception while creating screenshot");
                                interfaceC09250JqACl2.report();
                                return null;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ArrayList A01(Activity activity, Handler handler, View view, C48734NOj c48734NOj) {
        Bitmap bitmapA00;
        C0X0 c0x0BH4;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (handler == null) {
            handler = view.getHandler();
        }
        if (view instanceof SurfaceView) {
            bitmapA00 = c48734NOj.A00(view);
            if (bitmapA00 != null) {
                A04(bitmapA00, handler, (SurfaceView) view);
                arrayListA0t.add(bitmapA00);
            }
        } else if (view instanceof TextureView) {
            bitmapA00 = ((TextureView) view).getBitmap();
            if (bitmapA00 != null) {
                arrayListA0t.add(bitmapA00);
            }
        } else {
            bitmapA00 = c48734NOj.A00(view);
            if (bitmapA00 != null) {
                if (activity != null) {
                    A03(activity, bitmapA00, handler);
                } else {
                    Canvas canvas = new Canvas(bitmapA00);
                    view.draw(canvas);
                    if ((view instanceof InterfaceC879547v) && (c0x0BH4 = ((InterfaceC879547v) view).BH4()) != null) {
                        NHK nhk = A04;
                        List listA00 = NHK.A00(c0x0BH4);
                        view.getLocationOnScreen(new int[2]);
                        canvas.translate(-r7[0], -r7[1]);
                        NHK.A01(canvas, nhk, listA00);
                        canvas.translate(r7[0], r7[1]);
                    }
                }
                arrayListA0t.add(bitmapA00);
            }
        }
        return arrayListA0t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A02(View view, C48734NOj c48734NOj) {
        Surface surface;
        Surface surface2;
        C24750yX.A0G(view, 0);
        if (view.getVisibility() == 0 && view.isShown()) {
            if (view instanceof SurfaceView) {
                SurfaceView surfaceView = (SurfaceView) view;
                int width = surfaceView.getWidth();
                int height = surfaceView.getHeight();
                if (width > 0 && height > 0) {
                    Surface surface3 = null;
                    if (!(surfaceView instanceof InterfaceC55712RnD)) {
                        SurfaceHolder holder = surfaceView.getHolder();
                        C24750yX.A0C(holder);
                        surface = holder.getSurface();
                        if (surface == null || !surface.isValid()) {
                        }
                        if (surface != null) {
                            return AnonymousClass001.A0t();
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        C24750yX.A0C(bitmapCreateBitmap);
                        HandlerThread handlerThreadA01 = ((C1BC) C272118f.A01(16458)).A01("surface_screenshot_handler_thread");
                        C24750yX.A0C(handlerThreadA01);
                        handlerThreadA01.start();
                        ConditionVariable conditionVariable = new ConditionVariable(false);
                        try {
                            PixelCopy.request(surface, bitmapCreateBitmap, new PixelCopyOnPixelCopyFinishedListenerC48788Nb1(conditionVariable, 0), AbstractC36437HSs.A0W(handlerThreadA01));
                            try {
                                try {
                                    conditionVariable.block(3000L);
                                    handlerThreadA01.quitSafely();
                                    return C24750yX.A07(bitmapCreateBitmap);
                                } catch (Throwable th) {
                                    handlerThreadA01.quitSafely();
                                    throw th;
                                }
                            } catch (InterruptedException unused) {
                                List listA07 = C24750yX.A07(bitmapCreateBitmap);
                                handlerThreadA01.quitSafely();
                                return listA07;
                            }
                        } catch (IllegalArgumentException unused2) {
                            return C17700kr.A00;
                        }
                    }
                    LJ0 lj0 = (LJ0) ((InterfaceC55712RnD) surfaceView);
                    WeakReference weakReference = lj0.A00;
                    if (weakReference == null || (surface2 = (Surface) weakReference.get()) == null) {
                        surface2 = lj0.getHolder().getSurface();
                    }
                    if (surface2 != null && surface2.isValid()) {
                        surface3 = surface2;
                    }
                    surface = surface3;
                    if (surface != null) {
                    }
                }
            } else if (view instanceof ViewGroup) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                C10280Oz c10280Oz = new C10280Oz((ViewGroup) view);
                while (c10280Oz.hasNext()) {
                    arrayListA0t.addAll(A02((View) c10280Oz.next(), c48734NOj));
                }
                return arrayListA0t;
            }
        }
        return C17700kr.A00;
    }

    public static final void A03(Activity activity, Bitmap bitmap, Handler handler) {
        if (activity.getWindow() != null) {
            try {
                Window window = activity.getWindow();
                PixelCopyOnPixelCopyFinishedListenerC48792Nb5 pixelCopyOnPixelCopyFinishedListenerC48792Nb5 = PixelCopyOnPixelCopyFinishedListenerC48792Nb5.A00;
                C24750yX.A0F(handler);
                PixelCopy.request(window, bitmap, pixelCopyOnPixelCopyFinishedListenerC48792Nb5, handler);
            } catch (Exception e) {
                C18960nH.A0H("BasicScreenshotCaptureStrategy", "Screenshot capture failed", e);
            }
        }
    }

    public static final void A04(Bitmap bitmap, Handler handler, SurfaceView surfaceView) {
        SurfaceHolder holder;
        if (surfaceView == null || (holder = surfaceView.getHolder()) == null || holder.getSurface() == null || !surfaceView.getHolder().getSurface().isValid()) {
            return;
        }
        PixelCopyOnPixelCopyFinishedListenerC48791Nb4 pixelCopyOnPixelCopyFinishedListenerC48791Nb4 = PixelCopyOnPixelCopyFinishedListenerC48791Nb4.A00;
        C24750yX.A0F(handler);
        PixelCopy.request(surfaceView, bitmap, pixelCopyOnPixelCopyFinishedListenerC48791Nb4, handler);
    }
}
