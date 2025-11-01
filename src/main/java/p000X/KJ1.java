package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KJ1 implements Function {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C40722JPq A04;

    public KJ1(FbUserSession fbUserSession, C40722JPq c40722JPq, long j, long j2, long j3) {
        this.A04 = c40722JPq;
        this.A03 = fbUserSession;
        this.A02 = j;
        this.A00 = j2;
        this.A01 = j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0173  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object obj2;
        C38108I7x c38108I7x;
        HT4 ht4;
        JUY juy;
        String str;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IYA iya = (IYA) this.A04.A00.get();
        FbUserSession fbUserSession = this.A03;
        long j = jCurrentTimeMillis - this.A02;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(iya.A00), C18M.A00(1683));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event_location", "biim__suggested__reply");
            C37715HvS c37715HvS = new C37715HvS();
            c37715HvS.A06("latency_ms", Long.valueOf(j));
            AbstractC36439HSu.A1H(c37715HvS, c62112rgA0A, fbUserSession);
            c62112rgA0A.Beo();
        }
        if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
            HT4 ht42 = (HT4) obj2;
            if (!AbstractC165607oQ.A0x(ht42, I5A.class, -1662361203, -1180006856).isEmpty()) {
                ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht42, I5A.class, -1662361203, -1180006856);
                ArrayList arrayListA0r = C18O.A0r(immutableListA0x);
                Iterator<E> it = immutableListA0x.iterator();
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    if (ht4A0V != null && ht4A0V.A0L(-340323263, I59.class, -755207281) != null && C18N.A0J(ht4A0V, I59.class, -340323263, -755207281).A0W(C38108I7x.class, 645370618, -797562815, -1864408792) != null && (c38108I7x = (C38108I7x) C18N.A0J(ht4A0V, I59.class, -340323263, -755207281).A0W(C38108I7x.class, 645370618, -797562815, -1864408792)) != null && c38108I7x.A0w() != null && c38108I7x.A0w().A0L(-1289032093, I57.class, -470484103) != null && C18N.A0J(c38108I7x.A0w(), I57.class, -1289032093, -470484103).A0W(I56.class, -403068042, -2013771121, 525133959) != null && (ht4 = (HT4) C18N.A0J(c38108I7x.A0w(), I57.class, -1289032093, -470484103).A0W(I56.class, -403068042, -2013771121, 525133959)) != null) {
                        String strA0t = ht4.A0t(1246912830);
                        String strA0t2 = ht4.A0t(1631003727);
                        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(114), -1649467243);
                        if (strA0t2 != null && !TextUtils.isEmpty(strA0t2.trim())) {
                            juy = new JUY();
                            juy.A06 = strA0t2;
                            juy.A01 = EnumC39794Iv1.A02;
                            juy.A00 = 2132033722;
                        } else if (strA0t != null && !TextUtils.isEmpty(strA0t.trim()) && strA0v != null && !TextUtils.isEmpty(strA0v.trim())) {
                            juy = new JUY();
                            juy.A06 = strA0t;
                            juy.A01 = EnumC39794Iv1.A05;
                            juy.A09 = strA0v;
                            int i = 0;
                            switch (strA0v.hashCode()) {
                                case -1611296843:
                                    str = "LOCATION";
                                    if (strA0v.equals(str)) {
                                        i = 2132033721;
                                        break;
                                    }
                                    break;
                                case 517424258:
                                    str = "USER_FAQ";
                                    if (strA0v.equals(str)) {
                                    }
                                    break;
                                case 719927989:
                                    if (strA0v.equals("USER_FAQ_SAVED_REPLY")) {
                                        i = 2132033723;
                                        break;
                                    }
                                    break;
                            }
                            juy.A00 = i;
                        }
                        arrayListA0r.add(new ReplyEntry(juy));
                    }
                }
                if (!arrayListA0r.isEmpty()) {
                    ImmutableList.m410of();
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0r);
                    C2N6.A07(immutableListCopyOf, "replyEntries");
                    return new SuggestedReplyOpenTopSheetParams(immutableListCopyOf, null, this.A01, this.A00, true);
                }
            }
        }
        return null;
    }
}
