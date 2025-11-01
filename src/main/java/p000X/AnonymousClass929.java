package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import java.util.Map;

/* renamed from: X.929 */
/* loaded from: classes5.dex */
public final class AnonymousClass929 extends AbstractC189488wF {
    public final C273418w A00;
    public final Map A01;
    public final C0K4 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C79993na A04;
    public final /* synthetic */ C80113nm A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass929(FbUserSession fbUserSession, C79993na c79993na, C80113nm c80113nm) {
        super(c79993na, c80113nm);
        this.A05 = c80113nm;
        this.A04 = c79993na;
        this.A03 = fbUserSession;
        this.A01 = C18N.A10();
        this.A02 = C191228zL.A00(c80113nm, 28);
        this.A00 = C273518x.A00(69487);
    }

    public static final void A00(C23943BRu c23943BRu, AnonymousClass929 anonymousClass929, long j) {
        EnumC78313kS enumC78313kS = EnumC78313kS.A0z;
        C80113nm c80113nm = anonymousClass929.A05;
        String str = c80113nm.A04;
        CallModel callModelA0i = AbstractC165637oT.A0i(c80113nm);
        AbstractC78323kT.A00(enumC78313kS, null, str, callModelA0i != null ? callModelA0i.sharedCallId : null, AbstractC93754aD.A0y("time_since_carousel_item", String.valueOf(j), AbstractC165617oR.A0z(c23943BRu, "lms_media_id")));
    }
}
