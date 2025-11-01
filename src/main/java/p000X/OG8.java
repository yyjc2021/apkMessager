package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* loaded from: classes9.dex */
public final class OG8 implements Runnable {
    public static final String __redex_internal_original_name = "ShowConfirmationUIAndSubmitReportImplementation$evaluate$1$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ AbstractC36523HXa A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ GQ8 A03;
    public final /* synthetic */ C36624HaZ A04;
    public final /* synthetic */ InterfaceC44543KyP A05;
    public final /* synthetic */ InterfaceC44543KyP A06;
    public final /* synthetic */ InterfaceC44543KyP A07;
    public final /* synthetic */ InterfaceC44543KyP A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;
    public final /* synthetic */ String A0D;
    public final /* synthetic */ String A0E;
    public final /* synthetic */ List A0F;

    public OG8(FbUserSession fbUserSession, AbstractC36523HXa abstractC36523HXa, C273418w c273418w, GQ8 gq8, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2, InterfaceC44543KyP interfaceC44543KyP3, InterfaceC44543KyP interfaceC44543KyP4, String str, String str2, String str3, String str4, String str5, String str6, List list) {
        this.A01 = abstractC36523HXa;
        this.A0E = str;
        this.A0D = str2;
        this.A0A = str3;
        this.A09 = str4;
        this.A02 = c273418w;
        this.A07 = interfaceC44543KyP;
        this.A04 = c36624HaZ;
        this.A03 = gq8;
        this.A00 = fbUserSession;
        this.A0C = str5;
        this.A0F = list;
        this.A0B = str6;
        this.A08 = interfaceC44543KyP2;
        this.A06 = interfaceC44543KyP3;
        this.A05 = interfaceC44543KyP4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A02)).A04(this.A01.A00);
        c23061AwOA04.A0P(this.A0E);
        c23061AwOA04.A0J(this.A0D);
        String str = this.A0A;
        InterfaceC44543KyP interfaceC44543KyP = this.A07;
        C36624HaZ c36624HaZ = this.A04;
        GQ8 gq8 = this.A03;
        FbUserSession fbUserSession = this.A00;
        String str2 = this.A0C;
        List list = this.A0F;
        String str3 = this.A0B;
        InterfaceC44543KyP interfaceC44543KyP2 = this.A08;
        InterfaceC44543KyP interfaceC44543KyP3 = this.A06;
        c23061AwOA04.A0G(new NQl(fbUserSession, gq8, c36624HaZ, interfaceC44543KyP, interfaceC44543KyP2, interfaceC44543KyP3, str2, str3, list), str);
        c23061AwOA04.A0E(new NQZ(interfaceC44543KyP3, c36624HaZ, 3), this.A09);
        c23061AwOA04.A06(new NQT(this.A05, c36624HaZ, 0));
        AbstractC22355AkG.A17(c23061AwOA04);
    }
}
