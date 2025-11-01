package p000X;

import android.graphics.RectF;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.host.applinks.AppLinksTransportProvider;
import java.util.List;

/* renamed from: X.L7u */
/* loaded from: classes9.dex */
public class C44837L7u extends AbstractC50878OgF {
    public final C83373ty A00;

    public C44837L7u(int i, int i2, int i3, int i4) {
        this.A00 = new C83373ty(i3, i, i2, i4, -1, false);
    }

    @Override // p000X.AbstractC50878OgF
    public C83373ty A01() {
        int iA00;
        int iA002;
        int iA003;
        int iA004;
        int i;
        int i2;
        float f;
        int i3;
        int i4;
        if (!(this instanceof C46239LuX)) {
            if (this instanceof C46241LuZ) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((C46241LuZ) this).A00;
                iA00 = C18N.A03(mobileConfigUnsafeContext, 36594822169496062L);
                iA002 = C18N.A03(mobileConfigUnsafeContext, 36594822169299451L);
                iA003 = C18N.A03(mobileConfigUnsafeContext, 36594822169364988L);
                iA004 = C18N.A03(mobileConfigUnsafeContext, 36594822169430525L);
            } else if (this instanceof C46242Lua) {
                C46242Lua c46242Lua = (C46242Lua) this;
                C50931OhD c50931OhD = (C50931OhD) c46242Lua.A02.get();
                MediaResource mediaResource = c46242Lua.A00;
                C48097Mte c48097MteA02 = ((C46236LuU) c46242Lua.A01.get()).A02(mediaResource, c50931OhD.AT6(mediaResource.A0G));
                if (c48097MteA02 != null) {
                    i = c48097MteA02.A02;
                    i2 = c48097MteA02.A00 * 1024;
                    f = c48097MteA02.A01;
                } else {
                    i = AppLinksTransportProvider.DATAX_OUTGOING_MTU;
                    i2 = 880640;
                    f = 30.0f;
                }
                i3 = 10;
                i4 = 1;
            } else {
                if (!(this instanceof C46240LuY)) {
                    return this.A00;
                }
                C0M4 c0m4 = ((C46240LuY) this).A00;
                iA00 = C1Vd.A00(AbstractC47618MlN.A03, C18N.A0N(c0m4), 1280);
                iA002 = C1Vd.A00(AbstractC47618MlN.A00, C18N.A0N(c0m4), 3500000);
                iA003 = C1Vd.A00(AbstractC47618MlN.A01, C18N.A0N(c0m4), 30);
                iA004 = C1Vd.A00(AbstractC47618MlN.A02, C18N.A0N(c0m4), 2);
            }
            return new C83373ty(iA003, iA00, iA002, iA004, -1, true);
        }
        i = 480;
        i2 = 131072;
        f = 10.0f;
        i3 = 10;
        i4 = -1;
        return new C83373ty(f, i, i2, i3, i4, false);
    }

    @Override // p000X.AbstractC50878OgF
    public C50932OhE A02(RectF rectF, EFY efy, Op0 op0, List list, float f, int i, boolean z) {
        AbstractC22360AkL.A1O(rectF, op0);
        C24750yX.A0G(list, 6);
        return super.A02(rectF, efy, op0, list, f, i, z);
    }
}
