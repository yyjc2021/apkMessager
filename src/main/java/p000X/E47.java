package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E47 extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f1576$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E47(int i, Object obj, Object obj2, boolean z) {
        super(2);
        this.f1576$t = i;
        this.A01 = obj;
        this.A02 = z;
        this.A00 = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C24412BfN c24412BfN;
        ImagineVideoResponse.Success success;
        Object value;
        switch (this.f1576$t) {
            case 0:
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0G(c0bu, 1);
                C24466BgF c24466BgF = (C24466BgF) this.A01;
                FbUserSession fbUserSession = c24466BgF.A01;
                C29Y c29y = C29X.A02;
                C29X c29xA0S = AbstractC22362AkN.A0S(null, AbstractC165607oQ.A0q(C0RG.A00, 100.0f, 0), 100.0f, 0);
                MigColorScheme migColorScheme = c24466BgF.A03;
                int i = c0bu.A00;
                C23944BRv c23944BRv = (C23944BRv) c0bu.A01;
                boolean z = this.A02;
                boolean z2 = c23944BRv.A00;
                Function2 function2 = (Function2) this.A00;
                C18O.A1L(fbUserSession, 1, migColorScheme);
                C24750yX.A0G(function2, 8);
                C24718BkJ c24718BkJ = new C24718BkJ();
                c24718BkJ.A01 = fbUserSession;
                c24718BkJ.A03 = c29xA0S;
                c24718BkJ.A04 = migColorScheme;
                c24718BkJ.A00 = i;
                c24718BkJ.A02 = c23944BRv;
                c24718BkJ.A07 = z;
                c24718BkJ.A06 = z2;
                c24718BkJ.A05 = function2;
                c24412BfN = c24718BkJ;
                break;
            case 1:
                C120955my c120955my = (C120955my) obj;
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) obj2;
                boolean zA0Q = C24750yX.A0Q(0, c120955my, msgrQuicksnapArchive);
                C29Y c29y2 = C29X.A02;
                C25133Br0 c25133Br0 = (C25133Br0) this.A01;
                long j = C25133Br0.A0D;
                long j2 = c25133Br0.A01;
                C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0Q(C0RG.A0C, 0, j2), C0RG.A00, 0, j2);
                boolean z3 = this.A02;
                Object obj3 = this.A00;
                C41681s6 c41681s6 = c120955my.A00;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                FbUserSession fbUserSession2 = c25133Br0.A03;
                MigColorScheme migColorScheme2 = c25133Br0.A07;
                boolean zContains = ((Set) c25133Br0.A05.A08.getValue()).contains(msgrQuicksnapArchive);
                C29707Dx0 c29707Dx0 = new C29707Dx0(0, msgrQuicksnapArchive, c25133Br0);
                C22449Alp c22449Alp = new C22449Alp(3, obj3, c25133Br0);
                C18O.A1N(fbUserSession2, zA0Q ? 1 : 0, migColorScheme2);
                C24739Bke c24739Bke = new C24739Bke();
                c24739Bke.A01 = fbUserSession2;
                c24739Bke.A02 = msgrQuicksnapArchive;
                c24739Bke.A07 = z3;
                c24739Bke.A00 = j2;
                c24739Bke.A03 = migColorScheme2;
                c24739Bke.A06 = zContains;
                c24739Bke.A04 = c29707Dx0;
                c24739Bke.A05 = c22449Alp;
                return AbstractC22358AkJ.A0S(c24739Bke, c41681s6, c2h4A0V, c29xA00);
            case 2:
                C120955my c120955my2 = (C120955my) obj;
                AbstractC26048CPr abstractC26048CPr = (AbstractC26048CPr) obj2;
                boolean zA0Q2 = C24750yX.A0Q(0, c120955my2, abstractC26048CPr);
                if (!(abstractC26048CPr instanceof C5P)) {
                    if (!(abstractC26048CPr instanceof C5O)) {
                        return C2H5.A0R(c120955my2.A00);
                    }
                    C24534BhL c24534BhL = (C24534BhL) this.A01;
                    C479229a c479229a = (C479229a) this.A00;
                    boolean z4 = this.A02;
                    int iIntValue = ((C5O) abstractC26048CPr).A00.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != zA0Q2) {
                            throw C18N.A16();
                        }
                        C29Y c29y3 = C29X.A02;
                        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC165617oR.A05());
                        C41681s6 c41681s62 = c479229a.A06;
                        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                        c2h4A0V2.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A0B, null, C29T.A03, c24534BhL.A01, null, AbstractC480029j.A08(c2h4A0V2, 2132027494), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q2, false, zA0Q2, false, false, false, false));
                        return C2H5.A0b(c41681s62, c2h4A0V2, c29xA0L);
                    }
                    C29Y c29y4 = C29X.A02;
                    C29X c29xA0L2 = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0r(0, AbstractC165617oR.A06()), 0, AbstractC165617oR.A05());
                    C41681s6 c41681s63 = c479229a.A06;
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
                    String strA08 = AbstractC480029j.A08(c2h4A0V3, 2132027511);
                    MigColorScheme migColorScheme3 = c24534BhL.A01;
                    C29V c29v = C29V.A0B;
                    C29T c29t = C29T.A03;
                    TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                    Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                    EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                    c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme3, null, strA08, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q2, false, zA0Q2, false, false, false, false));
                    c2h4A0V3.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, AbstractC22361AkM.A0P(null, new C22409Al9(8, c24534BhL, z4)), null, enumC49722Gy, C29V.A07, null, c29t, migColorScheme3, null, AbstractC480029j.A08(c2h4A0V3, z4 ? 2132027513 : 2132027512), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, zA0Q2, false, zA0Q2, false, false, false, false));
                    return C2H5.A0b(c41681s63, c2h4A0V3, c29xA0L2);
                }
                C5P c5p = (C5P) abstractC26048CPr;
                String str = c5p.A00;
                String str2 = c5p.A01;
                C1CP c1cpA0Y = AbstractC22363AkO.A0Y(str, c5p.A02);
                if (str2 == null) {
                    str2 = "";
                }
                c1cpA0Y.A0v = str2;
                User user = new User(c1cpA0Y);
                C24534BhL c24534BhL2 = (C24534BhL) this.A01;
                MigColorScheme migColorScheme4 = c24534BhL2.A01;
                boolean z5 = c5p.A03;
                C29707Dx0 c29707Dx02 = new C29707Dx0(5, abstractC26048CPr, c24534BhL2);
                C24750yX.A0G(migColorScheme4, 2);
                C24412BfN c24412BfN2 = new C24412BfN();
                c24412BfN2.A01 = user;
                c24412BfN2.A00 = migColorScheme4;
                c24412BfN2.A03 = z5;
                c24412BfN2.A02 = c29707Dx02;
                c24412BfN = c24412BfN2;
                break;
            default:
                boolean zA1U = AnonymousClass001.A1U(obj);
                String str3 = (String) obj2;
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A01;
                boolean z6 = this.A02;
                Function0 function0 = (Function0) this.A00;
                if (z6) {
                    JWO jwo = imagineVideoViewModel.A0F;
                    ImagineVideoResponse imagineVideoResponseA00 = jwo.A00();
                    if ((imagineVideoResponseA00 instanceof ImagineVideoResponse.Success) && (success = (ImagineVideoResponse.Success) imagineVideoResponseA00) != null) {
                        ImagineVideoGeneration imagineVideoGeneration = success.A00;
                        ImagineVideoGeneration imagineVideoGeneration2 = new ImagineVideoGeneration(imagineVideoGeneration.A02, imagineVideoGeneration.A05, imagineVideoGeneration.A03, imagineVideoGeneration.A07, imagineVideoGeneration.A04, imagineVideoGeneration.A08, str3, imagineVideoGeneration.A01, imagineVideoGeneration.A00);
                        ImagineVideoResponse.Success success2 = new ImagineVideoResponse.Success();
                        success2.A00 = imagineVideoGeneration2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        synchronized (jwo) {
                            int i2 = jwo.A00;
                            if (i2 > 0) {
                                jwo.A01.set(i2 - 1, success2);
                            }
                        }
                        if (((C42034JuE) imagineVideoViewModel.A0Q.getValue()).A0O) {
                            C0WC c0wc = imagineVideoViewModel.A0O;
                            do {
                                value = c0wc.getValue();
                            } while (!c0wc.AH4(value, C42034JuE.A00(null, null, null, (C42034JuE) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -65537, 2047, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                        }
                    }
                    return C0Es.A00;
                }
                imagineVideoViewModel.A06 = false;
                C40932JYm c40932JYm = imagineVideoViewModel.A0H;
                imagineVideoViewModel.A0K(new C41626Jkh(zA1U ? EnumC39807IvE.A05 : EnumC39807IvE.A02, C42764KKl.A00, c40932JYm.A00.getString(zA1U ? 2132026541 : 2132026540), null, null, c40932JYm.A01, null));
                C39012Iek c39012Iek = imagineVideoViewModel.A00;
                if (c39012Iek != null) {
                    imagineVideoViewModel.A0B.unregisterReceiver(c39012Iek);
                    imagineVideoViewModel.A00 = null;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24412BfN;
    }
}
