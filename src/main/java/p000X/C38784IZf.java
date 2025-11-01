package p000X;

import android.database.DataSetObservable;
import android.view.ViewGroup;
import com.facebook.messaging.montage.viewer.util.StoriesRTLViewPager;
import redex.C$StoreFenceHelper;

/* renamed from: X.IZf */
/* loaded from: classes8.dex */
public final class C38784IZf extends AbstractC37626Htz {
    public final /* synthetic */ StoriesRTLViewPager A00;

    public C38784IZf(C0X5 c0x5, StoriesRTLViewPager storiesRTLViewPager) {
        this.A00 = storiesRTLViewPager;
        ((AbstractC37626Htz) this).A01 = c0x5;
        ((AbstractC37626Htz) this).A00 = new DataSetObservable();
        c0x5.A07(new C37042Hhb(this));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C0X5
    public float A04(int i) {
        return ((AbstractC37626Htz) this).A01.A04((A0D() - i) - 1);
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return ((AbstractC37626Htz) this).A01.A0C((A0D() - i) - 1);
    }

    @Override // p000X.C0X5
    public int A0E(Object obj) {
        C24750yX.A0G(obj, 0);
        int iA0E = ((AbstractC37626Htz) this).A01.A0E(obj);
        return iA0E < 0 ? iA0E : (A0D() - iA0E) - 1;
    }

    @Override // p000X.AbstractC37626Htz, p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        return super.A0F(viewGroup, (A0D() - i) - 1);
    }

    @Override // p000X.AbstractC37626Htz, p000X.C0X5
    public void A0G(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        super.A0G(viewGroup, obj, (A0D() - i) - 1);
    }

    @Override // p000X.AbstractC37626Htz, p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        AbstractC93754aD.A1K(viewGroup, obj);
        super.A0H(viewGroup, obj, (A0D() - i) - 1);
    }
}
