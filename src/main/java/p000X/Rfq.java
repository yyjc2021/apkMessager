package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Rfq extends C0RQ implements Function1 {
    public static final Rfq A00 = new Rfq();

    public Rfq() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Resources.NotFoundException {
        String resourceEntryName;
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        SurfaceHolderCallbackC51379Os4 surfaceHolderCallbackC51379Os4 = new SurfaceHolderCallbackC51379Os4(context);
        surfaceHolderCallbackC51379Os4.A03 = new QNT();
        try {
            resourceEntryName = surfaceHolderCallbackC51379Os4.getResources().getResourceEntryName(surfaceHolderCallbackC51379Os4.getId());
        } catch (Resources.NotFoundException unused) {
            resourceEntryName = "";
        }
        surfaceHolderCallbackC51379Os4.A02 = resourceEntryName;
        UUID uuid = SurfaceHolderCallbackC54154QxH.A0X;
        C53986QkR c53986QkR = new C53986QkR();
        SurfaceHolderCallbackC54154QxH surfaceHolderCallbackC54154QxH = new SurfaceHolderCallbackC54154QxH();
        surfaceHolderCallbackC54154QxH.A0M = uuid;
        surfaceHolderCallbackC54154QxH.A0G = AnonymousClass001.A0S();
        surfaceHolderCallbackC54154QxH.A0H = new RunnableC54833ROz(surfaceHolderCallbackC54154QxH);
        surfaceHolderCallbackC54154QxH.A0K = AnonymousClass001.A0t();
        surfaceHolderCallbackC54154QxH.A0L = AnonymousClass001.A0t();
        surfaceHolderCallbackC54154QxH.A0P = new QIE(surfaceHolderCallbackC54154QxH);
        surfaceHolderCallbackC54154QxH.A0C = AnonymousClass001.A0S();
        surfaceHolderCallbackC54154QxH.A0A = AbstractC36435HSq.A0T();
        surfaceHolderCallbackC54154QxH.A0D = AnonymousClass001.A0S();
        surfaceHolderCallbackC54154QxH.A0B = AnonymousClass001.A0S();
        surfaceHolderCallbackC54154QxH.A0F = AnonymousClass001.A0S();
        C52782PtI c52782PtI = new C52782PtI();
        c52782PtI.A02 = 6408;
        c52782PtI.A04 = 0;
        c52782PtI.A01 = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        surfaceHolderCallbackC54154QxH.A0R = c52782PtI;
        surfaceHolderCallbackC54154QxH.A0I = new RP0(surfaceHolderCallbackC54154QxH);
        surfaceHolderCallbackC54154QxH.A0O = new RunnableC54901RSa(surfaceHolderCallbackC54154QxH);
        surfaceHolderCallbackC54154QxH.A0J = resourceEntryName;
        surfaceHolderCallbackC54154QxH.A0V = c53986QkR;
        surfaceHolderCallbackC54154QxH.A0E = AnonymousClass001.A0S();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        surfaceHolderCallbackC51379Os4.A04 = surfaceHolderCallbackC54154QxH;
        surfaceHolderCallbackC51379Os4.getHolder().addCallback(surfaceHolderCallbackC51379Os4);
        surfaceHolderCallbackC51379Os4.getHolder().addCallback(surfaceHolderCallbackC54154QxH);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return surfaceHolderCallbackC51379Os4;
    }
}
