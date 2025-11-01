package p000X;

import android.view.View;
import com.facebook.resources.p103ui.FbAutoFitTextView;

/* loaded from: classes11.dex */
public final class TFK {
    public final int A00;
    public final int A01;
    public final int A02;
    public final View A03;
    public final View A04;
    public final FbAutoFitTextView A05;
    public final FbAutoFitTextView A06;
    public final String A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final /* synthetic */ C58401TDe A0B;

    public TFK(View view, View view2, C58401TDe c58401TDe, FbAutoFitTextView fbAutoFitTextView, FbAutoFitTextView fbAutoFitTextView2, String str, int i, int i2, int i3, boolean z, boolean z2) {
        this.A0B = c58401TDe;
        this.A07 = str;
        this.A04 = view;
        this.A05 = fbAutoFitTextView;
        this.A06 = fbAutoFitTextView2;
        this.A03 = view2;
        this.A01 = i;
        this.A09 = AnonymousClass001.A1P(i, i2);
        this.A02 = i3;
        this.A00 = Math.min(Math.max(i3, 30), 70);
        this.A0A = z;
        this.A08 = z2;
    }

    public Integer A00() {
        boolean z = this.A0B.A01;
        boolean z2 = this.A08;
        if (z) {
            boolean z3 = this.A09;
            if (!z2) {
                return z3 ? C0RG.A0N : C0RG.A0Y;
            }
            if (!z3) {
                return C0RG.A0C;
            }
        } else if (!z2 || !this.A0A) {
            return C0RG.A00;
        }
        return C0RG.A01;
    }
}
