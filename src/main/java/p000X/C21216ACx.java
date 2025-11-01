package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.plugins.reactions.suggestion.CustomReactionSuggestionImplementation;
import java.util.Map;

/* renamed from: X.ACx, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21216ACx implements EAI {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ CustomReactionSuggestionImplementation A02;
    public final /* synthetic */ String A03;

    public C21216ACx(Context context, C273418w c273418w, CustomReactionSuggestionImplementation customReactionSuggestionImplementation, String str) {
        this.A02 = customReactionSuggestionImplementation;
        this.A00 = context;
        this.A03 = str;
        this.A01 = c273418w;
    }

    @Override // p000X.EAI
    public void AOq() {
    }

    @Override // p000X.EAI
    public void BjY() {
    }

    @Override // p000X.EAI
    public void Ckd(Integer num, String str, String str2, Map map) {
        MY7 my7 = (MY7) C273418w.A0D(this.A01);
        CustomReactionSuggestionImplementation customReactionSuggestionImplementation = this.A02;
        FbUserSession fbUserSession = customReactionSuggestionImplementation.A01;
        Context context = this.A00;
        C181488gO c181488gO = customReactionSuggestionImplementation.A03;
        ThreadSummary threadSummary = c181488gO.A05;
        my7.A00(context, fbUserSession, threadSummary != null ? threadSummary.A0i : null, threadSummary, customReactionSuggestionImplementation.A04, null, str, this.A03, c181488gO.A03.A05);
        CustomReactionSuggestionImplementation.A00(fbUserSession, c181488gO, "reaction", str, map);
    }
}
