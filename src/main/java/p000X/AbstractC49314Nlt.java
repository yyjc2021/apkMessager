package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nlt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC49314Nlt implements C4LR {
    public final C5RA A00;
    public final ImmutableList A01;

    public AbstractC49314Nlt(C5RA c5ra, AbstractC864840v... abstractC864840vArr) {
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(abstractC864840vArr);
        this.A00 = c5ra;
        this.A01 = ImmutableList.copyOf((Iterable) immutableListCopyOf);
    }

    @Override // p000X.C4LR
    public OperationResult BQg(C4G0 c4g0, C1NL c1nl) {
        C4GG it = this.A01.iterator();
        while (it.hasNext()) {
            AbstractC864840v abstractC864840v = (AbstractC864840v) it.next();
            if (abstractC864840v.A01().equals(c1nl.A06)) {
                return AbstractC44815L6u.A0D(abstractC864840v, this.A00, c1nl.A00.getParcelable(AnonymousClass001.A0X(abstractC864840v)));
            }
        }
        return c4g0.BQf(c1nl);
    }
}
