package p000X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: X.KYi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43112KYi implements Runnable {
    public static final String __redex_internal_original_name = "SAYTStateTracker$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41863Jqj A01;
    public final /* synthetic */ InterfaceC161447h8 A02;
    public final /* synthetic */ EBB A03;
    public final /* synthetic */ String A04;

    public RunnableC43112KYi(FbUserSession fbUserSession, C41863Jqj c41863Jqj, InterfaceC161447h8 interfaceC161447h8, EBB ebb, String str) {
        this.A01 = c41863Jqj;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A02 = interfaceC161447h8;
        this.A03 = ebb;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        String lowerCase;
        float fMax;
        C41863Jqj c41863Jqj = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(c41863Jqj.A05);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            C4GG it2 = ((ImmutableCollection) it.next()).iterator();
            while (it2.hasNext()) {
                ReplyEntry replyEntry = (ReplyEntry) it2.next();
                C1D3 c1d3 = (C1D3) c41863Jqj.A07.get();
                Float fValueOf = Float.valueOf(0.0f);
                if (str != null) {
                    float length = str.length();
                    if (length >= 5.0f) {
                        String str2 = replyEntry.A0A;
                        if (str2 != null && AbstractC36440HSv.A1W(c1d3, str, str2)) {
                            fValueOf = Float.valueOf(Math.max(0.0f, length / str2.length()));
                        }
                        String str3 = replyEntry.A05;
                        if (str3 != null && AbstractC36440HSv.A1W(c1d3, str, str3)) {
                            fValueOf = Float.valueOf(Math.max(fValueOf.floatValue(), length / str3.length()));
                        }
                        if (AbstractC36440HSv.A1W(c1d3, str, replyEntry.A06)) {
                            fMax = Math.max(fValueOf.floatValue(), length / r6.length());
                            fValueOf = Float.valueOf(fMax);
                        }
                    } else {
                        String str4 = replyEntry.A0A;
                        if (str4 != null && replyEntry.A01 == EnumC39794Iv1.A04 && (((lowerCase = str4.toLowerCase(c1d3.A04())) == null || lowerCase.length() < 5) && str4.toLowerCase(c1d3.A04()).equals(str) && C18N.A1X(C1CO.A09(c41863Jqj.A08), 36315919878007236L))) {
                            fMax = 1.0f;
                            fValueOf = Float.valueOf(fMax);
                        }
                    }
                }
                if (fValueOf.floatValue() != 0.0f && (replyEntry.A01 != EnumC39794Iv1.A03 || (((C34331dm) C273418w.A0D(((G7d) c41863Jqj.A08.get()).A00)).A03(fbUserSession, 38) && C18N.A1X(C1CO.A08(), 36315919877745088L)))) {
                    AbstractC36437HSs.A1X(fValueOf, replyEntry, arrayListA0t2);
                }
            }
        }
        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = null;
        if (!arrayListA0t2.isEmpty()) {
            C0OO.A01(c41863Jqj.A04, "threadkey must be not null");
            if (((C34331dm) C273418w.A0D(((G7d) c41863Jqj.A08.get()).A00)).A03(fbUserSession, 49) && C18N.A1X(C1CO.A08(), 36315919877810625L) && ((C41736Jmh) c41863Jqj.A09.get()).A02()) {
                ImmutableList.m410of();
                Collections.sort(arrayListA0t2, new C36851HeM(c41863Jqj, 3));
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it3 = arrayListA0t2.iterator();
                while (it3.hasNext()) {
                    builder.add(((Pair) it3.next()).second);
                }
                ImmutableList immutableListBuild = builder.build();
                C2N6.A07(immutableListBuild, "replyEntries");
                suggestedReplyOpenTopSheetParams = new SuggestedReplyOpenTopSheetParams(immutableListBuild, str, 0L, c41863Jqj.A04.A05, true);
            }
        }
        C18N.A14(c41863Jqj.A0B).execute(new KUR(this, suggestedReplyOpenTopSheetParams));
    }
}
