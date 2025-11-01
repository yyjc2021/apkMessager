package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.livelocation.bindings.msys.MsysLiveLocationSharingRepository;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPY extends AbstractC878046y {
    public static final C28038DJj A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C28038DJj c28038DJj = new C28038DJj();
        c28038DJj.A00 = fbUserSessionA0A;
        Map map = C08O.A03;
        c28038DJj.A02 = AbstractC069208n.A01(C28038DJj.class);
        c28038DJj.A01 = AbstractC93734aB.A0d();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c28038DJj;
    }

    public static final MsysLiveLocationSharingRepository A01(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        MsysLiveLocationSharingRepository msysLiveLocationSharingRepository = new MsysLiveLocationSharingRepository();
        msysLiveLocationSharingRepository.A00 = fbUserSessionA0A;
        Map map = C08O.A03;
        msysLiveLocationSharingRepository.A02 = AbstractC069208n.A01(MsysLiveLocationSharingRepository.class);
        msysLiveLocationSharingRepository.A01 = AbstractC93754aD.A0Q(66697);
        msysLiveLocationSharingRepository.A03 = AbstractC42501to.A00;
        msysLiveLocationSharingRepository.A04 = AbstractC42631u1.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msysLiveLocationSharingRepository;
    }
}
