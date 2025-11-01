package p000X;

import com.facebook.contacts.properties.CollationChangedTracker;

/* renamed from: X.EYp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30630EYp extends C4CG {
    public final /* synthetic */ CollationChangedTracker A00;

    public C30630EYp(CollationChangedTracker collationChangedTracker) {
        this.A00 = collationChangedTracker;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C18960nH.A08(CollationChangedTracker.class, "failed to redindex contacts db", th, C18N.A1Z());
    }
}
