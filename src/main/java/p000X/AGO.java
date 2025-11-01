package p000X;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes;
import android.os.Bundle;
import com.facebook.orca.R$color.C01872;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AGO implements InterfaceC22261Aih {
    public final int A00;
    public final int A01;
    public final Context A02;
    public final Intent A03;
    public final AnonymousClass119 A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final AnonymousClass473 A08;

    @NeverInline
    public AGO(Context context, Intent intent, AnonymousClass119 anonymousClass119, AnonymousClass473 anonymousClass473, int i, int i2, int i3, int i4, int i5) {
        this.A02 = context;
        this.A08 = anonymousClass473;
        this.A04 = anonymousClass119;
        this.A05 = i;
        this.A01 = i2;
        this.A00 = i3;
        this.A06 = i4;
        this.A07 = i5;
        this.A03 = intent;
    }

    public final C9UZ A00() {
        Context context = this.A02;
        C9UZ c9uz = new C9UZ();
        c9uz.A00 = this;
        Object systemService = context.getApplicationContext().getSystemService("notification");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.deleteNotificationChannel("meta_ai_voice_sessions");
        notificationManager.createNotificationChannelGroup(new NotificationChannelGroup("voice_session_channel_group", context.getResources().getString(2132031956)));
        NotificationChannel notificationChannel = new NotificationChannel("meta_ai_voice_sessions_1", context.getResources().getString(2132031957), 3);
        notificationChannel.setGroup("voice_session_channel_group");
        notificationChannel.setSound(null, new AudioAttributes.Builder().setUsage(5).build());
        notificationChannel.setDescription(context.getResources().getString(2132031955));
        notificationManager.createNotificationChannel(notificationChannel);
        if (c9uz.A00.AnK().A0C) {
            NotificationChannel notificationChannel2 = new NotificationChannel("meta_ai_voice_alert_sessions", context.getResources().getString(2132031954), 4);
            notificationChannel2.setGroup("voice_session_channel_group");
            notificationChannel2.setSound(null, new AudioAttributes.Builder().setUsage(5).build());
            notificationChannel2.setDescription(context.getResources().getString(2132031955));
            notificationManager.createNotificationChannel(notificationChannel2);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9uz;
    }

    @Override // p000X.InterfaceC22261Aih
    public void A5c(Context context, C1518078k c1518078k, AbstractC186988qx abstractC186988qx, String str) {
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        boolean zA0F = C8R2.A0F((CallModel) abstractC186988qx.A06(interfaceC881448s));
        Intent intentA08 = AnonymousClass001.A08("com.facebook.rtc.notification.metaai.TOGGLE_MUTE_ACTION");
        intentA08.putExtra("session_local_call_id", str);
        Bundle bundleA0G = C18N.A0G();
        JGS.A00(bundleA0G, this.A08);
        intentA08.putExtra("extra_foa_user_session", bundleA0G);
        int i = !zA0F ? this.A07 : this.A06;
        String string = context.getResources().getString(zA0F ? 2132026810 : 2132026814);
        C072409y c072409y = new C072409y();
        Context context2 = this.A02;
        c072409y.A0D(intentA08, context2.getClassLoader());
        c072409y.A0A();
        c072409y.A08 = this.A04;
        c072409y.A00 = AbstractC061404v.A00();
        c072409y.A0B();
        c1518078k.A0C(c072409y.A02(context2, 101, 134217728), string, i);
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AJS(Context context, String str, boolean z, boolean z2) {
        throw AnonymousClass001.A0q("No incoming call notification accept buttons for Meta AI Voice");
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AK0(String str) {
        throw AnonymousClass001.A0q("No incoming call notification decline buttons for Meta AI Voice");
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AKG(Context context, String str) {
        Intent intentA08 = AnonymousClass001.A08("com.facebook.rtc.notification.metaai.END_SESSION_ACTION");
        intentA08.putExtra("session_local_call_id", str);
        Bundle bundleA0G = C18N.A0G();
        JGS.A00(bundleA0G, this.A08);
        intentA08.putExtra("extra_foa_user_session", bundleA0G);
        return intentA08;
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent AKb(Context context, String str) {
        throw AnonymousClass001.A0q("No incoming call notifications for Meta AI Voice");
    }

    @Override // p000X.InterfaceC22261Aih
    public Intent ALD(Context context, String str) {
        return this.A03;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ int AWs(Context context) {
        return context.getColor(C01872._name_removed__res_0x7f1802a5);
    }

    @Override // p000X.InterfaceC22261Aih
    public Function1 AXr() {
        return C21813Aao.A00;
    }

    @Override // p000X.InterfaceC22261Aih
    public int AZx() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22261Aih
    public Bitmap AbR() {
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.A02.getResources(), this.A05);
        C24750yX.A0C(bitmapDecodeResource);
        return bitmapDecodeResource;
    }

    @Override // p000X.InterfaceC22261Aih
    public int AmA() {
        return this.A00;
    }

    @Override // p000X.InterfaceC22261Aih
    public boolean AmB() {
        return true;
    }

    @Override // p000X.InterfaceC22261Aih
    public AnonymousClass119 Ami() {
        return this.A04;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    @Override // p000X.InterfaceC22261Aih
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C185538nx AnK() {
        boolean z;
        AnonymousClass473 anonymousClass473 = this.A08;
        C272118f.A01(67782);
        if (!C18N.A1X(C1CO.A0B(anonymousClass473, 0), 36323964353401894L)) {
            z = C18N.A1X(C1CO.A03(), 72341950939799548L);
        }
        return new C185538nx(new C50888OgQ(this, 1), C21719AYg.A00, C21720AYh.A00, C21721AYi.A00, C21722AYj.A00, C21723AYk.A00, C21812Aan.A00, true, true, false, true, false, false, false, z);
    }

    @Override // p000X.InterfaceC22261Aih
    public String Asp() {
        return "meta_ai_voice_alert_sessions";
    }

    @Override // p000X.InterfaceC22261Aih
    public int Asq() {
        return 20042;
    }

    @Override // p000X.InterfaceC22261Aih
    public int Asr() {
        return 0;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ C185548ny B1D() {
        return null;
    }

    @Override // p000X.InterfaceC22261Aih
    public String B2V(CallModel callModel) {
        C24750yX.A0G(callModel, 0);
        return AbstractC93744aC.A0k(this.A02.getResources(), C8R2.A0F(callModel) ? 2132026812 : 2132026811);
    }

    @Override // p000X.InterfaceC22261Aih
    public String B2W(CallModel callModel) {
        Object next;
        UserProfile userProfile;
        String str;
        C24750yX.A0G(callModel, 0);
        ArrayList arrayList = callModel.remoteParticipants;
        C24750yX.A0B(arrayList);
        Iterator it = arrayList.iterator();
        while (true) {
            next = null;
            if (!it.hasNext()) {
                break;
            }
            next = it.next();
            String str2 = ((CallParticipant) next).userId;
            if (str2 != null && !str2.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                break;
            }
        }
        CallParticipant callParticipant = (CallParticipant) next;
        return (callParticipant == null || (userProfile = callParticipant.userProfile) == null || (str = userProfile.name) == null) ? AbstractC93744aC.A0k(this.A02.getResources(), 2132026813) : str;
    }

    @Override // p000X.InterfaceC22261Aih
    public String B3J() {
        return "meta_ai_voice_sessions_1";
    }

    @Override // p000X.InterfaceC22261Aih
    public int B3K() {
        return 20041;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ boolean BE4() {
        return false;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ boolean BE7() {
        return false;
    }

    @Override // p000X.InterfaceC22261Aih
    public int BN8() {
        return this.A01;
    }

    @Override // p000X.InterfaceC22261Aih
    public /* synthetic */ boolean D9E() {
        return true;
    }
}
