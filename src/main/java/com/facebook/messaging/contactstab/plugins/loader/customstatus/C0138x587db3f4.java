package com.facebook.messaging.contactstab.plugins.loader.customstatus;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.messaging.contactstab.plugins.loader.customstatus.ContactsTabCustomStatusLoader$fetchNotes$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes7.dex */
public final class C0138x587db3f4 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ ContactsTabCustomStatusLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0138x587db3f4(C27r c27r, ContactsTabCustomStatusLoader contactsTabCustomStatusLoader) {
        super(c27r);
        this.this$0 = contactsTabCustomStatusLoader;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        if (this.this$0.A02.A00.A00 == null) {
            C24750yX.A0O("callback");
            throw C0RU.createAndThrow();
        }
    }
}
