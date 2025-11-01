package com.facebook.messaging.search.lists.datasource.remote;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C31768EsK;
import p000X.G5z;
import p000X.G65;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.search.lists.datasource.remote.ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2", m489f = "ServerGraphQLSearchDataSource.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2 extends C0NU implements Function3 {
    public final /* synthetic */ C31768EsK $debugLoggingItem;
    public final /* synthetic */ G65 $inputContext;
    public final /* synthetic */ String $rawQuery;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ G5z this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2(C31768EsK c31768EsK, G65 g65, G5z g5z, String str, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.this$0 = g5z;
        this.$rawQuery = str;
        this.$inputContext = g65;
        this.$debugLoggingItem = c31768EsK;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        G5z g5z = this.this$0;
        String str = this.$rawQuery;
        G65 g65 = this.$inputContext;
        ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2 serverGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2 = new ServerGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2(this.$debugLoggingItem, g65, g5z, str, (InterfaceC09350Kg) obj3);
        serverGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2.L$0 = obj2;
        return serverGraphQLSearchDataSource$fetchGraphQLResults$requestJob$1$2.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Throwable th = (Throwable) this.L$0;
        G5z g5z = this.this$0;
        String str = this.$rawQuery;
        G5z.A00(this.$debugLoggingItem, this.$inputContext, g5z, str, th);
        return C0Es.A00;
    }
}
