package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.messaging.p070ui.name.ThreadNameView;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.facebook.widget.tiles.ThreadTileView;
import com.google.common.base.Preconditions;

/* renamed from: X.8xr */
/* loaded from: classes5.dex */
public final class C190378xr extends FbFrameLayout implements InterfaceC21975AdY {
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public TextView A04;
    public ThreadNameView A05;
    public BlurThreadTileView A06;
    public ThreadTileView A07;
    public final C0K4 A08;
    public final float A09;
    public final Path A0A;
    public final RectF A0B;

    public C190378xr(Context context) {
        super(context);
        this.A08 = C187098rB.A00(C0RG.A0C, this, 0);
        this.A0A = new Path();
        this.A0B = new RectF();
        this.A09 = TypedValue.applyDimension(1, 4.0f, getResources().getDisplayMetrics());
        View.inflate(getContext(), C01932._name_removed__res_0x7f1e008b, this);
        setClipChildren(false);
        BlurThreadTileView blurThreadTileView = (BlurThreadTileView) requireViewById(R.id._name_removed__res_0x7f0b01e2);
        blurThreadTileView.A0U(blurThreadTileView.getContext().getColor(C01872._name_removed__res_0x7f18004a));
        this.A06 = blurThreadTileView;
        this.A01 = requireViewById(R.id._name_removed__res_0x7f0b10a4);
        this.A03 = requireViewById(R.id._name_removed__res_0x7f0b10a9);
        this.A07 = (ThreadTileView) requireViewById(R.id._name_removed__res_0x7f0b10a5);
        this.A00 = requireViewById(R.id._name_removed__res_0x7f0b109a);
        this.A02 = requireViewById(R.id._name_removed__res_0x7f0b10a6);
        this.A05 = (ThreadNameView) requireViewById(R.id._name_removed__res_0x7f0b109e);
        this.A04 = AbstractC165607oQ.A0B(this, R.id._name_removed__res_0x7f0b061d);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0058 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:96:0x000e, B:102:0x001d, B:104:0x0028, B:106:0x002c, B:108:0x0030, B:110:0x0034, B:112:0x003a, B:114:0x003e, B:165:0x0105, B:172:0x0125, B:166:0x010a, B:115:0x0048, B:117:0x004c, B:119:0x0050, B:121:0x0058, B:123:0x0066, B:129:0x0081, B:130:0x0084, B:132:0x008b, B:134:0x0091, B:136:0x0098, B:138:0x00a4, B:139:0x00a6, B:141:0x00aa, B:157:0x00e4, B:158:0x00e7, B:147:0x00b6, B:149:0x00ba, B:152:0x00c2, B:153:0x00ce, B:155:0x00d2, B:156:0x00dc, B:171:0x0121, B:161:0x00f1, B:144:0x00af, B:162:0x00f6, B:125:0x006f, B:127:0x0073, B:128:0x007d, B:163:0x00fb, B:164:0x0100, B:167:0x010f, B:169:0x0117, B:170:0x011c), top: B:176:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x006f A[Catch: all -> 0x0126, TRY_ENTER, TryCatch #0 {all -> 0x0126, blocks: (B:96:0x000e, B:102:0x001d, B:104:0x0028, B:106:0x002c, B:108:0x0030, B:110:0x0034, B:112:0x003a, B:114:0x003e, B:165:0x0105, B:172:0x0125, B:166:0x010a, B:115:0x0048, B:117:0x004c, B:119:0x0050, B:121:0x0058, B:123:0x0066, B:129:0x0081, B:130:0x0084, B:132:0x008b, B:134:0x0091, B:136:0x0098, B:138:0x00a4, B:139:0x00a6, B:141:0x00aa, B:157:0x00e4, B:158:0x00e7, B:147:0x00b6, B:149:0x00ba, B:152:0x00c2, B:153:0x00ce, B:155:0x00d2, B:156:0x00dc, B:171:0x0121, B:161:0x00f1, B:144:0x00af, B:162:0x00f6, B:125:0x006f, B:127:0x0073, B:128:0x007d, B:163:0x00fb, B:164:0x0100, B:167:0x010f, B:169:0x0117, B:170:0x011c), top: B:176:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x008b A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #0 {all -> 0x0126, blocks: (B:96:0x000e, B:102:0x001d, B:104:0x0028, B:106:0x002c, B:108:0x0030, B:110:0x0034, B:112:0x003a, B:114:0x003e, B:165:0x0105, B:172:0x0125, B:166:0x010a, B:115:0x0048, B:117:0x004c, B:119:0x0050, B:121:0x0058, B:123:0x0066, B:129:0x0081, B:130:0x0084, B:132:0x008b, B:134:0x0091, B:136:0x0098, B:138:0x00a4, B:139:0x00a6, B:141:0x00aa, B:157:0x00e4, B:158:0x00e7, B:147:0x00b6, B:149:0x00ba, B:152:0x00c2, B:153:0x00ce, B:155:0x00d2, B:156:0x00dc, B:171:0x0121, B:161:0x00f1, B:144:0x00af, B:162:0x00f6, B:125:0x006f, B:127:0x0073, B:128:0x007d, B:163:0x00fb, B:164:0x0100, B:167:0x010f, B:169:0x0117, B:170:0x011c), top: B:176:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00f6 A[Catch: all -> 0x0126, TryCatch #0 {all -> 0x0126, blocks: (B:96:0x000e, B:102:0x001d, B:104:0x0028, B:106:0x002c, B:108:0x0030, B:110:0x0034, B:112:0x003a, B:114:0x003e, B:165:0x0105, B:172:0x0125, B:166:0x010a, B:115:0x0048, B:117:0x004c, B:119:0x0050, B:121:0x0058, B:123:0x0066, B:129:0x0081, B:130:0x0084, B:132:0x008b, B:134:0x0091, B:136:0x0098, B:138:0x00a4, B:139:0x00a6, B:141:0x00aa, B:157:0x00e4, B:158:0x00e7, B:147:0x00b6, B:149:0x00ba, B:152:0x00c2, B:153:0x00ce, B:155:0x00d2, B:156:0x00dc, B:171:0x0121, B:161:0x00f1, B:144:0x00af, B:162:0x00f6, B:125:0x006f, B:127:0x0073, B:128:0x007d, B:163:0x00fb, B:164:0x0100, B:167:0x010f, B:169:0x0117, B:170:0x011c), top: B:176:0x000e }] */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        int i;
        BlurThreadTileView blurThreadTileView;
        View view;
        View view2;
        View view3;
        ViewGroup.LayoutParams layoutParams;
        C190298xj c190298xj = (C190298xj) interfaceC21880Abz;
        C24750yX.A0G(c190298xj, 0);
        C02M.A05("AudioParticipantView.render", 1485099025);
        try {
            boolean z = c190298xj.A06;
            boolean z2 = c190298xj.A07;
            View view4 = this.A03;
            if (view4 == null) {
                throw AnonymousClass001.A0O();
            }
            if (!z) {
                i = z2 ? 8 : 0;
            }
            view4.setVisibility(i);
            int i2 = c190298xj.A00;
            ThreadTileView threadTileView = this.A07;
            if (threadTileView == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C36492HVl c36492HVl = threadTileView.A02;
            if (c36492HVl != null) {
                if (c36492HVl.A03 != i2) {
                    View view5 = this.A02;
                    if (view5 != null && (layoutParams = view5.getLayoutParams()) != null) {
                        c36492HVl = threadTileView.A02;
                        if (c36492HVl != null) {
                            c36492HVl.A06(i2);
                            layoutParams.width = i2;
                            layoutParams.height = i2;
                            view5.requestLayout();
                            blurThreadTileView = this.A06;
                            if (blurThreadTileView == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            GradientDrawable gradientDrawableA0D = null;
                            if (!c190298xj.A0A) {
                            }
                            view.setBackground(gradientDrawableA0D);
                            view2 = this.A01;
                            if (view2 != null) {
                            }
                        }
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                blurThreadTileView = this.A06;
                if (blurThreadTileView == null && (view = this.A00) != null) {
                    GradientDrawable gradientDrawableA0D2 = null;
                    if (!c190298xj.A0A) {
                        blurThreadTileView.setVisibility(0);
                        blurThreadTileView.A0V(c190298xj.A02);
                        boolean z3 = c190298xj.A05;
                        if (blurThreadTileView.A09 != z3) {
                            blurThreadTileView.A09 = z3;
                            blurThreadTileView.A02.setVisibility(AbstractC165627oS.A01(z3 ? 1 : 0));
                        }
                    } else if (c190298xj.A09) {
                        blurThreadTileView.setVisibility(8);
                        gradientDrawableA0D2 = AbstractC165637oT.A0D(this, c190298xj.A0C);
                    } else {
                        blurThreadTileView.setVisibility(8);
                    }
                    view.setBackground(gradientDrawableA0D2);
                    view2 = this.A01;
                    if (view2 != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    view2.setVisibility(AbstractC165627oS.A01(c190298xj.A0B ? 1 : 0));
                    InterfaceC78183kB interfaceC78183kB = c190298xj.A02;
                    if (interfaceC78183kB != null) {
                        threadTileView.setVisibility(0);
                        threadTileView.A01(interfaceC78183kB);
                        C53612aB c53612aB = C53612aB.A0C;
                        c36492HVl = threadTileView.A02;
                        if (c36492HVl != null) {
                            c36492HVl.A0B = c53612aB;
                        }
                    } else {
                        threadTileView.setVisibility(8);
                    }
                    TextView textView = this.A04;
                    if (textView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadNameView threadNameView = this.A05;
                    if (threadNameView == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (!z) {
                        String str = c190298xj.A03;
                        if (str != null) {
                            threadNameView.setVisibility(8);
                            textView.setVisibility(c190298xj.A08 ? 0 : 4);
                            textView.setText(str);
                            textView.setContentDescription(c190298xj.A04);
                        } else {
                            C53062Yh c53062Yh = c190298xj.A01;
                            if (c53062Yh != null) {
                                threadNameView.setVisibility(0);
                                textView.setVisibility(8);
                                threadNameView.A09(c53062Yh);
                            } else {
                                threadNameView.setVisibility(8);
                                textView.setVisibility(8);
                                view3 = view4;
                            }
                        }
                        C02M.A00(-688930295);
                        return;
                    }
                    threadNameView.setVisibility(8);
                    view3 = textView;
                    view3.setVisibility(8);
                    C02M.A00(-688930295);
                    return;
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Preconditions.checkNotNull(c36492HVl);
        } catch (Throwable th) {
            C02M.A00(-979208399);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (((C176118Ka) this.A08.getValue()).A01 == 3) {
            canvas.clipPath(this.A0A);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1801009254);
        C02M.A05("AudioParticipantView.onAttachedToWindow", -52913922);
        try {
            super.onAttachedToWindow();
            ((C176118Ka) this.A08.getValue()).A0Z(this);
            C02M.A00(1476460397);
            C0DX.A0C(-383531764, iA06);
        } catch (Throwable th) {
            C02M.A00(-1797541364);
            C0DX.A0C(1072253622, iA06);
            throw th;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(936385221);
        C02M.A05("AudioParticipantView.onDetachedFromWindow", 521828054);
        try {
            ((C176118Ka) this.A08.getValue()).A0X();
            super.onDetachedFromWindow();
            C02M.A00(1342115678);
            C0DX.A0C(-96715176, iA06);
        } catch (Throwable th) {
            C02M.A00(-1686586587);
            C0DX.A0C(1987850570, iA06);
            throw th;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        C176118Ka c176118Ka = (C176118Ka) this.A08.getValue();
        int i5 = i3 - i;
        if (c176118Ka.A00 != i5) {
            c176118Ka.A00 = i5;
            C176118Ka.A01(c176118Ka);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1065788113);
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.A0A;
        path.reset();
        RectF rectF = this.A0B;
        rectF.set(0.0f, 0.0f, i, i2);
        float f = this.A09;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        path.close();
        C0DX.A0C(-618137867, iA06);
    }
}
