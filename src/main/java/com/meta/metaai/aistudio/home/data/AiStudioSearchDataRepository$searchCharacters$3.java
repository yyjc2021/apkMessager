package com.meta.metaai.aistudio.home.data;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC41827JoK;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0G7;
import p000X.C0NU;
import p000X.C24750yX;
import p000X.C27550CxI;
import p000X.C43255Kbi;
import p000X.C4JT;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC89604Fx;

@DebugMetadata(m488c = "com.meta.metaai.aistudio.home.data.AiStudioSearchDataRepository$searchCharacters$3", m489f = "AiStudioSearchDataRepository.kt", i = {}, m490l = {178}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class AiStudioSearchDataRepository$searchCharacters$3 extends C0NU implements Function1 {
    public final /* synthetic */ String $query;
    public final /* synthetic */ InterfaceC89604Fx $request;
    public final /* synthetic */ String $sectionId;
    public int label;
    public final /* synthetic */ C27550CxI this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiStudioSearchDataRepository$searchCharacters$3(InterfaceC89604Fx interfaceC89604Fx, C27550CxI c27550CxI, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        super(1, interfaceC09350Kg);
        this.this$0 = c27550CxI;
        this.$request = interfaceC89604Fx;
        this.$query = str;
        this.$sectionId = str2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
        return new AiStudioSearchDataRepository$searchCharacters$3(this.$request, this.this$0, this.$query, this.$sectionId, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((AiStudioSearchDataRepository$searchCharacters$3) create((InterfaceC09350Kg) obj)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            C4JT c4jt = this.this$0.A00;
            InterfaceC89604Fx interfaceC89604Fx = this.$request;
            C24750yX.A0F(interfaceC89604Fx);
            C0G7 c0g7A02 = AbstractC41827JoK.A02(c4jt, interfaceC89604Fx);
            C43255Kbi c43255Kbi = new C43255Kbi(this.this$0, this.$sectionId, this.$query, 2);
            this.label = 1;
            if (c0g7A02.collect(c43255Kbi, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
