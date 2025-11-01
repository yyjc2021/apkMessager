package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.TCb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58375TCb {
    public N3S A00;
    public NMM A01;
    public List A02;

    public static void A00(N3S n3s, AbstractC58375TCb abstractC58375TCb, NMM nmm) {
        abstractC58375TCb.A01 = nmm;
        abstractC58375TCb.A00 = n3s;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
