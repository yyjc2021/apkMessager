package p000X;

import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.SparseArray;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.orca.R$drawable.C01892;

/* renamed from: X.IcL */
/* loaded from: classes8.dex */
public final class C38915IcL extends KEL implements CallerContextable {
    public static final C0SS A07;
    public static final CallerContext A08;
    public static final ContextChain A09;
    public static final String __redex_internal_original_name = "NTNetworkImage";
    public C0M4 A00;
    public C0M4 A01;
    public L02 A02;
    public C118825ig A03;
    public String A04;
    public String A05;
    public CallerContext A06;

    static {
        ContextChain contextChain = new ContextChain((ContextChain) null, "i", __redex_internal_original_name);
        A09 = contextChain;
        A08 = new CallerContext(contextChain, C38915IcL.class, (String) null, (String) null, (String) null);
        A07 = new C0SS(50);
    }

    public static CallerContext A00(ContextChain contextChain, C38915IcL c38915IcL) {
        CallerContext callerContextA02;
        if (contextChain != null) {
            return CallerContext.A01(A08, contextChain);
        }
        CallerContext callerContext = c38915IcL.A06;
        if (callerContext != null) {
            return callerContext;
        }
        C118825ig c118825ig = c38915IcL.A03;
        if (AbstractC42032JuC.A09(c118825ig) == null) {
            callerContextA02 = A08;
        } else {
            C0SS c0ss = A07;
            callerContextA02 = (CallerContext) c0ss.A03(AbstractC42032JuC.A09(c118825ig));
            if (callerContextA02 == null) {
                callerContextA02 = CallerContext.A02(A08, A09, AbstractC42032JuC.A09(c118825ig));
                c0ss.A05(AbstractC42032JuC.A09(c118825ig), callerContextA02);
            }
        }
        c38915IcL.A06 = callerContextA02;
        return callerContextA02;
    }

    public static C127185yz A01(L02 l02, C118825ig c118825ig) {
        int i;
        int i2;
        int i3;
        int iBGX = l02.BGX();
        int i4 = 45;
        int i5 = 42;
        if (iBGX == 50978) {
            i2 = 41;
            i3 = 43;
            i = 44;
            i4 = 42;
            i5 = 45;
        } else {
            i = 38;
            if (iBGX == 49843) {
                i2 = 36;
                i3 = 38;
                i = 40;
            } else {
                i4 = Integer.MAX_VALUE;
                i2 = 36;
                i3 = Integer.MAX_VALUE;
                i5 = Integer.MAX_VALUE;
            }
        }
        int iAf3 = l02.Af3(c118825ig, i2, i4, AbstractC22353AkE.A03(c118825ig.A00, EnumC41571rt.A1U));
        int iA00 = L02.A00(l02, 0.0f, i3);
        int iA002 = L02.A00(l02, 0.0f, i);
        int iA003 = L02.A00(l02, 0.0f, i5);
        if (iA00 != 0 || iA002 != 0) {
            iA003 = Math.max(1, iA003);
        } else if (iA003 == 0) {
            return null;
        }
        C127185yz c127185yz = new C127185yz();
        c127185yz.A02(iA002, iAf3);
        c127185yz.A00(iA00);
        float f = iA003;
        C0CO.A05(C18O.A1S((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))), "the padding cannot be < 0");
        c127185yz.A01 = f;
        return c127185yz;
    }

    @Override // p000X.InterfaceC44453Kwv
    public AbstractC88894Cm ACZ(PointF pointF, ContextChain contextChain, C41681s6 c41681s6, String str, int i) {
        char cCharAt;
        InterfaceC84623wX interfaceC84623wX;
        ColorFilter porterDuffColorFilter;
        String str2 = this.A05;
        if (str2 == null) {
            IRs iRs = new IRs();
            IG5 ig5 = new IG5(iRs, c41681s6, 0, 0);
            ig5.A01 = iRs;
            ig5.A00 = c41681s6;
            return ig5;
        }
        L02 l02 = this.A02;
        C118825ig c118825ig = this.A03;
        C127185yz c127185yzA01 = A01(l02, c118825ig);
        if (pointF != null) {
            interfaceC84623wX = InterfaceC84623wX.A0B;
        } else {
            try {
                cCharAt = str.charAt(2);
            } catch (Exception unused) {
            }
            interfaceC84623wX = cCharAt != 'N' ? cCharAt == 'R' ? InterfaceC84623wX.A09 : InterfaceC84623wX.A01 : InterfaceC84623wX.A05;
        }
        c41681s6.A0M(J0J.class);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        c53gA0E.A01(interfaceC84623wX);
        c53gA0E.A04("profile-picture-circular".equals(l02.BGX() == 49843 ? l02.getString(44) : null) ? C01892.round_profile_placeholder_gray : 0);
        c53gA0E.A0E = InterfaceC84623wX.A09;
        C53V c53vA03 = null;
        if (c127185yzA01 != null) {
            if (c127185yzA01.A05) {
                c53vA03 = C53V.A06;
            } else {
                float[] fArr = c127185yzA01.A07;
                if (fArr != null) {
                    c53vA03 = C53U.A03(fArr, true);
                }
            }
        }
        ((HTF) c53gA0E).A05 = c53vA03;
        ((HTF) c53gA0E).A04 = c127185yzA01 == null ? null : new JZA(c127185yzA01.A00, c127185yzA01.A01, c127185yzA01.A02, false);
        if (i != 0) {
            SparseArray sparseArray = JJ0.A00;
            synchronized (sparseArray) {
                porterDuffColorFilter = (ColorFilter) sparseArray.get(i);
                if (porterDuffColorFilter == null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                    sparseArray.put(i, porterDuffColorFilter);
                }
            }
            c53gA0E.A05 = porterDuffColorFilter;
        }
        if (pointF != null) {
            ((HTF) c53gA0E).A00 = pointF;
        }
        C36600HaB.A01(c118825ig);
        AbstractC93764aE.A0i();
        C53D c53d = C18N.A1X(C1CO.A08(), 36310770220598635L) ? C53D.A03 : C53D.A02;
        C53E c53eA06 = C53C.A06(c41681s6);
        AbstractC22354AkF.A1G(c53eA06, str2);
        c53eA06.A2T(A00(contextChain, this));
        c53eA06.A00.A03 = c53d;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        return c53eA06;
    }
}
