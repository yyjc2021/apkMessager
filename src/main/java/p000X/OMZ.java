package p000X;

import android.content.Context;
import com.facebook.privacy.consent.bloks.messenger.MessengerPrivacyFlowBloksActivity;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OMZ extends C0RQ implements Function0 {
    public final /* synthetic */ C273418w $actionLauncher$delegate;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ String $deviceId;
    public final /* synthetic */ String $extraParamsJson;
    public final /* synthetic */ String $source;
    public final /* synthetic */ MessengerPrivacyFlowBloksActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OMZ(Context context, C273418w c273418w, MessengerPrivacyFlowBloksActivity messengerPrivacyFlowBloksActivity, String str, String str2, String str3) {
        super(0);
        this.this$0 = messengerPrivacyFlowBloksActivity;
        this.$context = context;
        this.$source = str;
        this.$deviceId = str2;
        this.$extraParamsJson = str3;
        this.$actionLauncher$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        String str;
        MessengerPrivacyFlowBloksActivity messengerPrivacyFlowBloksActivity = this.this$0;
        int i = DialogC37021HhG.A02;
        C24750yX.A0G(messengerPrivacyFlowBloksActivity, 1);
        DialogC37021HhG dialogC37021HhG = new DialogC37021HhG(messengerPrivacyFlowBloksActivity);
        dialogC37021HhG.A00 = i;
        dialogC37021HhG.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        messengerPrivacyFlowBloksActivity.A00 = dialogC37021HhG;
        DialogC37021HhG dialogC37021HhG2 = this.this$0.A00;
        if (dialogC37021HhG2 == null) {
            str = "loadingDialog";
        } else {
            dialogC37021HhG2.show();
            NDl nDl = (NDl) C273418w.A0D(this.$actionLauncher$delegate);
            Context context = this.$context;
            MessengerPrivacyFlowBloksActivity messengerPrivacyFlowBloksActivity2 = this.this$0;
            String str2 = messengerPrivacyFlowBloksActivity2.A03;
            if (str2 == null) {
                str = "flowName";
            } else {
                String str3 = messengerPrivacyFlowBloksActivity2.A01;
                if (str3 == null) {
                    str = "appId";
                } else {
                    String str4 = messengerPrivacyFlowBloksActivity2.A02;
                    if (str4 != null) {
                        String str5 = this.$source;
                        String str6 = this.$deviceId;
                        String str7 = this.$extraParamsJson;
                        C45153LTt c45153LTt = new C45153LTt(messengerPrivacyFlowBloksActivity2, 1);
                        C24750yX.A0G(context, 0);
                        C273418w.A0E(nDl.A02).execute(new OG4(context, c45153LTt, nDl, str2, str4, str5, str6, str7, str3));
                        return C0Es.A00;
                    }
                    str = "experienceId";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
