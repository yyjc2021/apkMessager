package p000X;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.communitymessaging.events.creation.CommunityMessagingEventCreationViewData$CommunityInfo;
import com.facebook.messaging.location.model.NearbyPlace;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DLC implements EAU {
    public CommunityMessagingEventCreationViewData$CommunityInfo A00;
    public D9H A01;

    public static final void A00(Context context, DLC dlc, String str) {
        String strA0f = str != null ? C18O.A0f(context, str, 2132022370) : context.getString(2132022371);
        C24750yX.A0F(strA0f);
        D9H d9h = dlc.A01;
        if (d9h == null) {
            C24750yX.A0O("uiModel");
            throw C0RU.createAndThrow();
        }
        d9h.A04(strA0f);
    }

    @Override // p000X.EAU
    public /* bridge */ /* synthetic */ Parcelable BFK() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0035  */
    @Override // p000X.EAU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BTw(Context context, Bundle bundle, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz) {
        String string;
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A01 = (D9H) abstractC90674Kz.A00(82489);
        A00(context, this, null);
        Calendar calendar = (Calendar) (Build.VERSION.SDK_INT >= 33 ? bundle.getSerializable("arg_start_date_time", Calendar.class) : bundle.getSerializable("arg_start_date_time"));
        if (calendar == null) {
            string = bundle.getString("arg_initial_event_name");
            if (string != null) {
                D9H d9h = this.A01;
                if (d9h != null) {
                    d9h.A05(string);
                }
            }
            ((C30392ELa) C1C7.A02(null, fbUserSession, 100309)).A02(lifecycleOwner, bundle.getLong("arg_community_id")).A01(new C28097DLr(new C29969E3k(0, context, this), 1));
            return;
        }
        D9H d9h2 = this.A01;
        if (d9h2 != null) {
            d9h2.A06(calendar);
            string = bundle.getString("arg_initial_event_name");
            if (string != null) {
            }
            ((C30392ELa) C1C7.A02(null, fbUserSession, 100309)).A02(lifecycleOwner, bundle.getLong("arg_community_id")).A01(new C28097DLr(new C29969E3k(0, context, this), 1));
            return;
        }
        C24750yX.A0O("uiModel");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.EAU
    public void BeR(Context context, Parcelable parcelable) {
        if (parcelable instanceof CommunityMessagingEventCreationViewData$CommunityInfo) {
            CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo = (CommunityMessagingEventCreationViewData$CommunityInfo) parcelable;
            this.A00 = communityMessagingEventCreationViewData$CommunityInfo;
            if (communityMessagingEventCreationViewData$CommunityInfo != null) {
                A00(context, this, communityMessagingEventCreationViewData$CommunityInfo.A01);
            }
        }
    }

    @Override // p000X.EAU
    public void DC4(Pi7 pi7, FbUserSession fbUserSession, C27567Cxl c27567Cxl, String str) {
        String str2;
        C24750yX.A0G(c27567Cxl, 4);
        AbstractC272018e.A05(99537);
        D9H d9h = this.A01;
        if (d9h != null) {
            String str3 = d9h.A02().A03;
            D9H d9h2 = this.A01;
            if (d9h2 != null) {
                Calendar calendar = d9h2.A02().A08;
                D9H d9h3 = this.A01;
                if (d9h3 != null) {
                    Calendar calendar2 = d9h3.A02().A06;
                    CommunityMessagingEventCreationViewData$CommunityInfo communityMessagingEventCreationViewData$CommunityInfo = this.A00;
                    if (communityMessagingEventCreationViewData$CommunityInfo == null || (str2 = communityMessagingEventCreationViewData$CommunityInfo.A00) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    D9H d9h4 = this.A01;
                    if (d9h4 != null) {
                        String str4 = d9h4.A02().A04;
                        D9H d9h5 = this.A01;
                        if (d9h5 != null) {
                            NearbyPlace nearbyPlace = d9h5.A02().A00;
                            DLD dld = new DLD(c27567Cxl);
                            C24750yX.A0J(str3, calendar);
                            EZI ezi = new EZI(17);
                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                            ezi.A03().A0I(anonymousClass067.A02(), "acontext");
                            ezi.A0A("creation_entrypoint", pi7.toString());
                            ezi.A0A("event_privacy_type", "GROUP");
                            ezi.A0A("group_id", str2);
                            AbstractC47186Mdu.A00(ezi, str3, calendar, calendar2);
                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, AnonymousClass001.A0K(), "enable_event_chat");
                            C06T.A00(c06tA0Q, str, "link_existing_chat_id");
                            AbstractC22354AkF.A1B(c06tA0Q, ezi, "event_chat");
                            AbstractC272018e.A05(99536);
                            C34236GEc.A00(fbUserSession, ezi, dld, nearbyPlace, str4);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O("uiModel");
        throw C0RU.createAndThrow();
    }
}
