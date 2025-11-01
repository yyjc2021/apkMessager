package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.util.AbstractList;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class MEM extends AbstractC22836AsU {
    public final /* synthetic */ C27381Ctx A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEM(C27381Ctx c27381Ctx, C118825ig c118825ig, HTZ htz) {
        super(c118825ig, htz);
        this.A00 = c27381Ctx;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Bitmap A05(Activity activity, View view, boolean z) {
        AbstractList abstractList;
        AbstractList abstractList2;
        Surface surface;
        Rect rect;
        int i = 0;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        C24750yX.A0C(bitmapCreateBitmap);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i2 = iArr[0];
        Rect rect2 = new Rect(i2, iArr[1], view.getWidth() + i2, iArr[1] + view.getHeight());
        C0BN c0bn = new C0BN();
        PixelCopyOnPixelCopyFinishedListenerC54149QxB pixelCopyOnPixelCopyFinishedListenerC54149QxB = new PixelCopyOnPixelCopyFinishedListenerC54149QxB(bitmapCreateBitmap, c0bn, 0);
        if (z) {
            Object objA00 = QV4.A00;
            if (objA00 == null) {
                WindowManager windowManager = activity.getWindowManager();
                C24750yX.A0C(windowManager);
                objA00 = QV4.A00(windowManager, "mGlobal");
                QV4.A00 = objA00;
            }
            if (objA00 != null) {
                Object objA002 = QV4.A00(objA00, "mRoots");
                if ((objA002 instanceof ArrayList) && (abstractList = (AbstractList) objA002) != null) {
                    Object objA003 = QV4.A00(objA00, "mParams");
                    if ((objA003 instanceof ArrayList) && (abstractList2 = (AbstractList) objA003) != null) {
                        int size = abstractList2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size) {
                                break;
                            }
                            if (((WindowManager.LayoutParams) abstractList2.get(i3)).type == 99) {
                                i = i3;
                                break;
                            }
                            i3++;
                        }
                        Object obj = abstractList.get(i);
                        if (obj != null) {
                            Object objA004 = QV4.A00(obj, "mSurface");
                            if ((objA004 instanceof Surface) && (surface = (Surface) objA004) != null) {
                                Object obj2 = abstractList2.get(i);
                                C24750yX.A0C(obj2);
                                Object objA005 = QV4.A00(obj2, "surfaceInsets");
                                if ((objA005 instanceof Rect) && (rect = (Rect) objA005) != null) {
                                    rect2.offset(rect.left, rect.top);
                                }
                                PixelCopy.request(surface, rect2, bitmapCreateBitmap, pixelCopyOnPixelCopyFinishedListenerC54149QxB, view.getHandler());
                            }
                        }
                    }
                }
            }
        } else {
            PixelCopy.request(activity.getWindow(), rect2, bitmapCreateBitmap, pixelCopyOnPixelCopyFinishedListenerC54149QxB, view.getHandler());
        }
        if (c0bn.element) {
            return null;
        }
        return bitmapCreateBitmap;
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        return AbstractC22364AkP.A0D(context);
    }
}
