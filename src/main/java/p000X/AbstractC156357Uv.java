package p000X;

import android.content.Intent;
import com.facebook.pushlite.model.PushInfraMetaData;

/* renamed from: X.7Uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156357Uv {
    public static final Intent A00(C0Js c0Js, EnumC110885Ia enumC110885Ia, PushInfraMetaData pushInfraMetaData, Integer num, String str, String str2, String str3, String str4) {
        C24750yX.A0G(c0Js, 6);
        Intent intent = new Intent();
        intent.putExtra("push_content", str);
        intent.putExtra("push_source", enumC110885Ia.name());
        intent.putExtra("extra_notification_sender", str2);
        intent.putExtra("extra_notification_id", str3);
        intent.putExtra("push_arrived_timestamp", c0Js.now());
        intent.putExtra("push_infra_meta_data", pushInfraMetaData);
        intent.putExtra("job_id", str4);
        intent.putExtra("notif_instance_key", num);
        return intent;
    }
}
