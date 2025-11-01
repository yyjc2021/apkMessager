package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsP */
/* loaded from: classes9.dex */
public final class C46154LsP extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnLongClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public OYF A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A04;

    public C46154LsP() {
        super("GiftBoxOverlayComponent");
    }

    public static C46131Lrl A05(C41681s6 c41681s6) {
        C46154LsP c46154LsP = new C46154LsP();
        C46131Lrl c46131Lrl = new C46131Lrl(c46154LsP, c41681s6, 0, 0);
        c46131Lrl.A03 = new String[]{"cornerRadius", "giftBoxEffectsCoordinator", "messageId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c46131Lrl.A02 = bitSetA1D;
        c46131Lrl.A01 = c46154LsP;
        c46131Lrl.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46131Lrl;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C46164LsZ();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56358S3b c56358S3b = (C56358S3b) obj;
        float f = this.A00;
        C24750yX.A0G(c56358S3b, 1);
        c56358S3b.A00 = f;
        C56353S2i c56353S2i = c56358S3b.A01;
        if (c56353S2i == null || c56353S2i.A01 == f) {
            return;
        }
        c56353S2i.A01 = f;
        c56353S2i.A0H = true;
        c56353S2i.invalidateSelf();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C46164LsZ c46164LsZ = (C46164LsZ) AbstractC165617oR.A0K(c41681s6);
        C56358S3b c56358S3b = (C56358S3b) obj;
        String str = this.A03;
        OYF oyf = this.A02;
        boolean z = this.A04;
        View.OnLongClickListener onLongClickListener = this.A01;
        boolean z2 = c46164LsZ.A00;
        C18Q.A0W(c56358S3b, str, oyf);
        if (z2 || oyf.BRf(str)) {
            c56358S3b.setVisibility(8);
            return;
        }
        oyf.ABt(c56358S3b, str);
        c56358S3b.setVisibility(0);
        c56358S3b.A02();
        if (z) {
            c56358S3b.setOnClickListener(null);
            c56358S3b.setClickable(false);
        } else {
            c56358S3b.setOnClickListener(new ViewOnClickListenerC48819NbW(c41681s6, oyf, str, 4));
        }
        if (onLongClickListener != null) {
            c56358S3b.setOnLongClickListener(onLongClickListener);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56358S3b c56358S3b = (C56358S3b) obj;
        String str = this.A03;
        OYF oyf = this.A02;
        C18Q.A0W(c56358S3b, str, oyf);
        oyf.DGS(c56358S3b, str);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x002c, code lost:
    
        if (r1.equals(r0) == false) goto L50;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C46154LsP c46154LsP = (C46154LsP) c1gb;
                if (Float.compare(this.A00, c46154LsP.A00) == 0 && this.A04 == c46154LsP.A04) {
                    OYF oyf = this.A02;
                    OYF oyf2 = c46154LsP.A02;
                    if (oyf == null) {
                        if (oyf2 != null) {
                            return false;
                        }
                    }
                    View.OnLongClickListener onLongClickListener = this.A01;
                    View.OnLongClickListener onLongClickListener2 = c46154LsP.A01;
                    if (onLongClickListener != null) {
                        if (!onLongClickListener.equals(onLongClickListener2)) {
                            return false;
                        }
                    } else if (onLongClickListener2 != null) {
                        return false;
                    }
                    String str = this.A03;
                    String str2 = c46154LsP.A03;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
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
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        U3G u3g = U3G.A00;
        C24750yX.A0G(u3g, 4);
        C56358S3b c56358S3b = new C56358S3b(context, null, 0);
        c56358S3b.A05 = u3g;
        c56358S3b.A02 = new C41617JkX(c56358S3b, new C59931U0m(c56358S3b, 3));
        c56358S3b.A06 = true;
        c56358S3b.A03 = new O9B(c56358S3b);
        c56358S3b.A04 = new Tu4(c56358S3b);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56358S3b;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C46154LsP c46154LsP = (C46154LsP) c1gb;
        C46154LsP c46154LsP2 = (C46154LsP) c1gb2;
        return (C0FU.A00(c46154LsP == null ? null : c46154LsP.A03, c46154LsP2 == null ? null : c46154LsP2.A03) && C0FU.A00(c46154LsP == null ? null : Boolean.valueOf(((C46164LsZ) abstractC64162vT).A00), c46154LsP2 != null ? Boolean.valueOf(((C46164LsZ) abstractC64162vT2).A00) : null)) ? false : true;
    }
}
