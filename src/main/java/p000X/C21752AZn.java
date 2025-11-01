package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.AZn, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21752AZn extends C0RQ implements Function1 {
    public final /* synthetic */ C273418w $attributionIdV2Manager$delegate;
    public final /* synthetic */ EnumC28021Bz $entrypoint;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ InterfaceC22293AjG $event;
    public final /* synthetic */ Map $extraMap;
    public final /* synthetic */ String $fbLoggedOutId;
    public final /* synthetic */ Long $isFBSameUserLoggedIn;
    public final /* synthetic */ boolean $isFbAppInstalled;
    public final /* synthetic */ C83W $lsActionCategory;
    public final /* synthetic */ EnumC125845w6 $lsTargetType;
    public final /* synthetic */ Message $message;
    public final /* synthetic */ InterfaceC90164Io $mobileConfig;
    public final /* synthetic */ InterfaceC22304AjR $xmaData;
    public final /* synthetic */ EnumC125855w8 $xmaEvent;
    public final /* synthetic */ C5w7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21752AZn(C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, InterfaceC22293AjG interfaceC22293AjG, C5w7 c5w7, C273418w c273418w, InterfaceC22304AjR interfaceC22304AjR, Message message, EnumC28021Bz enumC28021Bz, InterfaceC90164Io interfaceC90164Io, Long l, String str, String str2, Map map, boolean z) {
        super(1);
        this.$event = interfaceC22293AjG;
        this.$xmaEvent = enumC125855w8;
        this.$lsActionCategory = c83w;
        this.$lsTargetType = enumC125845w6;
        this.$isFBSameUserLoggedIn = l;
        this.$fbLoggedOutId = str;
        this.$isFbAppInstalled = z;
        this.$message = message;
        this.this$0 = c5w7;
        this.$errorMsg = str2;
        this.$extraMap = map;
        this.$mobileConfig = interfaceC90164Io;
        this.$xmaData = interfaceC22304AjR;
        this.$entrypoint = enumC28021Bz;
        this.$attributionIdV2Manager$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass877 anonymousClass877;
        C9DD c9dd;
        String str;
        String str2 = (String) obj;
        AnonymousClass875 anonymousClass875 = (AnonymousClass875) this.$event;
        anonymousClass875.A08(this.$xmaEvent, "event");
        anonymousClass875.A08(this.$lsActionCategory, "click_category");
        anonymousClass875.A08(this.$lsTargetType, "click_target_type");
        anonymousClass875.A0B("fb_is_logged_in", this.$isFBSameUserLoggedIn);
        String str3 = this.$fbLoggedOutId;
        String str4 = null;
        anonymousClass875.A0B("fb_logged_out_id", str3 != null ? AbstractC18180ln.A0g(str3) : null);
        anonymousClass875.A0A("is_facebook_installed", Boolean.valueOf(this.$isFbAppInstalled));
        anonymousClass875.A0C("message_id", this.$message.A1q);
        ParticipantInfo participantInfo = this.$message.A0L;
        anonymousClass875.A0B("message_sender_id", (participantInfo == null || (str = participantInfo.A0G.f3830id) == null) ? null : C18O.A0c(str));
        ThreadKey threadKey = this.$message.A0V;
        anonymousClass875.A0C("thread_key", threadKey != null ? threadKey.A0z() : null);
        String strA1A = AbstractC165607oQ.A1A(this.$message.A1B, C1295168c.class.getName());
        AnonymousClass877[] anonymousClass877ArrValues = AnonymousClass877.values();
        int length = anonymousClass877ArrValues.length;
        int i = 0;
        while (true) {
            anonymousClass877 = null;
            if (i >= length) {
                break;
            }
            AnonymousClass877 anonymousClass8772 = anonymousClass877ArrValues[i];
            if (C24750yX.areEqual(strA1A != null ? C18O.A0c(strA1A) : null, Long.valueOf(anonymousClass8772.mValue))) {
                anonymousClass877 = anonymousClass8772;
                break;
            }
            i++;
        }
        anonymousClass875.A08(anonymousClass877, "tam_xma_content_type");
        String strA1A2 = AbstractC165607oQ.A1A(this.$message.A1B, AbstractC93724aA.A00(282));
        anonymousClass875.A0A("is_fb_content", strA1A2 != null ? Boolean.valueOf(Boolean.parseBoolean(strA1A2)) : null);
        anonymousClass875.A0C("error", this.$errorMsg);
        anonymousClass875.A00.A6Z("extra", this.$extraMap);
        XmaContentLoggingMetadata xmaContentLoggingMetadata = this.$message.A0y;
        anonymousClass875.A0C("generic_content_model", (xmaContentLoggingMetadata == null || (c9dd = xmaContentLoggingMetadata.A00) == null) ? null : c9dd.A01.toString());
        InterfaceC90164Io interfaceC90164Io = this.$mobileConfig;
        InterfaceC22304AjR interfaceC22304AjR = this.$xmaData;
        EnumC28021Bz enumC28021Bz = this.$entrypoint;
        Message message = this.$message;
        EnumC125855w8 enumC125855w8 = this.$xmaEvent;
        C273418w c273418w = this.$attributionIdV2Manager$delegate;
        if (C18N.A1X(interfaceC90164Io, 36318230570481274L)) {
            String str5 = C5w7.A07;
            if (str5 != null && enumC125855w8 != EnumC125855w8.XMA_IMPRESSION) {
                str4 = str5;
            }
            anonymousClass875.A0C("click_id", str4);
            anonymousClass875.A0A("has_url", Boolean.valueOf(AnonymousClass001.A1S(C5w7.A03(interfaceC22304AjR))));
            anonymousClass875.A0C("entrypoint", String.valueOf(enumC28021Bz));
            anonymousClass875.A0C("navigation_chain", ((C55592e6) C273418w.A0D(c273418w)).A0A());
            anonymousClass875.A0A("forward", Boolean.valueOf(C5w7.A0F(message)));
            anonymousClass875.A0C("message_sent_time", String.valueOf(message.A05));
            if (str2 != null) {
                anonymousClass875.A0C("thread_id", str2);
            }
        }
        if (message.A1B.get(AnonymousClass690.class.getName()) != null) {
            anonymousClass875.A0A("is_receiver_fetch", true);
        }
        anonymousClass875.Beo();
        return C0Es.A00;
    }
}
