package p000X;

import android.content.Context;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.inbox.jewel.plugins.privacycheckup.resultstransformer.PrivacyCheckupJewelResultsTransformer;
import java.util.List;

/* renamed from: X.GlS, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35153GlS implements InterfaceC93374Yx {
    public final /* synthetic */ PrivacyCheckupJewelResultsTransformer A00;
    public final /* synthetic */ List A01;

    public C35153GlS(PrivacyCheckupJewelResultsTransformer privacyCheckupJewelResultsTransformer, List list) {
        this.A01 = list;
        this.A00 = privacyCheckupJewelResultsTransformer;
    }

    @Override // p000X.InterfaceC93374Yx
    public Object DFa(InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2;
        for (C5qI c5qI : this.A01) {
            PrivacyCheckupJewelResultsTransformer privacyCheckupJewelResultsTransformer = this.A00;
            if (C24750yX.areEqual(c5qI.A04, AbstractC93724aA.A00(184))) {
                boolean zA01 = ((C27798D4t) C273418w.A0D(privacyCheckupJewelResultsTransformer.A02)).A01(((FbUserSessionImpl) privacyCheckupJewelResultsTransformer.A01).A00);
                Context context = privacyCheckupJewelResultsTransformer.A00;
                if (zA01) {
                    String string = context.getString(2132027454);
                    i = 0;
                    C24750yX.A0G(string, 0);
                    c5qI.A05 = string;
                    i2 = 2132027452;
                } else {
                    String string2 = context.getString(2132027455);
                    i = 0;
                    C24750yX.A0G(string2, 0);
                    c5qI.A05 = string2;
                    i2 = 2132027453;
                }
                String string3 = context.getString(i2);
                C24750yX.A0G(string3, i);
                c5qI.A03 = string3;
            }
        }
        return C0Es.A00;
    }
}
