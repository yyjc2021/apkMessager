package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.LUw, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45178LUw extends NH4 implements InterfaceC50584Ob0, InterfaceC50583Oaz {
    public Button A00;
    public NestedScrollView A01;
    public DialogC37022HhH A02;
    public String A03;
    public String A04;
    public boolean A05;

    @Override // p000X.NH4, p000X.InterfaceC50584Ob0
    public void onActivityCreated(Bundle bundle) {
        View viewRequireViewById;
        View view = this.mRootView;
        if (view == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context context = view.getContext();
        C24750yX.A0F(context);
        this.A02 = new DialogC37022HhH(context);
        this.A01 = new NestedScrollView(context);
        View viewInflate = LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00cd, this.A01);
        DialogC37022HhH dialogC37022HhH = this.A02;
        C24750yX.A0F(dialogC37022HhH);
        C24750yX.A0F(viewInflate);
        dialogC37022HhH.setContentView(viewInflate);
        DialogC37022HhH dialogC37022HhH2 = this.A02;
        C24750yX.A0F(dialogC37022HhH2);
        View viewFindViewById = dialogC37022HhH2.findViewById(R.id._name_removed__res_0x7f0b0097);
        C24750yX.A0K(viewFindViewById, AbstractC36434HSp.A00(0));
        String str = this.A03;
        ((TextView) viewFindViewById).setText(str);
        DialogC37022HhH dialogC37022HhH3 = this.A02;
        C24750yX.A0F(dialogC37022HhH3);
        View viewFindViewById2 = dialogC37022HhH3.findViewById(R.id._name_removed__res_0x7f0b0098);
        C24750yX.A0K(viewFindViewById2, "null cannot be cast to non-null type android.webkit.WebView");
        WebView webView = (WebView) viewFindViewById2;
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setWebViewClient(new LJE(this, 0));
        webView.loadUrl(this.A04);
        View view2 = this.mRootView;
        C24750yX.A0F(view2);
        ViewStub viewStub = (ViewStub) view2.findViewById(R.id._name_removed__res_0x7f0b1861);
        if (viewStub != null) {
            viewRequireViewById = AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e00dc);
        } else {
            View view3 = this.mRootView;
            C24750yX.A0F(view3);
            viewRequireViewById = view3.requireViewById(R.id._name_removed__res_0x7f0b1860);
            C24750yX.A0K(viewRequireViewById, ECE.A00(623));
        }
        Button button = (Button) viewRequireViewById;
        this.A00 = button;
        C24750yX.A0F(button);
        button.setText(str);
        Button button2 = this.A00;
        C24750yX.A0F(button2);
        ViewOnClickListenerC48818NbV.A01(button2, this, 28);
        Button button3 = this.A00;
        if (button3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        button3.setVisibility(8);
    }
}
