package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.business.share.model.MessengerPlatformExtensibleShareContentFields;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.DiR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28890DiR implements Runnable {
    public static final String __redex_internal_original_name = "PlatformLinkShareSender$sendMessage$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MessengerPlatformExtensibleShareContentFields A01;
    public final /* synthetic */ ThreadKey A02;
    public final /* synthetic */ CUH A03;
    public final /* synthetic */ String A04;

    public RunnableC28890DiR(FbUserSession fbUserSession, MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields, ThreadKey threadKey, CUH cuh, String str) {
        this.A03 = cuh;
        this.A00 = fbUserSession;
        this.A01 = messengerPlatformExtensibleShareContentFields;
        this.A04 = str;
        this.A02 = threadKey;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        CUH cuh = this.A03;
        C27107Coy c27107Coy = (C27107Coy) C273418w.A0D(cuh.A02);
        FbUserSession fbUserSession = this.A00;
        MessengerPlatformExtensibleShareContentFields messengerPlatformExtensibleShareContentFields = this.A01;
        String str = this.A04;
        ThreadKey threadKey = this.A02;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) threadKey);
        C27291Cs5 c27291Cs5 = new C27291Cs5(fbUserSession, messengerPlatformExtensibleShareContentFields, threadKey, cuh);
        if (immutableListM411of == null || immutableListM411of.isEmpty()) {
            return;
        }
        GraphQlCallInput ezi = new EZI(40);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        String str2 = messengerPlatformExtensibleShareContentFields.A03;
        if (TextUtils.isEmpty(str2)) {
            str2 = messengerPlatformExtensibleShareContentFields.A08;
            i = 96;
        } else {
            i = 148;
        }
        String strA00 = AbstractC165597oP.A00(i);
        C06T c06tA02 = anonymousClass067.A02();
        C06T.A00(c06tA02, str2, strA00);
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A0I, "title");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A0G, "subtitle");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A09, "item_url");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A05, "button_url");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A04, "button_title");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A0H, "target_display");
        C06T.A00(c06tA02, messengerPlatformExtensibleShareContentFields.A0D, "open_graph_url");
        C06T.A00(c06tA02, GEX.A01(messengerPlatformExtensibleShareContentFields.A00), "preview_type");
        AbstractC22354AkF.A1B(c06tA02, ezi, "content_for_preview");
        ezi.A0A("message_text", str);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListM411of.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(Long.toString(((ThreadKey) it.next()).A0w()));
        }
        ezi.A0B("thread_ids", arrayListA0t);
        ezi.A0A("content_for_share", messengerPlatformExtensibleShareContentFields.A06);
        int iIntValue = messengerPlatformExtensibleShareContentFields.A01.intValue();
        ezi.A0A("trigger", iIntValue != 0 ? iIntValue != 1 ? iIntValue != 4 ? "NATIVE_SHARE" : "M_SUGGESTION" : "JS_BRIDGE" : "SHARE_SDK");
        String str3 = messengerPlatformExtensibleShareContentFields.A0E;
        if (!TextUtils.isEmpty(str3)) {
            ezi.A0A("page_id", str3);
        }
        String str4 = messengerPlatformExtensibleShareContentFields.A02;
        if (!TextUtils.isEmpty(str4)) {
            ezi.A0A("app_id", str4);
        }
        C23386B6h c23386B6h = new C23386B6h();
        c23386B6h.A02(ezi, "input");
        C22997Av8 c22997Av8 = new C22997Av8(c27107Coy, c27291Cs5, 1);
        C27106Cox c27106Cox = (C27106Cox) c27107Coy.A01.get();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Iterator<E> it2 = immutableListM411of.iterator();
        while (it2.hasNext()) {
            arrayListA0t2.add(Long.toString(((ThreadKey) it2.next()).A0w()));
        }
        String strA0Z = AbstractC10760Rg.A0Z("PLATFORM_WEBVIEW_TASK_KEY", arrayListA0t2.toString());
        immutableListM411of.get(0);
        ((C5LB) c27106Cox.A01.get()).A08(c22997Av8, strA0Z, new HGI(3, c27106Cox, fbUserSession, c23386B6h));
    }
}
