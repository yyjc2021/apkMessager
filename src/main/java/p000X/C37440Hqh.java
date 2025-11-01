package p000X;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.List;

/* renamed from: X.Hqh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37440Hqh extends C0X6 {
    public SparseArray A00;
    public String A01;
    public List A02;

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return AbstractC165607oQ.A0G(this.A02, i).A0q();
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A02.size();
    }

    @Override // p000X.C0X6, p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        Object objA0F = super.A0F(viewGroup, i);
        this.A00.put(i, AbstractC93734aB.A1C(objA0F));
        return objA0F;
    }

    @Override // p000X.C0X6, p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        super.A0H(viewGroup, obj, i);
        this.A00.remove(i);
    }

    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        C38020I4n c38020I4nA1A = ((C58462jc) this.A02.get(i)).A1A();
        String str = this.A01;
        C37777HxI c37777HxI = new C37777HxI();
        c37777HxI.A00 = c38020I4nA1A;
        c37777HxI.A01 = str;
        return c37777HxI;
    }
}
