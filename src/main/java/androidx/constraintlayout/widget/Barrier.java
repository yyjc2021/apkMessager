package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;
import p000X.AbstractC125615vh;
import p000X.AnonymousClass001;
import p000X.C125635vj;
import p000X.C91044Mv;

/* loaded from: classes3.dex */
public final class Barrier extends AbstractC125615vh {
    public int A00;
    public C125635vj A01;

    public Barrier(Context context) {
        super(context);
        this.A05 = new int[32];
        this.A04 = AnonymousClass001.A0w();
        super.A01 = context;
        A08(null);
        super.setVisibility(8);
    }

    @Override // p000X.AbstractC125615vh
    public void A08(AttributeSet attributeSet) {
        C125635vj c125635vj = new C125635vj();
        this.A01 = c125635vj;
        this.A02 = c125635vj;
        A07();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x000a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0018  */
    @Override // p000X.AbstractC125615vh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A09(C91044Mv c91044Mv, boolean z) {
        int i = this.A00;
        if (z) {
            if (i == 5) {
                i = 1;
            } else if (i == 6) {
                i = 0;
            }
        } else if (i != 5) {
            if (i == 6) {
            }
        }
        if (c91044Mv instanceof C125635vj) {
            ((C125635vj) c91044Mv).A00 = i;
        }
    }
}
