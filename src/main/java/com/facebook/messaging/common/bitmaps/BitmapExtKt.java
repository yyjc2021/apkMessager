package com.facebook.messaging.common.bitmaps;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC066207a;
import p000X.AbstractC12100Xa;
import p000X.AbstractC42831uN;
import p000X.AnonymousClass001;
import p000X.BSP;
import p000X.C03G;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0CN;
import p000X.C0Es;
import p000X.C24750yX;
import p000X.C29961E3c;
import p000X.C43333Kda;
import p000X.C43988Kof;
import p000X.InterfaceC09350Kg;
import p000X.U0K;
import p000X.U0M;
import p000X.U0O;
import p000X.U2A;
import p000X.U2B;

/* loaded from: classes11.dex */
public abstract class BitmapExtKt {
    public static final int A01 = Color.argb(255, 0, 0, 0);
    public static final int A00 = Color.argb(0, 0, 0, 0);

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(Bitmap bitmap, List list, InterfaceC09350Kg interfaceC09350Kg) {
        U0O u0o;
        int width;
        int height;
        int[] iArr;
        C0CN c0cn;
        C0CN c0cn2;
        C0CN c0cn3;
        C0CN c0cn4;
        if (interfaceC09350Kg instanceof U0O) {
            u0o = (U0O) interfaceC09350Kg;
            if (u0o.f3462$t == 0) {
                int i = u0o.A02;
                if ((i & Integer.MIN_VALUE) != 0) {
                    u0o.A02 = i - Integer.MIN_VALUE;
                } else {
                    u0o = new U0O(0, interfaceC09350Kg);
                }
            }
        }
        Object obj = u0o.A08;
        C0AY c0ay = C0AY.A02;
        int i2 = u0o.A02;
        if (i2 == 0) {
            C0AX.A01(obj);
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            Set setA0x = AbstractC12100Xa.A0x(list);
            int i3 = width * height;
            iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = A01;
            }
            c0cn = new C0CN();
            c0cn.element = width;
            c0cn2 = new C0CN();
            c0cn2.element = height;
            c0cn3 = new C0CN();
            c0cn3.element = -1;
            c0cn4 = new C0CN();
            c0cn4.element = -1;
            C066307b c066307bA09 = AbstractC066207a.A09(0, width);
            U2A u2a = new U2A(setA0x, c0cn, c0cn3, c0cn2, c0cn4, iArr, height, width);
            u0o.A03 = iArr;
            u0o.A04 = c0cn;
            u0o.A05 = c0cn2;
            u0o.A06 = c0cn3;
            u0o.A07 = c0cn4;
            u0o.A00 = width;
            u0o.A01 = height;
            u0o.A02 = 1;
            if (A03(u0o, u2a, c066307bA09) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            height = u0o.A01;
            width = u0o.A00;
            c0cn4 = (C0CN) u0o.A07;
            c0cn3 = (C0CN) u0o.A06;
            c0cn2 = (C0CN) u0o.A05;
            c0cn = (C0CN) u0o.A04;
            iArr = (int[]) u0o.A03;
            C0AX.A01(obj);
        }
        int i5 = c0cn.element;
        int i6 = c0cn2.element;
        int i7 = c0cn3.element;
        int i8 = c0cn4.element;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        C24750yX.A0G(iArr, 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        C24750yX.A0C(bitmapCreateBitmap);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return new BSP(bitmapCreateBitmap, i5, i6, i7, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(Bitmap bitmap, List list, InterfaceC09350Kg interfaceC09350Kg) {
        U0O u0o;
        int width;
        int height;
        int[] iArr;
        C0CN c0cn;
        C0CN c0cn2;
        C0CN c0cn3;
        C0CN c0cn4;
        if (interfaceC09350Kg instanceof U0O) {
            u0o = (U0O) interfaceC09350Kg;
            if (u0o.f3462$t == 1) {
                int i = u0o.A02;
                if ((i & Integer.MIN_VALUE) != 0) {
                    u0o.A02 = i - Integer.MIN_VALUE;
                } else {
                    u0o = new U0O(1, interfaceC09350Kg);
                }
            }
        }
        Object obj = u0o.A08;
        C0AY c0ay = C0AY.A02;
        int i2 = u0o.A02;
        if (i2 == 0) {
            C0AX.A01(obj);
            int[] iArrA18 = AbstractC12100Xa.A18(list);
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            int[] iArrA05 = A05(bitmap);
            iArr = new int[width * height];
            c0cn = new C0CN();
            c0cn.element = bitmap.getWidth();
            c0cn2 = new C0CN();
            c0cn2.element = bitmap.getHeight();
            c0cn3 = new C0CN();
            c0cn3.element = -1;
            c0cn4 = new C0CN();
            c0cn4.element = -1;
            C066307b c066307bA09 = AbstractC066207a.A09(0, width);
            U2B u2b = new U2B(c0cn, c0cn3, c0cn2, c0cn4, iArrA05, iArrA18, iArr, height, width);
            u0o.A03 = iArr;
            u0o.A04 = c0cn;
            u0o.A05 = c0cn2;
            u0o.A06 = c0cn3;
            u0o.A07 = c0cn4;
            u0o.A00 = width;
            u0o.A01 = height;
            u0o.A02 = 1;
            if (A03(u0o, u2b, c066307bA09) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            height = u0o.A01;
            width = u0o.A00;
            c0cn4 = (C0CN) u0o.A07;
            c0cn3 = (C0CN) u0o.A06;
            c0cn2 = (C0CN) u0o.A05;
            c0cn = (C0CN) u0o.A04;
            iArr = (int[]) u0o.A03;
            C0AX.A01(obj);
        }
        int i3 = c0cn.element;
        int i4 = c0cn2.element;
        int i5 = c0cn3.element;
        int i6 = c0cn4.element;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        C24750yX.A0G(iArr, 0);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
        C24750yX.A0C(bitmapCreateBitmap);
        bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        return new BSP(bitmapCreateBitmap, i3, i4, i5, i6);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A02(Bitmap bitmap, InterfaceC09350Kg interfaceC09350Kg, int i) {
        U0K u0k;
        int width;
        int height;
        C03G c03g;
        C03G c03g2;
        if (interfaceC09350Kg instanceof U0K) {
            u0k = (U0K) interfaceC09350Kg;
            int i2 = u0k.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u0k.label = i2 - Integer.MIN_VALUE;
            } else {
                u0k = new U0K(interfaceC09350Kg);
            }
        }
        Object objA04 = u0k.result;
        C0AY c0ay = C0AY.A02;
        int i3 = u0k.label;
        if (i3 == 0) {
            C0AX.A01(objA04);
            width = bitmap.getWidth();
            height = bitmap.getHeight();
            int[] iArrA05 = A05(bitmap);
            c03g = new C03G();
            c03g.element = A05(bitmap);
            C066307b c066307bA09 = AbstractC066207a.A09(0, width);
            C43988Kof c43988Kof = new C43988Kof(iArrA05, height, c03g, width, 2);
            u0k.L$0 = c03g;
            u0k.I$0 = i;
            u0k.I$1 = width;
            u0k.I$2 = height;
            u0k.label = 1;
            if (A03(u0k, c43988Kof, c066307bA09) != c0ay) {
            }
            return c0ay;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw AnonymousClass001.A0N();
            }
            height = u0k.I$1;
            width = u0k.I$0;
            c03g2 = (C03G) u0k.L$1;
            c03g = (C03G) u0k.L$0;
            C0AX.A01(objA04);
            c03g2.element = objA04;
            int[] iArr = (int[]) c03g.element;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            C24750yX.A0G(iArr, 0);
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, config);
            C24750yX.A0C(bitmapCreateBitmap);
            bitmapCreateBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
            return bitmapCreateBitmap;
        }
        height = u0k.I$2;
        width = u0k.I$1;
        i = u0k.I$0;
        c03g = (C03G) u0k.L$0;
        C0AX.A01(objA04);
        int[] iArr2 = (int[]) c03g.element;
        u0k.L$0 = c03g;
        u0k.L$1 = c03g;
        u0k.I$0 = width;
        u0k.I$1 = height;
        u0k.label = 2;
        objA04 = A04(u0k, iArr2, width, height, i);
        if (objA04 != c0ay) {
            c03g2 = c03g;
            c03g2.element = objA04;
            int[] iArr3 = (int[]) c03g.element;
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            C24750yX.A0G(iArr3, 0);
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, config2);
            C24750yX.A0C(bitmapCreateBitmap2);
            bitmapCreateBitmap2.setPixels(iArr3, 0, width, 0, 0, width, height);
            return bitmapCreateBitmap2;
        }
        return c0ay;
    }

    public static Object A03(InterfaceC09350Kg interfaceC09350Kg, Function1 function1, C066307b c066307b) {
        Object objA00 = AbstractC42831uN.A00(interfaceC09350Kg, new C43333Kda((InterfaceC09350Kg) null, new C29961E3c(function1, 2), c066307b, Runtime.getRuntime().availableProcessors()));
        return objA00 != C0AY.A02 ? C0Es.A00 : objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0095 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0093 -> B:12:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(InterfaceC09350Kg interfaceC09350Kg, int[] iArr, int i, int i2, int i3) {
        U0M u0m;
        int[] iArr2;
        int i4;
        C066307b c066307bA09;
        C43988Kof c43988Kof;
        int[] iArr3 = iArr;
        int i5 = i;
        int i6 = i2;
        int i7 = i3;
        if (interfaceC09350Kg instanceof U0M) {
            u0m = (U0M) interfaceC09350Kg;
            int i8 = u0m.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                u0m.label = i8 - Integer.MIN_VALUE;
            } else {
                u0m = new U0M(interfaceC09350Kg);
            }
        }
        Object obj = u0m.result;
        C0AY c0ay = C0AY.A02;
        int i9 = u0m.label;
        if (i9 == 0) {
            C0AX.A01(obj);
            iArr2 = (int[]) iArr.clone();
            i4 = 0;
            if (i4 >= i7) {
            }
        } else if (i9 == 1) {
            i4 = u0m.I$3;
            i7 = u0m.I$2;
            i6 = u0m.I$1;
            i5 = u0m.I$0;
            iArr2 = (int[]) u0m.L$1;
            iArr3 = (int[]) u0m.L$0;
            C0AX.A01(obj);
            c066307bA09 = AbstractC066207a.A09(0, i5);
            c43988Kof = new C43988Kof(iArr2, iArr3, i6, i5, 1);
            u0m.L$0 = iArr3;
            u0m.L$1 = iArr2;
            u0m.I$0 = i5;
            u0m.I$1 = i6;
            u0m.I$2 = i7;
            u0m.I$3 = i4;
            u0m.label = 2;
            if (A03(u0m, c43988Kof, c066307bA09) == c0ay) {
            }
            i4++;
            if (i4 >= i7) {
            }
        } else {
            if (i9 != 2) {
                throw AnonymousClass001.A0N();
            }
            i4 = u0m.I$3;
            i7 = u0m.I$2;
            i6 = u0m.I$1;
            i5 = u0m.I$0;
            iArr2 = (int[]) u0m.L$1;
            iArr3 = (int[]) u0m.L$0;
            C0AX.A01(obj);
            i4++;
            if (i4 >= i7) {
                C066307b c066307bA092 = AbstractC066207a.A09(0, i5);
                C43988Kof c43988Kof2 = new C43988Kof(iArr3, iArr2, i6, i5, 0);
                u0m.L$0 = iArr3;
                u0m.L$1 = iArr2;
                u0m.I$0 = i5;
                u0m.I$1 = i6;
                u0m.I$2 = i7;
                u0m.I$3 = i4;
                u0m.label = 1;
                if (A03(u0m, c43988Kof2, c066307bA092) == c0ay) {
                    return c0ay;
                }
                c066307bA09 = AbstractC066207a.A09(0, i5);
                c43988Kof = new C43988Kof(iArr2, iArr3, i6, i5, 1);
                u0m.L$0 = iArr3;
                u0m.L$1 = iArr2;
                u0m.I$0 = i5;
                u0m.I$1 = i6;
                u0m.I$2 = i7;
                u0m.I$3 = i4;
                u0m.label = 2;
                if (A03(u0m, c43988Kof, c066307bA09) == c0ay) {
                    return c0ay;
                }
                i4++;
                if (i4 >= i7) {
                    return iArr3;
                }
            }
        }
    }

    public static final int[] A05(Bitmap bitmap) {
        int[] iArr = new int[bitmap.getWidth() * bitmap.getHeight()];
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        return iArr;
    }
}
