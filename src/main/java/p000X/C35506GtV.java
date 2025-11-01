package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtV, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35506GtV implements HR9 {
    public C35854H4s A00;

    @Override // p000X.HR9
    public Long AXa() {
        return this.A00.actorFbid;
    }

    @Override // p000X.HR9
    public String AYK() {
        return null;
    }

    @Override // p000X.HR9
    public String AzR() {
        return ECG.A13(this.A00.messageFbid);
    }

    @Override // p000X.HR9
    public Long B30() {
        return this.A00.offlineThreadingId;
    }

    @Override // p000X.HR9
    public String BEa() {
        return null;
    }

    @Override // p000X.HR9
    public List BHq() {
        return this.A00.tags;
    }

    @Override // p000X.HR9
    public C35827H3r BIx() {
        Long l = this.A00.threadFbid;
        C35827H3r c35827H3r = new C35827H3r();
        c35827H3r.otherUserFbId = null;
        c35827H3r.threadFbId = l;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c35827H3r;
    }

    @Override // p000X.HR9
    public Long BJj() {
        return this.A00.timestamp;
    }

    @Override // p000X.HR9
    public String BM2() {
        return null;
    }
}
