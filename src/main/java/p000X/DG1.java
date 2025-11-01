package p000X;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragmentContainer;
import com.facebook.messaging.memories.nux.MemoriesNuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DG1 implements InterfaceC11400Ue {

    /* renamed from: $t */
    public final int f1204$t;
    public final Object A00;

    public DG1(Function2 function2, int i) {
        this.f1204$t = i;
        C24750yX.A0G(function2, 1);
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC11400Ue
    public final C0A1 BpV(View view, C0A1 c0a1) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        switch (this.f1204$t) {
            case 0:
                C18O.A1K(view, 0, c0a1);
                int i2 = Build.VERSION.SDK_INT;
                String strA00 = AbstractC93724aA.A00(0);
                if (i2 < 30) {
                    C0PO c0poA0C = AbstractC22363AkO.A0C(c0a1, 15);
                    Cx0 cx0 = (Cx0) this.A00;
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams == null) {
                        throw AnonymousClass001.A0R(strA00);
                    }
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i = c0poA0C.A00;
                    cx0.A00 = i;
                    marginLayoutParams.topMargin = c0poA0C.A03;
                } else {
                    C0PO c0poA0C2 = AbstractC22363AkO.A0C(c0a1, 7);
                    Cx0 cx02 = (Cx0) this.A00;
                    int iMax = Math.max(0, ((C28170DOu) cx02.A04.getValue()).A00);
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 == null) {
                        throw AnonymousClass001.A0R(strA00);
                    }
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i3 = c0poA0C2.A00;
                    cx02.A00 = i3;
                    marginLayoutParams.topMargin = c0poA0C2.A03;
                    i = i3 + iMax;
                }
                marginLayoutParams.bottomMargin = i;
                view.setLayoutParams(marginLayoutParams);
                return c0a1;
            case 1:
                C24750yX.A0G(c0a1, 1);
                C0PO c0poA0C3 = AbstractC22363AkO.A0C(c0a1, 2);
                ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment = (ExpandableBottomSheetDialogFragment) this.A00;
                int i4 = c0poA0C3.A00;
                ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer = expandableBottomSheetDialogFragment.A00;
                if (expandableBottomSheetDialogFragmentContainer != null) {
                    expandableBottomSheetDialogFragmentContainer.setPadding(0, 0, 0, i4);
                    return c0a1;
                }
                C24750yX.A0O("container");
                break;
            case 2:
                C24750yX.A0G(c0a1, 1);
                C0PO c0poA0C4 = c0a1.A00.A0C(16);
                C24750yX.A0C(c0poA0C4);
                MemoriesNuxFragment memoriesNuxFragment = (MemoriesNuxFragment) this.A00;
                LithoView lithoViewA0D = AbstractC22362AkN.A0D(memoriesNuxFragment.A02);
                int i5 = c0poA0C4.A00;
                int i6 = c0poA0C4.A03 / 2;
                FbUserSession fbUserSession = memoriesNuxFragment.A00;
                if (fbUserSession != null) {
                    MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(memoriesNuxFragment);
                    DFH dfhA01 = DFH.A01(memoriesNuxFragment, 32);
                    C28261DSh c28261DShA00 = C28261DSh.A00(memoriesNuxFragment, 167);
                    C24750yX.A0G(migColorSchemeA0V, 2);
                    C24613Bic c24613Bic = new C24613Bic();
                    c24613Bic.A03 = fbUserSession;
                    c24613Bic.A04 = migColorSchemeA0V;
                    c24613Bic.A00 = i5;
                    c24613Bic.A01 = i6;
                    c24613Bic.A02 = dfhA01;
                    c24613Bic.A05 = c28261DShA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoViewA0D.A10(c24613Bic);
                    return c0a1;
                }
                C18N.A1A();
                break;
            case 3:
            default:
                return (C0A1) ((Function2) this.A00).invoke(view, c0a1);
            case 4:
                C24750yX.A0G(c0a1, 1);
                C23349B4v c23349B4v = (C23349B4v) this.A00;
                C08290Eo c08290Eo = c0a1.A00;
                c23349B4v.A01 = c08290Eo.A0C(7).A03;
                c23349B4v.A00 = c08290Eo.A0C(7).A00;
                C23349B4v.A01(c23349B4v);
                return c0a1;
            case 5:
                boolean zA0V = C24750yX.A0V(view, c0a1);
                C0PO c0poA00 = AbstractC41561rs.A00(c0a1, zA0V, zA0V);
                view.setPadding(c0poA00.A01, c0poA00.A03, c0poA00.A02, c0poA00.A00);
                C0A1 c0a12 = C0A1.A01;
                C24750yX.A0D(c0a12);
                return c0a12;
        }
        throw C0RU.createAndThrow();
    }

    public DG1(Object obj, int i) {
        this.f1204$t = i;
        this.A00 = obj;
    }
}
