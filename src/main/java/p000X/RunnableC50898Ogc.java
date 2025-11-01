package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;

/* renamed from: X.Ogc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC50898Ogc implements Runnable {
    public static final String __redex_internal_original_name = "AudioRecorderAsync$notifyOnUiThread$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C139016fC A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Object A03;

    public RunnableC50898Ogc(FbUserSession fbUserSession, C139016fC c139016fC, Integer num, Object obj) {
        this.A01 = c139016fC;
        this.A00 = fbUserSession;
        this.A02 = num;
        this.A03 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C139016fC c139016fC = this.A01;
        Integer num = this.A02;
        Object obj = this.A03;
        C273418w.A07(c139016fC.A03).A01();
        InterfaceC55960RtG interfaceC55960RtG = c139016fC.A00;
        if (interfaceC55960RtG != null) {
            switch (num.intValue()) {
                case 0:
                    interfaceC55960RtG.COU();
                    break;
                case 1:
                    interfaceC55960RtG.COS();
                    break;
                case 2:
                    interfaceC55960RtG.COX();
                    break;
                case 3:
                    interfaceC55960RtG.COW((MediaResource) obj, ((C50900Oge) c139016fC.A02.get()).A04);
                    break;
                case 4:
                    interfaceC55960RtG.COT();
                    break;
                default:
                    C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Throwable");
                    interfaceC55960RtG.COO((Throwable) obj);
                    break;
            }
        }
    }
}
