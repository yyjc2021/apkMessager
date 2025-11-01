package p000X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentContainerView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Exo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32028Exo extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;

    public C32028Exo() {
        super("LobbyBloksViewMount");
    }

    public static C31848EuN A05(C41681s6 c41681s6) {
        C32028Exo c32028Exo = new C32028Exo();
        C31848EuN c31848EuN = new C31848EuN(c32028Exo, c41681s6, 0, 0);
        c31848EuN.A03 = new String[]{"linkUrl"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31848EuN.A02 = bitSetA1D;
        c31848EuN.A01 = c32028Exo;
        c31848EuN.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31848EuN;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        M0c m0c = (M0c) obj;
        String str = this.A00;
        C18P.A1I(m0c, str);
        m0c.A01 = str;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                String str = this.A00;
                String str2 = ((C32028Exo) c1gb).A00;
                if (str != null) {
                    if (!str.equals(str2)) {
                    }
                } else if (str2 != null) {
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
        M0c m0c = new M0c(context);
        m0c.A00 = View.generateViewId();
        m0c.setOrientation(1);
        Context contextA0B = AbstractC93734aB.A0B(m0c);
        FragmentContainerView fragmentContainerView = new FragmentContainerView(contextA0B);
        fragmentContainerView.setId(m0c.A00);
        AbstractC22359AkK.A19(fragmentContainerView);
        m0c.addView(fragmentContainerView);
        HXU.A00(contextA0B);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return m0c;
    }
}
