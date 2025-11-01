package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.Bvh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25381Bvh extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;
    public C89744Gn A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25381Bvh() {
        super("MigSwitch");
        this.A00 = 0;
    }

    public static C23982BWe A05(C41681s6 c41681s6) {
        C25381Bvh c25381Bvh = new C25381Bvh();
        C23982BWe c23982BWe = new C23982BWe(c25381Bvh, c41681s6, 0, 0);
        c23982BWe.A01 = c25381Bvh;
        c23982BWe.A00 = c41681s6;
        return c23982BWe;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Context contextA00;
        boolean z = this.A02;
        int iA01 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        if (iA01 == 0 && (iA01 = C0DE.A01((contextA00 = C41681s6.A00(c41681s6)), R.attr._name_removed__res_0x7f04023a, 0)) == 0) {
            iA01 = contextA00.getColor(C01872._name_removed__res_0x7f180027);
        }
        BWT bwtA05 = C25442Bwg.A05(c41681s6);
        C25442Bwg c25442Bwg = bwtA05.A00;
        c25442Bwg.A05 = z;
        C1GB c1gb = c41681s6.A02;
        c25442Bwg.A04 = c1gb == null ? null : ((C25381Bvh) c1gb).A01;
        Context context = bwtA05.A02.A00;
        c25442Bwg.A02 = context.getDrawable(C01892.mig_switch_thumb_btn_on);
        bwtA05.A00.A03 = context.getDrawable(C01892.mig_switch_track);
        Context context2 = c41681s6.A0C;
        bwtA05.A00.A00 = AbstractC26577Cg2.A00(iA01, context2.getColor(C01872._name_removed__res_0x7f1802b5));
        context2.getResources();
        bwtA05.A00.A01 = AbstractC26577Cg2.A00(C0DG.A00(iA01, 0.3f), context2.getColor(C01872._name_removed__res_0x7f180047));
        bwtA05.A10(1.0f);
        bwtA05.A0D();
        C25442Bwg c25442Bwg2 = bwtA05.A00;
        C24750yX.A0C(c25442Bwg2);
        return c25442Bwg2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return AnonymousClass001.A1a(Boolean.valueOf(this.A02), this.A00);
    }
}
