package p000X;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* renamed from: X.Hpq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37398Hpq extends C0TO {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ HVC A02;
    public final /* synthetic */ WeakReference A03;

    public C37398Hpq(HVC hvc, WeakReference weakReference, int i, int i2) {
        this.A02 = hvc;
        this.A00 = i;
        this.A01 = i2;
        this.A03 = weakReference;
    }

    @Override // p000X.C0TO
    public void A01(int i) {
    }

    @Override // p000X.C0TO
    public void A03(Typeface typeface) {
        int i = this.A00;
        if (i != -1) {
            typeface = Typeface.create(typeface, i, AnonymousClass001.A1N(this.A01 & 2));
        }
        HVC hvc = this.A02;
        WeakReference weakReference = this.A03;
        if (hvc.A03) {
            hvc.A02 = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                boolean zIsAttachedToWindow = textView.isAttachedToWindow();
                int i2 = hvc.A01;
                if (zIsAttachedToWindow) {
                    textView.post(new KXG(typeface, textView, hvc, i2));
                } else {
                    textView.setTypeface(typeface, i2);
                }
            }
        }
    }
}
