package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Map;
import java.util.concurrent.TimeoutException;

/* renamed from: X.EMi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30420EMi implements InterfaceC36380HQf {
    public static final String A03;
    public static final String A04;
    public static final String A05;
    public FbUserSession A00;
    public C273418w A01;
    public Map A02;

    static {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("SearchDataSourceLoadFailure:%s", "timeout");
        C24750yX.A0C(strLocaleSafe);
        A04 = strLocaleSafe;
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("SearchDataSourceLoadFailure:%s", "error");
        C24750yX.A0C(strLocaleSafe2);
        A03 = strLocaleSafe2;
        String strLocaleSafe3 = StringFormatUtil.formatStrLocaleSafe("SearchDataSourceLoadFailure:%s", XplatRemoteAsset.UNKNOWN);
        C24750yX.A0C(strLocaleSafe3);
        A05 = strLocaleSafe3;
    }

    @Override // p000X.InterfaceC36380HQf
    public void CCP(InterfaceC36393HQs interfaceC36393HQs, Exception exc) {
        String str;
        String str2;
        Object obj = this.A02.get(interfaceC36393HQs);
        if (obj == null) {
            throw AnonymousClass001.A0O();
        }
        String strAxF = ((C4BU) obj).AxF();
        if (strAxF == null) {
            C18960nH.A0N("DataSourceLoadFailureLoggingCallback", "No section type in map for data source! %s", interfaceC36393HQs);
            return;
        }
        boolean z = exc instanceof TimeoutException;
        if (z) {
            str = A04;
            str2 = "Data Source (%s) load timed out";
        } else if (exc != null) {
            str = A03;
            str2 = "Data Source (%s) load failed with error";
        } else {
            str = A05;
            str2 = "Data Source (%s) load failed with unknown error";
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, strAxF);
        C18960nH.A0H(str, strLocaleSafe, exc);
        if (z) {
            return;
        }
        C0NH c0nhA06 = C273418w.A06(this.A01);
        C09E c09eA01 = C09D.A01(str, strLocaleSafe);
        c09eA01.A04 = exc;
        c0nhA06.DBH(new C09D(c09eA01));
    }

    @Override // p000X.InterfaceC36380HQf
    public void CQW(EnumC32530FOg enumC32530FOg, InterfaceC36393HQs interfaceC36393HQs, G65 g65, Integer num, Object obj, String str, int i, boolean z) {
    }

    @Override // p000X.InterfaceC36380HQf
    public void CSN(G65 g65, Object obj) {
    }

    @Override // p000X.InterfaceC36380HQf
    public void CTs(InterfaceC36393HQs interfaceC36393HQs, G65 g65, Object obj) {
    }
}
