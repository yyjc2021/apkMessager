package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.AJa */
/* loaded from: classes5.dex */
public final class C21370AJa implements InterfaceC30138E9y {
    public FbUserSession A00;

    @Override // p000X.InterfaceC30138E9y
    public /* synthetic */ void Cy3(Context context, Emoji emoji, Long l) {
        Cy4(context, emoji);
    }

    @Override // p000X.InterfaceC30138E9y
    public void Cy4(Context context, Emoji emoji) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        if (emoji == null) {
            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GO.class, "RemoveNamojiMutation", null, null, "fbandroid", -1700447713, 0, 35277490L, 35277490L, false, true));
            AbstractC42681u7.A02(null, null, new C22471AmB(c99824lLA02, context, this, null, 19), AbstractC93754aD.A10(), 3);
        } else {
            graphQlQueryParamSetA0U.A06("emoji", emoji.A00());
            C99824lL c99824lLA022 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C9GP.class, "SetNamojiMutation", null, null, "fbandroid", 1232489366, 0, 3136311210L, 3136311210L, false, true));
            AbstractC42681u7.A02(null, null, new C22471AmB(c99824lLA022, context, this, null, 20), AbstractC93754aD.A10(), 3);
        }
    }
}
