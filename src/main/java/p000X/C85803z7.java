package p000X;

import com.facebook.tigon.TigonError;
import com.facebook.tigon.iface.FacebookLoggingRequestInfo;
import com.facebook.tigon.iface.RedirectRequestInfo;
import com.facebook.tigon.iface.TigonErrorCode;
import com.facebook.tigon.iface.TigonRequestBuilder;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.3z7 */
/* loaded from: classes3.dex */
public final class C85803z7 {
    public static final C86113ze A00(C85813z8 c85813z8) {
        HashMap mapA04 = AbstractC90914Me.A00.A04(c85813z8);
        C86113ze c86113ze = new C86113ze();
        c86113ze.A00 = mapA04;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c86113ze;
    }

    public static final C92064Se A01(C85813z8 c85813z8) {
        long jA01 = C85793z6.A01(c85813z8);
        C92064Se c92064Se = new C92064Se();
        c92064Se.A00 = jA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c92064Se;
    }

    public final TigonError A02(byte[] bArr, int i) {
        C24750yX.A0G(bArr, 0);
        C85813z8 c85813z8 = new C85813z8(bArr, i);
        C85793z6 c85793z6 = AbstractC90914Me.A00;
        return new TigonError(TigonErrorCode.Companion.fromValue(C85793z6.A00(c85813z8)), c85793z6.A03(c85813z8), C85793z6.A00(c85813z8), c85793z6.A03(c85813z8));
    }

    public final TigonRequestBuilder.TigonRequestImpl A03(byte[] bArr, int i) {
        C61532qi c61532qi;
        C24750yX.A0G(bArr, 0);
        C85813z8 c85813z8 = new C85813z8(bArr, i);
        C85793z6 c85793z6 = AbstractC90914Me.A00;
        String strA03 = c85793z6.A03(c85813z8);
        String strA032 = c85793z6.A03(c85813z8);
        HashMap mapA04 = c85793z6.A04(c85813z8);
        C61262qA c61262qA = new C61262qA(c85813z8.A00(), C85793z6.A02(c85813z8));
        boolean zA02 = C85793z6.A02(c85813z8);
        boolean zA022 = C85793z6.A02(c85813z8);
        long jA01 = C85793z6.A01(c85813z8);
        long jA012 = C85793z6.A01(c85813z8);
        long jA013 = C85793z6.A01(c85813z8);
        EnumC61472qa enumC61472qa = (EnumC61472qa) EnumC61472qa.A00.get(Integer.valueOf(C85793z6.A00(c85813z8)));
        if (enumC61472qa == null) {
            enumC61472qa = EnumC61472qa.A0E;
        }
        EnumC61312qG enumC61312qG = (EnumC61312qG) EnumC61312qG.A00.get(Integer.valueOf(C85793z6.A00(c85813z8)));
        if (enumC61312qG == null) {
            enumC61312qG = EnumC61312qG.A04;
        }
        String strA033 = c85793z6.A03(c85813z8);
        int iA00 = C85793z6.A00(c85813z8);
        long jA014 = C85793z6.A01(c85813z8);
        C61422qU c61422qU = null;
        FacebookLoggingRequestInfo facebookLoggingRequestInfo = C85793z6.A02(c85813z8) ? new FacebookLoggingRequestInfo(c85793z6.A03(c85813z8), c85793z6.A03(c85813z8), c85793z6.A03(c85813z8)) : null;
        C61492qe c61492qe = C85793z6.A02(c85813z8) ? new C61492qe(C85793z6.A00(c85813z8), C85793z6.A00(c85813z8), C85793z6.A00(c85813z8), C85793z6.A02(c85813z8), C85793z6.A02(c85813z8), C85793z6.A02(c85813z8), C85793z6.A02(c85813z8)) : null;
        C61622qr c61622qr = C85793z6.A02(c85813z8) ? new C61622qr(2, new C61372qO(c85793z6.A03(c85813z8), c85793z6.A04(c85813z8)), c85793z6.A04(c85813z8)) : null;
        RedirectRequestInfo redirectRequestInfo = C85793z6.A02(c85813z8) ? new RedirectRequestInfo(C85793z6.A02(c85813z8), C85793z6.A00(c85813z8)) : null;
        C61272qB c61272qB = C85793z6.A02(c85813z8) ? new C61272qB(c85793z6.A03(c85813z8), c85793z6.A04(c85813z8), C85793z6.A02(c85813z8), C85793z6.A02(c85813z8)) : null;
        C61502qf c61502qf = C85793z6.A02(c85813z8) ? new C61502qf(c85793z6.A04(c85813z8)) : null;
        if (C85793z6.A02(c85813z8)) {
            HashMap mapA042 = c85793z6.A04(c85813z8);
            c61532qi = new C61532qi();
            c61532qi.A00 = C05A.A04(mapA042);
        } else {
            c61532qi = null;
        }
        if (C85793z6.A02(c85813z8)) {
            boolean zA023 = C85793z6.A02(c85813z8);
            String strA034 = c85793z6.A03(c85813z8);
            String strA035 = c85793z6.A03(c85813z8);
            String strA036 = c85793z6.A03(c85813z8);
            String strA037 = c85793z6.A03(c85813z8);
            String strA038 = c85793z6.A03(c85813z8);
            String strA039 = c85793z6.A03(c85813z8);
            int iA002 = C85793z6.A00(c85813z8);
            c61422qU = new C61422qU();
            c61422qU.A07 = zA023;
            c61422qU.A04 = strA034;
            c61422qU.A05 = strA035;
            c61422qU.A06 = strA036;
            c61422qU.A03 = strA037;
            c61422qU.A01 = strA038;
            c61422qU.A02 = strA039;
            c61422qU.A00 = iA002;
        }
        TigonRequestBuilder tigonRequestBuilder = new TigonRequestBuilder(strA03, strA032);
        tigonRequestBuilder.addHeaders(mapA04);
        tigonRequestBuilder.setHttpPriority(c61262qA);
        tigonRequestBuilder.retryable = zA02;
        tigonRequestBuilder.replaySafe = zA022;
        tigonRequestBuilder.setConnectionTimeoutMS(jA01);
        tigonRequestBuilder.setIdleTimeoutMS(jA012);
        tigonRequestBuilder.setRequestTimeoutMS(jA013);
        tigonRequestBuilder.requestCategory = enumC61472qa;
        tigonRequestBuilder.purpose = enumC61312qG;
        tigonRequestBuilder.setLoggingId(strA033);
        tigonRequestBuilder.startupStatusOnAdded = iA00;
        tigonRequestBuilder.addedToMiddlewareSinceEpochMS = jA014;
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A01, facebookLoggingRequestInfo);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A07, c61492qe);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A02, c61622qr);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A04, redirectRequestInfo);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A08, c61272qB);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A05, c61502qf);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A06, c61532qi);
        tigonRequestBuilder.addLayerInformation(AbstractC61222q5.A09, c61422qU);
        return new TigonRequestBuilder.TigonRequestImpl(tigonRequestBuilder);
    }
}
