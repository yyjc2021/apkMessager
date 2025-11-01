package p000X;

import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import com.facebook.messaging.reactions.FastMessageReactionsPanelView;
import com.facebook.messaging.reactions.MessageReactionsOverlayFragment;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.8sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187688sL implements InterfaceC162357ib {

    /* renamed from: $t */
    public final int f521$t;
    public final Object A00;

    @NeverInline
    public C187688sL(Object obj, int i) {
        this.f521$t = i;
        this.A00 = obj;
    }

    @NeverInline
    public static final C23047Aw2 A00(Drawable drawable, int i) {
        return new C23047Aw2(i, 1, drawable);
    }

    @Override // p000X.InterfaceC162357ib
    public void CZz() throws Resources.NotFoundException {
        switch (this.f521$t) {
            case 0:
                FastMessageReactionsPanelView fastMessageReactionsPanelView = (FastMessageReactionsPanelView) this.A00;
                C8Uv c8Uv = fastMessageReactionsPanelView.A0O;
                AnonymousClass066.A00(c8Uv);
                fastMessageReactionsPanelView.A0D.setColorFilter(((C135306Wa) c8Uv.A00.get()).A02(fastMessageReactionsPanelView.A0L.A00).AeB(), PorterDuff.Mode.SRC_IN);
                Resources resources = fastMessageReactionsPanelView.getResources();
                fastMessageReactionsPanelView.setElevation(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190004));
                fastMessageReactionsPanelView.setOutlineProvider(C2OD.A00());
                Drawable drawable = fastMessageReactionsPanelView.A0D;
                int dimensionPixelSize = resources.getDimensionPixelSize(2132344938);
                C24750yX.A0G(drawable, 0);
                C23047Aw2 c23047Aw2A00 = A00(drawable, dimensionPixelSize);
                if (c23047Aw2A00 != null) {
                    fastMessageReactionsPanelView.setOutlineProvider(c23047Aw2A00);
                }
                Paint paint = new Paint();
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                C135306Wa c135306Wa = fastMessageReactionsPanelView.A0X;
                AnonymousClass066.A00(c135306Wa);
                paint.setColor(c135306Wa.A00(fastMessageReactionsPanelView.A0L.A00).A07);
                fastMessageReactionsPanelView.A0C = paint;
                TextPaint textPaint = new TextPaint(1);
                textPaint.setTextSize(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190030));
                textPaint.setTypeface(C2I4.A04.A00(fastMessageReactionsPanelView.getContext()));
                C135306Wa c135306Wa2 = fastMessageReactionsPanelView.A0X;
                AnonymousClass066.A00(c135306Wa2);
                textPaint.setColor(c135306Wa2.A02(fastMessageReactionsPanelView.A0L.A00).BCT());
                fastMessageReactionsPanelView.A0G = textPaint;
                fastMessageReactionsPanelView.invalidate();
                break;
            case 1:
                MessageReactionsOverlayFragment.A09((MessageReactionsOverlayFragment) this.A00);
                break;
            case 2:
                C6T5 c6t5 = (C6T5) this.A00;
                String str = c6t5.A01;
                if (str != null) {
                    Map map = c6t5.A08;
                    C8ZL c8zl = (C8ZL) map.get(str);
                    if (c8zl != null && c8zl.A00.A04) {
                        C209429xY c209429xYA00 = ((C200999gC) c6t5.A04.get()).A00(c6t5.A05.A00);
                        String str2 = c6t5.A01;
                        map.put(str2, new C8ZL(c209429xYA00, str2));
                        break;
                    }
                }
                break;
            default:
                C134476Sv.A04((C134476Sv) this.A00);
                break;
        }
    }
}
