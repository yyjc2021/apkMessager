package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotEnhancedCreationService;
import redex.C$StoreFenceHelper;

/* renamed from: X.CWx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26186CWx {
    public FbUserSession A00;
    public AiBotCreationService A01;
    public AiBotEnhancedCreationService A02;
    public C0WC A03;

    public final Object A00(Context context, C22456Alw c22456Alw, BSd bSd, BSa bSa, C23960BSx c23960BSx, InterfaceC09350Kg interfaceC09350Kg) {
        if (c22456Alw != null && bSa != null) {
            return this.A01.A03(context, this.A00, c22456Alw, bSd, bSa, c23960BSx, interfaceC09350Kg);
        }
        String strA0t = C18N.A0t(context, 2132018326);
        BUt bUt = new BUt();
        bUt.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bUt;
    }
}
