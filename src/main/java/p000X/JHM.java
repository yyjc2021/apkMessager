package p000X;

import com.meta.metaai.shared.model.MetaAILoggingParams;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JHM {
    @NeverInline
    public static final C40933JYn A00(AnonymousClass473 anonymousClass473, MetaAILoggingParams metaAILoggingParams) {
        C24750yX.A0G(anonymousClass473, 0);
        C40933JYn c40933JYn = new C40933JYn();
        c40933JYn.A01 = metaAILoggingParams;
        InterfaceC12540aG interfaceC12540aG = JJP.A00;
        C24750yX.A0C(interfaceC12540aG);
        c40933JYn.A00 = interfaceC12540aG;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c40933JYn;
    }
}
