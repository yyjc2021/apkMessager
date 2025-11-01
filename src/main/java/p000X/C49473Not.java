package p000X;

import com.facebook.http.interfaces.RequestPriority;
import com.facebook.structuredsurvey.api.PostSurveyAnswersParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: X.Not */
/* loaded from: classes9.dex */
public final class C49473Not implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PostSurveyAnswersMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        PostSurveyAnswersParams postSurveyAnswersParams = (PostSurveyAnswersParams) obj;
        ImmutableMap immutableMap = postSurveyAnswersParams.A02;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        Iterator itA15 = ECH.A15(immutableMap);
        while (itA15.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA15);
            String strA0j = AnonymousClass001.A0j(entryA13);
            AbstractCollection abstractCollection = (AbstractCollection) entryA13.getValue();
            C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
            Iterator it = abstractCollection.iterator();
            while (it.hasNext()) {
                c77173i9A0W.A0i(AnonymousClass001.A0h(it));
            }
            c2l6A0w.A0i(c77173i9A0W, strA0j);
        }
        String string = c2l6A0w.toString();
        ImmutableList immutableList = postSurveyAnswersParams.A01;
        C77173i9 c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF);
        Iterator<E> it2 = immutableList.iterator();
        while (it2.hasNext()) {
            AbstractCollection abstractCollection2 = (AbstractCollection) it2.next();
            C77173i9 c77173i9A0W3 = AbstractC44810L6p.A0W(c38941mF);
            Iterator it3 = abstractCollection2.iterator();
            while (it3.hasNext()) {
                c77173i9A0W3.A0i(AnonymousClass001.A0h(it3));
            }
            c77173i9A0W2.A0h(c77173i9A0W3);
        }
        String string2 = c77173i9A0W2.toString();
        ImmutableList immutableList2 = postSurveyAnswersParams.A00;
        C77173i9 c77173i9A0W4 = AbstractC44810L6p.A0W(c38941mF);
        Iterator<E> it4 = immutableList2.iterator();
        while (it4.hasNext()) {
            c77173i9A0W4.A0i(it4.next().toString());
        }
        String string3 = c77173i9A0W4.toString();
        ImmutableMap immutableMap2 = postSurveyAnswersParams.A03;
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        Iterator itA152 = ECH.A15(immutableMap2);
        while (itA152.hasNext()) {
            AbstractC93764aE.A11(c2l6A0w2, itA152);
        }
        String string4 = c2l6A0w2.toString();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("answers", string));
        arrayListA0t.add(new BasicNameValuePair("pages", string2));
        arrayListA0t.add(new BasicNameValuePair("session_blob", postSurveyAnswersParams.A04));
        arrayListA0t.add(new BasicNameValuePair("page_numbers", string3));
        arrayListA0t.add(new BasicNameValuePair("context", string4));
        arrayListA0t.add(new BasicNameValuePair("disable_event_logging", Boolean.toString(postSurveyAnswersParams.A06)));
        return new C864740u(RequestPriority.CAN_WAIT, C0RG.A01, "postResponse", "POST", AbstractC10760Rg.A0Z(postSurveyAnswersParams.A05, "/responses"), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}
