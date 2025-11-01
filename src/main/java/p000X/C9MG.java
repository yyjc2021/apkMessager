package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.messagepicker.model.MessagePickerPageData;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MG */
/* loaded from: classes5.dex */
public final class C9MG extends C1H4 {
    public FbUserSession A00;
    public C205689pL A01;
    public C199899cf A02;
    public MessagePickerPageData A03;
    public C208279uh A04;
    public ThreadViewColorScheme A05;
    public InterfaceC36401HRb A06;
    public InterfaceC165487o4 A07;
    public InterfaceC22249AiT A08;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21699AXm.A00);
        C2JI.A00(c479229a, new C29691Dwk(7, this, c2jgA00), new Object[]{this.A02});
        C168337u4 c168337u4 = (C168337u4) C2J4.A00(c479229a, new C21742AZd(this, 18), new Object[0]);
        C52082Sn c52082Sn = new C52082Sn();
        C41681s6 c41681s6 = c479229a.A06;
        Context contextA00 = C41681s6.A00(c41681s6);
        C96T c96t = new C96T(contextA00);
        C168397uA c168397uA = new C168397uA(c41681s6, new C168387u9());
        c168397uA.A2P(this.A00);
        c168397uA.A2S(this.A08);
        c168397uA.A2R(this.A07);
        C168387u9 c168387u9 = c168397uA.A01;
        c168387u9.A0T = c168337u4;
        c168387u9.A0V = new C144736pJ(c52082Sn, 1);
        c168387u9.A0K = c52082Sn;
        c168387u9.A0m = true;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C93954aZ c93954aZ = null;
        c168397uA.A2Q(C2H5.A0q(c41681s6, AbstractC165637oT.A0J(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, AbstractC165607oQ.A0f(0), 2)), 16.0d, 0)));
        C29X c29xA0P = AbstractC165637oT.A0P(AbstractC165637oT.A0Q(null, num, c96t.BHC(contextA00), 2), C0RG.A01, 0);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C93934aX c93934aXA05 = C93914aV.A05(c2h4A0V2.A00);
        c93934aXA05.A2T(this.A05.A0E);
        MessagePickerPageData messagePickerPageData = this.A03;
        c93934aXA05.A2X(messagePickerPageData.A02);
        c93934aXA05.A2V(this.A06);
        String str = messagePickerPageData.A03;
        if (str != null) {
            boolean zIsEmpty = ((ImmutableMap) c2jgA00.A00()).isEmpty();
            int i = AbstractC93944aY.A00;
            LightColorScheme.A00();
            String strA00 = AbstractC44809L6o.A00(156);
            MigColorScheme migColorScheme = this.A05.A0E;
            C24750yX.A0C(migColorScheme);
            c93954aZ = new C93954aZ(null, new DSI(this, 69), migColorScheme, str, strA00, "", null, zIsEmpty);
        }
        c93934aXA05.A2W(c93954aZ);
        c93934aXA05.A2c(true);
        c93934aXA05.A2a(false);
        c93934aXA05.A2Z(false);
        AbstractC165627oS.A1G(c93934aXA05.A2N(), c41681s62, c2h4A0V2, c2h4A0V);
        c2h4A0V.A00(c168397uA.A2N());
        String str2 = messagePickerPageData.A01;
        String str3 = messagePickerPageData.A00;
        Object objA00 = c2jgA00.A00();
        C24750yX.A0C(objA00);
        boolean z = !((Map) objA00).isEmpty();
        DS2 ds2 = new DS2(4, this, z);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme2 = this.A05.A0E;
        C24750yX.A0C(migColorScheme2);
        C18O.A1O(fbUserSession, 1, str2);
        C9LZ c9lz = new C9LZ();
        c9lz.A00 = fbUserSession;
        c9lz.A05 = z;
        c9lz.A02 = migColorScheme2;
        c9lz.A01 = ds2;
        c9lz.A03 = str3;
        c9lz.A04 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c9lz, c41681s6, c2h4A0V, c29xA0P);
    }
}
