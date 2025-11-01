package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D8N {
    public C99364kY A00;
    public FbUserSession A01;

    public static final SettableFuture A00(D8N d8n, int i) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, d8n, 73);
        C99364kY c99364kY = d8n.A00;
        Integer numValueOf = Integer.valueOf(i);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c99364kY);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new DT4(0, mailboxFutureImplA04, numValueOf, c99364kY, 0));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    public static final SettableFuture A01(D8N d8n, boolean z) {
        SettableFuture settableFutureA0f = C18N.A0f();
        C22463Am3 c22463Am3A00 = C22463Am3.A00(settableFutureA0f, d8n, 72);
        C99364kY c99364kY = d8n.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c99364kY);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0I);
        C18P.A19(mailboxFutureImplA04, interfaceExecutorC879147rA0I, new GxA(0, c99364kY, mailboxFutureImplA04, Integer.MAX_VALUE, 0, z));
        mailboxFutureImplA04.addResultCallback(c22463Am3A00);
        return settableFutureA0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final List A02(List list) {
        Map mapA0E;
        ?? A0t;
        Number number;
        Number number2;
        Number number3;
        List list2;
        String str;
        Number number4;
        if (list == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            if (!(obj instanceof Map) || (mapA0E = (Map) obj) == null) {
                mapA0E = C05A.A0E();
            }
            Object obj2 = mapA0E.get(C18M.A00(595));
            if (obj2 == null) {
                obj2 = 0L;
            }
            long jLongValue = (!(obj2 instanceof Long) || (number4 = (Number) obj2) == null) ? 0L : number4.longValue();
            Object obj3 = mapA0E.get("thread_name");
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            Object obj4 = mapA0E.get("thread_picture_url_fallback_csv");
            if ((obj4 instanceof String) && (str = (String) obj4) != null) {
                str3 = str;
            }
            Object obj5 = mapA0E.get("thread_custom_thread_picture_url");
            String str4 = obj5 instanceof String ? (String) obj5 : null;
            String strA0H = AbstractC18130li.A0H(str3, "entity_id=", str3);
            String strA0I = AbstractC18130li.A0I(strA0H, "&", strA0H);
            Object obj6 = mapA0E.get("thread_participant_fbids");
            if (!(obj6 instanceof List) || (list2 = (List) obj6) == null) {
                A0t = C17700kr.A00;
            } else {
                A0t = AnonymousClass001.A0t();
                for (Object obj7 : list2) {
                    if (obj7 instanceof Long) {
                        A0t.add(obj7);
                    }
                }
            }
            boolean zIsEmpty = A0t.isEmpty();
            List listA0u = A0t;
            if (zIsEmpty) {
                listA0u = A0t;
                if (strA0I.length() > 0) {
                    listA0u = AbstractC22360AkL.A0u(Long.parseLong(strA0I));
                }
            }
            Object obj8 = mapA0E.get("thread_num_videos");
            if (obj8 == null) {
                obj8 = 0;
            }
            int iIntValue = (!(obj8 instanceof Integer) || (number3 = (Number) obj8) == null) ? 0 : number3.intValue();
            Object obj9 = mapA0E.get("thread_num_images");
            if (obj9 == null) {
                obj9 = 0;
            }
            int iIntValue2 = (!(obj9 instanceof Integer) || (number2 = (Number) obj9) == null) ? 0 : number2.intValue();
            Object obj10 = mapA0E.get("thread_media_disk_usage");
            if (obj10 == null) {
                obj10 = 0L;
            }
            String strA00 = AbstractC26518Cer.A00((!(obj10 instanceof Long) || (number = (Number) obj10) == null) ? 0L : number.longValue());
            ImmutableList immutableListA0d = C18N.A0d(listA0u);
            BQQ bqq = new BQQ();
            bqq.A00 = i;
            bqq.A03 = jLongValue;
            bqq.A07 = str2;
            bqq.A04 = immutableListA0d;
            bqq.A05 = str4;
            bqq.A02 = iIntValue;
            bqq.A01 = iIntValue2;
            bqq.A06 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(bqq);
            i = i2;
        }
        return AbstractC12100Xa.A0m(arrayListA1R);
    }
}
