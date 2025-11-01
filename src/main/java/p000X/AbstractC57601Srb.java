package p000X;

import com.facebook.graphql.modelutil.BaseModel;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Srb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57601Srb {
    public static final C56522SCd A00(String str, List list, boolean z) {
        Object obj = BaseModel.A00;
        SCQ scqA0c = SCQ.A0c(null, 995505444);
        scqA0c.A1u("Video");
        scqA0c.A1W(3355, str);
        scqA0c.A1Y(-1099189116, z);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BSQ bsq = (BSQ) it.next();
            String str2 = bsq.A00;
            String str3 = bsq.A04;
            String str4 = bsq.A02;
            String str5 = bsq.A03;
            SCN scnA0G = SCN.A0G(null, -1087353613);
            scnA0G.A1W(-1097462182, str2);
            scnA0G.A1W(-129427758, str4);
            scnA0G.A1W(-958874724, str3);
            scnA0G.A1W(487553405, str5);
            builder.add((Object) scnA0G.A1S("VideoCaptionLocale", C56520SCa.class, -1087353613));
        }
        scqA0c.A1s(C1C4.A01(builder), -1363133599);
        C56522SCd c56522SCdA1v = scqA0c.A1v();
        C24750yX.A0C(c56522SCdA1v);
        return c56522SCdA1v;
    }
}
