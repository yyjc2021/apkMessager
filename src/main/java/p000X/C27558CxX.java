package p000X;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.List;
import java.util.Locale;

/* renamed from: X.CxX */
/* loaded from: classes6.dex */
public final class C27558CxX {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ Context A03;
    public final /* synthetic */ Intent A04;
    public final /* synthetic */ C0X0 A05;
    public final /* synthetic */ FbUserSession A06;
    public final /* synthetic */ E9L A07;
    public final /* synthetic */ DB8 A08;
    public final /* synthetic */ EnumC182918jA A09;
    public final /* synthetic */ ThreadKey A0A;
    public final /* synthetic */ String A0B;

    public C27558CxX(Context context, Intent intent, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l, DB8 db8, EnumC182918jA enumC182918jA, ThreadKey threadKey, String str, int i, long j, long j2) {
        this.A08 = db8;
        this.A06 = fbUserSession;
        this.A04 = intent;
        this.A0A = threadKey;
        this.A02 = j;
        this.A01 = j2;
        this.A03 = context;
        this.A05 = c0x0;
        this.A0B = str;
        this.A00 = i;
        this.A07 = e9l;
        this.A09 = enumC182918jA;
    }

    public void A00(ThreadSummary threadSummary) {
        Integer num;
        CL6 cl6;
        if (threadSummary == null) {
            DB8 db8 = this.A08;
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C272118f.A01(67199);
            AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) C272118f.A01(67200);
            abstractC63092tJ.A0G("community_channel_not_found");
            abstractC63092tJ2.A0G("community_channel_not_found");
            FbUserSession fbUserSession = this.A06;
            Intent intent = this.A04;
            DB8.A06(intent, db8, "community_channel_not_found");
            ThreadKey threadKey = this.A0A;
            long j = this.A02;
            long j2 = this.A01;
            Context context = this.A03;
            if (!intent.getBooleanExtra("from_notification", false)) {
                ((C22724AqU) AbstractC93744aC.A0f(db8.A01, 83048)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), String.valueOf(j), threadKey != null ? C18O.A0g(threadKey) : null, null, "join_group_chat_access_error", "thread_invitation", "thread_join_access_error", null, null, null));
            }
            ((D8z) C273418w.A0D(db8.A02)).A02(context, fbUserSession, String.valueOf(j), String.valueOf(j2));
            return;
        }
        DB8 db82 = this.A08;
        FbUserSession fbUserSession2 = this.A06;
        Context context2 = this.A03;
        C0X0 c0x0 = this.A05;
        String str = this.A0B;
        int i = this.A00;
        Intent intent2 = this.A04;
        long j3 = this.A02;
        long j4 = this.A01;
        E9L e9l = this.A07;
        EnumC182918jA enumC182918jA = this.A09;
        if (threadSummary.A2W) {
            if (AbstractC52392Tx.A02(threadSummary)) {
                if (C18N.A1X(C461821h.A00((C461821h) C273418w.A0D(db82.A08)), 36317461773496866L)) {
                    ((GAK) C273418w.A0D(db82.A09)).A00(context2, fbUserSession2, threadSummary);
                    return;
                } else {
                    AbstractC272018e.A05(82251);
                    D0E.A00(c0x0, threadSummary);
                    return;
                }
            }
            G9L g9l = (G9L) C273418w.A0D(db82.A03);
            C29131Dne c29131Dne = new C29131Dne(context2, intent2, fbUserSession2, e9l, db82, enumC182918jA, threadSummary, 0, j3, j4);
            if (AbstractC134076Rg.A00(context2, fbUserSession2, threadSummary)) {
                ((C35509GtY) AbstractC272018e.A05(98533)).A01(context2, c0x0, fbUserSession2, threadSummary, 1);
                return;
            } else if (((C1722582r) C273418w.A0D(g9l.A00)).A01(fbUserSession2, threadSummary)) {
                AbstractC22355AkG.A0H(631).A16(context2, c0x0, fbUserSession2, threadSummary, new C7H(c29131Dne, 0)).A00(true);
                return;
            } else {
                c29131Dne.invoke();
                return;
            }
        }
        C24750yX.areEqual(str, AbstractC93724aA.A00(1018));
        Integer[] numArrA00 = C0RG.A00(15);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                num = C0RG.A06;
                break;
            }
            num = numArrA00[i2];
            String strA00 = AbstractC26312CbL.A00(num);
            Locale locale = Locale.ROOT;
            String upperCase = strA00.toUpperCase(locale);
            C24750yX.A0C(upperCase);
            String upperCase2 = str.toUpperCase(locale);
            C24750yX.A0C(upperCase2);
            if (upperCase.equals(upperCase2)) {
                break;
            } else {
                i2++;
            }
        }
        CL6[] cl6ArrValues = CL6.values();
        int length2 = cl6ArrValues.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length2) {
                cl6 = CL6.A00;
                break;
            }
            cl6 = cl6ArrValues[i3];
            if (cl6.intValue == i) {
                break;
            } else {
                i3++;
            }
        }
        AbstractC63092tJ abstractC63092tJ3 = (AbstractC63092tJ) C272118f.A01(67199);
        AbstractC63092tJ abstractC63092tJ4 = (AbstractC63092tJ) C272118f.A01(67200);
        String string = cl6.toString();
        abstractC63092tJ3.A0V("join_behavior", string);
        abstractC63092tJ4.A0V("join_behavior", string);
        D3K d3k = (D3K) C273418w.A0D(db82.A04);
        List listA11 = AbstractC22353AkE.A11(c0x0);
        C24750yX.A0C(listA11);
        Object objA0X = AbstractC12100Xa.A0X(listA11);
        D3K.A00(context2, c0x0, objA0X instanceof LifecycleOwner ? (LifecycleOwner) objA0X : null, Pj8.A0u, fbUserSession2, d3k, cl6, null, threadSummary, num, null, new C29131Dne(context2, intent2, fbUserSession2, e9l, db82, enumC182918jA, threadSummary, 1, j3, j4));
    }
}
