package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;

/* renamed from: X.GrP, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35400GrP implements HR5 {
    public final /* synthetic */ F3T A00;

    public C35400GrP(F3T f3t) {
        this.A00 = f3t;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        C51b c51b = c30246EEu.A08;
        return new C30246EEu(platformSearchUserData, c30246EEu.A03, null, null, null, this.A00.A00, c51b, null, null, null, null);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        C51b c51b = c30246EEu.A08;
        return C30246EEu.A00(c30246EEu.A03, threadSummary, this.A00.A00, c51b);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(G3O g3o, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        return C30246EEu.A04(g3o, this.A00.A00, c30246EEu.A08);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        return new C30246EEu(null, null, null, null, c31757Es4, this.A00.A00, c30246EEu.A08, null, null, null, null);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        C51b c51b = c30246EEu.A08;
        return C30246EEu.A01(c30246EEu.A03, this.A00.A00, c51b, messageSearchMessageModel);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        C51b c51b = c30246EEu.A08;
        return C30246EEu.A02(c30246EEu.A03, this.A00.A00, c51b, messageSearchThreadModel);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        Preconditions.checkNotNull(c30246EEu);
        C51b c51b = c30246EEu.A08;
        return C30246EEu.A03(c30246EEu.A03, this.A00.A00, c51b, user);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        C30246EEu c30246EEuA05 = C30246EEu.A05(ClientDataSourceIdentifier.A10, C51b.A0T);
        if (c32731FaG != null) {
            c30246EEuA05.A00 = c32731FaG;
        }
        return c30246EEuA05;
    }
}
