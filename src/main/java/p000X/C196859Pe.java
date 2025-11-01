package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.FacebookProgressCircleView;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196859Pe extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MediaResource A01;

    public C196859Pe() {
        super("ThreadViewAnimatedPhotoUploadingProgressComponent");
    }

    public static C9J0 A05(C41681s6 c41681s6) {
        C196859Pe c196859Pe = new C196859Pe();
        C9J0 c9j0 = new C9J0(c196859Pe, c41681s6, 0, 0);
        c9j0.A03 = new String[]{"mediaResource", "mode"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9j0.A02 = bitSetA1D;
        c9j0.A01 = c196859Pe;
        c9j0.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9j0;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int color;
        int i;
        C197929Vo c197929Vo = (C197929Vo) obj;
        MediaResource mediaResource = this.A01;
        int i2 = this.A00;
        C24750yX.A0G(c197929Vo, 1);
        c197929Vo.A03 = mediaResource;
        Context context = c197929Vo.getContext();
        if (i2 == 0) {
            color = context.getColor(C01872._name_removed__res_0x7f180187);
            i = 100;
        } else {
            color = context.getColor(C01872._name_removed__res_0x7f180025);
            i = 180;
        }
        FacebookProgressCircleView facebookProgressCircleView = c197929Vo.A04;
        if (facebookProgressCircleView != null) {
            facebookProgressCircleView.A02 = color;
            facebookProgressCircleView.A04 = color;
            facebookProgressCircleView.A07.setColor(color);
            if (facebookProgressCircleView.A09) {
                FacebookProgressCircleView.A01(facebookProgressCircleView);
            }
            facebookProgressCircleView.invalidate();
            FacebookProgressCircleView facebookProgressCircleView2 = c197929Vo.A04;
            if (facebookProgressCircleView2 != null) {
                facebookProgressCircleView2.A04 = color;
                FacebookProgressCircleView.A01(facebookProgressCircleView2);
                facebookProgressCircleView2.invalidate();
                FacebookProgressCircleView facebookProgressCircleView3 = c197929Vo.A04;
                if (facebookProgressCircleView3 != null) {
                    facebookProgressCircleView3.setSize(i);
                    return;
                }
            }
        }
        C24750yX.A0O("progressCircleView");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C196859Pe c196859Pe = (C196859Pe) c1gb;
                MediaResource mediaResource = this.A01;
                MediaResource mediaResource2 = c196859Pe.A01;
                if (mediaResource == null) {
                    if (mediaResource2 != null) {
                        return false;
                    }
                }
                if (this.A00 != c196859Pe.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C197929Vo c197929Vo = new C197929Vo(context);
        c197929Vo.A02 = C273518x.A00(16426);
        c197929Vo.A01 = C27791Ba.A00(AbstractC93734aB.A0B(c197929Vo), 16473);
        c197929Vo.A0T(C01932._name_removed__res_0x7f1e0550);
        c197929Vo.A04 = (FacebookProgressCircleView) c197929Vo.findViewById(R.id._name_removed__res_0x7f0b0114);
        C21300AGg c21300AGg = new C21300AGg(c197929Vo, 2);
        C21300AGg c21300AGg2 = new C21300AGg(c197929Vo, 3);
        C1Dq c1Dq = new C1Dq((C4DX) C273418w.A0D(c197929Vo.A01));
        c1Dq.A05(c21300AGg, AbstractC93724aA.A00(137));
        c1Dq.A05(c21300AGg2, AbstractC93724aA.A00(34));
        C28301Dr c28301DrA02 = c1Dq.A02();
        c197929Vo.A00 = c28301DrA02;
        c28301DrA02.Cm1();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197929Vo;
    }
}
