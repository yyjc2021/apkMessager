package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class C5Y extends AbstractC191338zW {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC22214Ahr A04;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0kr] */
    public static final ImmutableList A00(C5Y c5y) {
        ?? A0t;
        CallModel callModelA0i = AbstractC165637oT.A0i(((AbstractC191338zW) c5y).A00);
        if (callModelA0i == null) {
            A0t = C17700kr.A00;
        } else {
            ArrayList arrayList = callModelA0i.remoteParticipants;
            C24750yX.A0B(arrayList);
            A0t = AnonymousClass001.A0t();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((CallParticipant) next).state == 17) {
                    A0t.add(next);
                }
            }
        }
        ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(A0t.size());
        for (CallParticipant callParticipant : A0t) {
            String str = callParticipant.userId;
            C24750yX.A0B(str);
            builderBuilderWithExpectedSize.add((Object) new BT1(str, callParticipant.userProfile.name, 8));
        }
        return C1C4.A01(builderBuilderWithExpectedSize);
    }

    public static final void A01(FbUserSession fbUserSession, C5Y c5y, Integer num) {
        C8BY c8by = (C8BY) AbstractC29061Hl.A04(c5y.A00, fbUserSession, 66419);
        ImmutableList immutableListA00 = A00(c5y);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA00);
        Iterator<E> it = immutableListA00.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((BT1) it.next()).A00);
        }
        c8by.A0k(num, "join_requests_drawer", C18N.A0d(arrayListA1R));
    }

    @Override // p000X.C8r3
    public void A0W() {
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(this.A00, this.A01, 68165)).Cov(this.A04);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        A0c(new C22819AsD(this, 20), true);
        ((InterfaceC22289Aj9) AbstractC29061Hl.A04(this.A00, this.A01, 68165)).A6M(this.A04);
    }

    @Override // p000X.AbstractC191338zW
    public String A0b() {
        return "ViewJoinRequestsDrawerPresenter";
    }
}
