package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class JYE {
    public Context A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C40813JTo A04;
    public String A05;
    public String A06;

    public static final InterfaceC44532KyE A00(JYE jye) {
        QuicksilverWebviewService quicksilverWebviewServiceA00;
        FbUserSession fbUserSession = C19p.A07;
        return (((C48412N3v) C273418w.A0D(jye.A02)).A0H || ((quicksilverWebviewServiceA00 = ((C48412N3v) C273418w.A0D(jye.A02)).A00()) != null && quicksilverWebviewServiceA00.A0E() && ((C8IE) C273418w.A0D(AbstractC29061Hl.A02(C273418w.A04(jye.A03), 67894))).A0E)) ? ((C48412N3v) C273418w.A0D(jye.A02)).A00 : ((C48285Myc) C273418w.A0D(jye.A01)).A00();
    }

    @NeverInline
    public final void A01(String str, Object obj) {
        InterfaceC44532KyE interfaceC44532KyEA00 = A00(this);
        if (interfaceC44532KyEA00 != null) {
            if (str.length() != 0) {
                C40813JTo c40813JTo = this.A04;
                C24750yX.A0F(c40813JTo);
                ((N1m) C273418w.A0D(c40813JTo.A04)).A00(str, obj);
            }
            interfaceC44532KyEA00.AOn();
        }
    }

    public final void A02(String str, String str2, String str3) {
        InterfaceC44532KyE interfaceC44532KyEA00 = A00(this);
        if (interfaceC44532KyEA00 != null) {
            if (str.length() != 0) {
                C40813JTo c40813JTo = this.A04;
                C24750yX.A0F(c40813JTo);
                N1m n1m = (N1m) C273418w.A0D(c40813JTo.A04);
                GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                C24750yX.A0F(str3);
                n1m.A01(str, str2, graphQLStringDefUtilA00.AVe("GraphQLInstantGamesErrorCode", str3));
            }
            interfaceC44532KyEA00.AOn();
        }
    }
}
