package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class HE7 implements Runnable {
    public static final String __redex_internal_original_name = "M4OmnipickerAddGroupMemberFragment$18";
    public final /* synthetic */ GDZ A00;
    public final /* synthetic */ F2j A01;
    public final /* synthetic */ Executor A02;

    public HE7(GDZ gdz, F2j f2j, Executor executor) {
        this.A01 = f2j;
        this.A00 = gdz;
        this.A02 = executor;
    }

    @Override // java.lang.Runnable
    public void run() {
        F2j f2j = this.A01;
        C51X c51x = (C51X) C272118f.A01(68224);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        GRi gRi = f2j.A06;
        ImmutableList immutableListA0n = ECH.A0n(gRi.A0Z, gRi.A0W);
        HashSet hashSetA0m = ECJ.A0m(immutableListA0n, "participants", hashSetA0x, hashSetA0x);
        long jA02 = c51x.A02();
        M4OmnipickerParam m4OmnipickerParam = f2j.A08;
        CreateCustomizableGroupParams createCustomizableGroupParams = new CreateCustomizableGroupParams(null, null, null, null, null, null, null, null, null, immutableListA0n, "GROUP_THREAD_DETAILS_ADD", m4OmnipickerParam.A0F, null, null, null, null, null, null, hashSetA0m, jA02, m4OmnipickerParam.A0T, false, false, false);
        GDZ gdz = this.A00;
        FbUserSession fbUserSession = f2j.A00;
        Preconditions.checkNotNull(fbUserSession);
        ListenableFuture listenableFutureA01 = gdz.A01(fbUserSession, createCustomizableGroupParams, true);
        Context contextA05 = ECG.A05(f2j, f2j.A00);
        C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(contextA05, 82473)).A01(contextA05, 2132021135);
        c34820GfuA01.ABM();
        C1E6.A0E(ED8.A00(c34820GfuA01, this, 51), listenableFutureA01, this.A02);
    }
}
