package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.contentsearch.messengerexternalmedia.model.MessengerExternalMediaResource;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IPv */
/* loaded from: classes8.dex */
public final class C38554IPv extends C1H4 {
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final C53V A03;
    public final C29X A04;
    public final boolean A05;
    public final InterfaceC30059E6w A06;

    public C38554IPv(FbUserSession fbUserSession, C53V c53v, C29X c29x, InterfaceC30059E6w interfaceC30059E6w, int i, int i2, boolean z) {
        C18P.A1I(fbUserSession, interfaceC30059E6w);
        this.A02 = fbUserSession;
        this.A06 = interfaceC30059E6w;
        this.A00 = i;
        this.A01 = i2;
        this.A05 = z;
        this.A03 = c53v;
        this.A04 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Integer num;
        String strA0P;
        MediaResource mediaResourceA0r;
        Cloneable cloneableA03;
        String strA0P2;
        MediaResource mediaResourceA0r2;
        ImmutableList immutableList;
        MediaResource mediaResource;
        C24750yX.A0G(c479229a, 0);
        InterfaceC30059E6w interfaceC30059E6w = this.A06;
        if (interfaceC30059E6w instanceof C42700KHs) {
            C41681s6 c41681s6 = c479229a.A06;
            IT3 it3 = new IT3();
            IJ9 ij9 = new IJ9(it3, c41681s6, 0, 0);
            ij9.A03 = new String[]{"fbUserSession", "sticker", "stickerHeight"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(3);
            ij9.A02 = bitSetA1D;
            ij9.A01 = it3;
            ij9.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            it3.A01 = this.A02;
            bitSetA1D.set(0);
            it3.A02 = (C42700KHs) interfaceC30059E6w;
            bitSetA1D.set(1);
            it3.A00 = this.A00;
            bitSetA1D.set(2);
            ij9.A17(2132033433);
            AbstractC49322Fi.A00(ij9, this.A04);
            AbstractC88894Cm.A05(ij9.A02, ij9.A03, 3);
            ij9.A0D();
            IT3 it32 = ij9.A01;
            C24750yX.A0C(it32);
            return it32;
        }
        if (!(interfaceC30059E6w instanceof MessengerExternalMediaResource)) {
            C18960nH.A0G("MessengerExternalMediaItemComponent", "Received an unsupported media type");
            return null;
        }
        MessengerExternalMediaResource messengerExternalMediaResource = (MessengerExternalMediaResource) interfaceC30059E6w;
        C29X c29xA0U = this.A04;
        if (messengerExternalMediaResource == null || (immutableList = messengerExternalMediaResource.A03) == null || (mediaResource = (MediaResource) AbstractC12100Xa.A0V(immutableList)) == null) {
            num = C0RG.A0C;
        } else {
            int iOrdinal = mediaResource.A0R.ordinal();
            if (iOrdinal == 1 || iOrdinal == 7) {
                num = C0RG.A00;
            } else if (iOrdinal == 0 || iOrdinal == 5) {
                num = C0RG.A01;
            } else {
                C18960nH.A0G("MessengerExternalMediaResourceSpec.TypeHelper", "received an unknown MessengerExternalMediaResource type");
                num = C0RG.A0C;
            }
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C41681s6 c41681s62 = c479229a.A06;
            ImmutableList immutableList2 = messengerExternalMediaResource.A03;
            if (immutableList2.isEmpty() || (mediaResourceA0r = AbstractC93734aB.A0r(immutableList2, 0)) == null || (strA0P = mediaResourceA0r.A0i) == null) {
                strA0P = c41681s62.A0P(2132020798);
            }
            if (c29xA0U != null) {
                C24750yX.A0G(C0RG.A0N, 1);
                C29Y c29y = C29X.A02;
            }
            FbUserSession fbUserSession = this.A02;
            if (c29xA0U == null) {
                C29Y c29y2 = C29X.A02;
                c29xA0U = AbstractC165637oT.A0U(null, strA0P, 0);
            }
            AbstractC93764aE.A0j(1, fbUserSession, messengerExternalMediaResource, c29xA0U);
            C195559Kc c195559Kc = new C195559Kc();
            c195559Kc.A00 = fbUserSession;
            c195559Kc.A02 = messengerExternalMediaResource;
            c195559Kc.A01 = c29xA0U;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            cloneableA03 = c195559Kc;
        } else if (iIntValue != 1) {
            C18960nH.A0G("MessengerExternalMediaItemComponent", "Received a MediaResource that is not a video or image");
            C41681s6 c41681s63 = c479229a.A06;
            cloneableA03 = C2H5.A03(c41681s63, AbstractC165627oS.A0V(c41681s63));
        } else {
            C41681s6 c41681s64 = c479229a.A06;
            C38660IUb c38660IUb = new C38660IUb();
            IJ8 ij8 = new IJ8(c38660IUb, c41681s64, 0, 0);
            ij8.A03 = new String[]{"fbUserSession", "media"};
            BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
            ij8.A02 = bitSetA1D2;
            ij8.A01 = c38660IUb;
            ij8.A00 = c41681s64;
            bitSetA1D2.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c38660IUb.A02 = this.A02;
            bitSetA1D2.set(0);
            c38660IUb.A04 = messengerExternalMediaResource;
            bitSetA1D2.set(1);
            c38660IUb.A06 = this.A05;
            ImmutableList immutableList3 = messengerExternalMediaResource.A03;
            if (immutableList3.isEmpty() || (mediaResourceA0r2 = AbstractC93734aB.A0r(immutableList3, 0)) == null || (strA0P2 = mediaResourceA0r2.A0i) == null) {
                strA0P2 = c41681s64.A0P(2132020798);
            }
            ij8.A2L(strA0P2);
            C53V c53v = this.A03;
            C38660IUb c38660IUb2 = ij8.A01;
            c38660IUb2.A03 = c53v;
            c38660IUb2.A05 = true;
            AbstractC49322Fi.A00(ij8, c29xA0U);
            int i = this.A00;
            if (i != -1) {
                ij8.A01.A00 = i;
            }
            int i2 = this.A01;
            if (i2 != -1) {
                ij8.A01.A01 = i2;
            }
            AbstractC88894Cm.A05(ij8.A02, ij8.A03, 2);
            ij8.A0D();
            Cloneable cloneable = ij8.A01;
            C24750yX.A0F(cloneable);
            cloneableA03 = cloneable;
        }
        return (C1GB) cloneableA03;
    }
}
