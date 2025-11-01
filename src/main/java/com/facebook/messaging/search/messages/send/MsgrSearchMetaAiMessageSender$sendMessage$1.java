package com.facebook.messaging.search.messages.send;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.A6P;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC70593Md;
import p000X.AbstractC76803hP;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C1C7;
import p000X.C272118f;
import p000X.C463822g;
import p000X.C51X;
import p000X.C5QF;
import p000X.EnumC28021Bz;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.search.messages.send.MsgrSearchMetaAiMessageSender$sendMessage$1", m489f = "MsgrSearchMetaAiMessageSender.kt", i = {}, m490l = {}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class MsgrSearchMetaAiMessageSender$sendMessage$1 extends C0NU implements Function2 {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ GenAIPromptContextMetadata $genAiPromptContextMetadata;
    public final /* synthetic */ long $metaAiFbid;
    public final /* synthetic */ String $text;
    public final /* synthetic */ EnumC28021Bz $threadViewSource;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgrSearchMetaAiMessageSender$sendMessage$1(Context context, FbUserSession fbUserSession, EnumC28021Bz enumC28021Bz, GenAIPromptContextMetadata genAIPromptContextMetadata, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        super(2, interfaceC09350Kg);
        this.$context = context;
        this.$fbUserSession = fbUserSession;
        this.$metaAiFbid = j;
        this.$threadViewSource = enumC28021Bz;
        this.$text = str;
        this.$genAiPromptContextMetadata = genAIPromptContextMetadata;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        long j = this.$metaAiFbid;
        return new MsgrSearchMetaAiMessageSender$sendMessage$1(context, fbUserSession, this.$threadViewSource, this.$genAiPromptContextMetadata, this.$text, interfaceC09350Kg, j);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MsgrSearchMetaAiMessageSender$sendMessage$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Context context = this.$context;
        FbUserSession fbUserSession = this.$fbUserSession;
        long j = this.$metaAiFbid;
        EnumC28021Bz enumC28021Bz = this.$threadViewSource;
        String str = this.$text;
        GenAIPromptContextMetadata genAIPromptContextMetadata = this.$genAiPromptContextMetadata;
        Message messageA0K = ((A6P) AbstractC165627oS.A12(context, 69572)).A0K(fbUserSession, ThreadKey.A0K(j, AbstractC76803hP.A01(fbUserSession)), String.valueOf(((C51X) C272118f.A01(68224)).A02()), str);
        SubsequentSendMetadata subsequentSendMetadata = new SubsequentSendMetadata(false);
        C5QF c5qf = new C5QF(messageA0K);
        c5qf.A0j = genAIPromptContextMetadata;
        c5qf.A0k = subsequentSendMetadata;
        ((C463822g) C1C7.A02(null, fbUserSession, 65767)).A02(null, AbstractC93734aB.A0g(c5qf), null, AbstractC70593Md.A02(enumC28021Bz), false, false);
        return C0Es.A00;
    }
}
