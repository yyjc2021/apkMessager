package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.ANc, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21448ANc implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final C168177tn A01;
    public final Integer A02;

    public C21448ANc(Integer num) {
        this.A02 = num;
        this.A00 = EnumC149266xR.A0k;
        this.A01 = new C168177tn();
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        C5WZ c5wz;
        Photo photo;
        AttributionApp attributionApp;
        C1GB c1gb2;
        AbstractC93764aE.A0j(0, c44101wk, c1gb, interfaceC21908AcS);
        if (this.A01.BZY(interfaceC21908AcS, i)) {
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
            if ((interfaceC164647mX instanceof C5WZ) && (c5wz = (C5WZ) interfaceC164647mX) != null && (photo = (Photo) AbstractC12100Xa.A0Z(c5wz.A01)) != null && (attributionApp = photo.A07) != null) {
                Integer num = this.A02;
                if (num != null) {
                    C9P0 c9p0 = new C9P0();
                    C9JN c9jn = new C9JN(c9p0, c44101wk, 0, 0);
                    c9jn.A03 = new String[]{"resId"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                    c9jn.A02 = bitSetA1D;
                    c9jn.A01 = c9p0;
                    c9jn.A00 = c44101wk;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c9jn.A28("android.widget.ImageView");
                    c9jn.A01.A00 = num.intValue();
                    c9jn.A02.set(0);
                    c9jn.A12(0.0f);
                    AbstractC88894Cm.A05(c9jn.A02, c9jn.A03, 1);
                    c9jn.A0D();
                    C1GB c1gb3 = c9jn.A01;
                    C24750yX.A0C(c1gb3);
                    c1gb2 = c1gb3;
                } else {
                    CallerContext callerContext = C196209Mp.A02;
                    C29Y c29y = C29X.A02;
                    C29X c29xA0I = AbstractC165637oT.A0I(C61692qy.A01(C61692qy.A01(null, C0RG.A01, "android.widget.ImageView", 0), C0RG.A0Y, C2GD.ABSOLUTE, 1), 0.0d, 1);
                    C196209Mp c196209Mp = new C196209Mp();
                    c196209Mp.A01 = attributionApp;
                    c196209Mp.A00 = c29xA0I;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1gb2 = c196209Mp;
                }
                return AbstractC165607oQ.A0X(AbstractC165607oQ.A0V(c1gb, c44101wk), c1gb2);
            }
        }
        return c1gb;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }

    public C21448ANc() {
        this(null);
    }
}
