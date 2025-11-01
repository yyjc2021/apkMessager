package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AR;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C122715q4;
import p000X.C166577qU;
import p000X.C186298pl;
import p000X.C18N;
import p000X.C4BV;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventions$2", m489f = "SafetyInterventionsApiManager.kt", i = {0}, m490l = {247, 247}, m491m = "invokeSuspend", n = {"localDeferred"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class SafetyInterventionsApiManager$fetchInterventions$2 extends C0NU implements Function2 {
    public final /* synthetic */ String $clientSessionId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isMessageRequestFolder;
    public final /* synthetic */ Capabilities $otherUserCapabilities;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ C186298pl $threadIdentifier;
    public final /* synthetic */ int $threadType;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C166577qU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SafetyInterventionsApiManager$fetchInterventions$2(FbUserSession fbUserSession, C186298pl c186298pl, Capabilities capabilities, Capabilities capabilities2, C166577qU c166577qU, String str, InterfaceC09350Kg interfaceC09350Kg, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.$threadType = i;
        this.this$0 = c166577qU;
        this.$fbUserSession = fbUserSession;
        this.$isMessageRequestFolder = z;
        this.$threadCapabilities = capabilities;
        this.$otherUserCapabilities = capabilities2;
        this.$threadIdentifier = c186298pl;
        this.$clientSessionId = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i = this.$threadType;
        C166577qU c166577qU = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z = this.$isMessageRequestFolder;
        SafetyInterventionsApiManager$fetchInterventions$2 safetyInterventionsApiManager$fetchInterventions$2 = new SafetyInterventionsApiManager$fetchInterventions$2(fbUserSession, this.$threadIdentifier, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU, this.$clientSessionId, interfaceC09350Kg, i, z);
        safetyInterventionsApiManager$fetchInterventions$2.L$0 = obj;
        return safetyInterventionsApiManager$fetchInterventions$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SafetyInterventionsApiManager$fetchInterventions$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C4BV c4bvA01;
        Object objAAi;
        Object objAAi2 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (objAAi2 instanceof C0AK) {
                C0AX.A01(objAAi2);
            }
            C4D0 c4d0 = (C4D0) this.L$0;
            boolean zA1P = AnonymousClass001.A1P(this.$threadType, 5);
            C166577qU c166577qU = this.this$0;
            FbUserSession fbUserSession = this.$fbUserSession;
            boolean z = this.$isMessageRequestFolder;
            C0377xfd8b899c c0377xfd8b899c = new C0377xfd8b899c(fbUserSession, this.$threadIdentifier, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU, this.$clientSessionId, null, zA1P, z);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c0377xfd8b899c, c4d0);
            C166577qU c166577qU2 = this.this$0;
            FbUserSession fbUserSession2 = this.$fbUserSession;
            boolean z2 = this.$isMessageRequestFolder;
            c4bvA01 = AbstractC42681u7.A01(num, c0ar, new C0376x86e6ff8a(fbUserSession2, this.$threadIdentifier, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU2, null, zA1P, z2), c4d0);
            this.L$0 = c4bvA01;
            this.label = 1;
            objAAi = c122715q4A01.AAi(this);
            if (objAAi == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw AnonymousClass001.A0N();
                }
                objAAi = this.L$0;
                if (objAAi2 instanceof C0AK) {
                    C0AX.A01(objAAi2);
                }
                return C18N.A17(objAAi, objAAi2);
            }
            c4bvA01 = (C4BV) this.L$0;
            if (objAAi2 instanceof C0AK) {
                C0AX.A01(objAAi2);
            }
            objAAi = objAAi2;
        }
        this.L$0 = objAAi;
        this.label = 2;
        objAAi2 = c4bvA01.AAi(this);
        if (objAAi2 == c0ay) {
            return c0ay;
        }
        return C18N.A17(objAAi, objAAi2);
    }
}
