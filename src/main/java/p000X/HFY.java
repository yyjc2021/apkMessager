package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;

/* loaded from: classes7.dex */
public final class HFY implements Runnable {
    public static final String __redex_internal_original_name = "StoryViewerTappableStickerComponentSpec$createAndShowLinkTooltip$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC44228KtA A03;
    public final /* synthetic */ InterfaceC44229KtB A04;
    public final /* synthetic */ HMQ A05;
    public final /* synthetic */ HMQ A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ int[] A09;

    public HFY(View view, FbUserSession fbUserSession, InterfaceC44228KtA interfaceC44228KtA, InterfaceC44229KtB interfaceC44229KtB, HMQ hmq, HMQ hmq2, String str, int[] iArr, double d, boolean z) {
        this.A02 = fbUserSession;
        this.A01 = view;
        this.A07 = str;
        this.A06 = hmq;
        this.A05 = hmq2;
        this.A08 = z;
        this.A09 = iArr;
        this.A00 = d;
        this.A04 = interfaceC44229KtB;
        this.A03 = interfaceC44228KtA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        ViewParent parent;
        View view = this.A01;
        Context contextA0B = AbstractC93734aB.A0B(view);
        String str = this.A07;
        HMQ hmq = this.A06;
        HMQ hmq2 = this.A05;
        boolean z = this.A08;
        int i = C01932._name_removed__res_0x7f1e021c;
        if (z) {
            i = C01932._name_removed__res_0x7f1e0764;
        }
        I04 i04A00 = JEK.A00(contextA0B, str, i);
        if (z) {
            View viewA0J = i04A00.A0J(R.id._name_removed__res_0x7f0b0846);
            if (viewA0J != null && (parent = viewA0J.getParent()) != null && parent.getParent() != null) {
                viewA0J.setOnClickListener(new ViewOnClickListenerC34508Gag(hmq, i04A00, 30));
                ViewParent parent2 = viewA0J.getParent().getParent();
                C24750yX.A0C(parent2);
                ((View) parent2).post(new RunnableC43101KXx(viewA0J, parent2, 12, 0));
            }
            View viewA0J2 = i04A00.A0J(R.id._name_removed__res_0x7f0b15a9);
            if (viewA0J2 != null && viewA0J2.getParent() != null) {
                viewA0J2.setOnClickListener(new ViewOnClickListenerC34508Gag(hmq2, i04A00, 31));
                ViewParent parent3 = viewA0J2.getParent();
                C24750yX.A0C(parent3);
                ((View) parent3).post(new RunnableC43101KXx(viewA0J2, parent3, 0, 12));
                viewA0J2.setContentDescription(contextA0B.getString(2132033599));
            }
        } else {
            i04A00.A0O(hmq);
        }
        C32059EyJ.A07(view, this.A03, this.A04, i04A00, this.A09, this.A00);
    }
}
