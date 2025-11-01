package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Hyu */
/* loaded from: classes8.dex */
public final class C37855Hyu extends AbstractC41776JnM {
    public C0NH A00;
    public C08060Dl A01;
    public C8W8 A02;
    public InterfaceC44428KwW A03;
    public C4KP A04;
    public HTL A05;
    public C0M4 A06;
    public FbSharedPreferences A07;
    public InterfaceC12750aj A08;
    public InterfaceC12750aj A09;
    public InterfaceC12750aj A0A;

    private InterfaceC90384Js A03(InterfaceC44505Kxn interfaceC44505Kxn, String str) {
        InterfaceC90384Js c131136Ey;
        InterfaceC90384Js interfaceC90384Js;
        C2CD c2cd;
        C2CD[] c2cdArr;
        C8W8 c8w8 = this.A02;
        if (!c8w8.A04 || ((c2cd = (C2CD) super.A02) == null && ((c2cdArr = (C2CD[]) super.A05) == null || c2cdArr.length <= 0 || (c2cd = c2cdArr[0]) == null))) {
            Object obj = super.A02;
            if (obj != null) {
                c131136Ey = A00(interfaceC44505Kxn, C0RG.A00, obj, str);
            } else {
                Object[] objArr = super.A05;
                if (objArr == null) {
                    return new C62712sf(AbstractC41776JnM.A09, 0);
                }
                ArrayList arrayListA0u = AnonymousClass001.A0u(objArr.length * 2);
                for (Object obj2 : objArr) {
                    arrayListA0u.add(A00(interfaceC44505Kxn, C0RG.A0C, obj2, str));
                }
                for (Object obj3 : objArr) {
                    arrayListA0u.add(A00(interfaceC44505Kxn, C0RG.A00, obj3, str));
                }
                c131136Ey = new C131136Ey(arrayListA0u);
            }
            Object obj4 = super.A03;
            interfaceC90384Js = c131136Ey;
            if (obj4 != null) {
                ArrayList arrayListA0u2 = AnonymousClass001.A0u(2);
                arrayListA0u2.add(c131136Ey);
                arrayListA0u2.add(A00(interfaceC44505Kxn, C0RG.A00, obj4, str));
                return new C6F6(arrayListA0u2, false);
            }
        } else {
            HTL htl = this.A05;
            C2CD c2cd2 = (C2CD) super.A03;
            Object obj5 = super.A01;
            AbstractC272018e.A0F(htl);
            try {
                C42351K4f c42351K4f = new C42351K4f();
                c42351K4f.A04 = C271818c.A00(32785);
                c42351K4f.A02 = c2cd;
                c42351K4f.A03 = c2cd2;
                c42351K4f.A05 = obj5;
                c42351K4f.A00 = c8w8;
                c42351K4f.A01 = interfaceC44505Kxn;
                C2F8 c2f8A02 = C2F8.A02(c2cd);
                c2f8A02.A0B = EnumC49242Fa.DISK_CACHE;
                ((C2DT) c42351K4f.A04.get()).A08(AbstractC40382JBz.A00(c42351K4f.A01), c2f8A02.A04(), c42351K4f.A05).DDv(new C37844Hyj(c42351K4f, 1), C85753z1.A00);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC90384Js = c42351K4f;
            } finally {
                AbstractC272018e.A0D();
            }
        }
        return interfaceC90384Js;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C37852Hyr A04() {
        boolean z;
        InterfaceC90034Hy interfaceC90034HyB6k;
        C37852Hyr c37852Hyr;
        C2CD c2cd;
        Object obj;
        if (super.A01 == null) {
            this.A00.DBR("FbDraweeControllerBuilder", "Controller built without a caller context");
        }
        if (super.A05 != null) {
            z = super.A02 == null;
        }
        C0CO.A06(z, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (super.A02 == null && super.A05 == null && (obj = super.A03) != null) {
            super.A02 = obj;
            super.A03 = null;
        }
        if (AnonymousClass001.A1U(this.A0A.get())) {
            String strValueOf = String.valueOf(AbstractC41776JnM.A0A.getAndIncrement());
            C2F8 c2f8A01 = C2F8.A01(Uri.parse(AbstractC10760Rg.A0V(C18M.A00(562), C01903.dialtone_placeholder_image)));
            Uri uri = Uri.EMPTY;
            Object obj2 = super.A02;
            if (obj2 == null && (obj2 = super.A03) == null) {
                Object[] objArr = super.A05;
                if (objArr != null) {
                    c2cd = ((C2CD[]) objArr)[0];
                }
                C37869HzJ c37869HzJ = (C37869HzJ) this.A08.get();
                c37869HzJ.A0O(uri, this.A01, A03(c37869HzJ, strValueOf), A00(c37869HzJ, C0RG.A00, c2f8A01.A04(), strValueOf), super.A01, strValueOf);
                A02(c37869HzJ);
                A01(c37869HzJ);
                c37852Hyr = c37869HzJ;
            } else {
                c2cd = (C2CD) obj2;
            }
            uri = c2cd.A05;
            C37869HzJ c37869HzJ2 = (C37869HzJ) this.A08.get();
            c37869HzJ2.A0O(uri, this.A01, A03(c37869HzJ2, strValueOf), A00(c37869HzJ2, C0RG.A00, c2f8A01.A04(), strValueOf), super.A01, strValueOf);
            A02(c37869HzJ2);
            A01(c37869HzJ2);
            c37852Hyr = c37869HzJ2;
        } else {
            if (C2B6.A04()) {
                C2B6.A03("AbstractDraweeControllerBuilder#buildController");
            }
            if (C2B6.A04()) {
                C2B6.A03("fb-obtainController");
            }
            try {
                C2CD c2cd2 = (C2CD) super.A02;
                C4KP c4kp = this.A04;
                if (c4kp == null || c2cd2 == null) {
                    interfaceC90034HyB6k = null;
                } else {
                    CallerContext callerContext = (CallerContext) super.A01;
                    interfaceC90034HyB6k = c2cd2.A0F != null ? c4kp.B6k(c2cd2, callerContext) : c4kp.AbV(c2cd2, callerContext);
                }
                String strValueOf2 = String.valueOf(AbstractC41776JnM.A0A.getAndIncrement());
                C37852Hyr c37852Hyr2 = (C37852Hyr) this.A09.get();
                c37852Hyr2.A0M(interfaceC90034HyB6k, this.A01, A03(c37852Hyr2, strValueOf2), (CallerContext) super.A01, strValueOf2);
                c37852Hyr2.A0N(this, this.A03);
                C2B6.A01();
                A01(c37852Hyr2);
                C2B6.A01();
                if (C18N.A1W(this.A07, AbstractC28031Ca.A03)) {
                    ((AbstractC37853Hys) c37852Hyr2).A0A = true;
                }
                c37852Hyr = c37852Hyr2;
                if (this.A02.A04) {
                    A02(c37852Hyr2);
                    c37852Hyr2.A00 = this.A02.A00;
                    c37852Hyr = c37852Hyr2;
                }
            } catch (Throwable th) {
                C2B6.A01();
                throw th;
            }
        }
        return c37852Hyr;
    }

    public void A05() {
        this.A02 = new C8W8();
        super.A01 = null;
        super.A02 = null;
        super.A03 = null;
        super.A05 = null;
        super.A00 = null;
        super.A04 = false;
    }
}
