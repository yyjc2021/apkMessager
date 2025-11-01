package p000X;

import android.content.Context;
import android.text.format.DateFormat;
import com.facebook.rsys.metaaivoicestate.api.gen.Conversation;
import com.facebook.rsys.metaaivoicestate.api.gen.RelevantMessage;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jcr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41142Jcr {
    public static final MetaAIPsiQueryModel A00(Context context, PsiToolQueryPlan psiToolQueryPlan, String str, List list) {
        ArrayList arrayList;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Conversation conversation = (Conversation) it.next();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayList2 = conversation.messages;
                C24750yX.A0B(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    RelevantMessage relevantMessage = (RelevantMessage) it2.next();
                    String str2 = relevantMessage.senderName;
                    C24750yX.A0B(str2);
                    String str3 = relevantMessage.profilePicUrl;
                    C24750yX.A0B(str3);
                    String str4 = relevantMessage.text;
                    C24750yX.A0B(str4);
                    arrayListA0t2.add(new MetaAiPsiMessageModel(str2, str3, str4, A01(context, relevantMessage.timestampSeconds * 1000)));
                }
                String str5 = conversation.conversationName;
                C24750yX.A0B(str5);
                String str6 = conversation.conversationProfilePicUrls;
                C24750yX.A0B(str6);
                MetaAIPsiConversationModel metaAIPsiConversationModel = new MetaAIPsiConversationModel();
                metaAIPsiConversationModel.A00 = str5;
                metaAIPsiConversationModel.A01 = str6;
                metaAIPsiConversationModel.A02 = arrayListA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(metaAIPsiConversationModel);
            }
        }
        ArrayList arrayList3 = null;
        if (psiToolQueryPlan != null) {
            arrayList = psiToolQueryPlan.queries;
            arrayList3 = psiToolQueryPlan.conversations;
        } else {
            arrayList = null;
        }
        MetaAIPsiQueryModel metaAIPsiQueryModel = new MetaAIPsiQueryModel();
        metaAIPsiQueryModel.A03 = arrayList;
        metaAIPsiQueryModel.A01 = arrayList3;
        metaAIPsiQueryModel.A00 = str;
        metaAIPsiQueryModel.A02 = arrayListA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return metaAIPsiQueryModel;
    }

    public static final String A01(Context context, long j) {
        Date date = new Date(j);
        String str = DateFormat.is24HourFormat(context) ? "HH:mm" : "h:mm a";
        SimpleDateFormat simpleDateFormatA0k = AbstractC36440HSv.A0k("MMM dd");
        SimpleDateFormat simpleDateFormatA0k2 = AbstractC36440HSv.A0k(str);
        String str2 = simpleDateFormatA0k.format(date);
        C24750yX.A0C(str2);
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        C24750yX.A0C(upperCase);
        String str3 = simpleDateFormatA0k2.format(date);
        C24750yX.A0C(str3);
        String strA0s = AbstractC165617oR.A0s(context, upperCase, AbstractC93734aB.A1B(locale, str3), 2132031165);
        C24750yX.A0C(strA0s);
        return strA0s;
    }
}
