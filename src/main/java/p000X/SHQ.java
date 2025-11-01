package p000X;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* loaded from: classes11.dex */
public final class SHQ extends AbstractC56265RzH {
    public float A00;
    public float A01;
    public StaticLayout A02;
    public final TextPaint A03;
    public final Sf3 A04;
    public final String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SHQ(AbstractC56263RzF abstractC56263RzF, C6QR c6qr) {
        super(abstractC56263RzF, c6qr);
        C24750yX.A0G(c6qr, 1);
        String str = abstractC56263RzF.A0s;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = str;
        AbstractC56263RzF abstractC56263RzF2 = super.A04;
        this.A04 = abstractC56263RzF2.A0r;
        TextPaint textPaint = new TextPaint(1);
        this.A03 = textPaint;
        C58929TfC c58929TfC = abstractC56263RzF2.A0U;
        textPaint.setColor(c58929TfC != null ? Color.argb(c58929TfC.A00, c58929TfC.A03, c58929TfC.A02, c58929TfC.A01) : -16777216);
        A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        Typeface typefaceCreate;
        Layout.Alignment alignment;
        int i;
        float f;
        int i2;
        TextPaint textPaint = this.A03;
        AbstractC56263RzF abstractC56263RzF = super.A04;
        float f2 = abstractC56263RzF.A0C;
        C6QR c6qr = this.A0B;
        textPaint.setTextSize(f2 * c6qr.A00);
        textPaint.setLetterSpacing(abstractC56263RzF.A0D / 1000.0f);
        C58927TfA c58927TfA = abstractC56263RzF.A0R;
        Integer num = c58927TfA != null ? c58927TfA.A00 : C58927TfA.A01;
        if (Build.VERSION.SDK_INT >= 29) {
            switch (num.intValue()) {
                case 0:
                    i2 = 100;
                    break;
                case 1:
                    i2 = 200;
                    break;
                case 2:
                    i2 = MapboxConstants.ANIMATION_DURATION;
                    break;
                case 3:
                    i2 = 400;
                    break;
                case 4:
                    i2 = 500;
                    break;
                case 5:
                    i2 = 600;
                    break;
                case 6:
                    i2 = 700;
                    break;
                case 7:
                    i2 = 800;
                    break;
                case 8:
                    i2 = 900;
                    break;
                case 9:
                    i2 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    break;
                default:
                    throw C18N.A16();
            }
            typefaceCreate = Typeface.create(Typeface.DEFAULT, i2, abstractC56263RzF.A0v);
        } else {
            int iCompareTo = num.compareTo(C0RG.A0Y);
            int i3 = 1;
            boolean z = abstractC56263RzF.A0v;
            if (iCompareTo < 0) {
                i3 = 0;
                if (z) {
                    i3 = 2;
                }
            } else if (z) {
                i3 = 3;
            }
            typefaceCreate = Typeface.create(Typeface.DEFAULT, i3);
        }
        C24750yX.A0F(typefaceCreate);
        textPaint.setTypeface(typefaceCreate);
        Sf3 sf3 = this.A04;
        if (sf3 != null) {
            float f3 = abstractC56263RzF.A0A;
            if (f3 == 0.5f) {
                alignment = Layout.Alignment.ALIGN_CENTER;
            } else if (f3 == 1.0f) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
                if (sf3 == null) {
                    i = Integer.MAX_VALUE;
                }
            }
            i = (int) (sf3.A01 * c6qr.A00);
        }
        String str = this.A05;
        StaticLayout staticLayout = new StaticLayout(str, textPaint, i, alignment, 1.0f, 0.0f, false);
        this.A02 = staticLayout;
        if (staticLayout.getLineCount() <= 1) {
            if (sf3 != null) {
                this.A00 = 0.0f;
                if (this.A02 != null) {
                    f = -r0.getHeight();
                }
            } else {
                float f4 = (-sf3.A01) / 2.0f;
                float f5 = c6qr.A00;
                this.A00 = f4 * f5;
                f = ((-sf3.A00) / 2.0f) * f5;
            }
            this.A01 = f;
            return;
        }
        StaticLayout staticLayout2 = this.A02;
        if (staticLayout2 != null) {
            int lineBaseline = staticLayout2.getLineBaseline(1);
            if (this.A02 != null) {
                float lineBaseline2 = (abstractC56263RzF.A0B * c6qr.A00) - (lineBaseline - r0.getLineBaseline(0));
                if (Math.abs(lineBaseline2) > 1.0f) {
                    StaticLayout staticLayout3 = this.A02;
                    if (staticLayout3 != null) {
                        this.A02 = new StaticLayout(str, textPaint, staticLayout3.getWidth(), alignment, 1.0f, lineBaseline2, false);
                        if (sf3 != null) {
                        }
                        this.A01 = f;
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("textLayout");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC56265RzH
    public void A07() {
        super.A07();
        A00();
    }
}
