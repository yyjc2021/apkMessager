package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.6qc */
/* loaded from: classes4.dex */
public final class C145386qc {
    public final C273418w A00 = C273318u.A00(65547);

    /* JADX WARN: Removed duplicated region for block: B:43:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ImmutableList A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        boolean z;
        C271918d c271918d = new C271918d(68066);
        C271918d c271918d2 = new C271918d(131995);
        C271918d c271918d3 = new C271918d(67431);
        InterfaceC163657ko interfaceC163657ko = new InterfaceC163657ko() { // from class: X.6ql
            public final AnonymousClass289 A00 = C5TQ.A01;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC163657ko
            public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession2, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
                C24750yX.A0G(interfaceC21890AcA, 4);
                ECS ecs = (ECS) interfaceC21890AcA;
                int i = 0;
                if (C18N.A04(ecs) != 1) {
                    int iA04 = C18N.A04(ecs);
                    while (true) {
                        if (i >= iA04) {
                            i = -1;
                            break;
                        }
                        if (!ecs.mResultSet.getBoolean(i, 27)) {
                            break;
                        }
                        i++;
                    }
                }
                String string = ecs.mResultSet.getString(i, 76);
                if (string == null || string.length() == 0) {
                    return null;
                }
                C5TQ c5tq = new C5TQ();
                c5tq.A00 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5tq;
            }

            @Override // p000X.InterfaceC163657ko
            public AnonymousClass289 Auy() {
                return this.A00;
            }
        };
        ImmutableList.Builder builder = new ImmutableList.Builder();
        if (!threadKey.A11()) {
            z = threadKey.A1L();
        }
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        C24750yX.A0G(contextA00, 1);
        C271918d c271918d4 = new C271918d(contextA00, 67097);
        if (z) {
            builder.add(c271918d.get());
        }
        if (threadKey.A1P()) {
            builder.add(c271918d2.get());
            if (C18N.A1X(C1CO.A05(fbUserSession), 72343518600767484L)) {
                builder.add(c271918d3.get());
            }
        }
        boolean zA1J = threadKey.A1J();
        if (zA1J) {
            C6D5 c6d5 = (C6D5) c271918d4.get();
            C24750yX.A0G(c6d5, 1);
            C158827cd c158827cd = new C158827cd();
            c158827cd.A01 = c6d5;
            c158827cd.A00 = C145906rS.A02;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c158827cd);
            C6D5 c6d52 = (C6D5) c271918d4.get();
            C24750yX.A0G(c6d52, 1);
            C158837ce c158837ce = new C158837ce();
            c158837ce.A01 = c6d52;
            c158837ce.A00 = C7JP.A01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c158837ce);
        }
        if (threadKey.A1F()) {
            C272118f.A01(68890);
            C24750yX.A0G(fbUserSession, 0);
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341525736070135L)) {
                builder.add((Object) interfaceC163657ko);
            }
        }
        if (zA1J || threadKey.A1H()) {
            builder.add((Object) GnS.A00);
        }
        if (threadKey.A17()) {
            builder.add((Object) C158847cf.A00);
            builder.add((Object) C21201ACf.A00);
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }
}
