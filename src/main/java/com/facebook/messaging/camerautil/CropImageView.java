package com.facebook.messaging.camerautil;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.orca.R$color.C01872;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C41783JnT;

/* loaded from: classes8.dex */
public class CropImageView extends ImageView {
    public float A00;
    public float A01;
    public int A02;
    public C41783JnT A03;
    public ArrayList A04;

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A04 = AnonymousClass001.A0t();
        this.A03 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A04;
            if (i >= arrayList.size()) {
                return;
            }
            C41783JnT c41783JnT = (C41783JnT) arrayList.get(i);
            if (!c41783JnT.A0A) {
                canvas.save();
                Path pathA0W = AbstractC36435HSq.A0W();
                if (c41783JnT.A0B) {
                    Rect rectA0Y = AbstractC36435HSq.A0Y();
                    View view = c41783JnT.A08;
                    view.getDrawingRect(rectA0Y);
                    pathA0W.addRect(new RectF(c41783JnT.A02), Path.Direction.CW);
                    Paint paint = c41783JnT.A0F;
                    AbstractC36436HSr.A0w(view.getContext(), paint, C01872._name_removed__res_0x7f1802a5);
                    canvas.clipPath(pathA0W, Region.Op.DIFFERENCE);
                    canvas.drawRect(rectA0Y, c41783JnT.A0B ? c41783JnT.A0D : c41783JnT.A0E);
                    canvas.restore();
                    canvas.drawPath(pathA0W, paint);
                    if (c41783JnT.A09 == C0RG.A0C) {
                        Rect rect = c41783JnT.A02;
                        int i2 = rect.left + 1;
                        int i3 = rect.right + 1;
                        int i4 = rect.top + 4;
                        int i5 = rect.bottom + 3;
                        int intrinsicWidth = c41783JnT.A07.getIntrinsicWidth() / 2;
                        int intrinsicHeight = c41783JnT.A07.getIntrinsicHeight() / 2;
                        int intrinsicHeight2 = c41783JnT.A06.getIntrinsicHeight() / 2;
                        int intrinsicWidth2 = c41783JnT.A06.getIntrinsicWidth() / 2;
                        Rect rect2 = c41783JnT.A02;
                        int i6 = rect2.left;
                        int i7 = i6 + ((rect2.right - i6) / 2);
                        int i8 = rect2.top;
                        int i9 = i8 + ((rect2.bottom - i8) / 2);
                        c41783JnT.A07.setBounds(i2 - intrinsicWidth, i9 - intrinsicHeight, i2 + intrinsicWidth, i9 + intrinsicHeight);
                        c41783JnT.A07.draw(canvas);
                        c41783JnT.A07.setBounds(i3 - intrinsicWidth, i9 - intrinsicHeight, i3 + intrinsicWidth, i9 + intrinsicHeight);
                        c41783JnT.A07.draw(canvas);
                        int i10 = i7 - intrinsicWidth2;
                        int i11 = i7 + intrinsicWidth2;
                        c41783JnT.A06.setBounds(i10, i4 - intrinsicHeight2, i11, i4 + intrinsicHeight2);
                        c41783JnT.A06.draw(canvas);
                        c41783JnT.A06.setBounds(i10, i5 - intrinsicHeight2, i11, i5 + intrinsicHeight2);
                        c41783JnT.A06.draw(canvas);
                    }
                } else {
                    Paint paint2 = c41783JnT.A0F;
                    paint2.setColor(-16777216);
                    canvas.drawRect(c41783JnT.A02, paint2);
                }
            }
            i++;
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getDrawable() != null) {
            Iterator it = this.A04.iterator();
            while (it.hasNext()) {
                C41783JnT c41783JnT = (C41783JnT) it.next();
                c41783JnT.A01.set(getImageMatrix());
                c41783JnT.A02 = C41783JnT.A00(c41783JnT);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c0  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ArrayList arrayList;
        Integer num;
        float f;
        float f2;
        float f3;
        float f4;
        int iA05 = C0DX.A05(-1869773538);
        CropImage cropImage = (CropImage) getContext();
        int i2 = 0;
        if (cropImage.A0D) {
            C0DX.A0B(564124280, iA05);
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1) {
                if (cropImage.A0F) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.A04;
                        if (i3 >= arrayList2.size()) {
                            break;
                        }
                        C41783JnT c41783JnT = (C41783JnT) arrayList2.get(i3);
                        if (c41783JnT.A0B) {
                            cropImage.A09 = c41783JnT;
                            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                                if (i4 != i3) {
                                    ((C41783JnT) arrayList2.get(i4)).A0A = true;
                                }
                            }
                            cropImage.A0F = false;
                            i = -765023528;
                        } else {
                            i3++;
                        }
                    }
                } else {
                    C41783JnT c41783JnT2 = this.A03;
                    if (c41783JnT2 != null && (num = C0RG.A00) != c41783JnT2.A09) {
                        c41783JnT2.A09 = num;
                        c41783JnT2.A08.invalidate();
                    }
                }
                this.A03 = null;
            } else if (action == 2) {
                if (cropImage.A0F) {
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        arrayList = this.A04;
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        C41783JnT c41783JnT3 = (C41783JnT) arrayList.get(i6);
                        c41783JnT3.A0B = false;
                        c41783JnT3.A02 = C41783JnT.A00(c41783JnT3);
                        i6++;
                    }
                    while (true) {
                        if (i5 >= arrayList.size()) {
                            break;
                        }
                        C41783JnT c41783JnT4 = (C41783JnT) arrayList.get(i5);
                        if (c41783JnT4.A01(motionEvent.getX(), motionEvent.getY()) == 1) {
                            i5++;
                        } else if (!c41783JnT4.A0B) {
                            c41783JnT4.A0B = true;
                            c41783JnT4.A02 = C41783JnT.A00(c41783JnT4);
                        }
                    }
                    invalidate();
                } else {
                    C41783JnT c41783JnT5 = this.A03;
                    if (c41783JnT5 != null) {
                        int i7 = this.A02;
                        float x = motionEvent.getX() - this.A00;
                        float y = motionEvent.getY() - this.A01;
                        Rect rectA00 = C41783JnT.A00(c41783JnT5);
                        if (i7 != 1) {
                            if (i7 == 32) {
                                float fWidth = x * (c41783JnT5.A03.width() / AbstractC36435HSq.A03(rectA00));
                                float fHeight = y * (c41783JnT5.A03.height() / rectA00.height());
                                Rect rect = new Rect(c41783JnT5.A02);
                                c41783JnT5.A03.offset(fWidth, fHeight);
                                RectF rectF = c41783JnT5.A03;
                                RectF rectF2 = c41783JnT5.A04;
                                rectF.offset(Math.max(0.0f, rectF2.left - rectF.left), Math.max(0.0f, rectF2.top - rectF.top));
                                RectF rectF3 = c41783JnT5.A03;
                                RectF rectF4 = c41783JnT5.A04;
                                rectF3.offset(Math.min(0.0f, rectF4.right - rectF3.right), Math.min(0.0f, rectF4.bottom - rectF3.bottom));
                                Rect rectA002 = C41783JnT.A00(c41783JnT5);
                                c41783JnT5.A02 = rectA002;
                                rect.union(rectA002);
                                rect.inset(-10, -10);
                                c41783JnT5.A08.invalidate(rect);
                            } else {
                                if ((i7 & 6) == 0) {
                                    x = 0.0f;
                                }
                                if ((i7 & 24) == 0) {
                                    y = 0.0f;
                                }
                                float fWidth2 = x * (c41783JnT5.A03.width() / AbstractC36435HSq.A03(rectA00));
                                float fWidth3 = ((i7 & 2) != 0 ? -1 : 1) * fWidth2;
                                float fHeight2 = ((i7 & 8) != 0 ? -1 : 1) * y * (c41783JnT5.A03.height() / rectA00.height());
                                if (c41783JnT5.A0C) {
                                    if (fWidth3 != 0.0f) {
                                        fHeight2 = fWidth3 / c41783JnT5.A00;
                                    } else if (fHeight2 != 0.0f) {
                                        fWidth3 = c41783JnT5.A00 * fHeight2;
                                    }
                                }
                                RectF rectF5 = new RectF(c41783JnT5.A03);
                                if (fWidth3 > 0.0f && rectF5.width() + (fWidth3 * 2.0f) > c41783JnT5.A04.width()) {
                                    fWidth3 = (c41783JnT5.A04.width() - rectF5.width()) / 2.0f;
                                    if (c41783JnT5.A0C) {
                                        fHeight2 = fWidth3 / c41783JnT5.A00;
                                    }
                                }
                                if (fHeight2 > 0.0f && rectF5.height() + (fHeight2 * 2.0f) > c41783JnT5.A04.height()) {
                                    fHeight2 = (c41783JnT5.A04.height() - rectF5.height()) / 2.0f;
                                    if (c41783JnT5.A0C) {
                                        fWidth3 = c41783JnT5.A00 * fHeight2;
                                    }
                                }
                                rectF5.inset(-fWidth3, -fHeight2);
                                if (rectF5.width() < 25.0f) {
                                    rectF5.inset((-(25.0f - rectF5.width())) / 2.0f, 0.0f);
                                }
                                float f5 = c41783JnT5.A0C ? 25.0f / c41783JnT5.A00 : 25.0f;
                                if (rectF5.height() < f5) {
                                    rectF5.inset(0.0f, (-(f5 - rectF5.height())) / 2.0f);
                                }
                                float f6 = rectF5.left;
                                RectF rectF6 = c41783JnT5.A04;
                                float f7 = rectF6.left;
                                if (f6 < f7) {
                                    f = f7 - f6;
                                } else {
                                    float f8 = rectF5.right;
                                    float f9 = rectF6.right;
                                    if (f8 > f9) {
                                        f = -(f8 - f9);
                                    }
                                    f2 = rectF5.top;
                                    RectF rectF7 = c41783JnT5.A04;
                                    f3 = rectF7.top;
                                    if (f2 >= f3) {
                                        f4 = f3 - f2;
                                    } else {
                                        float f10 = rectF5.bottom;
                                        float f11 = rectF7.bottom;
                                        if (f10 > f11) {
                                            f4 = -(f10 - f11);
                                        }
                                        c41783JnT5.A03.set(rectF5);
                                        c41783JnT5.A02 = C41783JnT.A00(c41783JnT5);
                                        c41783JnT5.A08.invalidate();
                                    }
                                    rectF5.offset(0.0f, f4);
                                    c41783JnT5.A03.set(rectF5);
                                    c41783JnT5.A02 = C41783JnT.A00(c41783JnT5);
                                    c41783JnT5.A08.invalidate();
                                }
                                rectF5.offset(f, 0.0f);
                                f2 = rectF5.top;
                                RectF rectF72 = c41783JnT5.A04;
                                f3 = rectF72.top;
                                if (f2 >= f3) {
                                }
                                rectF5.offset(0.0f, f4);
                                c41783JnT5.A03.set(rectF5);
                                c41783JnT5.A02 = C41783JnT.A00(c41783JnT5);
                                c41783JnT5.A08.invalidate();
                            }
                        }
                        this.A00 = motionEvent.getX();
                        this.A01 = motionEvent.getY();
                    }
                }
            }
            i = -835001438;
        } else {
            if (!cropImage.A0F) {
                while (true) {
                    ArrayList arrayList3 = this.A04;
                    if (i2 >= arrayList3.size()) {
                        break;
                    }
                    C41783JnT c41783JnT6 = (C41783JnT) arrayList3.get(i2);
                    int iA01 = c41783JnT6.A01(motionEvent.getX(), motionEvent.getY());
                    if (iA01 != 1) {
                        this.A02 = iA01;
                        this.A03 = c41783JnT6;
                        this.A00 = motionEvent.getX();
                        this.A01 = motionEvent.getY();
                        C41783JnT c41783JnT7 = this.A03;
                        Integer num2 = iA01 == 32 ? C0RG.A01 : C0RG.A0C;
                        if (num2 != c41783JnT7.A09) {
                            c41783JnT7.A09 = num2;
                            c41783JnT7.A08.invalidate();
                        }
                    } else {
                        i2++;
                    }
                }
            }
            i = -835001438;
        }
        C0DX.A0B(i, iA05);
        return true;
    }
}
