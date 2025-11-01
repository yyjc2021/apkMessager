package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.model.xma.logging.XmaContentLoggingMetadata;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C190918yo extends C0RQ implements Function1 {
    public final /* synthetic */ C273418w $attributionIdV2Manager$delegate;
    public final /* synthetic */ EnumC28021Bz $entrypoint;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ InterfaceC22293AjG $event;
    public final /* synthetic */ Map $extra;
    public final /* synthetic */ String $fbLoggedOutId;
    public final /* synthetic */ Long $isFBSameUserLoggedIn;
    public final /* synthetic */ boolean $isFbAppInstalled;
    public final /* synthetic */ C83W $lsActionCategory;
    public final /* synthetic */ EnumC125845w6 $lsTargetType;
    public final /* synthetic */ C113955Wf $message;
    public final /* synthetic */ InterfaceC90164Io $mobileConfig;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ EnumC125855w8 $xmaEvent;
    public final /* synthetic */ C5w7 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C190918yo(C83W c83w, EnumC125845w6 enumC125845w6, EnumC125855w8 enumC125855w8, InterfaceC22293AjG interfaceC22293AjG, C5w7 c5w7, C273418w c273418w, ThreadKey threadKey, EnumC28021Bz enumC28021Bz, InterfaceC90164Io interfaceC90164Io, C113955Wf c113955Wf, Long l, String str, String str2, Map map, boolean z) {
        super(1);
        this.$event = interfaceC22293AjG;
        this.$xmaEvent = enumC125855w8;
        this.$lsActionCategory = c83w;
        this.$lsTargetType = enumC125845w6;
        this.$isFBSameUserLoggedIn = l;
        this.$fbLoggedOutId = str;
        this.$isFbAppInstalled = z;
        this.$message = c113955Wf;
        this.$threadKey = threadKey;
        this.this$0 = c5w7;
        this.$errorMsg = str2;
        this.$extra = map;
        this.$mobileConfig = interfaceC90164Io;
        this.$entrypoint = enumC28021Bz;
        this.$attributionIdV2Manager$delegate = c273418w;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C9DD c9dd;
        String str = (String) obj;
        AnonymousClass875 anonymousClass875 = (AnonymousClass875) this.$event;
        anonymousClass875.A08(this.$xmaEvent, "event");
        anonymousClass875.A08(this.$lsActionCategory, "click_category");
        anonymousClass875.A08(this.$lsTargetType, "click_target_type");
        anonymousClass875.A0B("fb_is_logged_in", this.$isFBSameUserLoggedIn);
        String str2 = this.$fbLoggedOutId;
        String str3 = null;
        anonymousClass875.A0B("fb_logged_out_id", str2 != null ? AbstractC18180ln.A0g(str2) : null);
        anonymousClass875.A0A("is_facebook_installed", Boolean.valueOf(this.$isFbAppInstalled));
        anonymousClass875.A0C("message_id", ((AbstractC187088rA) this.$message).A0A);
        String str4 = ((AbstractC187088rA) this.$message).A05.A06;
        C24750yX.A0F(str4);
        anonymousClass875.A0B("message_sender_id", str4.length() > 0 ? C18O.A0c(str4) : null);
        ThreadKey threadKey = this.$threadKey;
        anonymousClass875.A0C("thread_key", threadKey != null ? threadKey.A0z() : null);
        anonymousClass875.A08(C5w7.A00(this.$message), "tam_xma_content_type");
        C186248pg c186248pg = (C186248pg) this.$message.B09(C139846ga.A00);
        anonymousClass875.A0A("is_fb_content", c186248pg != null ? Boolean.valueOf(c186248pg.A00) : null);
        anonymousClass875.A0C("error", this.$errorMsg);
        anonymousClass875.A00.A6Z("extra", this.$extra);
        XmaContentLoggingMetadata xmaContentLoggingMetadata = (XmaContentLoggingMetadata) this.$message.B09(C6AH.A00);
        anonymousClass875.A0C("generic_content_model", (xmaContentLoggingMetadata == null || (c9dd = xmaContentLoggingMetadata.A00) == null) ? null : c9dd.A01.toString());
        InterfaceC90164Io interfaceC90164Io = this.$mobileConfig;
        EnumC28021Bz enumC28021Bz = this.$entrypoint;
        C113955Wf c113955Wf = this.$message;
        EnumC125855w8 enumC125855w8 = this.$xmaEvent;
        C273418w c273418w = this.$attributionIdV2Manager$delegate;
        if (C18N.A1X(interfaceC90164Io, 36318230570481274L)) {
            String str5 = C5w7.A07;
            boolean z = false;
            if (str5 != null && enumC125855w8 != EnumC125855w8.XMA_IMPRESSION) {
                str3 = str5;
            }
            anonymousClass875.A0C("click_id", str3);
            anonymousClass875.A0C("entrypoint", String.valueOf(enumC28021Bz));
            anonymousClass875.A0C("navigation_chain", ((C55592e6) C273418w.A0D(c273418w)).A0A());
            C130736Db c130736Db = (C130736Db) c113955Wf.B09(C1299069p.A00);
            if (c130736Db != null && c130736Db.A04) {
                z = true;
            }
            anonymousClass875.A0A("forward", Boolean.valueOf(z));
            anonymousClass875.A0C("message_sent_time", String.valueOf(((AbstractC187088rA) c113955Wf).A02));
            if (str != null) {
                anonymousClass875.A0C("thread_id", str);
            }
        }
        if (c113955Wf.B09(AnonymousClass690.A00) != null) {
            anonymousClass875.A0A("is_receiver_fetch", true);
        }
        anonymousClass875.A00.A6Z("attribution_existence", AnonymousClass878.A00.A01(this.$message));
        anonymousClass875.Beo();
        return C0Es.A00;
    }
}
