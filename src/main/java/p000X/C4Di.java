package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4Di */
/* loaded from: classes3.dex */
public interface C4Di {
    void CfJ(FbUserSession fbUserSession, Context context);

    void CfO(Context context, MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger);

    void CfT(Context context, ImmutableList immutableList);

    void Cfl(Context context, C0X0 c0x0, FbUserSession fbUserSession);

    void Cfu(FbUserSession fbUserSession, Context context);

    void Cfv(Context context, C0X0 c0x0, String str, String str2);

    void Cg2(Context context);

    void Cho(View view, FbUserSession fbUserSession);

    void D9R(Context context, FbUserSession fbUserSession, EffectProfileCardParams effectProfileCardParams);
}
