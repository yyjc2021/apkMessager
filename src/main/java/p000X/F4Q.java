package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.List;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4Q extends AbstractC25831CFz implements C0LR {
    public static final String __redex_internal_original_name = "NotificationMessageTopicsFragment";
    public FbUserSession A00;
    public ThreadKey A01;
    public Integer A02;
    public TextView A03;
    public RecyclerView A04;
    public C30463EOn A05;
    public final C273418w A06 = C273318u.A00(100484);
    public final C273418w A07 = C273318u.A00(99518);

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A00 = C18P.A0L(this);
    }

    public final void A1e(View view, String str, List list) {
        int i;
        Resources resources;
        Resources resources2;
        if (list.isEmpty()) {
            return;
        }
        if (str.equals("DAILY")) {
            this.A03 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0637);
            i = R.id._name_removed__res_0x7f0b0638;
        } else if (str.equals("WEEKLY")) {
            this.A03 = ECF.A0D(view, R.id._name_removed__res_0x7f0b1898);
            i = R.id._name_removed__res_0x7f0b1899;
        } else {
            this.A03 = ECF.A0D(view, R.id._name_removed__res_0x7f0b0ecb);
            i = R.id._name_removed__res_0x7f0b0ecc;
        }
        this.A04 = (RecyclerView) view.findViewById(i);
        TextView textView = this.A03;
        String str2 = "textView";
        if (textView != null) {
            textView.setVisibility(0);
            TextView textView2 = this.A03;
            if (textView2 != null) {
                textView2.setTextSize(2, 14.0f);
                Context context = getContext();
                int iApplyDimension = (int) TypedValue.applyDimension(1, 16.0f, (context == null || (resources2 = context.getResources()) == null) ? null : resources2.getDisplayMetrics());
                Context context2 = getContext();
                int iApplyDimension2 = (int) TypedValue.applyDimension(1, 9.0f, (context2 == null || (resources = context2.getResources()) == null) ? null : resources.getDisplayMetrics());
                TextView textView3 = this.A03;
                if (textView3 != null) {
                    textView3.setPadding(iApplyDimension, iApplyDimension2, iApplyDimension, iApplyDimension2);
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession == null) {
                        str2 = "fbUserSession";
                    } else {
                        C32687FWd[] c32687FWdArr = (C32687FWd[]) list.toArray(new C32687FWd[0]);
                        ThreadKey threadKey = this.A01;
                        if (threadKey == null) {
                            str2 = "threadKey";
                        } else {
                            Integer num = this.A02;
                            if (num == null) {
                                str2 = "entrypoint";
                            } else {
                                G7c g7c = (G7c) C273418w.A0D(this.A06);
                                GEV gev = (GEV) C273418w.A0D(this.A07);
                                MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
                                C24750yX.A0G(c32687FWdArr, 2);
                                AbstractC93754aD.A1M(g7c, gev);
                                C30463EOn c30463EOn = new C30463EOn();
                                c30463EOn.A00 = fbUserSession;
                                c30463EOn.A06 = c32687FWdArr;
                                c30463EOn.A03 = threadKey;
                                c30463EOn.A05 = num;
                                c30463EOn.A02 = g7c;
                                c30463EOn.A01 = gev;
                                c30463EOn.A04 = migColorSchemeA0k;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                this.A05 = c30463EOn;
                                RecyclerView recyclerView = this.A04;
                                str2 = "recyclerView";
                                if (recyclerView != null) {
                                    recyclerView.A19(c30463EOn);
                                    RecyclerView recyclerView2 = this.A04;
                                    if (recyclerView2 != null) {
                                        recyclerView2.A1G(new LinearLayoutManager(getContext(), 1, false));
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        int iA02 = C0DX.A02(-1107091923);
        C24750yX.A0G(layoutInflater, 0);
        Parcelable parcelable = requireArguments().getParcelable("THREAD_KEY");
        if (parcelable == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(698305582, iA02);
            throw illegalStateExceptionA0O;
        }
        this.A01 = (ThreadKey) parcelable;
        int i = requireArguments().getInt("ENTRY_POINT");
        Integer[] numArrA00 = C0RG.A00(6);
        int length = numArrA00.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                num = C0RG.A0j;
                break;
            }
            num = numArrA00[i2];
            if (FiM.A00(num) == i) {
                break;
            }
            i2++;
        }
        this.A02 = num;
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0435, viewGroup, false);
        C0DX.A08(636555272, iA02);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0074  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        Integer num;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (getContext() != null) {
            Executor executorA17 = ECI.A17();
            ThreadKey threadKey = this.A01;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                long j = threadKey.A02;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("page_id", String.valueOf(j));
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C30849Ed0.class, null, "MessengerNotificationMessagesTokenQuery", null, "fbandroid", null, 2080125247, 0, 1806380498L, 1806380498L, false, true));
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C1OB c1obA02 = C1O9.A02(fbUserSession);
                    AbstractC93734aB.A1N(c84793wtA0F, 1344955725873500L);
                    ED8.A03(c1obA02.A06(c84793wtA0F), this, view, executorA17, 8);
                    num = this.A02;
                    if (num != null) {
                        Integer num2 = C0RG.A0Y;
                        if (num != num2) {
                            return;
                        }
                        G7c g7c = (G7c) C273418w.A0D(this.A06);
                        ThreadKey threadKey2 = this.A01;
                        str = "threadKey";
                        if (threadKey2 != null) {
                            long j2 = threadKey2.A02;
                            String strValueOf = String.valueOf(j2);
                            Integer num3 = this.A02;
                            if (num3 != null) {
                                g7c.A00(num3, num2, null, strValueOf, j2);
                                return;
                            }
                        }
                    }
                    C24750yX.A0O("entrypoint");
                }
            }
            C24750yX.A0O(str);
        } else {
            num = this.A02;
            if (num != null) {
            }
            C24750yX.A0O("entrypoint");
        }
        throw C0RU.createAndThrow();
    }
}
