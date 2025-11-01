package p000X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KAW implements L0H {
    public Context A00;
    public View A01;
    public TextView A02;
    public ViewPager2 A03;
    public C38768IYf A04;
    public Hu5 A05;

    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    @Override // p000X.InterfaceC44212Ksu
    /* renamed from: A00 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpr(JZ9 jz9) {
        int i;
        JYM jym = (JYM) JZ9.A00(jz9);
        ImmutableList immutableList = jym.A06;
        C38768IYf c38768IYf = this.A04;
        if (!immutableList.equals(c38768IYf.A04)) {
            c38768IYf.A04 = immutableList;
            c38768IYf.A07();
        }
        int i2 = jym.A05;
        if (i2 >= 0) {
            this.A03.A05(i2, true);
            if (immutableList.isEmpty()) {
                boolean zA1S = AnonymousClass001.A1S(jym.A09);
                View view = this.A01;
                Preconditions.checkNotNull(view);
                i = 8;
                view.setVisibility(zA1S ? 8 : 0);
                this.A02.setVisibility(zA1S ? 0 : 8);
            } else {
                View view2 = this.A01;
                Preconditions.checkNotNull(view2);
                view2.setVisibility(8);
                i = 0;
                this.A02.setVisibility(0);
            }
        }
        this.A03.setVisibility(i);
    }
}
