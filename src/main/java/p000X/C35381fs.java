package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35381fs extends C0RQ implements Function1 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ ThreadKey $parentThreadKey;
    public final /* synthetic */ String $registryName;
    public final /* synthetic */ AbstractC90674Kz $threadListSurface;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35381fs(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, String str) {
        super(1);
        this.$registryName = str;
        this.$context = context;
        this.$threadListSurface = abstractC90674Kz;
        this.$fbUserSession = fbUserSession;
        this.$parentThreadKey = threadKey;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C24750yX.A0G(obj, 0);
        C4F9 c4f9Age = ((C39551ny) C1Y5.A00("com_facebook_messaging_threadlist_plugins_interfaces_eventsconfig_ThreadListEventsConfigProviderInterfaceSpec", this.$registryName, new Object[]{this.$context, obj, this.$threadListSurface, this.$fbUserSession, this.$parentThreadKey})).A00.Age();
        return c4f9Age == null ? C96P.A00 : new C1Oe(c4f9Age);
    }
}
