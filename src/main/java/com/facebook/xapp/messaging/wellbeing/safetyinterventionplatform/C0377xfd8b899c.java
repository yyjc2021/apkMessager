package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC1519679d;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0M4;
import p000X.C0NU;
import p000X.C141736k6;
import p000X.C166577qU;
import p000X.C17700kr;
import p000X.C186298pl;
import p000X.C18N;
import p000X.C18O;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C273418w;
import p000X.C31603EpS;
import p000X.C31604EpT;
import p000X.C31605EpU;
import p000X.C4A5;
import p000X.GRT;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventions$2$serverDeferred$1", m489f = "SafetyInterventionsApiManager.kt", i = {0}, m490l = {193}, m491m = "invokeSuspend", n = {"areUsersConnected"}, s = {"I$0"})
/* renamed from: com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.SafetyInterventionsApiManager$fetchInterventions$2$serverDeferred$1 */
/* loaded from: classes7.dex */
public final class C0377xfd8b899c extends C0NU implements Function2 {
    public final /* synthetic */ String $clientSessionId;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isMarketplaceThread;
    public final /* synthetic */ boolean $isMessageRequestFolder;
    public final /* synthetic */ Capabilities $otherUserCapabilities;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ C186298pl $threadIdentifier;
    public int I$0;
    public int label;
    public final /* synthetic */ C166577qU this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0377xfd8b899c(FbUserSession fbUserSession, C186298pl c186298pl, Capabilities capabilities, Capabilities capabilities2, C166577qU c166577qU, String str, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.$isMarketplaceThread = z;
        this.this$0 = c166577qU;
        this.$fbUserSession = fbUserSession;
        this.$isMessageRequestFolder = z2;
        this.$threadCapabilities = capabilities;
        this.$otherUserCapabilities = capabilities2;
        this.$threadIdentifier = c186298pl;
        this.$clientSessionId = str;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z = this.$isMarketplaceThread;
        C166577qU c166577qU = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        boolean z2 = this.$isMessageRequestFolder;
        return new C0377xfd8b899c(fbUserSession, this.$threadIdentifier, this.$threadCapabilities, this.$otherUserCapabilities, c166577qU, this.$clientSessionId, interfaceC09350Kg, z, z2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0377xfd8b899c) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean, int] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C4A5 c4a5A04;
        long j;
        int i;
        C31604EpT c31604EpT;
        C31603EpS c31603EpS;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        String strA0t = null;
        try {
            if (i2 == 0) {
                C0AX.A01(objA00);
                if (this.$isMarketplaceThread) {
                    C273418w.A0G(((C141736k6) C273418w.A0D(this.this$0.A03)).A00);
                    C1BN.A0A();
                    boolean z = C18N.A1X(C1CO.A03(), 72340108397908236L);
                    C141736k6 c141736k6 = (C141736k6) C273418w.A0D(this.this$0.A03);
                    FbUserSession fbUserSession = this.$fbUserSession;
                    boolean z2 = this.$isMessageRequestFolder;
                    Capabilities capabilities = this.$threadCapabilities;
                    Capabilities capabilities2 = this.$otherUserCapabilities;
                    C18O.A1L(fbUserSession, 0, capabilities2);
                    boolean zA00 = C141736k6.A00(capabilities, capabilities2, z2);
                    C0M4 c0m4 = c141736k6.A00.A00;
                    if (zA00) {
                        c0m4.get();
                        C1BN.A0A();
                        c4a5A04 = C1CO.A03();
                        j = 72340108396990720L;
                    } else {
                        c4a5A04 = C1CO.A04(c0m4);
                        j = 72340108397646090L;
                    }
                    boolean zA1X = C18N.A1X(c4a5A04, j);
                    if (!z || !zA1X) {
                        return C17700kr.A00;
                    }
                    C273418w.A0G(this.this$0.A03);
                    ?? r12 = !C141736k6.A00(this.$threadCapabilities, this.$otherUserCapabilities, this.$isMessageRequestFolder);
                    SafetyInterventionsSyncEngine safetyInterventionsSyncEngine = (SafetyInterventionsSyncEngine) C273418w.A0D(this.this$0.A09);
                    FbUserSession fbUserSession2 = this.$fbUserSession;
                    C186298pl c186298pl = this.$threadIdentifier;
                    long j2 = c186298pl.A00;
                    Long l = (Long) c186298pl.A01;
                    String string = l != null ? l.toString() : null;
                    this.I$0 = r12;
                    this.label = 1;
                    objA00 = safetyInterventionsSyncEngine.A00(fbUserSession2, string, this, j2, r12);
                    i = r12;
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                int i3 = this.I$0;
                C0AX.A01(objA00);
                i = i3;
            }
            C31605EpU c31605EpU = (C31605EpU) ((AbstractC1519679d) ((GraphQLResult) objA00)).A03;
            if (c31605EpU != null && (c31604EpT = (C31604EpT) c31605EpU.A0L(25541362, C31604EpT.class, 656489740)) != null && (c31603EpS = (C31603EpS) c31604EpT.A0L(-2072136149, C31603EpS.class, 547142130)) != null) {
                strA0t = c31603EpS.A0t(-257994498);
            }
            if (c31605EpU == null || strA0t == null) {
                return C17700kr.A00;
            }
            GRT grt = (GRT) C273418w.A0D(this.this$0.A05);
            String str = this.$clientSessionId;
            C273418w.A0D(this.this$0.A06);
            boolean z3 = i != 0;
            C1BN.A0A();
            return grt.A03(c31605EpU, str, strA0t, C18N.A0A(C1DO.A0A, C1CO.A03(), z3 ? 72621583374418706L : 72621583373435664L));
        } catch (Throwable unused) {
            return C17700kr.A00;
        }
    }
}
