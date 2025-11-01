package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.expression.effect.profilecard.api.EffectProfileCardParams;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4D6, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C4D6 implements C4CP {
    public C4CP A00;

    @Override // p000X.C4CP
    public void AGQ() {
        this.A00.AGQ();
    }

    @Override // p000X.C4CP
    public void AGS(EnumC680738j enumC680738j) {
        this.A00.AGS(enumC680738j);
    }

    @Override // p000X.C4CP
    public void AGT() {
        this.A00.AGT();
    }

    @Override // p000X.C4CP
    public void AGb() {
        this.A00.AGb();
    }

    @Override // p000X.C4CP
    public void AGd() {
        this.A00.AGd();
    }

    @Override // p000X.C4CP
    public void AGg() {
        this.A00.AGg();
    }

    @Override // p000X.C4CP
    public DrawerFolderKey Ahe() {
        return this.A00.Ahe();
    }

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

    @Override // p000X.C4CP
    public void CfX(Integer num) {
        this.A00.CfX(num);
    }

    @Override // p000X.C4CP
    public void CfZ(BRJ brj, EnumC680738j enumC680738j) {
        this.A00.CfZ(brj, enumC680738j);
    }

    @Override // p000X.C4CP
    public void Cfa(Fragment fragment, BRJ brj, EnumC680738j enumC680738j) {
        this.A00.Cfa(fragment, brj, enumC680738j);
    }

    @Override // p000X.C4CP
    public void Cff(EnumC77733jJ enumC77733jJ) {
        this.A00.Cff(enumC77733jJ);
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

    @Override // p000X.C4CP
    public void Cfx(Integer num) {
        this.A00.Cfx(num);
    }

    @Override // p000X.C4Di
    public void Cg2(Context context) {
        this.A00.Cg2(context);
    }

    @Override // p000X.C4CP
    public void Cg5(Bundle bundle, EnumC34711eb enumC34711eb) {
        this.A00.Cg5(bundle, enumC34711eb);
    }

    @Override // p000X.C4CP
    public void Cg8(ThreadViewParams threadViewParams) {
        this.A00.Cg8(threadViewParams);
    }

    @Override // p000X.C4Di
    public void Cho(View view, FbUserSession fbUserSession) {
        this.A00.Cho(view, fbUserSession);
    }

    @Override // p000X.C4CP
    public void D6h(int i) {
        this.A00.D6h(i);
    }

    @Override // p000X.C4Di
    public void D9R(Context context, FbUserSession fbUserSession, EffectProfileCardParams effectProfileCardParams) {
        this.A00.D9R(context, fbUserSession, effectProfileCardParams);
    }

    @Override // p000X.C4CP
    public void DAV(C70203Jt c70203Jt) {
        this.A00.DAV(c70203Jt);
    }

    @Override // p000X.C4CP
    public void DJQ(int i, int i2) {
        this.A00.DJQ(i, i2);
    }
}
