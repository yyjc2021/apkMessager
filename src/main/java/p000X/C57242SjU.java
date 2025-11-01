package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.SjU, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57242SjU {
    public C58620TZt A00;
    public Integer A01;

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnimationResult(endReason=");
        Integer num = this.A01;
        sbA0k.append(num != null ? 1 - num.intValue() != 0 ? "BoundReached" : "Finished" : StrictModeDI.empty);
        sbA0k.append(", endState=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
