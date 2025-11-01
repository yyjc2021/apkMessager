package p000X;

import android.content.Context;
import android.graphics.PointF;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsM, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46151LsM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public OYG A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    public C46151LsM() {
        super("HeartsDecoration");
    }

    public static C46130Lrk A05(C41681s6 c41681s6) {
        C46151LsM c46151LsM = new C46151LsM();
        C46130Lrk c46130Lrk = new C46130Lrk(c46151LsM, c41681s6, 0, 0);
        c46130Lrk.A03 = new String[]{"heartsEffectsCoordinator", "instanceId", "layer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c46130Lrk.A02 = bitSetA1D;
        c46130Lrk.A01 = c46151LsM;
        c46130Lrk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46130Lrk;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56359S3c c56359S3c = (C56359S3c) obj;
        String str = this.A02;
        Integer num = this.A01;
        OYG oyg = this.A00;
        C18Q.A0J(1, c56359S3c, str, num, oyg);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            oyg.ABi(c56359S3c, str);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            oyg.ABo(c56359S3c, str);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C56359S3c c56359S3c = (C56359S3c) obj;
        String str = this.A02;
        Integer num = this.A01;
        OYG oyg = this.A00;
        C18Q.A0J(1, c56359S3c, str, num, oyg);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            oyg.DGM(c56359S3c, str);
        } else {
            if (iIntValue != 1) {
                throw C18N.A16();
            }
            oyg.DGP(c56359S3c, str);
        }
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
                C46151LsM c46151LsM = (C46151LsM) c1gb;
                OYG oyg = this.A00;
                OYG oyg2 = c46151LsM.A00;
                if (oyg == null) {
                    if (oyg2 != null) {
                        return false;
                    }
                }
                String str = this.A02;
                String str2 = c46151LsM.A02;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                Integer num = this.A01;
                Integer num2 = c46151LsM.A01;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C56359S3c c56359S3c = new C56359S3c(context, null, 0);
        c56359S3c.A05 = "";
        c56359S3c.A06 = AnonymousClass001.A0t();
        c56359S3c.A01 = new S2z();
        c56359S3c.A00 = new PointF();
        c56359S3c.A04 = new Tu6(c56359S3c);
        c56359S3c.A02 = new C41617JkX(c56359S3c, new C59931U0m(c56359S3c, 4));
        c56359S3c.A07 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c56359S3c;
    }
}
