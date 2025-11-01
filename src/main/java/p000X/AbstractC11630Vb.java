package p000X;

import android.view.View;
import android.view.Window;
import androidx.core.view.inputmethod.EditorInfoCompat;

/* renamed from: X.0Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11630Vb extends AbstractC11620Va {
    public final Window A00;
    public final C11490Un A01;

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e A[PHI: r0
      0x001e: PHI (r0v3 int) = (r0v2 int), (r0v4 int) binds: [B:6:0x0007, B:8:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC11620Va
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                int i3 = 4;
                if (i2 != 1) {
                    i3 = 2;
                    if (i2 == 2) {
                        A05(i3);
                    } else if (i2 == 8) {
                        this.A01.A00.A01();
                    }
                }
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }

    @Override // p000X.AbstractC11620Va
    public void A02(int i) {
        int i2 = 1;
        do {
            if ((i & i2) != 0) {
                if (i2 == 1) {
                    A06(4);
                    this.A00.clearFlags(1024);
                } else if (i2 == 2) {
                    A06(2);
                } else if (i2 == 8) {
                    this.A01.A00.A02();
                }
            }
            i2 <<= 1;
        } while (i2 <= 256);
    }

    @Override // p000X.AbstractC11620Va
    public void A00() {
        A06(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        A05(4096);
    }

    public void A05(int i) {
        View decorView = this.A00.getDecorView();
        decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
    }

    public void A06(int i) {
        View decorView = this.A00.getDecorView();
        decorView.setSystemUiVisibility((i ^ (-1)) & decorView.getSystemUiVisibility());
    }

    public AbstractC11630Vb(Window window, C11490Un c11490Un) {
        this.A00 = window;
        this.A01 = c11490Un;
    }
}
