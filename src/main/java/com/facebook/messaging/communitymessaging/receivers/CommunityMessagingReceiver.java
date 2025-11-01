package com.facebook.messaging.communitymessaging.receivers;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.proxygen.LigerSamplePolicy;
import p000X.AbstractC22520tV;
import p000X.AbstractC26330Cbh;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0NL;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28289DTj;
import p000X.C45E;
import p000X.C52742Wq;
import p000X.DT4;
import p000X.RunnableC28711DfY;

/* loaded from: classes6.dex */
public final class CommunityMessagingReceiver extends AbstractC22520tV {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    @Override // p000X.C0Mf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(Context context, Intent intent, C0NL c0nl) throws NumberFormatException {
        String str;
        CommunityMessagingNotification communityMessagingNotification;
        int i;
        String string;
        boolean zA0Q = C24750yX.A0Q(0, context, intent);
        C52742Wq c52742Wq = (C52742Wq) AbstractC29061Hl.A06(AbstractC93764aE.A08(context), 65699);
        Object objA05 = AbstractC272018e.A05(83072);
        AbstractC272018e.A05(83073);
        Object objA01 = C272118f.A01(82986);
        Bundle extras = intent.getExtras();
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -1984130481:
                    i = 1032;
                    if (!action.equals(AbstractC93724aA.A00(i)) && extras != null && (string = extras.getString("communityID")) != null) {
                        c52742Wq.A09(new DT4(2, context, extras, objA05, this), Long.parseLong(string));
                        break;
                    }
                    break;
                case -214462095:
                    i = 1034;
                    if (!action.equals(AbstractC93724aA.A00(i))) {
                    }
                    break;
                case -50626354:
                    str = "com.facebook.messaging.communitymessaging.receivers.action.NOTIFICATION_SURVEY_ACTION_USEFUL";
                    if (!action.equals(str)) {
                        intent.getAction();
                        C273418w c273418wA01 = C273318u.A01(context, 66317);
                        Boolean boolValueOf = null;
                        if (extras != null) {
                            communityMessagingNotification = (CommunityMessagingNotification) extras.getParcelable("extra_notification_obj");
                            boolValueOf = Boolean.valueOf(extras.getBoolean("from_notification", false));
                        } else {
                            communityMessagingNotification = null;
                        }
                        if (C18O.A1Y(boolValueOf, zA0Q) && communityMessagingNotification != null) {
                            communityMessagingNotification.A00 = AbstractC26330Cbh.A00(communityMessagingNotification.A0F(), false);
                            ((C45E) C273418w.A0D(c273418wA01)).BmB(communityMessagingNotification);
                            AnonymousClass001.A09().postDelayed(new RunnableC28711DfY(c273418wA01, communityMessagingNotification), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                            break;
                        }
                    }
                    break;
                case 67000926:
                    if (action.equals(AbstractC93724aA.A00(1033))) {
                        String strValueOf = String.valueOf(extras != null ? extras.get("threadID") : null);
                        if (strValueOf != null) {
                            c52742Wq.A0K(new C28289DTj(zA0Q ? 1 : 0, objA05, context, this, extras, objA01), false, C0RG.A0C.intValue() != 0 ? 3 : 1, Long.parseLong(strValueOf));
                            break;
                        }
                    }
                    break;
                case 1622086618:
                    str = "com.facebook.messaging.communitymessaging.receivers.action.NOTIFICATION_SURVEY_ACTION_NOT_USEFUL";
                    if (!action.equals(str)) {
                    }
                    break;
            }
        }
    }
}
