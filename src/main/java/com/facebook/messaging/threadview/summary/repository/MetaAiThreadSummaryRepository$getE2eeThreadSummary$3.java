package com.facebook.messaging.threadview.summary.repository;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC50553OYf;

@DebugMetadata(m488c = "com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository$getE2eeThreadSummary$3", m489f = "MetaAiThreadSummaryRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MetaAiThreadSummaryRepository$getE2eeThreadSummary$3 extends C0NU implements Function3 {
    public final /* synthetic */ InterfaceC50553OYf $cache;
    public final /* synthetic */ String $compositeId;
    public final /* synthetic */ C03G $lastSummary;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaAiThreadSummaryRepository$getE2eeThreadSummary$3(InterfaceC50553OYf interfaceC50553OYf, String str, InterfaceC09350Kg interfaceC09350Kg, C03G c03g) {
        super(3, interfaceC09350Kg);
        this.$lastSummary = c03g;
        this.$cache = interfaceC50553OYf;
        this.$compositeId = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C03G c03g = this.$lastSummary;
        MetaAiThreadSummaryRepository$getE2eeThreadSummary$3 metaAiThreadSummaryRepository$getE2eeThreadSummary$3 = new MetaAiThreadSummaryRepository$getE2eeThreadSummary$3(this.$cache, this.$compositeId, (InterfaceC09350Kg) obj3, c03g);
        metaAiThreadSummaryRepository$getE2eeThreadSummary$3.L$0 = obj2;
        return metaAiThreadSummaryRepository$getE2eeThreadSummary$3.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        if (this.L$0 == null && (obj2 = this.$lastSummary.element) != null) {
            InterfaceC50553OYf interfaceC50553OYf = this.$cache;
            String str = this.$compositeId;
            if (interfaceC50553OYf != null) {
                interfaceC50553OYf.Cju(str, obj2);
            }
        }
        return C0Es.A00;
    }
}
