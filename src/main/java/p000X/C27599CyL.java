package p000X;

import android.view.View;
import com.facebook.messaging.inboxfolders.model.FoldersEmptyStateDecorImage;

/* renamed from: X.CyL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27599CyL {
    public final int A00;
    public final int A01;
    public final View.OnClickListener A02;
    public final FoldersEmptyStateDecorImage A03;
    public final String A04;

    public C27599CyL(View.OnClickListener onClickListener, FoldersEmptyStateDecorImage foldersEmptyStateDecorImage, String str, int i, int i2) {
        this.A02 = onClickListener;
        this.A00 = i;
        this.A04 = str;
        this.A03 = foldersEmptyStateDecorImage;
        this.A01 = i2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27599CyL) {
                C27599CyL c27599CyL = (C27599CyL) obj;
                if (!C24750yX.areEqual(this.A02, c27599CyL.A02) || this.A00 != c27599CyL.A00 || !C24750yX.areEqual(this.A04, c27599CyL.A04) || !C24750yX.areEqual(this.A03, c27599CyL.A03) || this.A01 != c27599CyL.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A03, C2N6.A04(this.A04, (C2N6.A03(this.A02) * 31) + this.A00)) * 31) + this.A01;
    }
}
