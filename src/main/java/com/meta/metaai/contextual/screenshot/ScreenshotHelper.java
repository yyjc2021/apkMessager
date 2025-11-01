package com.meta.metaai.contextual.screenshot;

import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import java.util.List;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC10760Rg;
import p000X.AbstractC11850Vz;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18960nH;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C40918JXv;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44391Kvu;
import p000X.JSM;

/* loaded from: classes8.dex */
public final class ScreenshotHelper {
    public static final ScreenshotHelper A00 = new ScreenshotHelper();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Window window, JSM jsm, InterfaceC44391Kvu interfaceC44391Kvu, InterfaceC09350Kg interfaceC09350Kg, Function2 function2) {
        C22712AqD c22712AqD;
        C40918JXv c40918JXv;
        C40918JXv c40918JXv2;
        C40918JXv c40918JXv3;
        if (C22712AqD.A02(36, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                int i2 = i - Integer.MIN_VALUE;
                c22712AqD.A00 = i2;
                c40918JXv = i2;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 36);
                c40918JXv = i;
            }
        }
        Object objDEi = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i3 = c22712AqD.A00;
        try {
        } catch (Exception e) {
            e = e;
        } catch (OutOfMemoryError e2) {
            e = e2;
        }
        if (i3 == 0) {
            C0AX.A01(objDEi);
            View decorView = window.getDecorView();
            C24750yX.A0C(decorView);
            if (decorView.getWidth() > 0 && decorView.getHeight() > 0) {
                try {
                    int width = decorView.getWidth();
                    int height = decorView.getHeight();
                    List list = (List) jsm.A01.get(AbstractC10760Rg.A0A(',', width, height));
                    if (list == null || list.isEmpty()) {
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, jsm.A00);
                        C24750yX.A0C(bitmapCreateBitmap);
                        c40918JXv3 = new C40918JXv(bitmapCreateBitmap, jsm);
                    } else {
                        Object objA04 = AbstractC11850Vz.A04(list);
                        if (objA04 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c40918JXv3 = new C40918JXv((Bitmap) objA04, jsm);
                    }
                    C22712AqD.A00(window, interfaceC44391Kvu, c40918JXv3, c22712AqD, 1);
                    objDEi = function2.invoke(c40918JXv3, c22712AqD);
                    c40918JXv = c40918JXv3;
                    if (objDEi == obj) {
                        return obj;
                    }
                } catch (Exception e3) {
                    e = e3;
                    c40918JXv = null;
                    C18960nH.A0H("MetaAiScreenshot", "Exception when taking screenshot", e);
                    c40918JXv2 = c40918JXv;
                    if (c40918JXv2 != null) {
                    }
                    if (interfaceC44391Kvu != null) {
                    }
                    return null;
                } catch (OutOfMemoryError e4) {
                    e = e4;
                    c40918JXv = null;
                    C18960nH.A0H("MetaAiScreenshot", "OOM when taking screenshot", e);
                    c40918JXv2 = c40918JXv;
                    if (c40918JXv2 != null) {
                    }
                    if (interfaceC44391Kvu != null) {
                    }
                    return null;
                }
            }
            return null;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                C0AX.A01(objDEi);
            }
            throw AnonymousClass001.A0N();
        }
        C40918JXv c40918JXv4 = (C40918JXv) c22712AqD.A03;
        interfaceC44391Kvu = (InterfaceC44391Kvu) c22712AqD.A02;
        window = (Window) c22712AqD.A01;
        C0AX.A01(objDEi);
        c40918JXv = c40918JXv4;
        c40918JXv2 = c40918JXv;
        if (AnonymousClass001.A1U(objDEi)) {
            return c40918JXv;
        }
        if (c40918JXv2 != null) {
            c40918JXv2.A01();
        }
        if (interfaceC44391Kvu != null) {
            c22712AqD.A01 = null;
            c22712AqD.A02 = null;
            c22712AqD.A03 = null;
            c22712AqD.A00 = 2;
            objDEi = interfaceC44391Kvu.DEi(window, c22712AqD);
            return objDEi == obj ? obj : objDEi;
        }
        return null;
    }
}
