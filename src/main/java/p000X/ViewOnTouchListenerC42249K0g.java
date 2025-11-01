package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fbui.widget.layout.ImageBlockLayout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;

/* renamed from: X.K0g, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnTouchListenerC42249K0g implements View.OnTouchListener {
    public float A00;
    public float A01;
    public final int A02 = ViewConfiguration.getTouchSlop() * ViewConfiguration.getTouchSlop();
    public final /* synthetic */ N21 A03;
    public final /* synthetic */ C118825ig A04;
    public final /* synthetic */ HTZ A05;
    public final /* synthetic */ HTZ A06;

    public ViewOnTouchListenerC42249K0g(N21 n21, C118825ig c118825ig, HTZ htz, HTZ htz2) {
        this.A03 = n21;
        this.A06 = htz;
        this.A04 = c118825ig;
        this.A05 = htz2;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        String str;
        int width;
        int height;
        GlyphView glyphView;
        float y;
        if (motionEvent.getAction() == 0) {
            this.A03.A01(ECE.A00(440));
            this.A00 = motionEvent.getX();
            y = motionEvent.getY();
        } else {
            int action = motionEvent.getAction();
            String strA00 = ECE.A00(441);
            if (action != 3) {
                if (motionEvent.getAction() != 1) {
                    return false;
                }
                float x = motionEvent.getX() - this.A00;
                float y2 = motionEvent.getY() - this.A01;
                long eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
                if ((x * x) + (y2 * y2) >= this.A02 || eventTime >= ViewConfiguration.getLongPressTimeout()) {
                    this.A03.A01(strA00);
                    return false;
                }
                Context context = view.getContext();
                HTZ htz = this.A06;
                HTZ htzB0l = htz.B0l(38);
                if (htzB0l == null) {
                    return false;
                }
                C118825ig c118825ig = this.A04;
                J1T.A01 = AbstractC81593qX.A04(context.getResources(), 24.0f);
                J1T.A00 = AbstractC81593qX.A04(context.getResources(), 1.0f);
                boolean zA1S = AnonymousClass001.A1S(htzB0l.A0I());
                String strA0G = htzB0l.A0G();
                boolean z = htzB0l.getBoolean(35, false);
                MigColorScheme migColorScheme = ((AbstractC36523HXa) c118825ig.A02).A02.A01;
                if (zA1S) {
                    i = C01932._name_removed__res_0x7f1e0764;
                } else {
                    i = C01932._name_removed__res_0x7f1e021c;
                    if (z) {
                        i = C01932._name_removed__res_0x7f1e0221;
                    }
                }
                I04 i04 = new I04(context, 1, i);
                if (TextUtils.isEmpty(strA0G)) {
                    strA0G = "";
                }
                i04.A0F(strA0G);
                int iB7S = migColorScheme.B7S();
                FbTextView fbTextView = i04.A0A;
                if (fbTextView == null) {
                    str = "title";
                } else {
                    fbTextView.setTextColor(iB7S);
                    if (z && (glyphView = (GlyphView) i04.A0J(R.id._name_removed__res_0x7f0b083e)) != null) {
                        glyphView.A00(migColorScheme.B7S());
                    }
                    String string = htzB0l.getString(38);
                    if (string != null) {
                        fbTextView.setTextSize(2, 14.0f);
                        String strA0F = htzB0l.A0F();
                        if (strA0F != null) {
                            FbTextView fbTextView2 = i04.A09;
                            if (fbTextView2 == null) {
                                str = "description";
                            } else {
                                fbTextView2.setTextSize(2, 14.0f);
                                ECG.A1B(fbTextView2, migColorScheme);
                                i04.A0P(TextUtils.isEmpty(strA0F) ? "" : strA0F);
                            }
                        }
                        Drawable drawableMutate = context.getDrawable(C01903.tappable_sticker_multiline_tooltip_background).mutate();
                        drawableMutate.setColorFilter(migColorScheme.AeB(), PorterDuff.Mode.MULTIPLY);
                        i04.A0N(drawableMutate);
                        Uri uriA04 = C0C4.A04(string);
                        int i2 = J1T.A01;
                        I04.A00(i04).A0G(i2, i2);
                        C127185yz c127185yz = new C127185yz();
                        c127185yz.A05 = true;
                        c127185yz.A02(J1T.A00, migColorScheme.AbG());
                        ImageBlockLayout imageBlockLayoutA00 = I04.A00(i04);
                        C53G c53g = imageBlockLayoutA00.A0M;
                        ((HTF) c53g).A05 = AbstractC1282962h.A01(c127185yz, false);
                        ((HTF) c53g).A04 = AbstractC1282962h.A00(c127185yz);
                        ImageBlockLayout.A0B(imageBlockLayoutA00);
                        ImageBlockLayout imageBlockLayoutA002 = I04.A00(i04);
                        View view2 = imageBlockLayoutA002.A0L;
                        C78303kQ c78303kQA01 = null;
                        if (uriA04 != null) {
                            if (view2 == null) {
                                width = imageBlockLayoutA002.A0G;
                                height = imageBlockLayoutA002.A0E;
                            } else {
                                if (view2 instanceof ImageView) {
                                    width = view2.getWidth();
                                    height = view2.getHeight();
                                }
                                ImageBlockLayout.A0A(uriA04, imageBlockLayoutA002, c78303kQA01);
                            }
                            c78303kQA01 = C8AF.A01(width, height);
                            ImageBlockLayout.A0A(uriA04, imageBlockLayoutA002, c78303kQA01);
                        } else {
                            ImageBlockLayout.A0A(null, imageBlockLayoutA002, null);
                        }
                    } else {
                        Drawable drawableMutate2 = context.getDrawable(C01903.tappable_sticker_tooltip_background).mutate();
                        drawableMutate2.setColorFilter(migColorScheme.AeB(), PorterDuff.Mode.MULTIPLY);
                        i04.A0N(drawableMutate2);
                    }
                    Drawable drawableMutate3 = AbstractC36439HSu.A0D(context, i04).mutate();
                    int iAeB = migColorScheme.AeB();
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    drawableMutate3.setColorFilter(iAeB, mode);
                    ImageView imageView = i04.A06;
                    if (imageView == null) {
                        str = "nubAbove";
                    } else {
                        imageView.setImageDrawable(drawableMutate3);
                        Drawable drawableMutate4 = context.getDrawable(C01903.tappable_sticker_tooltip_below_triangle).mutate();
                        drawableMutate4.setColorFilter(migColorScheme.AeB(), mode);
                        ImageView imageView2 = i04.A07;
                        if (imageView2 != null) {
                            imageView2.setImageDrawable(drawableMutate4);
                            i04.A03 = -1;
                            i04.A0I(true);
                            i04.A0G(C0RG.A00);
                            i04.A0Q(C0RG.A01);
                            i04.A0D(this.A05.A05(c118825ig), 0, 0);
                            i04.A0L = new C34840GgH(this, 0);
                            InterfaceC44543KyP interfaceC44543KyPAnO = htz.AnO(35);
                            InterfaceC44543KyP interfaceC44543KyPAnO2 = htzB0l.AnO(41);
                            if (interfaceC44543KyPAnO2 != null) {
                                i04.A0J(R.id._name_removed__res_0x7f0b0846).setOnClickListener(new K08(this, i04, interfaceC44543KyPAnO, 1));
                                i04.A0J(R.id._name_removed__res_0x7f0b15a9).setOnClickListener(new K08(this, i04, interfaceC44543KyPAnO2, 2));
                            } else {
                                i04.A0O(new C42381K5j(this, interfaceC44543KyPAnO));
                            }
                            i04.A08();
                            return false;
                        }
                        str = "nubBelow";
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            }
            this.A03.A01(strA00);
            y = -1.0f;
            this.A00 = -1.0f;
        }
        this.A01 = y;
        return false;
    }
}
