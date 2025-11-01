package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.9uU */
/* loaded from: classes5.dex */
public final class C208179uU {
    public C1CI A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C208959wS A04;
    public ThreadKey A05;
    public C133746Pz A06;
    public String A07;
    public Map A08;
    public Map A09;
    public boolean A0A;

    public static final void A00(C208179uU c208179uU) {
        C208959wS c208959wS;
        ImmutableList immutableList = (ImmutableList) c208179uU.A09.get(c208179uU.A07);
        if (immutableList != null && (c208959wS = c208179uU.A04) != null) {
            c208959wS.A00(immutableList);
        }
        C273418w.A0G(c208179uU.A03);
        AbstractC165617oR.A1T(c208179uU.A06, 2132034470);
        c208179uU.A0A = true;
    }
}
