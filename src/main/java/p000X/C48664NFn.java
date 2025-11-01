package p000X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentHost;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.NFn, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C48664NFn {
    public static final C48664NFn A01 = new C48664NFn();
    public final N0C A00 = new N0C();

    public C45236LaO A00(View view) throws NoSuchFieldException, ClassNotFoundException, SecurityException {
        View view2;
        ArrayList arrayListA00 = this.A00.A00();
        if (arrayListA00 == null || arrayListA00.isEmpty()) {
            return null;
        }
        int size = arrayListA00.size();
        MQQ mqq = null;
        while (true) {
            int i = size - 1;
            if (size > 0) {
                mqq = (MQQ) arrayListA00.get(i);
                View view3 = mqq.A00;
                if (!C24750yX.areEqual(view3, view) && !AbstractC22359AkK.A1Y(view3.getTag(R.id._name_removed__res_0x7f0b08ba))) {
                    break;
                }
                size = i;
            } else if (mqq == null) {
                view2 = null;
            }
        }
        view2 = mqq.A00;
        if (!(view2 instanceof ViewGroup)) {
            return null;
        }
        C24750yX.A0G(view2, 2);
        C45236LaO c45236LaO = new C45236LaO(null, null, this, C0RG.A00, view2);
        LaR.A00.A01(c45236LaO);
        return c45236LaO;
    }

    public AbstractC48709NLw A01(View view, ViewGroup viewGroup, AbstractC48709NLw abstractC48709NLw, Integer num) {
        LaR laR;
        if (this instanceof C45238LaS) {
            AbstractC93764aE.A13(abstractC48709NLw, viewGroup, view);
            if (view instanceof LithoView) {
                ComponentHost componentHost = (ComponentHost) view;
                C24750yX.A0G(componentHost, 4);
                C45234LaM c45234LaM = new C45234LaM(viewGroup, abstractC48709NLw, this, C0RG.A01, componentHost);
                c45234LaM.A00 = viewGroup;
                c45234LaM.A01 = AnonymousClass001.A0w();
                C45234LaM.A01(c45234LaM, componentHost);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c45234LaM;
            }
            if (view instanceof ComponentHost) {
                Class<?> cls = view.getClass();
                C18960nH.A04(cls, AnonymousClass001.A0Z(cls, "Bare ComponentHost not supported ", AnonymousClass001.A0k()));
            }
        } else {
            AbstractC93764aE.A13(abstractC48709NLw, viewGroup, view);
        }
        if (C18O.A1Y(view.getTag(R.id._name_removed__res_0x7f0b08ba), true)) {
            return null;
        }
        if (view instanceof ViewGroup) {
            LaR c45237LaP = new C45237LaP(viewGroup, abstractC48709NLw, this, num, view);
            LaR.A00.A01(c45237LaP);
            laR = c45237LaP;
        } else {
            LaQ laQ = new LaQ(viewGroup, abstractC48709NLw, this, num, view);
            laQ.A01 = abstractC48709NLw;
            laQ.A00 = viewGroup;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            laR = laQ;
        }
        return laR;
    }
}
