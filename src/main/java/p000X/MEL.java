package p000X;

import android.content.Context;
import android.content.IntentFilter;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes9.dex */
public final class MEL extends AbstractC22836AsU {
    public final /* synthetic */ HTZ A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MEL(C118825ig c118825ig, HTZ htz, HTZ htz2) {
        super(c118825ig, htz);
        this.A00 = htz2;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ View A0O(Context context) {
        float f = C37319HnP.A01;
        int i = this.A00.getInt(54, 280);
        C37319HnP c37319HnP = new C37319HnP(context);
        c37319HnP.A00 = JD1.A00(280);
        c37319HnP.A00 = JD1.A00(i);
        return c37319HnP;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ Object A0Q(View view, C118825ig c118825ig, HTZ htz, Object obj) {
        NBU.A01 = (C37319HnP) view;
        LHD lhd = new LHD();
        Context context = c118825ig.A00;
        C03Z.A02(lhd, context, new IntentFilter("crop_action_crop_completed"), false);
        lhd.A00 = new MaA();
        NLT.A06.A04 = htz.getBoolean(38, false);
        NBU.A01(context, "LOAD_PROPIC_FOR_PREVIEW");
        NBU.A01(context, "LOAD_FRAME");
        return null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0R(View view, C118825ig c118825ig, HTZ htz) {
        NLT nlt = NLT.A06;
        nlt.A00 = null;
        nlt.A01 = null;
        ((ImageView) view).setImageBitmap(null);
        NBU.A00 = null;
        AbstractC48607NBz.A00 = 0;
        AbstractC48607NBz.A01 = null;
    }

    @Override // p000X.AbstractC22836AsU
    public /* bridge */ /* synthetic */ void A0S(View view, C118825ig c118825ig, HTZ htz, Object obj) {
    }

    @Override // p000X.C4E5
    public /* bridge */ /* synthetic */ Object AJp(Context context) {
        float f = C37319HnP.A01;
        int i = this.A00.getInt(54, 280);
        C37319HnP c37319HnP = new C37319HnP(context);
        c37319HnP.A00 = JD1.A00(280);
        c37319HnP.A00 = JD1.A00(i);
        return c37319HnP;
    }
}
