package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G66 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public GCD A0F;
    public C35572GuZ A0G;
    public C32748Fal A0H;
    public C26956CmK A0I;

    public static final FgJ A00(ThreadSummary threadSummary, G66 g66, InterfaceC36392HQr interfaceC36392HQr) {
        C32748Fal c32748Fal = g66.A0H;
        C2N6.A07(c32748Fal, "groupSettingClickListener");
        List listA1H = AbstractC16250gj.A1H(new C27584Cy3(6, interfaceC36392HQr.BGu()), new C27584Cy3(0, interfaceC36392HQr.AYd()), new C27584Cy3(5, interfaceC36392HQr.Ayx()), new C27584Cy3(4, interfaceC36392HQr.B2H()));
        C24750yX.A0K(listA1H, AbstractC44809L6o.A00(1));
        C2N6.A07(listA1H, "groupSettingOptions");
        ThreadKey threadKey = threadSummary.A0i;
        int iB2T = threadKey.A17() ? threadSummary.B2T() : ((C30400ELj) C273418w.A0D(g66.A07)).A01(threadKey);
        FgJ fgJ = new FgJ();
        C2N6.A07(c32748Fal, "groupSettingClickListener");
        fgJ.A01 = c32748Fal;
        C2N6.A07(listA1H, "groupSettingOptions");
        fgJ.A02 = listA1H;
        fgJ.A00 = iB2T;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return fgJ;
    }
}
