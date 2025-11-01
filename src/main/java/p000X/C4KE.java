package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4KE, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4KE implements C4Di {
    public C4Di A00;

    @Override // p000X.C4Di
    public void CfJ(FbUserSession fbUserSession, Context context) {
        this.A00.CfJ(fbUserSession, context);
    }

    @Override // p000X.C4Di
    public void CfO(Context context, MontageComposerFragmentParams montageComposerFragmentParams, NavigationTrigger navigationTrigger) {
        this.A00.CfO(context, montageComposerFragmentParams, navigationTrigger);
    }

    @Override // p000X.C4Di
    public void CfT(Context context, ImmutableList immutableList) {
        this.A00.CfT(context, immutableList);
    }

    @Override // p000X.C4Di
    public void Cfl(Context context, C0X0 c0x0, FbUserSession fbUserSession) {
        this.A00.Cfl(context, c0x0, fbUserSession);
    }

    @Override // p000X.C4Di
    public void Cfu(FbUserSession fbUserSession, Context context) {
        this.A00.Cfu(fbUserSession, context);
    }

    @Override // p000X.C4Di
    public void Cfv(Context context, C0X0 c0x0, String str, String str2) {
        this.A00.Cfv(context, c0x0, str, str2);
    }

    @Override // p000X.C4Di
    public void Cg2(Context context) {
        this.A00.Cg2(context);
    }

    @Override // p000X.C4Di
    public void Cho(View view, FbUserSession fbUserSession) {
        this.A00.Cho(view, fbUserSession);
    }

    @Override // p000X.C4Di
    public void D9R(Context context, FbUserSession fbUserSession, EffectProfileCardParams effectProfileCardParams) {
        this.A00.D9R(context, fbUserSession, effectProfileCardParams);
    }
}
