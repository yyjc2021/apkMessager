package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QK1 {
    public C4XP A00;
    public AnonymousClass447 A01;
    public AbstractC38111ku A02;
    public JsonSerializer A03;
    public boolean A04;

    public static QK1 A00(C4XP c4xp, AbstractC38111ku abstractC38111ku, C38981mM c38981mM, boolean z) {
        String str;
        C38491lW c38491lW = null;
        if (c38981mM != null && (str = c38981mM._simpleName) != null) {
            c38491lW = new C38491lW(str);
        }
        QK1 qk1 = new QK1();
        qk1.A02 = abstractC38111ku;
        qk1.A01 = c38491lW;
        qk1.A00 = c4xp;
        qk1.A03 = null;
        qk1.A04 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qk1;
    }
}
