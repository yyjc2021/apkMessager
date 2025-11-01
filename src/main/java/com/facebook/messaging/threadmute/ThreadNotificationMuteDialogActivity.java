package com.facebook.messaging.threadmute;

import android.app.RemoteInput;
import android.content.Intent;
import android.os.Bundle;
import android.text.format.DateFormat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.text.ParseException;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35511Gta;
import p000X.C40301pQ;
import p000X.C40321pS;
import p000X.C45E;
import p000X.C4HN;
import p000X.C56R;
import p000X.C5JT;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECI;
import p000X.EnumC83273tb;
import p000X.GCY;
import p000X.GRc;
import p000X.GUU;
import p000X.GoA;
import p000X.HRL;
import p000X.InterfaceC55562e3;

/* loaded from: classes7.dex */
public final class ThreadNotificationMuteDialogActivity extends FbFragmentActivity implements HRL, InterfaceC55562e3 {
    public DialogInterfaceC37358Hog A01;
    public FbUserSession A02;
    public ThreadKey A03;
    public C45E A04;
    public C4HN A05;
    public C56R A06;
    public final C273418w A08 = C273518x.A00(82986);
    public boolean A07 = true;
    public int A00 = -1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A1A(Intent intent) throws ParseException {
        DialogInterfaceC37358Hog dialogInterfaceC37358HogALz;
        CharSequence charSequence;
        ThreadKey threadKey = (ThreadKey) intent.getParcelableExtra("thread_key");
        this.A03 = threadKey;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null && (charSequence = resultsFromIntent.getCharSequence("voice_reply")) != null && charSequence.length() != 0) {
            C4HN c4hn = this.A05;
            if (c4hn == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            String string = charSequence.toString();
            GRc gRc = (GRc) ((C40301pQ) c4hn).A01.get();
            C24750yX.A0G(string, 1);
            ImmutableList immutableListA01 = ((GCY) C273418w.A0D(gRc.A05)).A01(threadKey);
            int size = immutableListA01.size();
            for (int i = 0; i < size; i++) {
                if (C24750yX.areEqual(((C35511Gta) immutableListA01.get(i)).A03, string)) {
                    gRc.A05(fbUserSession, threadKey, (C35511Gta) immutableListA01.get(i));
                    A1B(this);
                    return;
                }
            }
        }
        C4HN c4hn2 = this.A05;
        if (c4hn2 != null) {
            dialogInterfaceC37358HogALz = c4hn2.ALz(this, null, threadKey, new GoA(this), this.A00);
            if (dialogInterfaceC37358HogALz != null) {
                dialogInterfaceC37358HogALz.setOnDismissListener(new GUU(this, 11));
                dialogInterfaceC37358HogALz.show();
            } else {
                dialogInterfaceC37358HogALz = null;
            }
        }
        this.A01 = dialogInterfaceC37358HogALz;
    }

    public static final void A1B(ThreadNotificationMuteDialogActivity threadNotificationMuteDialogActivity) {
        String strA0f;
        if (!threadNotificationMuteDialogActivity.A07) {
            threadNotificationMuteDialogActivity.A07 = true;
            return;
        }
        ThreadKey threadKey = threadNotificationMuteDialogActivity.A03;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C4HN c4hn = threadNotificationMuteDialogActivity.A05;
        if (c4hn == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        NotificationSetting notificationSettingA02 = ((C40321pS) ((C40301pQ) c4hn).A02.get()).A02(threadKey);
        if (!notificationSettingA02.A02()) {
            if (notificationSettingA02.A01() == C0RG.A01) {
                strA0f = threadNotificationMuteDialogActivity.getString(2132028976);
            } else {
                strA0f = C18O.A0f(threadNotificationMuteDialogActivity, DateFormat.getTimeFormat(threadNotificationMuteDialogActivity).format(ECI.A14(notificationSettingA02.A00)), 2132028977);
            }
            AbstractC165607oQ.A1G(threadNotificationMuteDialogActivity, strA0f, 0);
            C45E c45e = threadNotificationMuteDialogActivity.A04;
            if (c45e == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c45e.AFz(threadKey, AbstractC93724aA.A00(864));
            AbstractC93744aC.A0K(threadNotificationMuteDialogActivity.A08).A0I(null, threadNotificationMuteDialogActivity.A03, null, "mute", true);
            Intent intent = threadNotificationMuteDialogActivity.getIntent();
            if (intent.hasExtra("notification_type")) {
                Serializable serializableExtra = intent.getSerializableExtra("notification_type");
                if ((serializableExtra instanceof EnumC83273tb) && serializableExtra != null) {
                    C5JT c5jt = (C5JT) AbstractC272018e.A05(100515);
                    if (serializableExtra == EnumC83273tb.A2d) {
                        C5JT.A01(threadKey, c5jt, "notification_mute_action_success");
                    }
                }
            }
        }
        threadNotificationMuteDialogActivity.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) throws ParseException {
        C24750yX.A0G(intent, 0);
        super.A30(intent);
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = this.A01;
        if (dialogInterfaceC37358Hog != null) {
            this.A07 = false;
            dialogInterfaceC37358Hog.cancel();
            this.A00 = -1;
        }
        A1A(intent);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws ParseException {
        super.A31(bundle);
        this.A02 = AbstractC22361AkM.A0B(this);
        this.A06 = (C56R) AbstractC272018e.A05(100569);
        this.A04 = (C45E) AbstractC272018e.A07(this, 66317);
        this.A05 = (C4HN) AbstractC272018e.A07(this, 66318);
        if (bundle != null) {
            this.A00 = bundle.getInt("selected_mute_item", -1);
        }
        A1A(getIntent());
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putInt("selected_mute_item", this.A00);
    }
}
