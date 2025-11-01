package p000X;

import android.content.Context;
import android.content.Intent;
import android.widget.TextView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.widget.text.BetterButton;

/* renamed from: X.Ijg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39223Ijg extends CustomLinearLayout implements CallerContextable {
    public static final String __redex_internal_original_name = "GroupAttachmentView";
    public TextView A00;
    public TextView A01;
    public TextView A02;
    public FbDraweeView A03;
    public C273418w A04;
    public C273418w A05;
    public C5LB A06;
    public BetterButton A07;
    public static final String A09 = C39223Ijg.class.getName();
    public static final CallerContext A08 = CallerContext.A06(C39223Ijg.class);

    public static final void A00(C39223Ijg c39223Ijg, C118265hN c118265hN) {
        A22.A01.A00(C0RG.A01);
        C273418w c273418w = c39223Ijg.A04;
        if (c273418w != null) {
            if (!((C34383GKy) C273418w.A0D(c273418w)).A01(c118265hN.A0o())) {
                c39223Ijg.A01(c118265hN);
                return;
            }
            c39223Ijg.A01(c118265hN);
            C273418w c273418w2 = c39223Ijg.A04;
            if (c273418w2 != null) {
                ((C34383GKy) C273418w.A0D(c273418w2)).A00();
                return;
            }
        }
        C24750yX.A0O("ntUrlOxygenUtils");
        throw C0RU.createAndThrow();
    }

    private final void A01(C118265hN c118265hN) {
        C10E c10eA02;
        Intent intentA0C = AbstractC93734aB.A0C();
        if (C18N.A1X(C1CO.A08(), 36312913400633468L)) {
            intentA0C.putExtra("group_view_referrer", "share_messenger");
        }
        String strA0o = c118265hN.A0o();
        if (strA0o != null) {
            AbstractC36436HSr.A12(intentA0C, strA0o);
        }
        Context context = getContext();
        boolean zA01 = GPM.A01(context, intentA0C);
        C273418w c273418w = this.A05;
        if (zA01) {
            if (c273418w != null) {
                c10eA02 = AbstractC93754aD.A0c(c273418w);
                c10eA02.A0B(context, intentA0C);
                return;
            }
            C24750yX.A0O("secureContextHelper");
            throw C0RU.createAndThrow();
        }
        if (c273418w != null) {
            c10eA02 = ((C06I) C273418w.A0D(c273418w)).A02();
            c10eA02.A0B(context, intentA0C);
            return;
        }
        C24750yX.A0O("secureContextHelper");
        throw C0RU.createAndThrow();
    }
}
