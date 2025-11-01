package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Au4 */
/* loaded from: classes6.dex */
public final class C22932Au4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C22932Au4() {
        super("MigListCheckbox");
        this.A06 = true;
    }

    public static C22930Au2 A05(C41681s6 c41681s6) {
        return new C22930Au2(c41681s6, new C22932Au4());
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 466811311) {
            if (i == 1137737702) {
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                View.OnClickListener onClickListener = ((C22932Au4) c4aq).A00;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
            return null;
        }
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        C4AQ c4aq2 = c89744Gn.A00.A01;
        View view2 = c27632Cyy.A00;
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
        C0U5 c0u5 = c27632Cyy.A01;
        boolean z = ((C22932Au4) c4aq2).A05;
        AbstractC93764aE.A0j(1, view2, accessibilityNodeInfoCompat, c0u5);
        c0u5.A0Z(view2, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.A0J(true);
        accessibilityNodeInfoCompat.A0K(z);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC34131dQ enumC34131dQ;
        EnumC45771zl enumC45771zl;
        int iCsG;
        FbUserSession fbUserSession = this.A01;
        boolean z = this.A05;
        MigColorScheme migColorScheme = this.A03;
        U9Q u9q = this.A02;
        View.OnClickListener onClickListener = this.A00;
        boolean z2 = this.A06;
        CharSequence charSequence = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1J(fbUserSession, migColorScheme);
        C22931Au3 c22931Au3 = (C22931Au3) AbstractC272018e.A05(82007);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(c22931Au3.A00);
        if (z) {
            enumC34131dQ = C22931Au3.A01;
            enumC45771zl = C22931Au3.A03;
            if (!z2) {
                iCsG = migColorScheme.Ak5();
                c49312FhA05.A2S(c45761zkA0D.A0B(enumC34131dQ, enumC45771zl, iCsG));
                AbstractC22356AkH.A1D(c49312FhA05);
                c49312FhA05.A1a((onClickListener == null && z2) ? c41681s6.A0E(C22932Au4.class, "MigListCheckbox", 1137737702) : null);
                c49312FhA05.A2L(charSequence);
                c49312FhA05.A1h(c41681s6.A08(C22932Au4.class, "MigListCheckbox"));
                c49312FhA05.A28("android.widget.CompoundButton");
                return c49312FhA05.A2N();
            }
            if (u9q == null) {
                u9q = C22931Au3.A04;
            }
        } else {
            enumC34131dQ = C22931Au3.A02;
            enumC45771zl = C22931Au3.A03;
            u9q = C22931Au3.A05;
        }
        iCsG = migColorScheme.CsG(u9q);
        c49312FhA05.A2S(c45761zkA0D.A0B(enumC34131dQ, enumC45771zl, iCsG));
        AbstractC22356AkH.A1D(c49312FhA05);
        c49312FhA05.A1a((onClickListener == null && z2) ? c41681s6.A0E(C22932Au4.class, "MigListCheckbox", 1137737702) : null);
        c49312FhA05.A2L(charSequence);
        c49312FhA05.A1h(c41681s6.A08(C22932Au4.class, "MigListCheckbox"));
        c49312FhA05.A28("android.widget.CompoundButton");
        return c49312FhA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A05), this.A00, this.A03, this.A04, Boolean.valueOf(this.A06), this.A01, this.A02};
    }
}
