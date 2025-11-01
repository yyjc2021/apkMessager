package p000X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import redex.C$StoreFenceHelper;

/* renamed from: X.AwO */
/* loaded from: classes6.dex */
public final class C23061AwO extends HT8 {
    public final C273418w A00;
    public final MigColorScheme A01;

    @NeverInline
    public C23061AwO(Context context, MigColorScheme migColorScheme) {
        super(new C5ER(context), AbstractC22359AkK.A02(AbstractC26656ChQ.A00, migColorScheme));
        this.A01 = migColorScheme;
        this.A00 = C273318u.A01(context, 65552);
    }

    public static C23061AwO A00(Context context, MigColorScheme migColorScheme) {
        AbstractC272018e.A05(68401);
        return new C23061AwO(context, migColorScheme);
    }

    @NeverInline
    public static C23061AwO A01(AbstractC25831CFz abstractC25831CFz) {
        Context contextRequireContext = abstractC25831CFz.requireContext();
        MigColorScheme migColorSchemeA1a = abstractC25831CFz.A1a();
        C24750yX.A0C(migColorSchemeA1a);
        return new C23061AwO(contextRequireContext, migColorSchemeA1a);
    }

    private final void A02(CharSequence charSequence) {
        C40243J6g c40243J6g = super.A00;
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(c40243J6g.A03);
        MigColorScheme migColorScheme = this.A01;
        C33A c33a = new C33A();
        c33a.A01 = charSequence;
        c33a.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0N.A10(c33a);
        lithoViewA0N.setAccessibilityHeading(true);
        c40243J6g.A0E = lithoViewA0N;
    }

    @Override // p000X.HT8
    @NeverInline
    public DialogInterfaceC37358Hog A0L() {
        View decorView;
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = super.A0L();
        Window window = dialogInterfaceC37358HogA0L.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setImportantForAccessibility(2);
        }
        C5ET.A00(dialogInterfaceC37358HogA0L);
        return dialogInterfaceC37358HogA0L;
    }

    @Override // p000X.HT8
    @NeverInline
    public void A0M(int i) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A00);
        A02(super.A00.A03.getString(i));
    }

    @Override // p000X.HT8
    @Deprecated(message = "This method has been deprecated due to lack of accessibility features", replaceWith = @ReplaceWith(expression = "MigAlertDialogBuilderFactory.builderWithItemList()", imports = {}))
    public void A0N(DialogInterface.OnClickListener onClickListener, CharSequence[] charSequenceArr) {
        C24750yX.A0G(charSequenceArr, 0);
        super.A0N(onClickListener, charSequenceArr);
    }

    @Override // p000X.HT8
    @Deprecated(message = "This method has been deprecated due to lack of accessibility features", replaceWith = @ReplaceWith(expression = "MigAlertDialogBuilderFactory.builderWithSingleChoiceItemList()", imports = {}))
    public void A0O(DialogInterface.OnClickListener onClickListener, CharSequence[] charSequenceArr, int i) {
        super.A0O(onClickListener, charSequenceArr, i);
    }

    @Override // p000X.HT8
    @NeverInline
    public void A0P(CharSequence charSequence) {
        FbUserSession fbUserSession = C19p.A07;
        AbstractC93754aD.A1E(this.A00);
        A02(charSequence);
    }

    public final void A0Q(E8Q e8q, Integer num, List list, List list2) {
        C24750yX.A0G(num, 3);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(super.A00.A03);
        MigColorScheme migColorScheme = this.A01;
        C25012Bp3 c25012Bp3 = new C25012Bp3();
        c25012Bp3.A01 = migColorScheme;
        c25012Bp3.A02 = num;
        c25012Bp3.A04 = list;
        c25012Bp3.A03 = list2;
        c25012Bp3.A00 = e8q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0N.A10(c25012Bp3);
        super.A0I(lithoViewA0N);
    }
}
