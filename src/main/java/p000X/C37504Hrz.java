package p000X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hrz */
/* loaded from: classes8.dex */
public final class C37504Hrz extends C4K7 {
    public int A00;
    public FbUserSession A01;
    public JOH A02;
    public C37607Htg A03;
    public List A04;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        ImageView imageView;
        C37607Htg c37607Htg = (C37607Htg) c44c;
        C24750yX.A0G(c37607Htg, 0);
        String strA0w = C18N.A0w(this.A04, i);
        boolean zA1P = AnonymousClass001.A1P(i, this.A00);
        if (strA0w != null) {
            try {
                Uri uriA04 = C0C4.A04(strA0w);
                if (uriA04 != null && (imageView = c37607Htg.A00) != null) {
                    LithoView lithoView = c37607Htg.A01;
                    C41681s6 c41681s6 = lithoView.A0A;
                    C53E c53eA06 = C53C.A06(c41681s6);
                    c53eA06.A2S(C5LL.A01(uriA04, null));
                    C53G c53gA0E = AbstractC165607oQ.A0E();
                    ((HTF) c53gA0E).A07 = C8AF.A01(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                    c53gA0E.A01(InterfaceC84623wX.A01);
                    AbstractC165617oR.A18(c53eA06, c53gA0E);
                    c53eA06.A2T(C37607Htg.A02);
                    c53eA06.A0D();
                    AbstractC165627oS.A1J(ComponentTree.A01(c53eA06.A00, c41681s6), lithoView, false);
                    imageView.setVisibility(zA1P ? 0 : 8);
                }
            } catch (SecurityException e) {
                C18960nH.A0H(C37607Htg.__redex_internal_original_name, "Cannot parse image uri", e);
            }
        }
        if (i == this.A00) {
            this.A03 = c37607Htg;
        }
        c37607Htg.A0I.setOnClickListener(new ViewOnClickListenerC42237Jzu(i, 3, this, c37607Htg));
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        View viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e063f, viewGroup, false);
        CallerContext callerContext = C37607Htg.A02;
        AbstractC22357AkI.A1P(viewInflate);
        C37607Htg c37607Htg = new C37607Htg(viewInflate);
        c37607Htg.A01 = (LithoView) AbstractC165617oR.A0B(viewInflate, R.id._name_removed__res_0x7f0b1131);
        ViewStub viewStub = (ViewStub) viewInflate.findViewById(R.id._name_removed__res_0x7f0b141f);
        if (viewStub != null) {
            View viewInflate2 = viewStub.inflate();
            C24750yX.A0K(viewInflate2, ECE.A00(0));
            ImageView imageView = (ImageView) viewInflate2;
            c37607Htg.A00 = imageView;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.single_selection_mark);
                AbstractC93754aD.A17(c37607Htg.A00);
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37607Htg;
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A04.size();
    }
}
