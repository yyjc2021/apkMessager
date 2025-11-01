package p000X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Map;

/* renamed from: X.AFn */
/* loaded from: classes5.dex */
public final class C21284AFn implements InterfaceC162707jE {
    public final /* synthetic */ float A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ Drawable A02;
    public final /* synthetic */ Drawable A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ CallerContext A05;
    public final /* synthetic */ InterfaceC84623wX A06;
    public final /* synthetic */ C127185yz A07;
    public final /* synthetic */ C41681s6 A08;
    public final /* synthetic */ C6BA A09;
    public final /* synthetic */ InterfaceC164647mX A0A;
    public final /* synthetic */ Photo A0B;
    public final /* synthetic */ InterfaceC22151Agb A0C;
    public final /* synthetic */ C196579Oa A0D;
    public final /* synthetic */ JX1 A0E;
    public final /* synthetic */ Map A0F;
    public final /* synthetic */ Map A0G;
    public final /* synthetic */ boolean A0H;
    public final /* synthetic */ boolean A0I;

    public C21284AFn(Drawable drawable, Drawable drawable2, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC84623wX interfaceC84623wX, C127185yz c127185yz, C41681s6 c41681s6, C6BA c6ba, InterfaceC164647mX interfaceC164647mX, Photo photo, InterfaceC22151Agb interfaceC22151Agb, C196579Oa c196579Oa, JX1 jx1, Map map, Map map2, float f, int i, boolean z, boolean z2) {
        this.A09 = c6ba;
        this.A0B = photo;
        this.A0G = map;
        this.A04 = fbUserSession;
        this.A08 = c41681s6;
        this.A0A = interfaceC164647mX;
        this.A0E = jx1;
        this.A07 = c127185yz;
        this.A0C = interfaceC22151Agb;
        this.A01 = i;
        this.A02 = drawable;
        this.A03 = drawable2;
        this.A06 = interfaceC84623wX;
        this.A0F = map2;
        this.A0H = z;
        this.A00 = f;
        this.A05 = callerContext;
        this.A0I = z2;
        this.A0D = c196579Oa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00c6  */
    @Override // p000X.InterfaceC162707jE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object get() {
        HVG hvg;
        boolean z;
        C89744Gn c89744GnA0E;
        AbstractC187088rA abstractC187088rA;
        String str;
        int i;
        C6BA c6ba = this.A09;
        Photo photo = this.A0B;
        String strA18 = AbstractC165607oQ.A18(c6ba, photo.A0H);
        Map map = this.A0G;
        C41681s6 c41681s6 = this.A08;
        InterfaceC164647mX interfaceC164647mX = this.A0A;
        JX1 jx1 = this.A0E;
        C127185yz c127185yz = this.A07;
        InterfaceC22151Agb interfaceC22151Agb = this.A0C;
        int i2 = this.A01;
        Drawable drawable = this.A02;
        Drawable drawable2 = this.A03;
        InterfaceC84623wX interfaceC84623wX = this.A06;
        C89744Gn c89744GnA0E2 = null;
        Map map2 = this.A0F;
        float f = this.A00;
        CallerContext callerContext = this.A05;
        boolean z2 = this.A0I;
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(strA18);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        String str2 = photo.A0D;
        C24750yX.A0C(str2);
        if (!AbstractC18130li.A0Q(str2) && uriA04 != null) {
            Object obj = map.get(str2);
            if (obj == 0) {
                map.put(str2, uriA04);
            } else {
                uriA04 = obj;
            }
            uriA04 = uriA04;
        }
        int i3 = jx1 != null ? 2132017777 : 2132023186;
        if (c127185yz == null || c127185yz.A04 != C0RG.A00) {
            hvg = null;
        } else {
            Matrix matrix = C111655Li.A03;
            hvg = new HVG(new ColorDrawable(0));
            hvg.A00 = c127185yz.A03;
            hvg.invalidateSelf();
            hvg.CxJ(c127185yz.A05);
            float[] fArr = c127185yz.A07;
            if (fArr != null) {
                hvg.D3o(fArr);
            }
            hvg.Cwh(c127185yz.A02, c127185yz.A00);
            hvg.D2T(c127185yz.A01);
            hvg.D4G(c127185yz.A06);
        }
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A0J = true;
        int i4 = photo.A03;
        ((HTF) c53gA0E).A07 = (i4 <= 0 || (i = photo.A04) <= 0) ? null : C8AF.A01(i, i4);
        ((HTF) c53gA0E).A0B = true;
        if (interfaceC164647mX == null || !((str = (abstractC187088rA = (AbstractC187088rA) interfaceC164647mX).A08) == null || str.length() == 0)) {
            z = false;
        } else {
            z = true;
            if (abstractC187088rA.A04 != C2ZY.A07) {
            }
        }
        ((HTF) c53gA0E).A0D = z;
        ((HTF) c53gA0E).A0E = true;
        ((HTF) c53gA0E).A0A = (interfaceC22151Agb == null || interfaceC164647mX == null) ? null : interfaceC22151Agb.AsW(interfaceC164647mX);
        C2CA c2ca = new C2CA();
        c2ca.A07 = false;
        c2ca.A08 = true;
        c2ca.A0A = (interfaceC22151Agb == null || interfaceC164647mX == null) ? false : interfaceC22151Agb.D7o(interfaceC164647mX);
        c2ca.A00 = i2;
        ((HTF) c53gA0E).A06 = new C2C8(c2ca);
        c53gA0E.A07(drawable);
        c53gA0E.A05(drawable);
        ((HTF) c53gA0E).A04 = hvg != null ? null : AbstractC1282962h.A00(c127185yz);
        ((HTF) c53gA0E).A05 = hvg != null ? null : AbstractC1282962h.A01(c127185yz, false);
        c53gA0E.A06(hvg);
        c53gA0E.A0C = drawable2;
        c53gA0E.A01(interfaceC84623wX);
        C53F c53f = new C53F(c53gA0E);
        Context context = c41681s6.A0C;
        if (!AbstractC879047q.A01(context, true) || jx1 == null) {
            if (jx1 == null) {
                c89744GnA0E = null;
            }
            InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uriA04, map2);
            C22713AqE c22713AqE = new C22713AqE(c41681s6, 11);
            C53E c53eA06 = C53C.A06(c41681s6);
            c53eA06.A2T(callerContext);
            c53eA06.A1a(c89744GnA0E2);
            c53eA06.A2S(interfaceC162197iLA01);
            c53eA06.A2R(c53f);
            c53eA06.A2O(f);
            c53eA06.A1i(c89744GnA0E);
            c53eA06.A00.A07 = Boolean.valueOf(z2);
            c53eA06.A28("android.widget.ImageView");
            c53eA06.A2L(AbstractC93744aC.A0k(context.getResources(), 2132035631));
            c53eA06.A0K();
            c53eA06.A1C(c53eA06.A02.A05(C01882._name_removed__res_0x7f190013));
            c53eA06.A2Q(c22713AqE);
            c53eA06.A1h(c41681s6.A0G(C9Q7.class, "PhotoMessageComponent", new Object[]{context.getResources().getString(i3)}, 466811311));
            c53eA06.A0D();
            C53C c53c = c53eA06.A00;
            C24750yX.A0F(c53c);
            C24750yX.A0C(c53c);
            return c53c;
        }
        c89744GnA0E2 = c41681s6.A0E(C9Q7.class, "PhotoMessageComponent", -1755229903);
        c89744GnA0E = c41681s6.A0E(C9Q7.class, "PhotoMessageComponent", -1336101728);
        InterfaceC162197iL interfaceC162197iLA012 = C5LL.A01(uriA04, map2);
        C22713AqE c22713AqE2 = new C22713AqE(c41681s6, 11);
        C53E c53eA062 = C53C.A06(c41681s6);
        c53eA062.A2T(callerContext);
        c53eA062.A1a(c89744GnA0E2);
        c53eA062.A2S(interfaceC162197iLA012);
        c53eA062.A2R(c53f);
        c53eA062.A2O(f);
        c53eA062.A1i(c89744GnA0E);
        c53eA062.A00.A07 = Boolean.valueOf(z2);
        c53eA062.A28("android.widget.ImageView");
        c53eA062.A2L(AbstractC93744aC.A0k(context.getResources(), 2132035631));
        c53eA062.A0K();
        c53eA062.A1C(c53eA062.A02.A05(C01882._name_removed__res_0x7f190013));
        c53eA062.A2Q(c22713AqE2);
        c53eA062.A1h(c41681s6.A0G(C9Q7.class, "PhotoMessageComponent", new Object[]{context.getResources().getString(i3)}, 466811311));
        c53eA062.A0D();
        C53C c53c2 = c53eA062.A00;
        C24750yX.A0F(c53c2);
        C24750yX.A0C(c53c2);
        return c53c2;
    }
}
