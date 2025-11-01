package com.encryptedbackups.statemanager.model;

import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class EBGraphQLException extends Exception {
    public final boolean isRetryable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBGraphQLException(String str, boolean z) {
        super(str);
        C24750yX.A0G(str, 1);
        this.isRetryable = z;
    }

    public final boolean isRetryable() {
        return this.isRetryable;
    }

    public /* synthetic */ EBGraphQLException(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
