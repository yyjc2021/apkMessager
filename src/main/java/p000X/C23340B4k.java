package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.B4k */
/* loaded from: classes6.dex */
public final class C23340B4k extends C62082rd implements InterfaceC83863v3, InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "EventListFragment";
    public FbUserSession A00;
    public LithoView A01;
    public ThreadKey A02;
    public InterfaceC30151EAl A03;
    public Integer A04;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public final C273418w A05 = AbstractC22354AkF.A0S();

    private final List A01() {
        String str;
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            N3J n3j = (N3J) C1C7.A05(fbUserSession, 131658);
            ThreadKey threadKey = this.A02;
            if (threadKey != null) {
                MutableLiveData mutableLiveDataA01 = n3j.A01(threadKey.A04);
                if (mutableLiveDataA01 != null) {
                    DGL.A00(this, mutableLiveDataA01, C29968E3j.A00(this, 28), 24);
                }
                return (List) mutableLiveDataA01.getValue();
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1H() {
        super.A1H();
        A01();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        if (bundle == null) {
            bundle = requireArguments();
        }
        Parcelable parcelable = bundle.getParcelable("thread_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = (ThreadKey) parcelable;
        String string = bundle.getString("thread_type");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A04 = AbstractC26402Cct.A00(string);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        ThreadKey threadKey = this.A02;
        if (threadKey != null) {
            return threadKey.A17() ? "community_event_list" : "event_list";
        }
        AbstractC22352AkD.A13();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A03 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1424929679);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A01 = lithoViewA0Q;
        C0DX.A08(939587789, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        ThreadKey threadKey = this.A02;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            bundle.putParcelable("thread_key", threadKey);
            Integer num = this.A04;
            if (num != null) {
                bundle.putString("thread_type", 1 - num.intValue() != 0 ? "PUBLIC_CHATS" : "COMMUNITY_MESSAGING");
                return;
            }
            str = "eventThreadType";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0075  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String strA0j;
        String str;
        Resources resources;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC30151EAl interfaceC30151EAl = this.A03;
        if (interfaceC30151EAl != null) {
            Context context = getContext();
            interfaceC30151EAl.CrA((context == null || (resources = context.getResources()) == null) ? null : resources.getString(2132022397));
        }
        List listA01 = A01();
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(this.A05);
        if (this.A00 == null) {
            str = "fbUserSession";
        } else {
            ThreadKey threadKey = this.A02;
            if (threadKey != null) {
                String strA0g = C18O.A0g(threadKey);
                if (listA01 != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(listA01);
                    Iterator it = listA01.iterator();
                    while (it.hasNext()) {
                        C18N.A1R(arrayListA1R, ((BQZ) it.next()).A00);
                    }
                    strA0j = C18O.A0j(", ", AbstractC12100Xa.A0m(arrayListA1R), null);
                    if (strA0j == null) {
                        strA0j = "";
                    }
                }
                c22724AqUA0S.A02(new CommunityMessagingLoggerModel(null, null, null, null, strA0g, null, "thread_details", "event_list", "event_list_rendered", "thread_details", null, C18O.A0x("event_list", strA0j)));
                return;
            }
            str = "threadKey";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
