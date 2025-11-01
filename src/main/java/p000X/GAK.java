package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GAK {
    public final C461721e A02 = (C461721e) C272118f.A01(98532);
    public final C273418w A01 = AbstractC22354AkF.A09();
    public final C273418w A00 = C273318u.A00(148054);

    public final void A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        AbstractC93764aE.A13(fbUserSession, context, threadSummary);
        boolean zA00 = AbstractC31971Xk.A00(context);
        C461721e c461721e = this.A02;
        if (zA00) {
            c461721e.A00(threadSummary, 4);
            C272118f.A01(98402);
            Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
            intent.addFlags(268435456);
            AbstractC22362AkN.A15(context, intent, this.A01);
            return;
        }
        c461721e.A00 = null;
        c461721e.A01 = null;
        C273418w.A0G(this.A00);
        long j = AbstractC22352AkD.A0b(threadSummary).A04;
        HXU.A00(context);
        AbstractC272018e.A05(148055);
        G1I g1i = new G1I(fbUserSession);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        linkedHashMapA10.put("thread_id", String.valueOf(j));
        bitSetA1D.set(0);
        long jA0B = C18N.A0B((C4A5) g1i.A01.getValue(), 72624813189039834L);
        if (bitSetA1D.nextClearBit(0) < 1) {
            throw AbstractC165607oQ.A0z();
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC34572Gbj.A00);
        }
        new C48944Ndo(true, "com.bloks.www.mwb.messaging.thread.taken_down.screen_query", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, jA0B, true).A01(context, new C44971LEw(null, true, null, null, 50), AbstractC40364JBh.A00(context, null, true));
    }
}
