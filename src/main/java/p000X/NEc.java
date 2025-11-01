package p000X;

import com.facebook.payments.p2p.logging.P2pPaymentsLoggingExtraData;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NEc {
    public final C47P A00 = AbstractC44812L6r.A0r();

    public static MZp A00(N2Z n2z, String str) {
        MZp mZpA04 = C45074LNr.A04(str);
        mZpA04.A00(n2z.A00);
        mZpA04.A01(n2z.A01);
        mZpA04.A06(n2z.A05);
        mZpA04.A08(n2z.A07);
        ImmutableList immutableList = n2z.A03;
        if (immutableList != null) {
            mZpA04.A00.A0E("target_user_ids", immutableList.toString());
        }
        mZpA04.A00.A0E(TraceFieldType.RequestID, n2z.A08);
        mZpA04.A00.A0E("sender_user_id", n2z.A09);
        mZpA04.A09(n2z.A0A);
        mZpA04.A0A(n2z.A0B);
        String str2 = n2z.A0C;
        if (!AbstractC29281Ij.A0A(str2)) {
            mZpA04.A00.A0E("theme_type", str2);
        }
        mZpA04.A00.A0E("offline_threading_id", n2z.A06);
        P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = n2z.A02;
        if (p2pPaymentsLoggingExtraData != null) {
            String str3 = p2pPaymentsLoggingExtraData.A01;
            if (str3 != null) {
                mZpA04.A06(str3);
            }
            String str4 = p2pPaymentsLoggingExtraData.A00;
            if (str4 != null) {
                mZpA04.A00.A0E("currency", str4);
            }
            String str5 = p2pPaymentsLoggingExtraData.A02;
            if (str5 != null) {
                mZpA04.A00.A0E("raw_amount", str5);
            }
            String str6 = p2pPaymentsLoggingExtraData.A04;
            if (str6 != null) {
                mZpA04.A00.A0E("sender_user_id", str6);
            }
            String str7 = p2pPaymentsLoggingExtraData.A05;
            if (str7 != null) {
                mZpA04.A00.A0E("target_user_ids", str7);
            }
            String str8 = p2pPaymentsLoggingExtraData.A06;
            if (str8 != null) {
                mZpA04.A09(str8);
            }
            String str9 = p2pPaymentsLoggingExtraData.A07;
            if (str9 != null) {
                mZpA04.A0A(str9);
            }
            if (p2pPaymentsLoggingExtraData.A08 != null) {
                mZpA04.A0A(str9);
            }
            String str10 = p2pPaymentsLoggingExtraData.A09;
            if (str10 != null) {
                mZpA04.A08(str10);
            }
            String str11 = p2pPaymentsLoggingExtraData.A03;
            if (str11 != null) {
                mZpA04.A00.A0E(TraceFieldType.RequestID, str11);
            }
        }
        Long l = n2z.A04;
        if (l != null) {
            mZpA04.A00.A0D("thread_id", l.longValue());
        }
        return mZpA04;
    }

    public P2pPaymentsLoggingExtraData A01(String str) {
        if (str == null) {
            P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = new P2pPaymentsLoggingExtraData();
            p2pPaymentsLoggingExtraData.A00 = null;
            p2pPaymentsLoggingExtraData.A01 = null;
            p2pPaymentsLoggingExtraData.A02 = null;
            p2pPaymentsLoggingExtraData.A03 = null;
            p2pPaymentsLoggingExtraData.A04 = null;
            p2pPaymentsLoggingExtraData.A05 = null;
            p2pPaymentsLoggingExtraData.A06 = null;
            p2pPaymentsLoggingExtraData.A07 = null;
            p2pPaymentsLoggingExtraData.A08 = null;
            p2pPaymentsLoggingExtraData.A09 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return p2pPaymentsLoggingExtraData;
        }
        try {
            return (P2pPaymentsLoggingExtraData) this.A00.A0S(str, P2pPaymentsLoggingExtraData.class);
        } catch (IOException unused) {
            P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData2 = new P2pPaymentsLoggingExtraData();
            p2pPaymentsLoggingExtraData2.A00 = null;
            p2pPaymentsLoggingExtraData2.A01 = null;
            p2pPaymentsLoggingExtraData2.A02 = null;
            p2pPaymentsLoggingExtraData2.A03 = null;
            p2pPaymentsLoggingExtraData2.A04 = null;
            p2pPaymentsLoggingExtraData2.A05 = null;
            p2pPaymentsLoggingExtraData2.A06 = null;
            p2pPaymentsLoggingExtraData2.A07 = null;
            p2pPaymentsLoggingExtraData2.A08 = null;
            p2pPaymentsLoggingExtraData2.A09 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return p2pPaymentsLoggingExtraData2;
        }
    }
}
