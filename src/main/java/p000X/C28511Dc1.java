package p000X;

import com.facebook.messaging.model.threads.ThreadParticipant;
import com.google.common.base.Predicate;
import java.util.Locale;

/* renamed from: X.Dc1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28511Dc1 implements Predicate {

    /* renamed from: $t */
    public final int f1382$t;
    public final String A00;

    public C28511Dc1(String str, int i) {
        this.f1382$t = i;
        this.A00 = str;
    }

    @Override // com.google.common.base.Predicate
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        boolean zAreEqual;
        switch (this.f1382$t) {
            case 0:
                zAreEqual = C24750yX.areEqual(obj, this.A00);
                break;
            case 1:
                ThreadParticipant threadParticipant = (ThreadParticipant) obj;
                C24750yX.A0G(threadParticipant, 0);
                zAreEqual = C24750yX.areEqual(this.A00, C2NN.A02(threadParticipant));
                break;
            case 2:
                CYM cym = (CYM) obj;
                String strReplaceAll = this.A00.replaceAll("^\\+", "");
                Locale locale = Locale.getDefault();
                return cym.A02.toLowerCase(locale).startsWith(strReplaceAll.toLowerCase(locale)) || cym.A00.startsWith(strReplaceAll);
            default:
                return false;
        }
        return !zAreEqual;
    }
}
