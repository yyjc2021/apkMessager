package p000X;

import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.KVo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43040KVo implements Runnable {
    public static final String __redex_internal_original_name = "BloksComponentQueryDiskCache$fetchResponseForKey$1$1";
    public final /* synthetic */ C39358Inf A00;
    public final /* synthetic */ ComponentQueryDiskCacheRecord A01;
    public final /* synthetic */ Function1 A02;

    public RunnableC43040KVo(C39358Inf c39358Inf, ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord, Function1 function1) {
        this.A02 = function1;
        this.A01 = componentQueryDiskCacheRecord;
        this.A00 = c39358Inf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Function1 function1 = this.A02;
        ComponentQueryDiskCacheRecord componentQueryDiskCacheRecord = this.A01;
        C39358Inf c39358Inf = this.A00;
        C39362Inj c39362Inj = new C39362Inj(C05A.A0A(c39358Inf.A02), C05A.A0A(c39358Inf.A01));
        J97 j97 = new J97();
        j97.A01 = componentQueryDiskCacheRecord;
        j97.A00 = c39362Inj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(j97);
    }
}
