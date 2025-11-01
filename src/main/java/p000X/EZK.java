package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessageParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EZK extends LAI {
    public static final String __redex_internal_original_name = "FetchMessageGQLMethod";
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;

    @Override // p000X.LAF
    public /* bridge */ /* synthetic */ C84783ws A09(Object obj) {
        C64352vo c64352voA00 = C64352vo.A00(40);
        ImmutableList immutableListA04 = C34443GSd.A04(new SingletonImmutableSet(obj));
        C24750yX.A0G(immutableListA04, 0);
        c64352voA00.A04(immutableListA04, "thread_msg_ids");
        c64352voA00.A07("profile_pic_medium_size", Integer.valueOf(((C56662gH) this.A02.get()).A00()));
        ((C34227GDm) this.A03.get()).A02(c64352voA00);
        return c64352voA00;
    }

    @Override // p000X.LAI
    public /* bridge */ /* synthetic */ Object A0A(Object obj, Object obj2) {
        FetchMessageParams fetchMessageParams = (FetchMessageParams) obj;
        List list = (List) obj2;
        if (list == null || list.isEmpty() || list.get(0) == null) {
            return null;
        }
        String strA0z = ECG.A0z(AbstractC165607oQ.A0G(list, 0));
        ThreadKey threadKey = fetchMessageParams.A00;
        FetchMessageParams fetchMessageParams2 = new FetchMessageParams();
        fetchMessageParams2.A01 = strA0z;
        fetchMessageParams2.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ((C34443GSd) C1C7.A04(this.A01, 100323)).A0A(list, new SingletonImmutableSet(fetchMessageParams2)).get(fetchMessageParams2.A01);
    }
}
