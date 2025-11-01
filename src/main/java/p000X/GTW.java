package p000X;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.http.protocol.ApiErrorResult;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GTW implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1755$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public GTW(int i, Object obj, Object obj2, Object obj3) {
        this.f1755$t = i;
        this.A00 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (this.f1755$t == 0) {
            C22724AqU c22724AqU = (C22724AqU) AbstractC165617oR.A0o(this.A00);
            ThreadKey threadKey = (ThreadKey) this.A02;
            c22724AqU.A03(new CommunityMessagingLoggerModel(null, null, null, null, C18O.A0g(threadKey), null, "resume_button", AbstractC93724aA.A00(85), "resume_upgraded_group_chat", "messenger", null, null));
            ((C52742Wq) AbstractC165617oR.A0o(this.A01)).A03(C2MT.A03.value, threadKey.A04);
            return;
        }
        dialogInterface.dismiss();
        GRP grp = (GRP) this.A02;
        Activity activity = grp.A01;
        if (activity != null) {
            activity.finish();
        }
        C32651FTl c32651FTl = (C32651FTl) AbstractC272018e.A07(((C125865w9) this.A00).A00, 100743);
        OperationResult operationResult = grp.A03.result;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        EnumC37701k2 enumC37701k2 = operationResult.errorCode;
        sbA0k.append("Error Code: ");
        sbA0k.append(enumC37701k2.toString());
        sbA0k.append("\n");
        sbA0k.append("Error Description: ");
        sbA0k.append(operationResult.errorDescription);
        sbA0k.append("\n");
        sbA0k.append("\n");
        if (enumC37701k2 == EnumC37701k2.API_ERROR) {
            sbA0k.append("API Error:\n");
            sbA0k.append(((ApiErrorResult) operationResult.A0A()).A03());
            sbA0k.append("\n\n");
        }
        Bundle bundle = operationResult.resultDataBundle;
        String strA00 = C18M.A00(524);
        if (bundle.containsKey(strA00)) {
            sbA0k.append("Original Exception:");
            sbA0k.append(bundle.getString(strA00));
            sbA0k.append("\n");
            String strA002 = C18M.A00(1948);
            if (bundle.containsKey(strA002)) {
                sbA0k.append(bundle.getString(strA002));
                sbA0k.append("\n\n");
            }
        }
        Intent intentA08 = AnonymousClass001.A08("android.intent.action.SEND");
        intentA08.setType(AbstractC93724aA.A00(473));
        intentA08.putExtra("android.intent.extra.EMAIL", new String[]{"orca-crashes@lists.facebook.com"});
        intentA08.putExtra("android.intent.extra.SUBJECT", "Android Error Report");
        intentA08.putExtra("android.intent.extra.TEXT", sbA0k.toString());
        c32651FTl.A00.startActivity(Intent.createChooser(intentA08, "Email Report"));
    }
}
