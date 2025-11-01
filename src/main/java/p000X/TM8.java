package p000X;

import com.facebook.graphql.model.GraphQLStory;
import com.facebook.graphql.modelutil.BaseModelWithTree;
import com.facebook.graphservice.interfaces.Tree;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public final class TM8 {
    public static HashMap A01 = AnonymousClass001.A0w();
    public static HashMap A02 = AnonymousClass001.A0w();
    public static HashMap A03 = AnonymousClass001.A0w();
    public static HashMap A04 = AnonymousClass001.A0w();
    public static final LinkedList A05 = new LinkedList();
    public final C0M4 A00 = C271818c.A00(163944);

    public TM8() {
        TL2 tl2 = (TL2) C272118f.A01(163945);
        A01.clear();
        if (!tl2.A01) {
            ((MobileConfigUnsafeContext) tl2.A02).AxU(C1DO.A09, 36592777766110285L);
            tl2.A01 = true;
        }
        if (tl2.A00) {
            return;
        }
        ((MobileConfigUnsafeContext) tl2.A02).AxU(C1DO.A09, 36592777766175822L);
        tl2.A00 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(SKE ske, InterfaceC182428iC interfaceC182428iC, Object obj, String str) {
        boolean zA1V;
        InterfaceC60183UCn interfaceC60183UCnA0W;
        C51612Qg c51612Qg;
        SCV scv;
        String strA0T;
        String strA0S;
        TL1 tl1 = (TL1) this.A00.get();
        if (tl1.A01) {
            zA1V = tl1.A00;
        } else {
            zA1V = C18N.A1V(C1DO.A09, tl1.A02, 36311302790319103L);
            tl1.A00 = zA1V;
            tl1.A01 = true;
        }
        if (zA1V) {
            if (obj instanceof InterfaceC60183UCn) {
                interfaceC60183UCnA0W = (InterfaceC60183UCn) obj;
            } else if (SCV.A02(obj)) {
                interfaceC60183UCnA0W = ((SCV) obj).A0W();
            } else if (!(obj instanceof C51612Qg) || (c51612Qg = (C51612Qg) obj) == null) {
                interfaceC60183UCnA0W = null;
            } else {
                Object objAiD = c51612Qg.A02().AiD("FEED_EDGE_CUSTOM_ATTRIBUTE");
                if (SCV.A02(objAiD) && (scv = (SCV) objAiD) != null) {
                    interfaceC60183UCnA0W = scv.A0W();
                }
            }
            if (interfaceC60183UCnA0W instanceof GraphQLStory) {
                try {
                    BaseModelWithTree baseModelWithTree = (BaseModelWithTree) AbstractC41082Jbr.A01((Tree) interfaceC60183UCnA0W, GraphQLStory.class, -541423194);
                    if (baseModelWithTree == null || (strA0T = baseModelWithTree.A0T(1270488759)) == null || (strA0S = baseModelWithTree.A0S()) == null) {
                        return;
                    }
                    if (strA0T.contains("page_insights") || baseModelWithTree.A0M(C56521SCc.class, -132939024, 341202575) != null) {
                        A01.put(strA0S, str);
                        if (ske.A03()) {
                            List list = ske.A0F;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator it = list.iterator();
                                if (it.hasNext()) {
                                    it.next();
                                    throw AnonymousClass001.A0R("getState");
                                }
                            }
                            Iterator it2 = ske.A0F.iterator();
                            if (it2.hasNext()) {
                                it2.next();
                                throw AnonymousClass001.A0R("getTotalHeight");
                            }
                        }
                        ((C35874H5m) interfaceC182428iC).A00.getHeight();
                    }
                } catch (IllegalArgumentException unused) {
                }
            }
        }
    }
}
