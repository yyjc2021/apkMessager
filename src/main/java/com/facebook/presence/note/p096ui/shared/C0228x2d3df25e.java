package com.facebook.presence.note.p096ui.shared;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.facebook.presence.note.ui.shared.NotesCreationScreenInfoManager$fetch$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes6.dex */
public final class C0228x2d3df25e extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ Function0 $onFailure$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0228x2d3df25e(C27r c27r, Function0 function0) {
        super(c27r);
        this.$onFailure$inlined = function0;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("NotesCreationScreenInfoManager", "Failed to fetch creation screen info", th);
        this.$onFailure$inlined.invoke();
    }
}
