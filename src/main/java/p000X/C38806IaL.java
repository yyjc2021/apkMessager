package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.font.FontAsset;
import com.facebook.messaging.photos.editing.LayerEditText;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* renamed from: X.IaL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38806IaL extends AbstractC42001JtZ {
    public static final C865641e A0F = new C865641e(150.0d, 15.0d);
    public TextWatcher A00;
    public FrameLayout A01;
    public FbUserSession A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public LayerEditText A07;
    public C40224J5n A08;
    public C40854JVg A09;
    public C40660JNc A0A;
    public TextLayer A0B;
    public C113475Ty A0C;
    public ListenableFuture A0D;
    public boolean A0E;

    private void A00() {
        LayerEditText layerEditText = this.A07;
        TextLayer textLayer = this.A0B;
        layerEditText.setGravity(textLayer.A06);
        C40224J5n c40224J5n = this.A08;
        if (c40224J5n != null) {
            int i = textLayer.A06;
            Editable text = c40224J5n.A01.getText();
            for (C42161Jyg c42161Jyg : (C42161Jyg[]) text.getSpans(0, text.length(), C42161Jyg.class)) {
                c42161Jyg.A00 = i;
            }
        }
    }

    private void A01() {
        int i = this.A0B.A03;
        LayerEditText layerEditText = this.A07;
        if (i == 0) {
            layerEditText.setBackgroundDrawable(null);
            return;
        }
        Drawable background = layerEditText.getBackground();
        if (background == null) {
            background = layerEditText.getContext().getDrawable(C01903.edit_text_layer_background);
            layerEditText.setBackgroundDrawable(background);
        }
        background.mutate().setColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    private void A02() {
        LayerEditText layerEditText = this.A07;
        DisplayMetrics displayMetricsA08 = C18O.A08(layerEditText.getContext());
        TextLayer textLayer = this.A0B;
        layerEditText.setLineSpacing(TypedValue.applyDimension(1, textLayer.A00, displayMetricsA08), 1.0f);
        layerEditText.setLetterSpacing(TypedValue.applyDimension(1, textLayer.A02, displayMetricsA08));
        layerEditText.setTextSize(1, textLayer.A01);
    }

    private void A03() {
        FontAsset fontAsset = this.A0B.A07;
        if (fontAsset != null) {
            ListenableFuture listenableFutureA00 = ((C122315pN) this.A04.get()).A00(this.A02, fontAsset);
            this.A0D = listenableFutureA00;
            C1E6.A0C(this.A06, KJX.A01(this, 13), listenableFutureA00);
        }
    }

    public static void A04(C38806IaL c38806IaL, boolean z, boolean z2) {
        if (c38806IaL.A0E != z || z2) {
            c38806IaL.A0E = z;
            C113475Ty c113475Ty = c38806IaL.A0C;
            if (c113475Ty != null) {
                c113475Ty.A07(AbstractC36438HSt.A00(z ? 1 : 0));
            }
            if (!z && c38806IaL.A0B.A0D) {
                AbstractC1072652a.A01(c38806IaL.A07);
            }
            LayerEditText layerEditText = c38806IaL.A07;
            layerEditText.setTextIsSelectable(z);
            layerEditText.setEnabled(z);
            layerEditText.setClickable(z);
            layerEditText.setLongClickable(z);
            ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(layerEditText);
            if (z) {
                layerEditText.requestFocus();
                AbstractC36438HSt.A1E(layerEditText);
                AbstractC1072652a.A02(layerEditText);
                FrameLayout frameLayout = c38806IaL.A01;
                if (frameLayout != null && viewGroupA0j != null) {
                    viewGroupA0j.addView(frameLayout);
                }
                layerEditText.bringToFront();
                if (viewGroupA0j != null) {
                    viewGroupA0j.invalidate();
                    viewGroupA0j.requestLayout();
                }
            } else {
                FrameLayout frameLayout2 = c38806IaL.A01;
                if (frameLayout2 != null && frameLayout2.getParent() != null) {
                    AbstractC36435HSq.A0j(frameLayout2).removeView(frameLayout2);
                }
            }
            C40660JNc c40660JNc = c38806IaL.A0A;
            if (c40660JNc != null) {
                TextLayer textLayer = c38806IaL.A0B;
                if (!z && textLayer.A04()) {
                    c40660JNc.A00.A0W.A06(textLayer);
                }
                C42348K4b c42348K4b = c40660JNc.A00;
                C40911JXo c40911JXo = c42348K4b.A0Q;
                if (c40911JXo == null || c42348K4b.A0r) {
                    return;
                }
                c40911JXo.A01(z);
            }
        }
    }

    @Override // p000X.AbstractC42001JtZ
    public float A09() {
        return AbstractC36435HSq.A00(1.0f, super.A09(), AbstractC42001JtZ.A05(this));
    }

    @Override // p000X.AbstractC42001JtZ
    public float A0A() {
        return AbstractC36435HSq.A00(1.0f, super.A0A(), AbstractC42001JtZ.A05(this));
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0D() {
        super.A0D();
        TextLayer textLayer = this.A0B;
        CharSequence charSequence = textLayer.A0A;
        if (charSequence != null) {
            SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(Spannable.Factory.getInstance().newSpannable(charSequence));
            ((InterfaceC77103i2) this.A03.get()).A6A(spannableStringBuilderA0A);
            LayerEditText layerEditText = this.A07;
            layerEditText.setText(spannableStringBuilderA0A);
            layerEditText.setTextColor(textLayer.A04);
        }
        LayerEditText layerEditText2 = this.A07;
        layerEditText2.setAlpha(((Layer) textLayer).A01);
        layerEditText2.setRotation(((Layer) textLayer).A02);
        A01();
        if (textLayer.A09 == EnumC32439FKg.USER_PROMPT) {
            layerEditText2.setHint(charSequence);
            layerEditText2.setHintTextColor(textLayer.A04);
            layerEditText2.setText("");
        }
        if (textLayer.A07 != null) {
            A03();
        }
        if (textLayer.A0D) {
            layerEditText2.setOnEditorActionListener(new C42274K1f(this, 4));
            layerEditText2.A00 = new C42581KDb(this);
            layerEditText2.addTextChangedListener(this.A00);
        }
        if (!((Layer) textLayer).A0C) {
            ((Layer) textLayer).A0C = true;
            textLayer.A0K.A03(EnumC39832Ivd.A02);
        }
        if (textLayer.A0F) {
            A0I();
            A00();
            A02();
            layerEditText2.setMaxWidth(C0CS.A00(layerEditText2.getContext(), 300.0f));
        }
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0G() {
        super.A0G();
        LayerEditText layerEditText = this.A07;
        layerEditText.setOnEditorActionListener(null);
        layerEditText.A00 = null;
        layerEditText.setOnFocusChangeListener(null);
        layerEditText.removeTextChangedListener(this.A00);
        ListenableFuture listenableFuture = this.A0D;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        C40224J5n c40224J5n = this.A08;
        if (c40224J5n != null) {
            LayerEditText layerEditText2 = c40224J5n.A01;
            ArrayList arrayList = layerEditText2.A01;
            if (arrayList != null) {
                arrayList.clear();
            }
            layerEditText2.removeTextChangedListener(c40224J5n.A00);
        }
    }

    @Override // p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        Context context;
        int i;
        super.A0J(obj);
        if (obj instanceof EnumC39832Ivd) {
            int iOrdinal = ((EnumC39832Ivd) obj).ordinal();
            if (iOrdinal != 6) {
                if (iOrdinal == 4) {
                    this.A07.setVisibility(AbstractC36437HSs.A05(((Layer) this.A0B).A0D ? 1 : 0));
                }
                return;
            }
            TextLayer textLayer = this.A0B;
            if (textLayer.A08 == FKG.DOMINANT_COLOR_OF_STICKER) {
                LayerEditText layerEditText = this.A07;
                layerEditText.setBackgroundResource(C01903.photo_edit_text_layer_caption_bubble);
                Drawable background = layerEditText.getBackground();
                if (background instanceof GradientDrawable) {
                    ((GradientDrawable) background).setColor(AbstractC43351vP.A06(((Layer) textLayer).A05, 128));
                    return;
                }
                return;
            }
            return;
        }
        if (obj instanceof EnumC39833Ive) {
            switch (((EnumC39833Ive) obj).ordinal()) {
                case 0:
                    TextLayer textLayer2 = this.A0B;
                    CharSequence charSequence = textLayer2.A0A;
                    Preconditions.checkNotNull(charSequence);
                    String string = charSequence.toString();
                    LayerEditText layerEditText2 = this.A07;
                    if (!string.equals(AbstractC22356AkH.A0p(layerEditText2))) {
                        layerEditText2.setText(textLayer2.A0A);
                        break;
                    }
                    break;
                case 1:
                    this.A07.setTextColor(this.A0B.A04);
                    break;
                case 2:
                    A03();
                    break;
                case 3:
                    A01();
                    break;
                case 4:
                    A00();
                    break;
                case 5:
                    int iIntValue = this.A0B.A0B.intValue();
                    Drawable drawable = null;
                    if (iIntValue != 0) {
                        if (iIntValue == 3) {
                            context = this.A07.getContext();
                            i = C01903.edit_text_layer_bubble_background;
                        } else if (iIntValue == 2 || iIntValue == 1) {
                            context = this.A07.getContext();
                            i = C01903.edit_text_layer_background;
                        }
                        drawable = context.getDrawable(i);
                    }
                    this.A07.setBackgroundDrawable(drawable);
                    int i2 = this.A0B.A03;
                    Drawable background2 = this.A07.getBackground();
                    if (background2 != null) {
                        background2.mutate().setColorFilter(i2, PorterDuff.Mode.SRC_IN);
                        break;
                    }
                    break;
                case 6:
                    A02();
                    break;
            }
        }
    }
}
