package p000X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* loaded from: classes7.dex */
public final class ENG extends AbstractC874945j {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ F05 A01;

    public ENG(Context context, F05 f05, C4Di c4Di) {
        this.A01 = f05;
        this.A00 = context;
        C24750yX.A0G(c4Di, 1);
        super.A00 = c4Di;
    }

    @Override // p000X.C4CP
    public void AGQ() {
        AbstractC93754aD.A14(this.A00);
        F05 f05 = this.A01;
        F05.A04(f05, false);
        f05.A0J.A1Y();
        f05.A0J.A1f(true);
    }

    @Override // p000X.C4CP
    public void AGS(EnumC680738j enumC680738j) {
        C24750yX.A0G(enumC680738j, 0);
        EnumC680738j enumC680738j2 = EnumC680738j.MENU_TAB;
        F05 f05 = this.A01;
        if (enumC680738j != enumC680738j2) {
            F05.A03(f05);
        } else {
            C273418w.A0G(f05.A0B);
            C34211da.A00(f05.A0J);
        }
    }

    @Override // p000X.C4CP
    public void AGT() {
        F05 f05 = this.A01;
        Fragment fragment = f05.A03;
        if (fragment == null || !ECG.A1W(f05)) {
            return;
        }
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0L(fragment);
        c0a7A07.A0N(f05.A0J);
        c0a7A07.A06();
        f05.A03 = null;
    }

    @Override // p000X.C4CP
    public void AGb() {
        AbstractC93754aD.A14(this.A00);
        F05.A04(this.A01, true);
    }

    @Override // p000X.C4CP
    public void AGd() {
        F05 f05 = this.A01;
        Fragment fragment = f05.A04;
        if (fragment == null || !ECG.A1W(f05)) {
            return;
        }
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0L(fragment);
        c0a7A07.A0N(f05.A0J);
        c0a7A07.A06();
        f05.A04 = null;
    }

    @Override // p000X.C4CP
    public void AGg() {
    }

    @Override // p000X.C4CP
    public DrawerFolderKey Ahe() {
        LifecycleOwner lifecycleOwner = this.A01.A01;
        if (!(lifecycleOwner instanceof C4IY)) {
            return null;
        }
        C24750yX.A0K(lifecycleOwner, C18M.A00(1923));
        return ((C4IY) lifecycleOwner).Akf();
    }

    @Override // p000X.C4KE, p000X.C4Di
    public void CfT(Context context, ImmutableList immutableList) {
        F05 f05 = this.A01;
        C273418w.A0C(((FxA) C273418w.A0D(f05.A0D)).A00).markerStart(5505182);
        C56333S1c c56333S1c = f05.A0H;
        if (c56333S1c != null) {
            C56319S0n.A0b(c56333S1c.A00);
        }
    }

    @Override // p000X.C4CP
    public void CfX(Integer num) throws IOException {
        C24750yX.A0G(num, 0);
        Integer num2 = C0RG.A03;
        C24750yX.A0G(num2, 1);
        F05 f05 = this.A01;
        C141206j6 c141206j6 = (C141206j6) ((C41301rJ) C273418w.A0D(f05.A09)).A02.getValue();
        if (c141206j6 != null) {
            FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(f05.getContext());
            Fragment fragment = f05.A02;
            C0X0 c0x0A0V = f05.A0V();
            C24750yX.A0C(c0x0A0V);
            c141206j6.A03(fragment, c0x0A0V, fbUserSessionA0G, num, num2, F05.A00(f05));
        }
    }

