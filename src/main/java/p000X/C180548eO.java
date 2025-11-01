package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;

/* renamed from: X.8eO */
/* loaded from: classes5.dex */
public final class C180548eO {
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ C60O A01;

    public C180548eO(ThreadKey threadKey, C60O c60o) {
        this.A01 = c60o;
        this.A00 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(final Class cls, final Object obj, final String str) {
        boolean z;
        final C60O c60o = this.A01;
        ThreadKey threadKey = c60o.A02;
        if (threadKey != null) {
            z = threadKey.equals(this.A00);
        }
        String name = cls != null ? cls.getName() : "";
        if (z) {
            ((C1CI) c60o.A0I.A00.get()).A06(new Runnable() { // from class: X.96u
                public static final String __redex_internal_original_name = "ThreadViewFragmentViewModel$addSecondaryDataOnUiThread$1";

                @Override // java.lang.Runnable
                public final void run() {
                    C60O.A06(c60o, cls, obj, str);
                }
            });
        } else {
            Preconditions.checkArgument(z, "Data posted after unsubscribe. This crash has prevented a privacy issue. Please check stack trace to find offending implementation. %s %s", name, str);
            throw C0RU.createAndThrow();
        }
    }

    public void A01(Class cls, Object obj) {
        A00(cls, obj, null);
    }

    public void A02(Object obj) {
        A00(obj.getClass(), obj, null);
    }

    public void A03(Object obj, String str) {
        A00(null, obj, str);
    }
}
