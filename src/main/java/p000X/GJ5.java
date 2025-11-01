package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes7.dex */
public final class GJ5 {
    public InterfaceC76223ei A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A04;
    public final InterfaceC36303HNe A05;
    public final boolean A07;
    public final C273418w A03 = C273518x.A00(284);
    public final C0K4 A06 = AnonymousClass016.A00(C0RG.A0C, new C187098rB(this, 46));

    public GJ5(Context context, FbUserSession fbUserSession, InterfaceC36303HNe interfaceC36303HNe, boolean z) {
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A07 = z;
        this.A05 = interfaceC36303HNe;
        this.A04 = AbstractC29061Hl.A00(context, fbUserSession, 65851);
    }

    public static final ImmutableList A00(GJ5 gj5) {
        String str;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        try {
            SettableFuture settableFutureA0f = C18N.A0f();
            ((C1070651d) AbstractC29061Hl.A04(gj5.A01, gj5.A02, 99116)).A09(new ECr(settableFutureA0f, 86), gj5.A07 ? 50 : 3);
            ECS ecs = (ECS) settableFutureA0f.get(2000L, TimeUnit.MILLISECONDS);
            if (ecs != null) {
                int iA04 = C18N.A04(ecs);
                for (int i = 0; i < iA04; i++) {
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(AbstractC22356AkH.A0s(ecs.mResultSet, i, 0));
                    c1cpA0g.A0v = AbstractC22357AkI.A0n(ecs, i);
                    c1cpA0g.A15 = ecs.mResultSet.getString(i, 2);
                    Double nullableDouble = ecs.mResultSet.getNullableDouble(i, 4);
                    if (nullableDouble == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1cpA0g.A01 = (float) nullableDouble.doubleValue();
                    int integer = ecs.mResultSet.getInteger(i, 5);
                    c1cpA0g.A0X = integer != 0 ? integer != 1 ? integer != 2 ? integer != 3 ? integer != 4 ? C1CQ.UNKNOWN : C1CQ.CAN_REQUEST : C1CQ.OUTGOING_REQUEST : C1CQ.INCOMING_REQUEST : C1CQ.ARE_FRIENDS : C1CQ.CANNOT_REQUEST;
                    String strA03 = ((C0C9) C273418w.A0D(gj5.A03)).A03(ecs.mResultSet.getNullableLong(i, 7), AbstractC22357AkI.A0p(ecs, i), AbstractC22357AkI.A0s(ecs, i));
                    if (strA03 != null) {
                        Integer numA01 = ((C30761Pn) C273418w.A0D(gj5.A04)).A02().A01();
                        C24750yX.A0C(numA01);
                        ECI.A1S(c1cpA0g, strA03, numA01.intValue());
                        builderA0x.add((Object) C30246EEu.A03(null, ClientDataSourceIdentifier.A0V, C51b.A0V, ECF.A11(c1cpA0g)));
                    }
                }
            }
        } catch (InterruptedException e) {
            e = e;
            str = "InterruptedException while loading PYMK";
            C18960nH.A0Q("PeopleYouMayKnowLoader", e, str);
            return C1C4.A01(builderA0x);
        } catch (ExecutionException e2) {
            e = e2;
            str = "ExecutionException while loading PYMK";
            C18960nH.A0Q("PeopleYouMayKnowLoader", e, str);
            return C1C4.A01(builderA0x);
        } catch (TimeoutException e3) {
            e = e3;
            str = "TimeoutException while loading PYMK";
            C18960nH.A0Q("PeopleYouMayKnowLoader", e, str);
            return C1C4.A01(builderA0x);
        }
        return C1C4.A01(builderA0x);
    }
}
