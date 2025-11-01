package p000X;

import android.text.TextUtils;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC114225Xs implements Runnable {
    public static final String __redex_internal_original_name = "FacebookPhoneIdServerSyncManager$maybeTriggerPhoneIdAppDeviceIdServerSync$1";
    public final /* synthetic */ C5Xr A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC114225Xs(C5Xr c5Xr, String str, String str2, String str3) {
        this.A00 = c5Xr;
        this.A03 = str;
        this.A01 = str2;
        this.A02 = str3;
    }

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        C5Xr c5Xr = this.A00;
        if (((C4MQ) C273418w.A0D(c5Xr.A03)).Ac4(18302427606298301L)) {
            return;
        }
        C114235Xt c114235Xt = new C114235Xt(c5Xr, C18O.A0K(AbstractC28041Cc.A06, "PHONEID_APP_DEVICEID_SYNCED"));
        C114245Xu c114245Xu = new C114245Xu(c5Xr);
        C5Xv c5Xv = new C5Xv();
        c5Xv.A01 = c114235Xt;
        c5Xv.A00 = c114245Xu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = this.A03;
        String str2 = this.A01;
        String str3 = this.A02;
        if (C273418w.A0B(c114235Xt.A00.A02).Ac7(c114235Xt.A01, false) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || !C5Xv.A02.compareAndSet(false, true)) {
            return;
        }
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C24750yX.A0G(str, 0);
        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "family_device_id");
        C06T.A00(c06tA0Q, str3, "appid");
        C06T.A00(c06tA0Q, str2, "app_scoped_id");
        try {
            Object objA0n = AbstractC93754aD.A0n(C41030Jb1.class);
            C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.phoneid.phoneidsync.FamilyDeviceIDAppScopedDeviceIDSyncMutation.BuilderForInput");
            K8S k8s = (K8S) objA0n;
            GraphQlQueryParamSet.A00(c06tA0Q, k8s.A01, "input");
            C99824lL c99824lLA00 = K8S.A00(k8s);
            C5Xr c5Xr2 = c5Xv.A00.A00;
            C65602y5 c65602y5A01 = C1O9.A01(c5Xr2.A00);
            C24750yX.A0C(c65602y5A01);
            SettableFuture settableFutureA0f = C18N.A0f();
            c65602y5A01.ASc(new C44881L9x(settableFutureA0f, 8), new L9K(settableFutureA0f, 7), c99824lLA00, C273418w.A0E(c5Xr2.A01));
            C1E6.A0D(new C8sM(c5Xv, 11), settableFutureA0f);
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }
}
