package com.facebook.messaging.quicksnap.consumption.viewer;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C23083Awo;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C27788D4f;
import p000X.C29931Lm;
import p000X.CxB;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerViewModel$reactToQuicksnap$1", m489f = "MsgrQuicksnapViewerViewModel.kt", i = {}, m490l = {112}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgrQuicksnapViewerViewModel$reactToQuicksnap$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $bucketId;
    public final /* synthetic */ String $emoji;
    public final /* synthetic */ String $quicksnapId;
    public int label;
    public final /* synthetic */ C23083Awo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrQuicksnapViewerViewModel$reactToQuicksnap$1(C23083Awo c23083Awo, String str, String str2, String str3, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c23083Awo;
        this.$bucketId = str;
        this.$quicksnapId = str2;
        this.$emoji = str3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new MsgrQuicksnapViewerViewModel$reactToQuicksnap$1(this.this$0, this.$bucketId, this.$quicksnapId, this.$emoji, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsgrQuicksnapViewerViewModel$reactToQuicksnap$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C273418w.A0G(this.this$0.A04);
            FbUserSession fbUserSession = this.this$0.A00;
            C24750yX.A0G(fbUserSession, 1);
            C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 82734);
            String str = this.$quicksnapId;
            String str2 = this.$emoji;
            this.label = 1;
            CxB cxBA00 = C27788D4f.A00((C27788D4f) c29931LmA0L.get());
            C24750yX.A0H(str, 1, str2);
            cxBA00.A02.put(str, str2);
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
