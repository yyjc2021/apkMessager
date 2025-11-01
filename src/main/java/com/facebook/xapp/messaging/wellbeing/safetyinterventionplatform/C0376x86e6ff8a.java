package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42831uN;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C141736k6;
import p000X.C166577qU;
import p000X.C17700kr;
import p000X.C186298pl;
import p000X.C18N;
import p000X.C22471AmB;
import p000X.C273418w;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventions$2$localDeferred$1", m489f = "SafetyInterventionsApiManager.kt", i = {}, m490l = {241}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventions$2$localDeferred$1 */
/* loaded from: classes7.dex */
public final class C0376x86e6ff8a extends C0NU implements Function2 {
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isMarketplaceThread;
    public final /* synthetic */ boolean $isMessageRequestFolder;
    public final /* synthetic */ Capabilities $otherUserCapabilities;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ C186298pl $threadIdentifier;
    public int label;
    public final /* synthetic */ C166577qU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0376x86e6ff8a(FbUserSession fbUserSession, C186298pl c186298pl, Capabilities capabilities, Capabilities capabilities2, C166577qU c166577qU, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.$isMarketplaceThread = z;
        this.this$0 = c166577qU;
        this.$fbUserSession = fbUserSession;
        this.$isMessageRequestFolder = z2;
        this.$threadCapabilities = capabilities;
        this.$otherUserCapabilities = capabilities2;
        this.$threadIdentifier = c186298pl;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z = this.$isMarketplaceThread;
        C166577qU c166577qU = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z2 = this.$isMessageRequestFolder;
        return new C0376x86e6ff8a(fbUserSession, this.$threadIdentifier, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU, interfaceC09350Kg, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0376x86e6ff8a) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        boolean z;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                if (this.$isMarketplaceThread) {
                    C273418w.A0G(((C141736k6) C273418w.A0D(this.this$0.A03)).A00);
                    z = false;
                } else {
                    z = true;
                }
                C141736k6 c141736k6 = (C141736k6) C273418w.A0D(this.this$0.A03);
                FbUserSession fbUserSession = this.$fbUserSession;
                boolean z2 = this.$isMessageRequestFolder;
                Capabilities capabilities = this.$threadCapabilities;
                Capabilities capabilities2 = this.$otherUserCapabilities;
                AbstractC93754aD.A1L(fbUserSession, capabilities2);
                boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(c141736k6.A00), C141736k6.A00(capabilities, capabilities2, z2) ? 2378183117611798799L : 2378183117611733262L);
                if (!z || !zA1X) {
                    return C17700kr.A00;
                }
                C273418w.A0G(this.this$0.A04);
                Context context = this.this$0.A01;
                C186298pl c186298pl = this.$threadIdentifier;
                this.label = 1;
                obj = AbstractC42831uN.A00(this, new C22471AmB(context, c186298pl, (InterfaceC09350Kg) null, 46));
                if (obj == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
            }
            return (List) obj;
        } catch (Throwable unused) {
            return C17700kr.A00;
        }
    }
}
