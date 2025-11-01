package com.facebook.drawee.fbpipeline;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.Arrays;
import p000X.AbstractC1282962h;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC37873HzN;
import p000X.AbstractC43441vY;
import p000X.AbstractC79683n4;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass547;
import p000X.C0CO;
import p000X.C0RG;
import p000X.C111655Li;
import p000X.C127185yz;
import p000X.C18O;
import p000X.C272118f;
import p000X.C2B6;
import p000X.C2CD;
import p000X.C34911ev;
import p000X.C53F;
import p000X.C53G;
import p000X.C53U;
import p000X.C53Y;
import p000X.C5LL;
import p000X.C5M2;
import p000X.HTF;
import p000X.HTi;
import p000X.HWP;
import p000X.HWR;
import p000X.HWS;
import p000X.HXD;
import p000X.HXM;
import p000X.Hz7;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC44586Kz6;
import p000X.InterfaceC84623wX;
import p000X.JZA;

@Deprecated
/* loaded from: classes8.dex */
public class FbDraweeView extends AbstractC37873HzN implements CallerContextable {
    public static final CallerContext A02 = CallerContext.A08(FbDraweeView.class, XplatRemoteAsset.UNKNOWN);
    public final HWP A00;
    public final C34911ev A01;

    public FbDraweeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A01 = (C34911ev) C272118f.A01(67673);
        this.A00 = new HWP();
        A01(context, attributeSet);
    }

    public static Bitmap A00(Drawable drawable) {
        while (drawable instanceof C111655Li) {
            drawable = drawable.getCurrent();
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (!(drawable instanceof HTi)) {
            return null;
        }
        HTi hTi = (HTi) drawable;
        int length = hTi.A04.length;
        for (int i = 0; i < length; i++) {
            Bitmap bitmapA00 = A00(hTi.A02(i));
            if (bitmapA00 != null) {
                return bitmapA00;
            }
        }
        return null;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:590:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x03c9 A[PHI: r0 r1 r8
      0x03c9: PHI (r0v50 boolean) = (r0v48 boolean), (r0v48 boolean), (r0v57 boolean), (r0v57 boolean) binds: [B:583:0x03b5, B:584:0x03b7, B:568:0x039e, B:569:0x03a0] A[DONT_GENERATE, DONT_INLINE]
      0x03c9: PHI (r1v14 boolean) = (r1v12 boolean), (r1v12 boolean), (r1v20 boolean), (r1v20 boolean) binds: [B:583:0x03b5, B:584:0x03b7, B:568:0x039e, B:569:0x03a0] A[DONT_GENERATE, DONT_INLINE]
      0x03c9: PHI (r8v5 boolean) = (r8v3 boolean), (r8v3 boolean), (r8v8 boolean), (r8v8 boolean) binds: [B:583:0x03b5, B:584:0x03b7, B:568:0x039e, B:569:0x03a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(Context context, AttributeSet attributeSet) {
        boolean z;
        int integer;
        int dimensionPixelSize;
        boolean z2;
        boolean z3;
        boolean z4;
        Drawable drawable;
        float f;
        C53G c53gA0E;
        boolean z5;
        boolean z6;
        boolean z7;
        StateListDrawable stateListDrawable;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0z);
        HWP hwp = this.A00;
        AbstractC79683n4.A01(context, typedArrayObtainStyledAttributes, 1);
        if (C2B6.A04()) {
            C2B6.A03("GenericDraweeView#inflateHierarchy");
        }
        if (C2B6.A04()) {
            C2B6.A03("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        HWR hwr = new HWR(context.getResources());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, HXD.A00);
            try {
                int indexCount = typedArrayObtainStyledAttributes2.getIndexCount();
                integer = 0;
                int i = 0;
                boolean z8 = true;
                boolean z9 = true;
                boolean z10 = true;
                boolean z11 = true;
                boolean z12 = true;
                boolean z13 = true;
                boolean z14 = true;
                boolean z15 = true;
                dimensionPixelSize = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= indexCount) {
                        break;
                    }
                    int index = typedArrayObtainStyledAttributes2.getIndex(i2);
                    if (index == 0) {
                        hwr.A09 = HXM.A01(typedArrayObtainStyledAttributes2, index);
                    } else if (index == 6) {
                        hwr.A05 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                    } else if (index == 8) {
                        Drawable drawableA00 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                        if (drawableA00 == null) {
                            stateListDrawable = null;
                        } else {
                            stateListDrawable = new StateListDrawable();
                            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawableA00);
                        }
                        hwr.A06 = stateListDrawable;
                    } else if (index == 10) {
                        hwr.A07 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                    } else if (index == 2) {
                        hwr.A01 = typedArrayObtainStyledAttributes2.getInt(index, 0);
                    } else if (index == 28) {
                        hwr.A00 = typedArrayObtainStyledAttributes2.getFloat(index, 0.0f);
                    } else if (index == 7) {
                        hwr.A0B = HXM.A01(typedArrayObtainStyledAttributes2, index);
                    } else if (index == 12) {
                        hwr.A08 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                    } else if (index == 13) {
                        hwr.A0D = HXM.A01(typedArrayObtainStyledAttributes2, index);
                    } else if (index == 3) {
                        hwr.A04 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                    } else if (index == 4) {
                        hwr.A0A = HXM.A01(typedArrayObtainStyledAttributes2, index);
                    } else if (index == 11) {
                        hwr.A0C = HXM.A01(typedArrayObtainStyledAttributes2, index);
                    } else if (index == 9) {
                        integer = typedArrayObtainStyledAttributes2.getInteger(index, integer);
                    } else if (index == 1) {
                        hwr.A03 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                    } else if (index == 5) {
                        Drawable drawableA002 = HXM.A00(context, typedArrayObtainStyledAttributes2, index);
                        hwr.A0F = drawableA002 == null ? null : Arrays.asList(drawableA002);
                    } else if (index == 14) {
                        AbstractC37873HzN.A02(hwr).A05 = typedArrayObtainStyledAttributes2.getBoolean(index, false);
                    } else if (index == 24) {
                        dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index, dimensionPixelSize);
                    } else if (index == 20) {
                        z8 = typedArrayObtainStyledAttributes2.getBoolean(index, z8);
                    } else if (index == 21) {
                        z11 = typedArrayObtainStyledAttributes2.getBoolean(index, z11);
                    } else if (index == 16) {
                        z15 = typedArrayObtainStyledAttributes2.getBoolean(index, z15);
                    } else if (index == 17) {
                        z12 = typedArrayObtainStyledAttributes2.getBoolean(index, z12);
                    } else if (index == 22) {
                        z9 = typedArrayObtainStyledAttributes2.getBoolean(index, z9);
                    } else if (index == 19) {
                        z10 = typedArrayObtainStyledAttributes2.getBoolean(index, z10);
                    } else if (index == 18) {
                        z14 = typedArrayObtainStyledAttributes2.getBoolean(index, z14);
                    } else if (index == 15) {
                        z13 = typedArrayObtainStyledAttributes2.getBoolean(index, z13);
                    } else if (index == 23) {
                        C127185yz c127185yzA02 = AbstractC37873HzN.A02(hwr);
                        c127185yzA02.A03 = typedArrayObtainStyledAttributes2.getColor(index, 0);
                        c127185yzA02.A04 = C0RG.A00;
                    } else if (index == 27) {
                        C127185yz c127185yzA022 = AbstractC37873HzN.A02(hwr);
                        float dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index, 0);
                        C0CO.A05(C18O.A1S((dimensionPixelSize2 > 0.0f ? 1 : (dimensionPixelSize2 == 0.0f ? 0 : -1))), AbstractC93724aA.A00(1632));
                        c127185yzA022.A00 = dimensionPixelSize2;
                    } else if (index == 25) {
                        AbstractC37873HzN.A02(hwr).A02 = typedArrayObtainStyledAttributes2.getColor(index, 0);
                    } else if (index == 26) {
                        C127185yz c127185yzA023 = AbstractC37873HzN.A02(hwr);
                        float dimensionPixelSize3 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(index, 0);
                        C0CO.A05(C18O.A1S((dimensionPixelSize3 > 0.0f ? 1 : (dimensionPixelSize3 == 0.0f ? 0 : -1))), "the padding cannot be < 0");
                        c127185yzA023.A01 = dimensionPixelSize3;
                    }
                    i++;
                }
                z4 = false;
                typedArrayObtainStyledAttributes2.recycle();
                if (AbstractC165617oR.A0A(context).getLayoutDirection() == 1) {
                    if (z8) {
                        z3 = z10;
                        z = z11 && z9;
                        if (z12) {
                            z2 = z14;
                            if (z15 && z13) {
                            }
                        }
                    }
                } else if (z8) {
                    z3 = z9;
                    z = z11 && z10;
                    if (z12) {
                        z2 = z13;
                        if (z15 && z14) {
                        }
                    }
                }
                drawable = hwr.A07;
                if (drawable != null && integer > 0) {
                    hwr.A07 = new Hz7(drawable, integer);
                }
                if (dimensionPixelSize > 0) {
                    AbstractC37873HzN.A02(hwr).A01(z3 ? dimensionPixelSize : 0.0f, z ? dimensionPixelSize : 0.0f, z2 ? dimensionPixelSize : 0.0f, z4 ? dimensionPixelSize : 0.0f);
                }
                C2B6.A01();
                f = hwr.A00;
                if (f != super.A00) {
                    A03(f);
                }
                A04(hwr.A01());
                C2B6.A01();
                AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
                typedArrayObtainStyledAttributes.recycle();
                if (attributeSet != null) {
                    c53gA0E = AbstractC165607oQ.A0E();
                } else {
                    TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, HXD.A00);
                    try {
                        c53gA0E = AbstractC165607oQ.A0E();
                        int indexCount2 = typedArrayA0H.getIndexCount();
                        for (int i3 = 0; i3 < indexCount2; i3++) {
                            int index2 = typedArrayA0H.getIndex(i3);
                            if (index2 == 0) {
                                c53gA0E.A01(HXM.A01(typedArrayA0H, 0));
                            } else if (index2 == 6) {
                                c53gA0E.A07(HXM.A00(context, typedArrayA0H, index2));
                            } else if (index2 == 10) {
                                Drawable drawableA003 = HXM.A00(context, typedArrayA0H, 10);
                                if (drawableA003 != null) {
                                    int integer2 = typedArrayA0H.getInteger(9, 0);
                                    if (integer2 > 0) {
                                        drawableA003 = new Hz7(drawableA003, integer2);
                                    }
                                    c53gA0E.A0C = drawableA003;
                                }
                            } else if (index2 == 2) {
                                c53gA0E.A01 = typedArrayA0H.getInt(index2, 0);
                            } else if (index2 == 7) {
                                c53gA0E.A0E = HXM.A01(typedArrayA0H, 7);
                            } else if (index2 == 3) {
                                c53gA0E.A05(HXM.A00(context, typedArrayA0H, 3));
                            } else if (index2 == 4) {
                                c53gA0E.A0D = HXM.A01(typedArrayA0H, 4);
                            } else if (index2 == 11) {
                                c53gA0E.A0F = HXM.A01(typedArrayA0H, 11);
                            } else if (index2 == 5) {
                                c53gA0E.A06(HXM.A00(context, typedArrayA0H, 5));
                            } else {
                                boolean z16 = true;
                                if (index2 == 14) {
                                    ((HTF) c53gA0E).A05 = C53U.A02(true);
                                } else if (index2 == 24) {
                                    int dimensionPixelSize4 = typedArrayA0H.getDimensionPixelSize(index2, 0);
                                    if (dimensionPixelSize4 > 0) {
                                        float f2 = dimensionPixelSize4;
                                        boolean z17 = typedArrayA0H.getBoolean(20, true);
                                        boolean z18 = typedArrayA0H.getBoolean(21, true);
                                        boolean z19 = typedArrayA0H.getBoolean(16, true);
                                        boolean z20 = typedArrayA0H.getBoolean(17, true);
                                        boolean z21 = typedArrayA0H.getBoolean(22, true);
                                        boolean z22 = typedArrayA0H.getBoolean(19, true);
                                        boolean z23 = typedArrayA0H.getBoolean(18, true);
                                        boolean z24 = typedArrayA0H.getBoolean(15, true);
                                        if (AbstractC165617oR.A0A(context).getLayoutDirection() == 1) {
                                            if (z17) {
                                                z5 = z22;
                                                if (z18) {
                                                    z6 = z21;
                                                    if (z20) {
                                                        z7 = z23;
                                                        if (!z19 || !z24) {
                                                            z16 = false;
                                                        }
                                                        float f3 = z5 ? f2 : 0.0f;
                                                        float f4 = z6 ? f2 : 0.0f;
                                                        float f5 = z7 ? f2 : 0.0f;
                                                        if (!z16) {
                                                            f2 = 0.0f;
                                                        }
                                                        ((HTF) c53gA0E).A05 = C53U.A01(f3, f4, f5, f2);
                                                    }
                                                }
                                            }
                                        } else if (z17) {
                                            z5 = z21;
                                            if (z18) {
                                                z6 = z22;
                                                if (z20) {
                                                    z7 = z24;
                                                    if (!z19 || !z23) {
                                                    }
                                                    if (z5) {
                                                    }
                                                    if (z6) {
                                                    }
                                                    if (z7) {
                                                    }
                                                    if (!z16) {
                                                    }
                                                    ((HTF) c53gA0E).A05 = C53U.A01(f3, f4, f5, f2);
                                                }
                                            }
                                        }
                                    }
                                } else if (index2 == 27) {
                                    float dimensionPixelSize5 = typedArrayA0H.getDimensionPixelSize(index2, 0);
                                    if (dimensionPixelSize5 != 0.0f) {
                                        ((HTF) c53gA0E).A04 = new JZA(dimensionPixelSize5, typedArrayA0H.getDimensionPixelSize(26, 0), typedArrayA0H.getColor(25, 0), false);
                                    }
                                } else if (index2 == 12 || index2 == 13 || index2 == 23 || index2 == 8 || index2 == 1) {
                                    throw AnonymousClass001.A0q("Not supported for Vito");
                                }
                            }
                        }
                    } finally {
                        typedArrayA0H.recycle();
                    }
                }
                hwp.A00 = c53gA0E;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes2.recycle();
                AbstractC165617oR.A0A(context).getLayoutDirection();
                throw th;
            }
        }
        z = true;
        integer = 0;
        dimensionPixelSize = 0;
        z2 = true;
        z3 = true;
        z4 = true;
        drawable = hwr.A07;
        if (drawable != null) {
            hwr.A07 = new Hz7(drawable, integer);
        }
        if (dimensionPixelSize > 0) {
        }
        C2B6.A01();
        f = hwr.A00;
        if (f != super.A00) {
        }
        A04(hwr.A01());
        C2B6.A01();
        AbstractC36439HSu.A0u(context, typedArrayObtainStyledAttributes, this);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeSet != null) {
        }
        hwp.A00 = c53gA0E;
    }

    public void A06(ColorFilter colorFilter) {
        this.A00.A00().A05 = colorFilter;
    }

    public void A07(Drawable drawable, CallerContext callerContext) {
        AbstractC1286864n.A05(this, this.A00.A01(), drawable == null ? C5LL.A02 : new C5M2(drawable), callerContext);
    }

    public void A08(Uri uri, CallerContext callerContext) {
        AbstractC1286864n.A01(uri, this, this.A00.A01(), callerContext);
    }

    public void A09(CallerContext callerContext, InterfaceC44586Kz6 interfaceC44586Kz6, C2CD c2cd) {
        InterfaceC162197iL interfaceC162197iLA01 = C53Y.A01(c2cd);
        AbstractC1286864n.A03(this, new AnonymousClass547(interfaceC44586Kz6), this.A00.A01(), interfaceC162197iLA01, callerContext);
    }

    public void A0A(CallerContext callerContext, C2CD c2cd) {
        InterfaceC162197iL interfaceC162197iLA01 = C53Y.A01(c2cd);
        C53F c53fA01 = this.A00.A01();
        if (!c53fA01.A0J) {
            C53G c53g = new C53G(c53fA01);
            c53g.A0J = true;
            c53fA01 = AbstractC22352AkD.A0G(c53g);
        }
        AbstractC1286864n.A03(this, null, c53fA01, interfaceC162197iLA01, callerContext);
    }

    public void A0B(InterfaceC84623wX interfaceC84623wX) {
        this.A00.A00().A01(interfaceC84623wX);
    }

    public void A0C(C127185yz c127185yz) {
        C53G c53gA00 = this.A00.A00();
        ((HTF) c53gA00).A05 = AbstractC1282962h.A01(c127185yz, false);
        ((HTF) c53gA00).A04 = AbstractC1282962h.A00(c127185yz);
    }

    public void A0D(C53F c53f) {
        HWP hwp = this.A00;
        hwp.A00 = new C53G(c53f);
        hwp.A01 = c53f;
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        CallerContext callerContextA00 = C34911ev.A00(this);
        if (callerContextA00 == null) {
            callerContextA00 = A02;
        }
        A08(uri, callerContextA00);
    }

    public FbDraweeView(Context context) {
        super(context);
        this.A01 = (C34911ev) C272118f.A01(67673);
        this.A00 = new HWP();
        A01(context, null);
    }

    public FbDraweeView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.A01 = (C34911ev) C272118f.A01(67673);
        this.A00 = new HWP();
        A01(context, attributeSet);
    }

    public FbDraweeView(Context context, HWS hws) {
        super(context);
        A04(hws);
        this.A01 = (C34911ev) C272118f.A01(67673);
        this.A00 = new HWP();
        A01(context, null);
    }

    public FbDraweeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = (C34911ev) C272118f.A01(67673);
        this.A00 = new HWP();
        A01(context, attributeSet);
    }
}