    @Override // p000X.C4CP
    public void CfZ(BRJ brj, EnumC680738j enumC680738j) {
        C24750yX.A0I(brj, enumC680738j);
        DrawerFolderKey drawerFolderKey = brj.A03;
        if (drawerFolderKey instanceof FolderNameDrawerFolderKey) {
            C24750yX.A0K(drawerFolderKey, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey");
            EnumC28011By enumC28011By = ((FolderNameDrawerFolderKey) drawerFolderKey).A00;
            EnumC28011By enumC28011By2 = EnumC28011By.A0M;
            if (enumC28011By == enumC28011By2) {
                F05 f05 = this.A01;
                f05.A0J.A1b(null, EnumC34711eb.A0A);
                F05.A03(f05);
                ((C124375tN) C28231Dh.A01(AbstractC93734aB.A0B(f05), 82511)).A00(new FolderNameDrawerFolderKey(enumC28011By2));
                return;
            }
        }
        F05 f052 = this.A01;
        if (((C41301rJ) C273418w.A0D(f052.A09)).A02.getValue() != null) {
            F05.A01(C141206j6.A00(AbstractC93754aD.A0M(this.A00), brj), f052, brj, enumC680738j);
        }
    }

    @Override // p000X.C4CP
    public void Cfa(Fragment fragment, BRJ brj, EnumC680738j enumC680738j) {
        C24750yX.A0G(enumC680738j, 2);
        F05.A01(fragment, this.A01, brj, enumC680738j);
    }

    @Override // p000X.C4CP
    public void Cff(EnumC77733jJ enumC77733jJ) {
        C34491e2 c34491e2A00;
        C24750yX.A0G(enumC77733jJ, 0);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(this.A00);
        F05 f05 = this.A01;
        C34471e0 c34471e0A00 = ((C34311dk) C273418w.A0D(f05.A08)).A00(fbUserSessionA0M);
        if (c34471e0A00 == null || (c34491e2A00 = c34471e0A00.A00()) == f05.A03 || !ECG.A1W(f05)) {
            return;
        }
        f05.A03 = c34491e2A00;
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0S(c34491e2A00, "folder_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
        c0a7A07.A0K(f05.A0J);
        c0a7A07.A06();
    }

    @Override // p000X.C4CP
    public void Cfx(Integer num) {
        C24750yX.A0G(num, 0);
        F05 f05 = this.A01;
        C273418w.A0G(f05.A0F);
        C34271dg c34271dg = new C34271dg();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("entry_point", C3E7.A00(num));
        c34271dg.setArguments(bundleA0G);
        if (c34271dg == f05.A00 || !ECG.A1W(f05)) {
            return;
        }
        f05.A00 = c34271dg;
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0S(c34271dg, "contextual_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
        c0a7A07.A0K(f05.A0J);
        c0a7A07.A06();
    }

    @Override // p000X.C4CP
    public void Cg5(Bundle bundle, EnumC34711eb enumC34711eb) {
        C24750yX.A0G(enumC34711eb, 0);
        this.A01.A0J.A1b(bundle, enumC34711eb);
    }

    @Override // p000X.C4CP
    public void Cg8(ThreadViewParams threadViewParams) {
        C24750yX.A0G(threadViewParams, 0);
        C56333S1c c56333S1c = this.A01.A0H;
        if (c56333S1c != null) {
            c56333S1c.A01(threadViewParams);
        }
    }

    @Override // p000X.C4CP
    public void D6h(int i) {
        this.A01.A0J.A1a(i);
    }

    @Override // p000X.C4CP
    public void DAV(C70203Jt c70203Jt) {
        F05 f05 = this.A01;
        C273418w.A0G(f05.A0G);
        C34491e2 c34491e2A02 = C34491e2.A02(c70203Jt);
        if (c34491e2A02 == f05.A04 || !ECG.A1W(f05)) {
            return;
        }
        f05.A04 = c34491e2A02;
        C0A7 c0a7A07 = ECH.A07(f05);
        c0a7A07.A0S(c34491e2A02, "secondary_folder_fragment_tag", R.id._name_removed__res_0x7f0b08f6);
        c0a7A07.A0K(f05.A0J);
        c0a7A07.A06();
    }

    @Override // p000X.C4CP
    public void DJQ(int i, int i2) {
    }
}
