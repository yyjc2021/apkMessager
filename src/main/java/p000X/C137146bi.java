package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.imagine.plugins.appendfieldsonsend.ImagineAppendFieldsOnSend;
import com.facebook.messaging.composer.writewithai.plugins.appendfieldsonsend.WriteWithAiAppendFieldsOnSend;
import com.facebook.messaging.magicwords.plugins.production.composermessageappendfields.AppendMagicWordRangesOnSentMessages;

/* renamed from: X.6bi */
/* loaded from: classes4.dex */
public final class C137146bi {
    public ImagineAppendFieldsOnSend A00;
    public WriteWithAiAppendFieldsOnSend A01;
    public AppendMagicWordRangesOnSentMessages A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public final Context A08;
    public final FbUserSession A09;
    public final AbstractC90674Kz A0B;
    public final InterfaceC161447h8 A0C;
    public final InterfaceC161457h9 A0D;
    public final C4H2 A0A = C1Y9.A02;
    public final C1YE A0E = C1YE.A01;

    public C137146bi(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9) {
        this.A08 = context;
        this.A0B = abstractC90674Kz;
        this.A0D = interfaceC161457h9;
        this.A0C = interfaceC161447h8;
        this.A09 = fbUserSession;
    }
}
