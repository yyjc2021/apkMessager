package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.messaging.service.model.AddMembersResult;
import com.facebook.user.model.User;
import com.facebook.user.model.UserFbidIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.concurrent.CancellationException;

/* loaded from: classes7.dex */
public final class EZ6 extends AbstractC45222La6 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ OWE A02;
    public final /* synthetic */ C34446GSu A03;
    public final /* synthetic */ C32795Fc2 A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ G8H A06;
    public final /* synthetic */ AddMembersParams A07;
    public final /* synthetic */ ImmutableList A08;

    public EZ6(Context context, FbUserSession fbUserSession, OWE owe, C34446GSu c34446GSu, C32795Fc2 c32795Fc2, ThreadSummary threadSummary, G8H g8h, AddMembersParams addMembersParams, ImmutableList immutableList) {
        this.A04 = c32795Fc2;
        this.A02 = owe;
        this.A06 = g8h;
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A07 = addMembersParams;
        this.A03 = c34446GSu;
        this.A08 = immutableList;
        this.A05 = threadSummary;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0118  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String string;
        String string2;
        boolean z;
        boolean z2;
        GUR gur;
        int i;
        Object[] objArr;
        Object objValueOf;
        C32795Fc2 c32795Fc2 = this.A04;
        ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "addToGroup onSuccessfulResult");
        this.A03.A0A(null, true);
        this.A02.DDQ();
        Context context = this.A00;
        G8H g8h = this.A06;
        AddMembersParams addMembersParams = this.A07;
        ImmutableList immutableList = this.A08;
        ThreadSummary threadSummary = this.A05;
        g8h.A00.A06.A0e = false;
        AddMembersResult addMembersResult = (AddMembersResult) ((OperationResult) obj).A09();
        if (addMembersParams.A02) {
            ImmutableList immutableList2 = addMembersResult.A01;
            if (immutableList2 == null) {
                string = null;
                string2 = null;
                z = true;
            } else if (immutableList2.isEmpty()) {
                ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "No participants were added.");
                if (((C113355Tl) c32795Fc2.A03.get()).A06(threadSummary)) {
                    string = null;
                    string2 = null;
                } else {
                    string = context.getString(2132022504);
                    string2 = context.getString(2132018559);
                }
                z2 = true;
                C33992FzX c33992FzX = (C33992FzX) c32795Fc2.A04.get();
                if (immutableList2 != null) {
                    immutableList2.size();
                }
                ((C35261ff) C273418w.A0D(c33992FzX.A00)).A00("android_group_addition_partial_success");
                if (string != null && string2 != null) {
                    ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "showErrorDialogs.");
                    gur = z2 ? null : new GUR(c32795Fc2, g8h, 5);
                    GD1 gd1A00 = GRP.A00(context);
                    gd1A00.A05 = string;
                    gd1A00.A04 = string2;
                    if (gur != null) {
                        gd1A00.A02 = gur;
                    }
                    GRP.A01(gd1A00, (C125865w9) C28231Dh.A01(context, 49309));
                    return;
                }
            } else {
                ImmutableSet immutableSetA08 = ImmutableSet.A08(immutableList2);
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    User userA0Z = C18N.A0Z(it);
                    if (!immutableSetA08.contains(new UserFbidIdentifier(userA0Z.A17))) {
                        builder.add((Object) userA0Z);
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                if (immutableListBuild.isEmpty()) {
                    string = null;
                    string2 = null;
                    z = true;
                } else {
                    ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "notAddedUsers is not empty.");
                    string = context.getString(2132022504);
                    if (immutableListBuild.size() == 1) {
                        i = 2132029553;
                        objArr = new Object[]{ECH.A0g(immutableListBuild, 0).displayName};
                    } else {
                        if (immutableListBuild.size() == 2) {
                            i = 2132034712;
                            objArr = new Object[2];
                            objArr[0] = ECH.A0g(immutableListBuild, 0).displayName;
                            objValueOf = ECH.A0g(immutableListBuild, 1).displayName;
                        } else {
                            i = 2132027032;
                            objArr = new Object[2];
                            objArr[0] = ECH.A0g(immutableListBuild, 0).displayName;
                            objValueOf = Integer.valueOf(immutableListBuild.size() - 1);
                        }
                        objArr[1] = objValueOf;
                    }
                    string2 = context.getString(i, objArr);
                    z = false;
                }
            }
            z2 = false;
            if (z) {
                ((C35261ff) C273418w.A0D(((C33992FzX) c32795Fc2.A04.get()).A00)).A00("android_group_addition_success");
            } else {
                C33992FzX c33992FzX2 = (C33992FzX) c32795Fc2.A04.get();
                if (immutableList2 != null) {
                }
                ((C35261ff) C273418w.A0D(c33992FzX2.A00)).A00("android_group_addition_partial_success");
            }
            if (string != null) {
                ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "showErrorDialogs.");
                if (z2) {
                }
                GD1 gd1A002 = GRP.A00(context);
                gd1A002.A05 = string;
                gd1A002.A04 = string2;
                if (gur != null) {
                }
                GRP.A01(gd1A002, (C125865w9) C28231Dh.A01(context, 49309));
                return;
            }
        } else {
            ((C35261ff) C273418w.A0D(((C33992FzX) c32795Fc2.A04.get()).A00)).A00("android_group_addition_success");
        }
        ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", "successfully closed.");
        g8h.A00();
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        ((G9O) this.A04.A01.get()).A00("AddGroupMemberHelper", AnonymousClass001.A0Z(cancellationException, "addToGroup onCancel", AnonymousClass001.A0k()));
        this.A03.A0A(cancellationException.toString(), false);
        this.A02.DDQ();
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        C32795Fc2 c32795Fc2 = this.A04;
        ((G9O) c32795Fc2.A01.get()).A00("AddGroupMemberHelper", AnonymousClass001.A0Z(serviceException, "addToGroup onServiceException", AnonymousClass001.A0k()));
        this.A02.DDQ();
        this.A06.A00.A06.A0e = false;
        C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(ECF.A0A(c32795Fc2.A06), 49309);
        Context context = this.A00;
        GD1 gd1A00 = GRP.A00(context);
        gd1A00.A05 = AbstractC22360AkL.A0q(context);
        gd1A00.A03 = serviceException;
        GRP.A01(gd1A00, c125865w9);
        ((C35261ff) C273418w.A0D(((C33992FzX) c32795Fc2.A04.get()).A00)).A00("android_group_addition_failure");
        this.A03.A0A(serviceException.toString(), false);
    }
}
