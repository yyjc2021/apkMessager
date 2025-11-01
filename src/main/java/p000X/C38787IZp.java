package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.model.cards.MontageAddYoursSticker;
import com.facebook.messaging.photos.editing.InteractiveAddYoursStickerLayer;
import com.facebook.messaging.photos.editing.InteractiveStickerLayer;
import com.google.common.base.Preconditions;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IZp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38787IZp extends AbstractC38804IaJ {
    public LinearLayout A00;
    public FbUserSession A01;
    public C41681s6 A02;
    public C57162hE A03;
    public LithoView A04;
    public MontageAddYoursSticker A05;
    public InteractiveAddYoursStickerLayer A06;
    public InterfaceC44451Kwt A07;
    public C40854JVg A08;
    public IFB A09;
    public boolean A0A;

    public static void A00(C38787IZp c38787IZp) {
        LithoView lithoView = c38787IZp.A04;
        if (lithoView != null) {
            FbUserSession fbUserSession = c38787IZp.A01;
            C57162hE c57162hE = c38787IZp.A03;
            IFB ifb = c38787IZp.A09;
            AbstractC22360AkL.A1N(fbUserSession, ifb);
            C24397Bf8 c24397Bf8 = new C24397Bf8();
            c24397Bf8.A00 = fbUserSession;
            c24397Bf8.A01 = c57162hE;
            c24397Bf8.A02 = null;
            c24397Bf8.A03 = ifb;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c24397Bf8);
        }
    }

    @Override // p000X.AbstractC38804IaJ, p000X.AbstractC42001JtZ
    public void A0J(Object obj) {
        if (!this.A0A) {
            super.A0J(obj);
        }
        A0N();
    }

    @Override // p000X.AbstractC38804IaJ
    public void A0O(FbUserSession fbUserSession) {
        InterfaceC44451Kwt interfaceC44451Kwt;
        ((InteractiveStickerLayer) this.A06).A00 = this.A0A;
        super.A0O(fbUserSession);
        IFB ifb = this.A09;
        C24750yX.A0G(ifb, 1);
        String str = ifb.A05;
        List list = ifb.A06;
        this.A09 = new IFB(ifb.A01, ifb.A02, str, ifb.A04, ifb.A03, list, ifb.A00, this.A0A, ifb.A07, ifb.A08);
        LinearLayout linearLayout = this.A00;
        if (linearLayout != null) {
            if (this.A0A) {
                ViewGroup viewGroupA0j = AbstractC36435HSq.A0j(((AbstractC38804IaJ) this).A00);
                Preconditions.checkNotNull(viewGroupA0j);
                viewGroupA0j.invalidate();
                viewGroupA0j.requestLayout();
                viewGroupA0j.bringChildToFront(linearLayout);
                linearLayout.postDelayed(new Runnable() { // from class: X.KS9
                    public static final String __redex_internal_original_name = "InteractiveAddYoursStickerLayerPresenter$$ExternalSyntheticLambda1";

                    @Override // java.lang.Runnable
                    public final void run() {
                        C38787IZp c38787IZp = this.A00;
                        C169037vG.A0A(c38787IZp.A02, c38787IZp.A03);
                    }
                }, 100L);
            } else {
                CharSequence charSequenceA08 = C169037vG.A08(this.A02, this.A03);
                if (charSequenceA08 != null) {
                    IFB ifb2 = this.A09;
                    C24750yX.A0G(ifb2, 1);
                    boolean z = ifb2.A09;
                    List list2 = ifb2.A06;
                    EKZ ekz = ifb2.A01;
                    int i = ifb2.A00;
                    boolean z2 = ifb2.A07;
                    Integer num = ifb2.A02;
                    String str2 = ifb2.A04;
                    String str3 = ifb2.A03;
                    boolean z3 = ifb2.A08;
                    String strTrim = charSequenceA08.toString().trim();
                    C24750yX.A0G(strTrim, 0);
                    this.A09 = new IFB(ekz, num, strTrim, str2, str3, list2, i, z, z2, z3);
                }
                Context context = linearLayout.getContext();
                Object systemService = context.getSystemService("input_method");
                Preconditions.checkNotNull(systemService);
                AbstractC22359AkK.A1A(linearLayout, (InputMethodManager) systemService);
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity.getWindow() != null) {
                        activity.getWindow().addFlags(1024);
                    }
                }
            }
            A00(this);
            if (!this.A09.A05.isEmpty() || (interfaceC44451Kwt = this.A07) == null) {
                return;
            }
            interfaceC44451Kwt.Bzr();
        }
    }

    public void A0Q(boolean z) {
        if (this.A0A != z) {
            this.A0A = z;
            A0O(this.A01);
            InterfaceC44451Kwt interfaceC44451Kwt = this.A07;
            if (interfaceC44451Kwt == null || !z) {
                return;
            }
            interfaceC44451Kwt.CAB(true);
        }
    }
}
