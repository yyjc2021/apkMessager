package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;

/* renamed from: X.Bmu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24879Bmu extends C1H4 {
    public static final CallerContext A01 = CallerContext.A0B("StackedImagePreviewComponent");
    public List A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Context context;
        float f;
        float fA00;
        C24750yX.A0G(c479229a, 0);
        List list = this.A00;
        List listA0p = AbstractC12100Xa.A0p(list, 3);
        int size = list.size();
        C29Y c29y = C29X.A02;
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0B, 0, AbstractC22359AkK.A06());
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0J(AbstractC22361AkM.A0J(c29xA0Q, AbstractC22360AkL.A00(resourcesA09, C01882._name_removed__res_0x7f190063), 0), AbstractC22360AkL.A00(resourcesA09, C01882._name_removed__res_0x7f19005b), 0), C0RG.A0Y, C2GD.RELATIVE, 1);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = 0;
        for (Object obj : listA0p) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            MediaResource mediaResource = (MediaResource) obj;
            C41681s6 c41681s62 = c2h4A0V.A00;
            float f2 = 0.0f;
            if (size != 1) {
                f = 36.0f;
                context = c41681s62.A0C;
                float fA002 = AbstractC22360AkL.A00(context.getResources(), C01882._name_removed__res_0x7f19001a);
                if (size != 2) {
                    if (i == 0) {
                        f = 24.0f;
                        fA00 = ((fA002 - f) / 2.0f) - 2.0f;
                    } else if (i != 1) {
                        fA00 = (fA002 - 36.0f) / 2.0f;
                        f2 = 14.0f;
                    } else {
                        f = 32.0f;
                        fA00 = ((fA002 - 32.0f) / 2.0f) - 1.0f;
                        f2 = 6.0f;
                    }
                } else if (i == 0) {
                    f = 28.0f;
                    fA00 = ((fA002 - f) / 2.0f) - 2.0f;
                } else {
                    fA00 = (fA002 - 36.0f) / 2.0f;
                    f2 = 8.0f;
                }
            } else {
                context = c41681s62.A0C;
                f = 40.0f;
                fA00 = (AbstractC22360AkL.A00(context.getResources(), C01882._name_removed__res_0x7f19001a) - 40.0f) / 2.0f;
            }
            Float fValueOf = Float.valueOf(f);
            Float fValueOf2 = Float.valueOf(f2);
            Float fValueOf3 = Float.valueOf(fA00);
            float fFloatValue = fValueOf.floatValue();
            float fFloatValue2 = fValueOf2.floatValue();
            float fFloatValue3 = fValueOf3.floatValue();
            float f3 = 0.0f;
            if (size != 1) {
                if (size != 2) {
                    if (i == 0) {
                        f3 = -8.0f;
                    } else if (i != 1 && i == 2) {
                        f3 = 8.0f;
                    }
                } else if (i == 0) {
                    f3 = -6.0f;
                } else if (i == 1) {
                    f3 = 6.0f;
                }
            }
            C53G c53gA0P = AbstractC165627oS.A0P();
            Resources resources = context.getResources();
            AbstractC165607oQ.A1J(c53gA0P, resources.getDimension(C01882._name_removed__res_0x7f19001b));
            C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0P);
            C53E c53eA06 = C53C.A06(c41681s62);
            c53eA06.A2P(mediaResource.A0G);
            c53eA06.A2T(A01);
            c53eA06.A2R(c53fA0G);
            c53eA06.A0p(fFloatValue);
            c53eA06.A0a(fFloatValue);
            c53eA06.A0R();
            c53eA06.A1v(AnonymousClass277.START, fFloatValue2);
            c53eA06.A13(fFloatValue3);
            c53eA06.A0j(f3);
            C1287564u c1287564u = new C1287564u(c41681s62);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c1287564u.A07(anonymousClass277, AbstractC22360AkL.A00(resources, C01882._name_removed__res_0x7f190008));
            c1287564u.A08(anonymousClass277, C41601rw.A02.A00(context));
            c53eA06.A1U(c1287564u.A01());
            AbstractC165627oS.A1E(c53eA06, c2h4A0V);
            i = i2;
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA01);
    }
}
