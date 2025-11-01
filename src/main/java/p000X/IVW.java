package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IVW extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public IVW() {
        super("NTToggleButton2Component");
    }

    public static L02 A05(L02 l02, int... iArr) {
        for (int i : iArr) {
            L02 l02B0l = l02.B0l(i);
            if (l02B0l != null) {
                return l02B0l;
            }
        }
        return null;
    }

    public static void A06(C41681s6 c41681s6, boolean z, boolean z2) {
        if (c41681s6.A02 != null) {
            c41681s6.A0T(AbstractC22352AkD.A0U(AbstractC36436HSr.A1b(Boolean.valueOf(z), z2), 0), "updateState:NTToggleButton2Component.onUpdateState");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1336101728) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C112665Pu c112665Pu = (C112665Pu) obj;
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        MotionEvent motionEvent = c112665Pu.A00;
        View view = c112665Pu.A01;
        Object[] objArr = c89744Gn.A03;
        AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
        boolean zA1b = AbstractC165617oR.A1b(objArr, 1);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            A06(c41681s6, true, zA1b);
        } else if (actionMasked == 1) {
            if (AbstractC41106JcF.A01(view, motionEvent)) {
                A06(c41681s6, false, !zA1b);
                if (abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                }
            } else {
                A06(c41681s6, false, zA1b);
            }
        } else if (actionMasked == 3) {
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02A05;
        L02 l02A052;
        IWS iws = (IWS) AbstractC165617oR.A0K(c41681s6);
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean z = iws.A00;
        boolean z2 = iws.A01;
        L02 l02B0l = l02.B0l(z2 ? 50 : 61);
        AbstractC41993JtO abstractC41993JtOA04 = l02B0l != null ? C36597Ha8.A04(l02B0l, c118825ig) : null;
        boolean z3 = l02.getBoolean(54, true);
        if (!z3) {
            l02A05 = A05(l02, 52, z2 ? 65 : 49, 49);
            l02A052 = A05(l02, 51, z2 ? 63 : 42, 42);
        } else if (z) {
            l02A05 = A05(l02, 58, z2 ? 65 : 49, 49);
            l02A052 = A05(l02, 57, z2 ? 63 : 42, 42);
        } else if (z2) {
            l02A05 = A05(l02, 65, 49);
            l02A052 = A05(l02, 63, 42);
        } else {
            l02A05 = A05(l02, 49);
            l02A052 = A05(l02, 42);
        }
        C1GB c1gbA01 = l02A05 != null ? C36597Ha8.A01(c41681s6, l02A05, c118825ig) : null;
        InterfaceC44453Kwv interfaceC44453KwvA06 = l02A052 != null ? C36597Ha8.A06(l02A052, c118825ig) : null;
        if (c1gbA01 == null) {
            c1gbA01 = AbstractC22353AkE.A0S(c41681s6).A00;
        }
        C38333IHi c38333IHiA00 = AbstractC41106JcF.A00(c1gbA01, c41681s6, interfaceC44453KwvA06, z3);
        if (z3) {
            c38333IHiA00.A1i(c41681s6.A0G(IVW.class, "NTToggleButton2Component", AbstractC36436HSr.A1b(abstractC41993JtOA04, z2), -1336101728));
        }
        c38333IHiA00.A28("android.widget.ToggleButton");
        return c38333IHiA00.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWS();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWS iws = (IWS) abstractC64162vT;
        Boolean boolValueOf = Boolean.valueOf(this.A01.getBoolean(62, false));
        iws.A00 = false;
        iws.A01 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
