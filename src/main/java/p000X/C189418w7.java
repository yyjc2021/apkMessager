package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.8w7 */
/* loaded from: classes5.dex */
public final class C189418w7 extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public FbUserSession A03;
    public InterfaceC22044Aeg A04;
    public InterfaceC22180Ah9 A05;
    public InterfaceC21904AcO A06;
    public Photo A07;
    public InterfaceC90084Ig A08;
    public EnumC189228vn A09;
    public InterfaceC22189AhI A0A;
    public C1727985d A0B;
    public InterfaceC22192AhL A0C;
    public Long A0D;
    public Long A0E;
    public String A0F;
    public String A0G;
    public Function1 A0H;
    public Function2 A0I;
    public Function2 A0J;
    public C08Q A0K;
    public boolean A0L;
    public boolean A0M;

    public C189418w7(FbUserSession fbUserSession, InterfaceC22044Aeg interfaceC22044Aeg, InterfaceC22180Ah9 interfaceC22180Ah9, InterfaceC21904AcO interfaceC21904AcO, Photo photo, InterfaceC90084Ig interfaceC90084Ig, EnumC189228vn enumC189228vn, InterfaceC22189AhI interfaceC22189AhI, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, Long l, Long l2, String str, String str2, Function1 function1, Function2 function2, Function2 function22, C08Q c08q, int i, int i2, int i3, boolean z, boolean z2) {
        C18P.A1I(fbUserSession, str);
        C18O.A1Q(enumC189228vn, 5, function1);
        C24750yX.A0G(interfaceC21904AcO, 11);
        C24750yX.A0G(interfaceC22044Aeg, 13);
        this.A03 = fbUserSession;
        this.A0F = str;
        this.A0G = str2;
        this.A07 = photo;
        this.A09 = enumC189228vn;
        this.A02 = i;
        this.A01 = i2;
        this.A0M = z;
        this.A0H = function1;
        this.A06 = interfaceC21904AcO;
        this.A08 = interfaceC90084Ig;
        this.A04 = interfaceC22044Aeg;
        this.A0A = interfaceC22189AhI;
        this.A0I = function2;
        this.A0K = c08q;
        this.A00 = i3;
        this.A05 = interfaceC22180Ah9;
        this.A0D = l;
        this.A0J = function22;
        this.A0B = c1727985d;
        this.A0C = interfaceC22192AhL;
        this.A0L = z2;
        this.A0E = l2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017e  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        boolean z;
        C1GB c169417vu;
        C1282862g c1282862gB3z;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
        Photo photo = this.A07;
        C2JI.A00(c479229a, new C187728sQ(this, 25), new Object[]{this.A0D});
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(null, C0RG.A1G, C187118rD.A00(this, 31), 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A03;
        int i = this.A00;
        String str = this.A0G;
        C08Q c08q = this.A0K;
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context context = c41681s62.A0C;
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19009c);
        float dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000a);
        if (photo == null) {
            Integer num = C0RG.A00;
            c169417vu = C2H5.A0q(c41681s62, C61692qy.A01(AbstractC165647oU.A0P(null, num, 0, dimensionPixelSize | 9221401712017801216L), num, new C64X(dimensionPixelSize2, this.A01), 2));
        } else {
            Map map = (Map) this.A0H.invoke(photo);
            long jA00 = C66I.A00(AbstractC93734aB.A0G(photo.A0G));
            if (photo.A0K) {
                z = true;
                long j = dimensionPixelSize | 9221401712017801216L;
                C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A0Y, 1.0f, 1), C0RG.A00, 0, j);
                Integer num2 = C0RG.A0C;
                C29X c29xA002 = C61672qw.A00(C61682qx.A00(c29xA00, num2, 0, j), num2, 0.0f, 1);
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                C24750yX.A0D(interfaceC84623wX);
                AnonymousClass277 anonymousClass277 = i % 2 != C18O.A1W(this.A09, EnumC189228vn.A03) ? AnonymousClass277.LEFT : AnonymousClass277.RIGHT;
                int i2 = this.A01;
                int i3 = this.A02;
                String str2 = this.A0F;
                ContextChain contextChain = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "MediaStackUngroupedPhotoPreviewComponent");
                boolean z2 = this.A0M;
                InterfaceC21904AcO interfaceC21904AcO = this.A06;
                C1728385h c1728385h = new C1728385h(fbUserSession, contextChain, interfaceC84623wX, null, z ? null : C53U.A00(dimensionPixelSize2), null, c29xA002, C6BA.A01, this.A05, null, AbstractC148466w3.A00, interfaceC21904AcO, C2ZY.A05, photo, this.A0A, null, this.A0B, this.A0C, anonymousClass277, null, null, null, Long.valueOf(jA00), this.A0E, str, str2, null, map, null, null, c08q, i2, i3, false, z2, this.A0L, true, false, false, false, false, true);
                if (z) {
                    c169417vu = c1728385h;
                } else {
                    float[] fArr = {dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, 0.0f, 0.0f, 0.0f, 0.0f};
                    AbstractC165637oT.A1U(fArr, dimensionPixelSize2);
                    c169417vu = new C169417vu(c1728385h, null, fArr);
                }
            } else {
                Integer num3 = photo.A0C != null ? C0RG.A0N : C0RG.A00;
                InterfaceC22189AhI interfaceC22189AhI = this.A0A;
                if (interfaceC22189AhI == null || (c1282862gB3z = interfaceC22189AhI.B3z(context, num3)) == null || c1282862gB3z.A00 == null || c1282862gB3z.A06 == null) {
                    z = false;
                }
                long j2 = dimensionPixelSize | 9221401712017801216L;
                C29X c29xA003 = C61682qx.A00(C61672qw.A00(null, C0RG.A0Y, 1.0f, 1), C0RG.A00, 0, j2);
                Integer num22 = C0RG.A0C;
                C29X c29xA0022 = C61672qw.A00(C61682qx.A00(c29xA003, num22, 0, j2), num22, 0.0f, 1);
                InterfaceC84623wX interfaceC84623wX2 = InterfaceC84623wX.A01;
                C24750yX.A0D(interfaceC84623wX2);
                if (i % 2 != C18O.A1W(this.A09, EnumC189228vn.A03)) {
                }
                int i22 = this.A01;
                int i32 = this.A02;
                String str22 = this.A0F;
                ContextChain contextChain2 = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "MediaStackUngroupedPhotoPreviewComponent");
                boolean z22 = this.A0M;
                InterfaceC21904AcO interfaceC21904AcO2 = this.A06;
                if (z) {
                }
                C1728385h c1728385h2 = new C1728385h(fbUserSession, contextChain2, interfaceC84623wX2, null, z ? null : C53U.A00(dimensionPixelSize2), null, c29xA0022, C6BA.A01, this.A05, null, AbstractC148466w3.A00, interfaceC21904AcO2, C2ZY.A05, photo, this.A0A, null, this.A0B, this.A0C, anonymousClass277, null, null, null, Long.valueOf(jA00), this.A0E, str, str22, null, map, null, null, c08q, i22, i32, false, z22, this.A0L, true, false, false, false, false, true);
                if (z) {
                }
            }
        }
        return AbstractC165607oQ.A0Y(c169417vu, c41681s6, c2h4A0V, c29xA01);
    }
}
