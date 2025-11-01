package p000X;

import android.content.res.Resources;
import com.facebook.messaging.montage.composer.art.view.ArtItemView;
import com.google.common.base.Preconditions;

/* renamed from: X.KDd */
/* loaded from: classes8.dex */
public final class C42583KDd implements InterfaceC44303KuO {

    /* renamed from: $t */
    public final int f2396$t;
    public final Object A00;

    public C42583KDd(Object obj, int i) {
        this.f2396$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44303KuO
    public final void CcJ(Object obj) throws Resources.NotFoundException {
        int iA00;
        switch (this.f2396$t) {
            case 0:
                C41718JmO c41718JmO = ((ArtItemView) this.A00).A00;
                if (c41718JmO == null) {
                    C24750yX.A0O("artAssetLoadingNotifier");
                    throw C0RU.createAndThrow();
                }
                if (c41718JmO.A03 != C0RG.A0C && (obj instanceof EnumC39832Ivd) && obj == EnumC39832Ivd.A02) {
                    int i = c41718JmO.A00 + 1;
                    c41718JmO.A00 = i;
                    Preconditions.checkState(i <= c41718JmO.A01);
                    C41718JmO.A00(c41718JmO);
                    return;
                }
                return;
            case 1:
                C42348K4b c42348K4b = (C42348K4b) this.A00;
                if (!(obj instanceof C38789IZr)) {
                    if (obj instanceof C38790IZs) {
                        C42348K4b.A0B(c42348K4b, ((J2E) obj).A00);
                        return;
                    } else {
                        if (obj instanceof J3Q) {
                            J3Q j3q = (J3Q) obj;
                            C42348K4b.A0E(c42348K4b, j3q.A00, j3q.A01);
                            return;
                        }
                        return;
                    }
                }
                C42348K4b.A0D(c42348K4b, ((J2E) obj).A00, false);
                C40911JXo c40911JXo = c42348K4b.A0Q;
                if (c40911JXo != null) {
                    C42041JuR c42041JuR = c40911JXo.A01;
                    if (c42041JuR.A0T == null || c40911JXo.A00 == (iA00 = C42041JuR.A00(c42041JuR))) {
                        return;
                    }
                    c40911JXo.A00 = iA00;
                    JYV jyv = c42041JuR.A0T;
                    c42041JuR.A10();
                    jyv.A00.A0T();
                    return;
                }
                return;
            case 2:
                ((AbstractC42001JtZ) this.A00).A0J(obj);
                return;
            default:
                return;
        }
    }
}
