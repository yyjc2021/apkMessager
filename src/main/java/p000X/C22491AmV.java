package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;

/* renamed from: X.AmV */
/* loaded from: classes6.dex */
public final class C22491AmV implements CallerContextable {
    public static final CallerContext A06 = CallerContext.A06(C22491AmV.class);
    public static final String __redex_internal_original_name = "ContactPickerUserFetcher";
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C1Ae A05;

    public C22491AmV(C1Ae c1Ae) {
        this.A05 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A01 = AbstractC93734aB.A0W();
        this.A03 = C273518x.A00(98467);
        this.A04 = C273318u.A03(interfaceC76673fl, 98468);
        this.A02 = AbstractC165607oQ.A0O();
    }

    public final ImmutableList A00(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A07(this.A01).A00();
        if (list.isEmpty()) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0F(immutableListM410of);
            return immutableListM410of;
        }
        C84793wt c84793wtA00 = ((EEH) C273418w.A0D(this.A04)).A00(fbUserSession, A06, list);
        AbstractC93734aB.A1N(c84793wtA00, 827233804892197L);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 827233804892197L);
        try {
            Collection<EL3> collectionA00 = ((AbstractC1519679d) c1obA02.A03(c84793wtA00).get()).A00();
            if (collectionA00 == null) {
                C24750yX.A0K(collectionA00, "null cannot be cast to non-null type kotlin.collections.Collection<com.facebook.messaging.graphql.threads.UserInfoInterfaces.UserInfo>");
                throw C0RU.createAndThrow();
            }
            if (list.size() != collectionA00.size()) {
                C273418w.A06(this.A02).DBI("ContactPickerUserFetcher_fetchUserFailure", "The GraphQL fetch returned a different number of users.");
            }
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            for (EL3 el3 : collectionA00) {
                this.A03.A00.get();
                builderA0x.add((Object) EL7.A02(el3));
            }
            return C1C4.A01(builderA0x);
        } catch (CancellationException unused) {
            return C18N.A0c();
        }
    }
}
