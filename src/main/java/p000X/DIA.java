package p000X;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import com.facebook.rsys.metaaivoicestate.gen.ClientInstruction;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiBotContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiUserContent;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceState;
import com.facebook.rsys.metaaivoicestate.gen.MetaAiVoiceStateProxy;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;

/* loaded from: classes6.dex */
public final class DIA implements InterfaceC881448s {

    /* renamed from: $t */
    public final int f1226$t;

    public DIA(int i) {
        this.f1226$t = i;
    }

    @Override // p000X.InterfaceC881448s
    public /* bridge */ /* synthetic */ Object AIL(McfReference mcfReference) {
        switch (this.f1226$t) {
            case 0:
                AbstractC58286T7x.A00();
                return PsiToolData.createFromMcfType(mcfReference);
            case 1:
                AbstractC58287T7y.A00();
                return ClientInstruction.createFromMcfType(mcfReference);
            case 2:
                AbstractC58287T7y.A00();
                return MetaAiBotContent.createFromMcfType(mcfReference);
            case 3:
                AbstractC58287T7y.A00();
                return MetaAiUserContent.createFromMcfType(mcfReference);
            case 4:
                AbstractC58287T7y.A00();
                return MetaAiVoiceState.createFromMcfType(mcfReference);
            case 5:
                return MetaAiVoiceStateProxy.CProxy.createFromMcfType(mcfReference);
            case 6:
                AbstractC58287T7y.A00();
                return PsiToolQueryPlan.createFromMcfType(mcfReference);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public Class B0o() {
        switch (this.f1226$t) {
            case 0:
                return PsiToolData.class;
            case 1:
                return ClientInstruction.class;
            case 2:
                return MetaAiBotContent.class;
            case 3:
                return MetaAiUserContent.class;
            case 4:
                return MetaAiVoiceState.class;
            case 5:
                return MetaAiVoiceStateProxy.class;
            case 6:
                return PsiToolQueryPlan.class;
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC881448s
    public long BLZ() {
        switch (this.f1226$t) {
            case 0:
                AbstractC58286T7x.A00();
                long j = PsiToolData.sMcfTypeId;
                if (j != 0) {
                    return j;
                }
                long jNativeGetMcfTypeId = PsiToolData.nativeGetMcfTypeId();
                PsiToolData.sMcfTypeId = jNativeGetMcfTypeId;
                return jNativeGetMcfTypeId;
            case 1:
                AbstractC58287T7y.A00();
                long j2 = ClientInstruction.sMcfTypeId;
                if (j2 != 0) {
                    return j2;
                }
                long jNativeGetMcfTypeId2 = ClientInstruction.nativeGetMcfTypeId();
                ClientInstruction.sMcfTypeId = jNativeGetMcfTypeId2;
                return jNativeGetMcfTypeId2;
            case 2:
                AbstractC58287T7y.A00();
                long j3 = MetaAiBotContent.sMcfTypeId;
                if (j3 != 0) {
                    return j3;
                }
                long jNativeGetMcfTypeId3 = MetaAiBotContent.nativeGetMcfTypeId();
                MetaAiBotContent.sMcfTypeId = jNativeGetMcfTypeId3;
                return jNativeGetMcfTypeId3;
            case 3:
                AbstractC58287T7y.A00();
                long j4 = MetaAiUserContent.sMcfTypeId;
                if (j4 != 0) {
                    return j4;
                }
                long jNativeGetMcfTypeId4 = MetaAiUserContent.nativeGetMcfTypeId();
                MetaAiUserContent.sMcfTypeId = jNativeGetMcfTypeId4;
                return jNativeGetMcfTypeId4;
            case 4:
                AbstractC58287T7y.A00();
                long j5 = MetaAiVoiceState.sMcfTypeId;
                if (j5 != 0) {
                    return j5;
                }
                long jNativeGetMcfTypeId5 = MetaAiVoiceState.nativeGetMcfTypeId();
                MetaAiVoiceState.sMcfTypeId = jNativeGetMcfTypeId5;
                return jNativeGetMcfTypeId5;
            case 5:
                long j6 = MetaAiVoiceStateProxy.CProxy.sMcfTypeId;
                if (j6 != 0) {
                    return j6;
                }
                long jNativeGetMcfTypeId6 = MetaAiVoiceStateProxy.CProxy.nativeGetMcfTypeId();
                MetaAiVoiceStateProxy.CProxy.sMcfTypeId = jNativeGetMcfTypeId6;
                return jNativeGetMcfTypeId6;
            case 6:
                AbstractC58287T7y.A00();
                long j7 = PsiToolQueryPlan.sMcfTypeId;
                if (j7 != 0) {
                    return j7;
                }
                long jNativeGetMcfTypeId7 = PsiToolQueryPlan.nativeGetMcfTypeId();
                PsiToolQueryPlan.sMcfTypeId = jNativeGetMcfTypeId7;
                return jNativeGetMcfTypeId7;
            default:
                return 0L;
        }
    }
}
