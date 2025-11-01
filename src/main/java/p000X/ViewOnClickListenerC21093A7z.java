package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.AdminMessageCta;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.profile.plugins.contactmenu.viewprofileimplementation.ViewProfileImplementation;
import com.facebook.messaging.rtc.incall.impl.active.callcontrols.p063ui.MsgrCallControlsView;
import com.facebook.user.model.User;
import com.facebook.widget.checkedimagebutton.CheckedImageButton;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.A7z */
/* loaded from: classes5.dex */
public final class ViewOnClickListenerC21093A7z implements View.OnClickListener {

    /* renamed from: $t */
    public final int f735$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public ViewOnClickListenerC21093A7z(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f735$t = i;
        this.A01 = obj4;
        this.A00 = obj;
        this.A04 = obj3;
        this.A03 = obj5;
        this.A02 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f6  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f735$t) {
            case 0:
                iA05 = C0DX.A05(1237728757);
                CKV ckv = (CKV) this.A03;
                if (AbstractC26275Cak.A00(ckv) != null) {
                    List listA00 = AbstractC26275Cak.A00(ckv);
                    if (listA00 != null) {
                        C143036mS c143036mS = (C143036mS) this.A04;
                        FbUserSession fbUserSession = (FbUserSession) this.A01;
                        C41681s6 c41681s6 = (C41681s6) this.A00;
                        Iterator it = listA00.iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            Context contextA00 = C41681s6.A00(c41681s6);
                            if (C143036mS.A03(c143036mS).A18(fbUserSession)) {
                                ((C27641CzB) C273418w.A0D(c143036mS.A04)).A01(contextA00, strA0h);
                            } else {
                                C143036mS.A04(c143036mS).A0D();
                            }
                        }
                    }
                } else {
                    C143036mS.A04((C143036mS) this.A04).A0D();
                }
                Function1 function1 = (Function1) this.A02;
                C24750yX.A0F(view);
                function1.invoke(view);
                i = -67288915;
                break;
            case 1:
                iA05 = C0DX.A05(-19176803);
                AdminMessageCta adminMessageCta = (AdminMessageCta) this.A01;
                Integer num = adminMessageCta.A01;
                if (num == null) {
                    i = 828858197;
                    break;
                } else {
                    int iIntValue = num.intValue();
                    FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                    C2S9 c2s9 = (C2S9) AbstractC29061Hl.A04((Context) this.A02, fbUserSession2, 65705);
                    ThreadKey threadKey = ((ThreadSummary) this.A04).A0i;
                    String strValueOf = String.valueOf(threadKey.A05);
                    String strA15 = AbstractC93734aB.A15(threadKey);
                    Object objA05 = AbstractC272018e.A05(67954);
                    C8Y9 c8y9 = adminMessageCta.A00;
                    if (c8y9 != null) {
                        JSONObject jSONObject = c8y9.A00;
                        if (!jSONObject.isNull("target_id")) {
                            C34243GEm.A00(fbUserSession2, strValueOf, strA15, String.valueOf(jSONObject.optLong("target_id")), C24750yX.A03(this.A00));
                        } else {
                            c2s9.A00(new GxI(this.A00, fbUserSession2, objA05, strValueOf, strA15, 1), iIntValue);
                        }
                        i = -334936955;
                        break;
                    }
                }
            case 2:
                iA05 = C0DX.A05(47714012);
                ImmutableMap immutableMap = RegularImmutableMap.A03;
                ThreadSummary threadSummary = ((C60U) this.A01).A03;
                ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadSummary != null ? threadSummary.A0i : null, immutableMap, "thread_profile_picture", "user_tile", false);
                Context context = (Context) this.A00;
                ((C8VI) C273318u.A05(context, 65790)).A03(context, (C0X0) this.A02, ((ViewProfileImplementation) this.A04).A00, threadSummary != null ? threadSummary.A0i : null, (User) this.A03, contextualProfileLoggingData);
                i = 612487493;
                break;
            default:
                iA05 = C0DX.A05(2112931608);
                MsgrCallControlsView msgrCallControlsView = (MsgrCallControlsView) this.A04;
                View view2 = (View) this.A01;
                C24750yX.A0K(view2, "null cannot be cast to non-null type com.facebook.widget.checkedimagebutton.CheckedImageButton");
                CheckedImageButton checkedImageButton = (CheckedImageButton) view2;
                if (!((S1N) this.A02).A05) {
                    boolean z = !checkedImageButton.isChecked();
                    AGS ags = (AGS) this.A00;
                    C24750yX.A0K(ags, "null cannot be cast to non-null type com.facebook.rtc.views.callcontrols.CheckableButtonModelApi");
                    S1N s1n = (S1N) ags;
                    checkedImageButton.A00 = null;
                    checkedImageButton.setChecked(z);
                    checkedImageButton.A00 = new C21318AHa(msgrCallControlsView, s1n);
                    C24750yX.A0K(ags, "null cannot be cast to non-null type com.facebook.rtc.views.callcontrols.CheckableButtonModelApi");
                    msgrCallControlsView.A05(s1n, z);
                }
                i = -1802878100;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
