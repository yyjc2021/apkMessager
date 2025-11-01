package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9P4, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImageAttachmentData A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A02;

    public C9P4() {
        super("MessageSelfieStickerComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(ConstantsKt.CAMERA_ID_FRONT));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        ImageAttachmentData imageAttachmentData = this.A01;
        InterfaceC187048r6 interfaceC187048r6 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, imageAttachmentData, interfaceC187048r6);
        C9PH c9ph = new C9PH();
        C9JD c9jd = new C9JD(c9ph, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "imageAttachmentData"};
        c9jd.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c9jd.A02 = bitSetA1D;
        c9jd.A01 = c9ph;
        c9jd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9ph.A00 = fbUserSession;
        bitSetA1D.set(0);
        c9ph.A01 = imageAttachmentData;
        AbstractC93744aC.A1G(c9jd, bitSetA1D, strArr, 1, 2);
        C9PH c9ph2 = c9jd.A01;
        C24750yX.A0C(c9ph2);
        C65w c65wA05 = C1289865v.A05(c41681s6);
        c65wA05.A2Q(fbUserSession);
        c65wA05.A2R(c9ph2);
        c65wA05.A2P(interfaceC187048r6.BJE());
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f190119) / 2;
        C1289965x c1289965x = new C1289965x();
        c1289965x.A00(dimensionPixelSize);
        c65wA05.A01.A05 = new C1290065y(c1289965x);
        return c65wA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A02};
    }
}
