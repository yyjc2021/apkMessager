package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.PandoConsistencyServiceJNI;
import com.facebook.pando.PandoConsistencyStackJNI;
import com.facebook.pando.PandoFlipperUtil;
import com.facebook.pando.PandoGraphQLConsistencyJNI;
import com.facebook.pando.PandoParseConfig;
import java.util.concurrent.Executor;

/* renamed from: X.3xm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85193xm {
    public final PandoGraphQLConsistencyJNI A00;

    public C85193xm() {
        Executor executor = (Executor) AbstractC272018e.A05(16415);
        Executor executor2 = (Executor) AbstractC272018e.A05(16415);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        PandoParseConfig pandoParseConfig = null;
        byte b = 0;
        PandoConsistencyStackJNI pandoConsistencyStackJNICreate = PandoConsistencyStackJNI.create(false, false, 0, false);
        pandoConsistencyStackJNICreate = executor2 != null ? PandoFlipperUtil.createConsistencyStack(pandoConsistencyStackJNICreate, executor2) : pandoConsistencyStackJNICreate;
        C85223xr c85223xr = PandoGraphQLConsistencyJNI.Companion;
        C85233xz c85233xz = PandoConsistencyServiceJNI.Companion;
        this.A00 = new PandoGraphQLConsistencyJNI(PandoConsistencyServiceJNI.create(pandoConsistencyStackJNICreate, executor, (int) ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxI(36597854416015566L), false, 500, false, 0, false, false, false, 0), pandoParseConfig, executor2, 2, b == true ? 1 : 0);
    }
}
