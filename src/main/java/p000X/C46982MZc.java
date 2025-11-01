package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.payments.decorator.PaymentsDecoratorParams;
import com.facebook.payments.receipt.PaymentsReceiptActivity;
import com.facebook.payments.receipt.model.ReceiptCommonParams;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;

/* renamed from: X.MZc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46982MZc {
    public Context A00;
    public C46949MXq A01;
    public C48663NFh A02;
    public C6UO A03;
    public NvZ A04;
    public NvZ A05;
    public C40863JVp A06;
    public InterfaceC12750aj A07;

    public void A00(Context context, FbUserSession fbUserSession, I8B i8b, ML3 ml3, C40972Ja1 c40972Ja1, Integer num) {
        C48663NFh c48663NFh;
        MFC mfc;
        String str;
        String strAXD = i8b.AXD();
        if (strAXD != null) {
            C40863JVp c40863JVp = this.A06;
            C6UO c6uo = c40863JVp.A00;
            LBJ lbj = LBJ.A01;
            c6uo.A02(fbUserSession, LBH.A05, LBI.RECEIVE, lbj);
            ListenableFuture listenableFutureBPq = this.A05.BPq(context, null, c40863JVp.A00(c40972Ja1), ml3, i8b, c40972Ja1.A0H);
            if (!strAXD.equals("P2P_OPEN_RECEIPT")) {
                if (strAXD.equals("MFS_OPEN_NUX")) {
                    c48663NFh = this.A02;
                    mfc = MFC.A00;
                }
                C1E6.A0D(new LGU(15, context, fbUserSession, this), listenableFutureBPq);
            }
            c48663NFh = this.A02;
            mfc = MFC.A0A;
            switch (num.intValue()) {
                case 0:
                    str = "p2p_receive";
                    break;
                case 1:
                    str = "p2p_request_ack";
                    break;
                default:
                    str = "p2p_settings";
                    break;
            }
            c48663NFh.A01(c40972Ja1.A04, mfc, str, null);
            C1E6.A0D(new LGU(15, context, fbUserSession, this), listenableFutureBPq);
        }
    }

    public void A01(Context context, FbUserSession fbUserSession, ML3 ml3, C40972Ja1 c40972Ja1, Integer num) {
        String str;
        C48663NFh c48663NFh = this.A02;
        MFC mfc = MFC.A08;
        switch (num.intValue()) {
            case 0:
                str = "p2p_receive";
                break;
            case 1:
                str = "p2p_request_ack";
                break;
            default:
                str = "p2p_settings";
                break;
        }
        String str2 = c40972Ja1.A0H;
        c48663NFh.A01(c40972Ja1.A04, mfc, str, str2);
        A02(fbUserSession, ml3, c40972Ja1);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        SY0 sy0 = SY0.A0K;
        MG5 mg5 = MG5.P2P;
        HashSet hashSetA0e = AbstractC93764aE.A0e("receiptStyle", hashSetA0x, hashSetA0x);
        C2N6.A07(str2, "productId");
        Object obj = HTY.A01;
        ReceiptCommonParams receiptCommonParams = new ReceiptCommonParams(PaymentsDecoratorParams.A01(), new ReceiptComponentControllerParams(sy0, mg5, str2, hashSetA0e), null);
        Intent intentA00 = this.A01.A00(context, PaymentsReceiptActivity.A1A(context, (ViewerContext) this.A07.get(), receiptCommonParams), fbUserSession, EnumC46592MHa.ORION_SEND);
        if (intentA00 != null) {
            AbstractC44814L6t.A10(intentA00, context);
        }
    }

    public void A02(FbUserSession fbUserSession, ML3 ml3, C40972Ja1 c40972Ja1) {
        C40863JVp c40863JVp = this.A06;
        C6UO c6uo = c40863JVp.A00;
        LBJ lbj = LBJ.A01;
        c6uo.A02(fbUserSession, LBH.A05, LBI.RECEIVE, lbj);
        N2Z n2zA00 = c40863JVp.A00(c40972Ja1);
        C6UO c6uo2 = this.A03;
        MZp mZpA00 = NEc.A00(n2zA00, "action_click");
        mZpA00.A02(ml3);
        c6uo2.A06(mZpA00);
    }
}
