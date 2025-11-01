package p000X;

import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.4wx */
/* loaded from: classes4.dex */
public final class C105274wx {
    public final C273418w A00 = C273318u.A00(612);
    public final Map A01 = new HashMap();

    public DefaultMutationEngineQueue A00(EnumC105264ww enumC105264ww) {
        C24750yX.A0G(enumC105264ww, 0);
        Map map = this.A01;
        Object defaultMutationEngineQueue = map.get(enumC105264ww);
        if (defaultMutationEngineQueue == null) {
            if (enumC105264ww.ordinal() != 0) {
                throw C18N.A16();
            }
            AbstractC272018e.A0F((C4MP) this.A00.A00.get());
            try {
                defaultMutationEngineQueue = new DefaultMutationEngineQueue(enumC105264ww);
                AbstractC272018e.A0D();
                map.put(enumC105264ww, defaultMutationEngineQueue);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        return (DefaultMutationEngineQueue) defaultMutationEngineQueue;
    }
}
