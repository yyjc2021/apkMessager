package p000X;

import com.instagram.common.bloks.payload.BloksComponentQueryResources;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Heq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36881Heq extends C0RQ implements Function1 {
    public final /* synthetic */ String $appId;
    public final /* synthetic */ String $cacheKey;
    public final /* synthetic */ String $cacheLookupDedupeKey;
    public final /* synthetic */ Function1 $callback;
    public final /* synthetic */ boolean $diskCacheEnabled;
    public final /* synthetic */ Function1 $extensionsCallback;
    public final /* synthetic */ AbstractC36875Hek $queryInfo;
    public final /* synthetic */ Executor $responseThreadExecutor;
    public final /* synthetic */ C36734HcM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36881Heq(C36734HcM c36734HcM, AbstractC36875Hek abstractC36875Hek, String str, String str2, String str3, Executor executor, Function1 function1, Function1 function12, boolean z) {
        super(1);
        this.this$0 = c36734HcM;
        this.$cacheLookupDedupeKey = str;
        this.$appId = str2;
        this.$queryInfo = abstractC36875Hek;
        this.$extensionsCallback = function1;
        this.$callback = function12;
        this.$cacheKey = str3;
        this.$responseThreadExecutor = executor;
        this.$diskCacheEnabled = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function1 function1;
        Object c36965HgF;
        List list;
        C36966HgG c36966HgG = (C36966HgG) obj;
        C03R c03r = c36966HgG != null ? c36966HgG.A00 : null;
        this.this$0.A04.remove(this.$cacheLookupDedupeKey);
        if (this.this$0.A00 != null) {
            C24750yX.A0G(this.$appId, 1);
        }
        if (c03r != null) {
            AbstractC36927Hfd abstractC36927Hfd = (AbstractC36927Hfd) c03r.first;
            if (abstractC36927Hfd instanceof C36925Hfb) {
                Function1 function12 = this.$extensionsCallback;
                if (function12 != null && (list = ((C36925Hfb) abstractC36927Hfd).A02) != null) {
                    function12.invoke(list);
                }
                Function1 function13 = this.$callback;
                String str = this.$cacheKey;
                C36925Hfb c36925Hfb = (C36925Hfb) abstractC36927Hfd;
                BloksComponentQueryResources bloksComponentQueryResources = c36925Hfb.A01;
                C36884Het c36884Het = (C36884Het) c03r.second;
                boolean z = abstractC36927Hfd.A03;
                function13.invoke(new C36965HgF(c36884Het, bloksComponentQueryResources, str, z));
                function1 = this.$callback;
                c36965HgF = new C36890Hez(c36925Hfb.A00, (C36884Het) c03r.second, this.$cacheKey, z);
            } else {
                if (!(abstractC36927Hfd instanceof C39369Inq)) {
                    throw C18N.A16();
                }
                function1 = this.$callback;
                c36965HgF = new C36965HgF((C36884Het) c03r.second, ((C39369Inq) abstractC36927Hfd).A00, this.$cacheKey, true);
            }
            function1.invoke(c36965HgF);
        } else {
            this.this$0.A03(this.$queryInfo, this.$cacheKey, this.$responseThreadExecutor, this.$callback, this.$extensionsCallback, this.$diskCacheEnabled);
        }
        return C0Es.A00;
    }
}
