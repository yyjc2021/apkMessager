package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Iq */
/* loaded from: classes4.dex */
public abstract class AbstractC154297Iq extends AbstractC878046y {
    public static final MetaAiRepository A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        MetaAiRepository metaAiRepository = new MetaAiRepository();
        metaAiRepository.A00 = fbUserSessionA0A;
        metaAiRepository.A03 = C273518x.A00(114703);
        metaAiRepository.A01 = C273518x.A00(67762);
        metaAiRepository.A02 = C273518x.A00(67779);
        metaAiRepository.A04 = C273318u.A00(68748);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return metaAiRepository;
    }
}
