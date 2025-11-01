package com.facebook.messaging.attribution;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C10E;
import p000X.C18M;
import p000X.C18N;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C32994Fgt;
import p000X.C34155G9s;
import p000X.C93784aG;
import p000X.DialogC37896Hzm;
import p000X.ECI;
import p000X.EGA;

/* loaded from: classes7.dex */
public final class ChatHeadsReplyFlowHandlerActivity extends Activity {
    public Intent A00;
    public FbUserSession A01;
    public DialogC37896Hzm A02;
    public ThreadKey A03;
    public C32994Fgt A04;
    public Executor A05;
    public Context A06;
    public C34155G9s A07;
    public final C273418w A09 = AbstractC22354AkF.A09();
    public final C273418w A08 = AbstractC165607oQ.A0O();
    public final C93784aG A0A = AbstractC22358AkJ.A0l();

    private final Intent A00(ThreadKey threadKey) {
        C34155G9s c34155G9s = this.A07;
        if (c34155G9s == null) {
            C24750yX.A0O("neueActivityBridge");
            throw C0RU.createAndThrow();
        }
        Intent intentA0E = C18N.A0E(c34155G9s.A00, ChatHeadService.class);
        intentA0E.setAction("com.facebook.orca.chatheads.ACTION_OPEN_CHAT_HEAD_FOR_REPLY");
        intentA0E.putExtra("com.facebook.orca.chatheads.EXTRA_THREAD_KEY_STRING", threadKey.toString());
        intentA0E.putExtra(AnonymousClass000.A00(9), "reply_flow");
        intentA0E.putExtra(C18M.A00(168), (String) AbstractC272018e.A07(this, 66274));
        return intentA0E;
    }

    public static final void A01(Intent intent, ChatHeadsReplyFlowHandlerActivity chatHeadsReplyFlowHandlerActivity) {
        AbstractC93754aD.A0c(chatHeadsReplyFlowHandlerActivity.A09).A0E(chatHeadsReplyFlowHandlerActivity.A06, intent);
        chatHeadsReplyFlowHandlerActivity.moveTaskToBack(true);
        chatHeadsReplyFlowHandlerActivity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x007f  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityResult(int i, int i2, Intent intent) {
        ListenableFuture listenableFutureA0h;
        String str;
        ThreadKey threadKey;
        if (i != 1003) {
            moveTaskToBack(true);
            finish();
            return;
        }
        if (i2 != -1) {
            ThreadKey threadKey2 = this.A03;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            A01(A00(threadKey2), this);
            return;
        }
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(this);
        this.A02 = dialogC37896Hzm;
        dialogC37896Hzm.A03 = 1;
        dialogC37896Hzm.A05(true);
        DialogC37896Hzm dialogC37896Hzm2 = this.A02;
        if (dialogC37896Hzm2 != null) {
            dialogC37896Hzm2.setCancelable(true);
        }
        DialogC37896Hzm dialogC37896Hzm3 = this.A02;
        if (dialogC37896Hzm3 != null) {
            dialogC37896Hzm3.A04(getString(2132023201));
        }
        DialogC37896Hzm dialogC37896Hzm4 = this.A02;
        if (dialogC37896Hzm4 != null) {
            dialogC37896Hzm4.A0D = null;
            DialogC37896Hzm.A02(dialogC37896Hzm4);
        }
        DialogC37896Hzm dialogC37896Hzm5 = this.A02;
        if (dialogC37896Hzm5 != null) {
            dialogC37896Hzm5.A0E = null;
            DialogC37896Hzm.A02(dialogC37896Hzm5);
        }
        DialogC37896Hzm dialogC37896Hzm6 = this.A02;
        if (dialogC37896Hzm6 != null) {
            dialogC37896Hzm6.show();
        }
        if (intent != null) {
            C32994Fgt c32994Fgt = this.A04;
            str = "mediaCheckHelper";
            if (c32994Fgt != null) {
                if (this.A01 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Uri data = intent.getData();
                if (data == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c32994Fgt.A00(data, (Uri) intent.getParcelableExtra("com.facebook.orca.extra.EXTERNAL_URI"), intent.getType()));
                C32994Fgt c32994Fgt2 = this.A04;
                if (c32994Fgt2 != null) {
                    FbUserSession fbUserSession = this.A01;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    listenableFutureA0h = c32994Fgt2.A01(fbUserSession, null, AbstractC93734aB.A0y(mediaResourceA0p));
                    threadKey = this.A03;
                    if (threadKey != null) {
                        throw AnonymousClass001.A0O();
                    }
                    C1E6.A0E(new EGA(2, intent, A00(threadKey), this), listenableFutureA0h, this.A05);
                    return;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        Intent intent2 = this.A00;
        if (intent2 == null) {
            str = "externalIntent";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        listenableFutureA0h = AbstractC165617oR.A0h(AbstractC10760Rg.A04(intent2.getPackage(), " returned with RESULT_OK but with no data."));
        threadKey = this.A03;
        if (threadKey != null) {
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int iA00 = C0DX.A00(1390326424);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A0B(this);
        this.A06 = this;
        this.A07 = (C34155G9s) C272118f.A01(98400);
        this.A04 = (C32994Fgt) AbstractC272018e.A07(this, 100992);
        this.A05 = ECI.A17();
        Intent intent = getIntent();
        Parcelable parcelableExtra = intent.getParcelableExtra(AbstractC76793hO.A00(151));
        if (parcelableExtra == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A07(912241032, iA00);
            throw illegalStateExceptionA0O;
        }
        this.A00 = (Intent) parcelableExtra;
        this.A03 = (ThreadKey) intent.getParcelableExtra("thread_key");
        C10E c10eA00 = ((C06I) C273418w.A0D(this.A09)).A00();
        Intent intent2 = this.A00;
        if (intent2 == null) {
            C24750yX.A0O("externalIntent");
            throw C0RU.createAndThrow();
        }
        c10eA00.A0A(this, intent2, 1003);
        C0DX.A07(1038820441, iA00);
    }
}
