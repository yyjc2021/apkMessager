package p000X;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import android.widget.ViewAnimator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphView;
import com.facebook.fig.listitem.FigListItem;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.text.BreakIterator;
import java.util.EnumSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jn6 */
/* loaded from: classes8.dex */
public class C41761Jn6 {
    public static final Uri A05 = Uri.parse("https://www.facebook.com/maps/report/?");
    public Context A00;
    public InterfaceC44209Ksr A01;
    public InterfaceC44210Kss A02;
    public CharSequence A03;
    public CharSequence A04;

    public C41761Jn6(final Context context) throws Resources.NotFoundException {
        String string = context.getResources().getString(2132025136);
        String string2 = context.getResources().getString(2132025138);
        this.A00 = context;
        this.A04 = string;
        this.A03 = string2;
        this.A02 = new InterfaceC44210Kss() { // from class: X.K3a
            @Override // p000X.InterfaceC44210Kss
            public final InterfaceC44571Kyr AIs() {
                return new K3Y(context);
            }
        };
        this.A01 = new InterfaceC44209Ksr() { // from class: X.K3W
            @Override // p000X.InterfaceC44209Ksr
            public final void DBq(Intent intent) {
                this.A00.A00.startActivity(intent);
            }
        };
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    private Dialog A00(Dialog dialog) throws Resources.NotFoundException {
        C22580Anz c22580Anz = new C22580Anz(dialog, this, 0);
        C37176Hju c37176Hju = new C37176Hju(this, 0);
        C37176Hju c37176Hju2 = new C37176Hju(this, 1);
        Context context = this.A00;
        String string = context.getResources().getString(2132025137);
        String string2 = context.getResources().getString(2132025135);
        String string3 = context.getResources().getString(2132029587);
        SpannableStringBuilder spannableStringBuilderA0A = AbstractC165607oQ.A0A(string);
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(string);
        spannableStringBuilderA0A.setSpan(c22580Anz, 0, characterInstance.last(), 33);
        SpannableStringBuilder spannableStringBuilderA0A2 = AbstractC165607oQ.A0A(string2);
        BreakIterator characterInstance2 = BreakIterator.getCharacterInstance();
        characterInstance2.setText(string2);
        spannableStringBuilderA0A2.setSpan(c37176Hju, 0, characterInstance2.last(), 33);
        SpannableStringBuilder spannableStringBuilderA0A3 = AbstractC165607oQ.A0A(string3);
        BreakIterator characterInstance3 = BreakIterator.getCharacterInstance();
        characterInstance3.setText(string3);
        spannableStringBuilderA0A3.setSpan(c37176Hju2, 0, characterInstance3.last(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilderA0A.append((CharSequence) "\n").append((CharSequence) spannableStringBuilderA0A2).append((CharSequence) "\n").append((CharSequence) spannableStringBuilderA0A3);
        InterfaceC44571Kyr interfaceC44571KyrAIs = this.A02.AIs();
        interfaceC44571KyrAIs.D5b(this.A00.getResources().getString(2132025134));
        interfaceC44571KyrAIs.D1J(spannableStringBuilderAppend);
        interfaceC44571KyrAIs.D3E(null, context.getResources().getString(R.string.ok));
        Dialog dialogAIm = interfaceC44571KyrAIs.AIm();
        dialogAIm.show();
        J1L.A00 = dialogAIm;
        return dialogAIm;
    }

    public void A01(Context context, Uri uri, EnumSet enumSet) throws Resources.NotFoundException {
        Dialog dialogAIm;
        if (!(this instanceof C37736Hvn)) {
            if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                return;
            }
            InterfaceC44571Kyr interfaceC44571KyrAIs = this.A02.AIs();
            interfaceC44571KyrAIs.D1J(this.A03);
            interfaceC44571KyrAIs.D3E(new DialogInterfaceOnClickListenerC42081JvA(uri, this, 0), this.A04);
            Dialog dialogAIm2 = interfaceC44571KyrAIs.AIm();
            dialogAIm2.setOnCancelListener(new DialogInterfaceOnCancelListenerC42078Jv7(this, uri, 0));
            TextView textView = (TextView) A00(dialogAIm2).findViewById(R.id.message);
            if (textView != null) {
                AbstractC36439HSu.A1E(textView);
                textView.setLineSpacing(0.0f, 1.4f);
                return;
            }
            return;
        }
        C37736Hvn c37736Hvn = (C37736Hvn) this;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            return;
        }
        c37736Hvn.A00 = uri;
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        if (enumSet.contains(EnumC39881IwQ.OSM)) {
            c37736Hvn.A04 = "init";
            SparseArray sparseArray = C37736Hvn.A07;
            Object obj = sparseArray.get(com.facebook.orca.R.id._name_removed__res_0x7f0b0d41);
            Preconditions.checkNotNull(obj);
            c37736Hvn.A02 = ((JRV) obj).A02;
            c37736Hvn.A03 = "";
            ViewAnimator viewAnimator = (ViewAnimator) LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e03c2, (ViewGroup) null);
            dialogAIm = new DialogC39081Ifs(context, fbUserSessionA0N, c37736Hvn);
            Window window = dialogAIm.getWindow();
            Preconditions.checkNotNull(window);
            window.setGravity(80);
            ViewGroup viewGroup = (ViewGroup) viewAnimator.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0d3f);
            View viewRequireViewById = viewAnimator.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0d45);
            FigListItem figListItem = (FigListItem) viewRequireViewById.requireViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0d47);
            int iA03 = AbstractC22353AkE.A03(context, EnumC41571rt.A0B);
            if (figListItem.A01 == 11) {
                View view = figListItem.A0K;
                C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.fbui.widget.glyph.GlyphView");
                ((GlyphView) view).A00(iA03);
            }
            View viewFindViewById = viewRequireViewById.findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0d46);
            ViewOnClickListenerC42242Jzz viewOnClickListenerC42242Jzz = new ViewOnClickListenerC42242Jzz(1, viewRequireViewById, viewAnimator, figListItem, viewFindViewById, c37736Hvn);
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (sparseArray.get(childAt.getId()) != null) {
                    childAt.setOnClickListener(viewOnClickListenerC42242Jzz);
                }
            }
            ViewOnClickListenerC42241Jzy viewOnClickListenerC42241Jzy = new ViewOnClickListenerC42241Jzy(1, context, viewFindViewById, dialogAIm, c37736Hvn);
            View view2 = figListItem.A0K;
            if (view2 != null) {
                view2.setOnClickListener(viewOnClickListenerC42241Jzy);
            }
            viewAnimator.setDisplayedChild(viewAnimator.indexOfChild(viewGroup));
            dialogAIm.setContentView(viewAnimator);
        } else {
            InterfaceC44571Kyr interfaceC44571KyrAIs2 = ((C41761Jn6) c37736Hvn).A02.AIs();
            interfaceC44571KyrAIs2.D5b(context.getResources().getString(2132025134));
            interfaceC44571KyrAIs2.D1J(((C41761Jn6) c37736Hvn).A03);
            interfaceC44571KyrAIs2.D3E(DialogInterfaceOnClickListenerC42096JvP.A00(c37736Hvn, 2), ((C41761Jn6) c37736Hvn).A04);
            interfaceC44571KyrAIs2.D1l(DialogInterfaceOnClickListenerC42096JvP.A00(c37736Hvn, 1), context.getResources().getString(R.string.cancel));
            dialogAIm = interfaceC44571KyrAIs2.AIm();
        }
        TextView textView2 = (TextView) c37736Hvn.A00(dialogAIm).findViewById(com.facebook.orca.R.id._name_removed__res_0x7f0b0de4);
        if (textView2 != null) {
            AbstractC36439HSu.A1E(textView2);
            textView2.setLineSpacing(0.0f, 1.4f);
        }
    }

    public void A02(Uri uri) {
        this.A01.DBq(AbstractC93734aB.A0C().setData(A05.buildUpon().appendQueryParameter("static_map_url", uri.toString()).build()).setFlags(268435456));
    }
}
