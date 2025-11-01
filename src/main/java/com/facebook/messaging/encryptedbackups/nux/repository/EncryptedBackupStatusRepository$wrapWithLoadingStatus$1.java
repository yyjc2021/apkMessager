package com.facebook.messaging.encryptedbackups.nux.repository;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import p000X.AnonymousClass001;
import p000X.AnonymousClass221;
import p000X.AnonymousClass222;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C18N;
import p000X.C28106DMc;
import p000X.C28107DMd;
import p000X.C463522c;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.encryptedbackups.nux.repository.EncryptedBackupStatusRepository$wrapWithLoadingStatus$1", m489f = "EncryptedBackupStatusRepository.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class EncryptedBackupStatusRepository$wrapWithLoadingStatus$1 extends C0NU implements Function3 {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public EncryptedBackupStatusRepository$wrapWithLoadingStatus$1(InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        EncryptedBackupStatusRepository$wrapWithLoadingStatus$1 encryptedBackupStatusRepository$wrapWithLoadingStatus$1 = new EncryptedBackupStatusRepository$wrapWithLoadingStatus$1((InterfaceC09350Kg) obj3);
        encryptedBackupStatusRepository$wrapWithLoadingStatus$1.L$0 = obj;
        encryptedBackupStatusRepository$wrapWithLoadingStatus$1.L$1 = obj2;
        return encryptedBackupStatusRepository$wrapWithLoadingStatus$1.invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        AnonymousClass221 anonymousClass221 = (AnonymousClass221) this.L$0;
        Object obj2 = this.L$1;
        int iOrdinal = anonymousClass221.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return C28107DMd.A00;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return C28106DMc.A00;
                }
                throw C18N.A16();
            }
            if (obj2 != null) {
                return new C463522c(obj2);
            }
        }
        return AnonymousClass222.A00;
    }
}
