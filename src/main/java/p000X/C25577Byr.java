package p000X;

import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.annotations.Comparable;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.Byr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25577Byr extends AbstractC64162vT {

    @Comparable(type = 3)
    public int A00;

    @Comparable(type = 13)
    public InputMethodManager A01;

    @Comparable(type = 13)
    public Emoji A02;

    @Comparable(type = 3)
    public boolean A03;

    @Override // p000X.AbstractC64162vT
    public void A02(C52122Sr c52122Sr) {
        C1287464t c1287464t;
        Object[] objArr = c52122Sr.A01;
        int i = c52122Sr.A00;
        if (i == 0) {
            this.A02 = (Emoji) objArr[0];
            return;
        }
        if (i == 1) {
            c1287464t = new C1287464t();
            AbstractC22353AkE.A1M(c1287464t, this.A00);
            c1287464t.A00 = objArr[0];
        } else if (i != 2) {
            if (i == 3) {
                this.A03 = AbstractC165617oR.A1b(objArr, 0);
                return;
            }
            return;
        } else {
            c1287464t = new C1287464t();
            AbstractC22353AkE.A1M(c1287464t, this.A00);
            Emoji emoji = (Emoji) objArr[0];
            c1287464t.A00 = objArr[1];
            this.A02 = emoji;
        }
        this.A00 = AnonymousClass001.A01(c1287464t.A00);
    }
}
