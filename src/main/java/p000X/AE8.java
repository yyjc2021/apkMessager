package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;

/* loaded from: classes5.dex */
public final class AE8 implements InterfaceC163747kx {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public boolean A04;

    @Override // p000X.InterfaceC163747kx
    public boolean BWo(EnumC181448gJ enumC181448gJ) {
        C24750yX.A0G(enumC181448gJ, 0);
        switch (enumC181448gJ.ordinal()) {
            case 0:
            case 1:
            case 4:
            case 5:
            case 10:
            case 12:
            case 15:
            case 20:
                return true;
            case 11:
                return this.A04;
            default:
                return false;
        }
    }

    @Override // p000X.InterfaceC163747kx
    public boolean BWp(C181488gO c181488gO, InterfaceC163777l0 interfaceC163777l0) {
        EnumC182458iJ enumC182458iJA00 = ((C6TM) C273418w.A0D(this.A03)).A00(c181488gO);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        if (!C2A7.A0a(message)) {
            if (C4IA.A03(message)) {
                return true;
            }
            C273418w.A0G(this.A02);
            ContentAppAttribution contentAppAttribution = message.A0A;
            if (!C18P.A1P(98455) || contentAppAttribution == null || contentAppAttribution.A01.A01 || enumC182458iJA00.ordinal() == 16) {
                switch (enumC182458iJA00.ordinal()) {
                    case 0:
                    case 14:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 21:
                        return true;
                    default:
                        return false;
                }
            }
        }
        return false;
    }
}
