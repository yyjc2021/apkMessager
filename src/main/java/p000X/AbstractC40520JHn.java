package p000X;

import android.content.Context;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import com.meta.metaai.voicecard.conversationstarters.service.MetaAiConversationStartersNetworkService;
import redex.C$StoreFenceHelper;

/* renamed from: X.JHn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40520JHn {
    public static final MetaAiConversationStartersRepository A00(Context context, AnonymousClass473 anonymousClass473) {
        C79W c79wA00 = AbstractC99564kv.A00(context, anonymousClass473, C0RG.A00);
        MetaAiConversationStartersNetworkService metaAiConversationStartersNetworkService = new MetaAiConversationStartersNetworkService();
        metaAiConversationStartersNetworkService.A00 = c79wA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C272118f.A01(67762);
        int iA08 = C18N.A08(C1CO.A08(), 36602527363373355L);
        MetaAiConversationStartersRepository metaAiConversationStartersRepository = new MetaAiConversationStartersRepository();
        metaAiConversationStartersRepository.A01 = metaAiConversationStartersNetworkService;
        metaAiConversationStartersRepository.A00 = iA08;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return metaAiConversationStartersRepository;
    }
}
