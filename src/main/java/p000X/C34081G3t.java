package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* renamed from: X.G3t, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34081G3t {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final ThreadSummary A00(FbUserSession fbUserSession, C34081G3t c34081G3t, ThreadSummary threadSummary, String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C47P c47p = (C47P) AbstractC272018e.A05(98420);
        ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
        ImmutableMap immutableMapA00 = threadCustomizationBIp.A00.A00(c47p);
        ImmutableMap.Builder builderA15 = ECF.A15();
        if (str2 != null) {
            builderA15.put(str, str2);
        }
        C4GG c4ggA0e = C18N.A0e((ImmutableCollection) immutableMapA00.entrySet());
        while (c4ggA0e.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(c4ggA0e);
            C24750yX.A0F(entryA13);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            if (!C24750yX.areEqual(key, str)) {
                builderA15.put(key, value);
            }
        }
        C2MQ c2mqA0n = ECF.A0n(threadSummary);
        String str3 = threadCustomizationBIp.A02;
        c2mqA0n.A07(new ThreadCustomization(new NicknamesMap(builderA15.build()), threadCustomizationBIp.A01, str3));
        ThreadSummary threadSummaryA0q = ECF.A0q(c2mqA0n);
        ((C101074nl) AbstractC29061Hl.A04(c34081G3t.A00, fbUserSession, 98466)).A0c(threadSummaryA0q);
        ((C1OF) C273418w.A0D(c34081G3t.A03)).A09(fbUserSession, threadSummaryA0q.A0i, "ThreadSummaryNicknameUpdater");
        return threadSummaryA0q;
    }
}
