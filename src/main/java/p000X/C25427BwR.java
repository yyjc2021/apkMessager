package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwR */
/* loaded from: classes6.dex */
public final class C25427BwR extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public C25427BwR() {
        super("MigListSwitch");
        this.A03 = true;
    }

    public static BZW A05(C41681s6 c41681s6) {
        C25427BwR c25427BwR = new C25427BwR();
        BZW bzw = new BZW(c25427BwR, c41681s6, 0, 0);
        bzw.A03 = new String[]{"colorScheme", "toggledOn", "uniqueTransitionKey"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzw.A02 = bitSetA1D;
        bzw.A01 = c25427BwR;
        bzw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzw;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C51932Rw c51932RwA02 = AbstractC51872Rq.A02(this.A02);
        c51932RwA02.A03(C2IU.A07);
        return c51932RwA02;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -192506059) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C4b5) obj).A00;
            View.OnClickListener onClickListener = ((C25427BwR) c4aq).A00;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A04;
        String str = this.A02;
        MigColorScheme migColorScheme = this.A01;
        boolean z2 = this.A03;
        View.OnClickListener onClickListener = this.A00;
        C18O.A1L(c41681s6, 0, migColorScheme);
        float f = z2 ? 1.0f : 0.45f;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0a(26.0f);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A0u(1.0f);
        Context contextA00 = C41681s6.A00(c41681s6);
        Drawable drawable = contextA00.getDrawable(C01892.mig_switch_track);
        Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
        int iBKi = migColorScheme.BKi();
        int iBKh = migColorScheme.BKh();
        if (drawableMutate != null) {
            if (!z) {
                iBKi = iBKh;
            }
            drawableMutate.setTint(iBKi);
        }
        anonymousClass273A012.A1Q(drawableMutate);
        anonymousClass273A012.A0h(33.0f);
        anonymousClass273A012.A0g(14.0f);
        anonymousClass273A012.A0U(0.45f);
        AbstractC22352AkD.A1K(anonymousClass273A012, anonymousClass273A01);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        Drawable drawable2 = contextA00.getDrawable(C01892.mig_switch_thumb_btn_on);
        Drawable drawableMutate2 = drawable2 != null ? drawable2.mutate() : null;
        if (z || C0BV.A01(migColorScheme.BHB())) {
            int iBJQ = migColorScheme.BJQ();
            int iBJP = migColorScheme.BJP();
            if (drawableMutate2 != null) {
                if (!z) {
                    iBJQ = iBJP;
                }
                drawableMutate2.setTint(iBJQ);
            }
        }
        c49312FhA05.A2S(drawableMutate2);
        c49312FhA05.A0p(26.0f);
        c49312FhA05.A0a(26.0f);
        c49312FhA05.A0R();
        c49312FhA05.A1v(z ? AnonymousClass277.END : AnonymousClass277.START, -3.0f);
        c49312FhA05.A13(0.0f);
        c49312FhA05.A2C(str);
        c49312FhA05.A0S();
        AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA05);
        anonymousClass273A01.A0U(f);
        anonymousClass273A01.A1a(onClickListener != null ? c41681s6.A0E(C25427BwR.class, "MigListSwitch", -192506059) : null);
        anonymousClass273A01.A2A(AbstractC10760Rg.A1D("toggle_value_", z));
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, Boolean.valueOf(this.A03), Boolean.valueOf(this.A04), this.A02};
    }
}
