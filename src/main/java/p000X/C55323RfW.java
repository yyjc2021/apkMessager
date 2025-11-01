package p000X;

import com.facebook.rsys.metaaivoicestate.api.gen.MetaAiVoiceStateApi;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.RfW, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55323RfW extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f3250$t;
    public final String A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C55323RfW(String str, String str2, int i) {
        super(1);
        this.f3250$t = i;
        if (i != 0) {
            this.A00 = str;
            this.A01 = str2;
        } else {
            this.A01 = str;
            this.A00 = str2;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.f3250$t) {
            case 0:
                C5qI c5qI = (C5qI) obj;
                C24750yX.A0G(c5qI, 0);
                String str = this.A01;
                C24750yX.A0G(str, 0);
                c5qI.A04 = str;
                String str2 = this.A00;
                C24750yX.A0G(str2, 0);
                c5qI.A03 = str2;
                break;
            case 1:
                InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) obj;
                C24750yX.A0G(interfaceC186928qq, 0);
                InterfaceC881448s interfaceC881448s = MetaAiVoiceStateApi.CONVERTER;
                C24750yX.A0D(interfaceC881448s);
                MetaAiVoiceStateApi metaAiVoiceStateApi = (MetaAiVoiceStateApi) interfaceC186928qq.AZE(interfaceC881448s);
                if (metaAiVoiceStateApi != null) {
                    metaAiVoiceStateApi.sendPrompt(this.A00, this.A01, false);
                    break;
                }
                break;
            case 2:
                InterfaceC22262Aii interfaceC22262Aii = (InterfaceC22262Aii) obj;
                C24750yX.A0G(interfaceC22262Aii, 0);
                interfaceC22262Aii.Cdu(this.A00, this.A01);
                break;
            default:
                String str3 = this.A00;
                String str4 = this.A01;
                boolean zA1W = AbstractC93744aC.A1W(str3);
                C52685Prd c52685Prd = new C52685Prd();
                c52685Prd.A01 = str3;
                c52685Prd.A04 = str4;
                c52685Prd.A06 = zA1W;
                c52685Prd.A05 = zA1W;
                c52685Prd.A03 = null;
                c52685Prd.A02 = null;
                c52685Prd.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c52685Prd;
        }
        return C0Es.A00;
    }
}
