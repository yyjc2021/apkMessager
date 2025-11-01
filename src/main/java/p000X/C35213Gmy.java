package p000X;

import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.service.model.AddMembersParams;
import com.facebook.user.model.UserIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gmy */
/* loaded from: classes7.dex */
public final class C35213Gmy implements HPG {
    public C35213Gmy(int i) {
    }

    @Override // p000X.HPG
    public C35773H1p ACf(FbTraceNode fbTraceNode, Object obj, long j) throws C36183HHx {
        AddMembersParams addMembersParams = (AddMembersParams) obj;
        Long lA0j = AbstractC165617oR.A0j(addMembersParams.A00);
        try {
            C58962lG c58962lGA0e = ECI.A0e();
            ImmutableList immutableList = addMembersParams.A01;
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                builder.add((Object) new H5H(C18O.A0c(((UserIdentifier) it.next()).getId()), "", ""));
            }
            ImmutableList immutableListBuild = builder.build();
            Boolean boolValueOf = Boolean.valueOf(addMembersParams.A02);
            HashMap mapA0w = AnonymousClass001.A0w();
            C35785H2b c35785H2b = new C35785H2b();
            c35785H2b.threadId = lA0j;
            c35785H2b.participantsToAdd = immutableListBuild;
            c35785H2b.supportPartialSuccess = boolValueOf;
            c35785H2b.extra = mapA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            byte[] bArrA00 = c58962lGA0e.A00(c35785H2b);
            C35773H1p c35773H1p = new C35773H1p();
            c35773H1p.requestId = lA0j;
            c35773H1p.payload = bArrA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c35773H1p;
        } catch (C79233mE e) {
            C35211Gmw c35211GmwA01 = AbstractC34252GEv.A01(e, EnumC32527FOd.A09.errorCode);
            C36183HHx c36183HHx = new C36183HHx();
            c36183HHx.mMqttRequestResult = c35211GmwA01;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw c36183HHx;
        }
    }

    @Override // p000X.HPG
    public boolean Bbw(HPF hpf) {
        return hpf == EnumC32525FOb.A02;
    }

    public C35213Gmy() {
    }
}
