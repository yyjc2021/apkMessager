package com.instagram.direct.modularsync.persistence.impl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC12100Xa;
import p000X.AbstractC24390xg;
import p000X.C0Es;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C27r;
import p000X.C46959MYd;
import p000X.InterfaceC09530Lf;

/* renamed from: com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl$special$$inlined$CoroutineExceptionHandler$2 */
/* loaded from: classes9.dex */
public final class C0419x94aaf170 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ MDCoreAuthoritativeStoreV1Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0419x94aaf170(C27r c27r, MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl) {
        super(c27r);
        this.this$0 = mDCoreAuthoritativeStoreV1Impl;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        List listA0m;
        String strA08 = MDCoreAuthoritativeStoreV1Impl.A08(this.this$0);
        C24750yX.A0I(strA08, "DB operation failed.");
        C18960nH.A0H(strA08, "DB operation failed.", th);
        C46959MYd c46959MYd = this.this$0.A03;
        if (c46959MYd == null) {
            C24750yX.A0O("diskSerialCoroutineExecutor");
            throw C0RU.createAndThrow();
        }
        synchronized (c46959MYd) {
        }
        synchronized (this.this$0) {
            listA0m = AbstractC12100Xa.A0m(this.this$0.A0B);
        }
        Iterator it = listA0m.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(C0Es.A00);
        }
    }
}
