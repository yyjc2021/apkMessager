package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* loaded from: classes7.dex */
public final class GCD {
    public Integer A00 = C0RG.A00;
    public final /* synthetic */ F4S A01;

    public GCD(F4S f4s) {
        this.A01 = f4s;
    }

    public ThreadKey A00() {
        ThreadKey threadKey = this.A01.A03;
        if (threadKey != null) {
            return threadKey;
        }
        C24750yX.A0O("threadKey");
        throw C0RU.createAndThrow();
    }

    public void A01(EnumC32452FKu enumC32452FKu) {
        F4S f4s = this.A01;
        ThreadSummary threadSummary = f4s.A04;
        EnumC28011By enumC28011By = threadSummary != null ? threadSummary.A0c : null;
        C4HN c4hn = (C4HN) C273418w.A0D(f4s.A0F);
        ThreadKey threadKey = f4s.A03;
        if (threadKey == null) {
            C24750yX.A0O("threadKey");
            throw C0RU.createAndThrow();
        }
        FL9 fl9 = FL9.A08;
        C31747Erm c31747Erm = f4s.A02;
        String strA00 = null;
        if (c31747Erm != null && c31747Erm.A01) {
            strA00 = GEZ.A00(f4s.requireContext(), c31747Erm, threadKey, 2132020447, 2132020448);
        }
        c4hn.AM1(enumC28011By, threadKey, fl9, enumC32452FKu, f4s.A1a(), strA00, f4s.A07, f4s.A08).A0x(AbstractC22355AkG.A0C(f4s), C18M.A00(511));
    }
}
