package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.HFb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36111HFb implements Runnable {
    public static final String __redex_internal_original_name = "StoryViewerTappableStickerComponentSpec$createAndShowTooltip$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ InterfaceC44228KtA A03;
    public final /* synthetic */ InterfaceC44229KtB A04;
    public final /* synthetic */ HMQ A05;
    public final /* synthetic */ C41681s6 A06;
    public final /* synthetic */ C2Pl A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ int[] A0A;

    public RunnableC36111HFb(View view, FbUserSession fbUserSession, InterfaceC44228KtA interfaceC44228KtA, InterfaceC44229KtB interfaceC44229KtB, HMQ hmq, C41681s6 c41681s6, C2Pl c2Pl, String str, int[] iArr, double d, boolean z) {
        this.A02 = fbUserSession;
        this.A07 = c2Pl;
        this.A06 = c41681s6;
        this.A08 = str;
        this.A09 = z;
        this.A05 = hmq;
        this.A0A = iArr;
        this.A01 = view;
        this.A00 = d;
        this.A04 = interfaceC44229KtB;
        this.A03 = interfaceC44228KtA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zA1X = C18N.A1X(C1CO.A03(), 2378183852052846574L);
        C41681s6 c41681s6 = this.A06;
        Context applicationContext = zA1X ? c41681s6.A0C : c41681s6.A0C.getApplicationContext();
        C24750yX.A0F(applicationContext);
        String str = this.A08;
        boolean z = this.A09;
        C18P.A1I(applicationContext, str);
        int i = C01932._name_removed__res_0x7f1e021c;
        if (z) {
            i = C01932._name_removed__res_0x7f1e0221;
        }
        I04 i04A00 = JEK.A00(applicationContext, str, i);
        i04A00.A0O(this.A05);
        int[] iArr = this.A0A;
        C32059EyJ.A07(this.A01, this.A03, this.A04, i04A00, iArr, this.A00);
    }
}
